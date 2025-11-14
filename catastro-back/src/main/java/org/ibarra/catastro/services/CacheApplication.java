package org.ibarra.catastro.services;

import jakarta.persistence.Entity;
import org.ibarra.catastro.util.Utils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CacheApplication {

    /**
     * Mapa concurrente con soporte de expiración por entrada.
     */
    private final ConcurrentHashMap<String, Entry> mapCache = new ConcurrentHashMap<>(256);

    /**
     * TTL por defecto para las entradas nuevas.
     */
    private final Duration defaultTtl;

    /**
     * Límite máximo de entradas (se desalojan expiradas primero; si sigue excedido,
     * se eliminan las más antiguas por fecha de expiración).
     */
    private final int maxSize;

    public CacheApplication(@Value("${cache.app.default-ttl:PT30M}") Duration defaultTtl, @Value("${cache.app.max-size:1024}") int maxSize) {
        this.defaultTtl = defaultTtl != null && !defaultTtl.isNegative() ? defaultTtl : Duration.ofMinutes(30);
        this.maxSize = Math.max(16, maxSize);
    }

    /**
     * Obtiene el valor no expirado. Si expiró, se elimina y retorna null.
     */
    public Object get(String key) {
        if (key == null) return null;
        Entry e = mapCache.get(key);
        if (e == null) return null;
        if (e.isExpired()) {
            mapCache.remove(key, e);
            return null;
        }
        return e.value;
    }

    /**
     * true si existe y no ha expirado.
     */
    public boolean containsKey(String key) {
        return get(key) != null;
    }

    /**
     * Agrega con TTL por defecto. Retorna el valor anterior (si existía y no estaba expirado).
     * Si el valor es null, elimina la entrada.
     */
    public Object add(String key, Object value) {
        return add(key, value, defaultTtl);
    }

    /**
     * Agrega con TTL personalizado. Retorna el valor anterior (si existía y no estaba expirado).
     * Si el valor es null, elimina la entrada.
     */
    public Object add(String key, Object value, Duration ttl) {
        if (key == null) return null;

        if (value == null) {
            // ConcurrentHashMap no permite null como valor. Interpretamos null como invalidación.
            Entry prev = mapCache.remove(key);
            return prev != null && !prev.isExpired() ? prev.value : null;
        }

        Object toCache = value;
        try {
            if (isJpaEntity(value)) {
                // Se mantiene la idea original: clonar entidades JPA antes de cachearlas
                toCache = Utils.cloneJs(value, null, null);
            }
        } catch (Exception ignored) {
            // En caso de problema al clonar, se guarda el valor original
            toCache = value;
        }

        long expireAt = System.currentTimeMillis() + effectiveTtl(ttl).toMillis();
        Entry newEntry = new Entry(toCache, expireAt);
        Entry prev = mapCache.put(key, newEntry);

        // Limpieza perezosa y control de tamaño
        evictIfNeeded();

        return (prev != null && !prev.isExpired()) ? prev.value : null;
    }

    /**
     * Obtiene o calcula y almacena con TTL por defecto.
     */
    public <T> T getOrCompute(String key, java.util.function.Supplier<T> supplier) {
        return getOrCompute(key, supplier, defaultTtl);
    }

    /**
     * Obtiene o calcula y almacena con TTL personalizado.
     */
    @SuppressWarnings("unchecked")
    public <T> T getOrCompute(String key, java.util.function.Supplier<T> supplier, Duration ttl) {
        if (key == null || supplier == null) return null;

        // compute asegura atomicidad: sólo computa si no hay entrada vigente
        Entry result = mapCache.compute(key, (k, old) -> {
            if (old != null && !old.isExpired()) {
                return old;
            }
            T computed = supplier.get();
            if (computed == null) {
                // No guardamos null; garantizamos consistencia
                return null;
            }
            Object toCache = computed;
            try {
                if (isJpaEntity(computed)) {
                    toCache = Utils.cloneJs(computed, null, null);
                }
            } catch (Exception ignored) {
                toCache = computed;
            }
            return new Entry(toCache, System.currentTimeMillis() + effectiveTtl(ttl).toMillis());
        });

        // Podría ser null si supplier devolvió null o fue eliminado concurrentemente
        T value = result == null ? null : (T) result.value;

        if (value != null) {
            evictIfNeeded();
        }

        return value;
    }

    /**
     * Elimina una entrada y retorna el valor previo si existía y no estaba expirado.
     */
    public Object remove(String key) {
        if (key == null) return null;
        Entry prev = mapCache.remove(key);
        return (prev != null && !prev.isExpired()) ? prev.value : null;
    }

    /**
     * Limpia toda la caché.
     */
    public void clear() {
        mapCache.clear();
    }

    /**
     * Tamaño aproximado (sin contar expirados no limpiados aún).
     */
    public int size() {
        // Limpieza ligera de expirados para que el size sea más realista
        removeExpiredEntries(256);
        return mapCache.size();
    }

    /**
     * Devuelve una vista inmutable de los elementos no expirados.
     * Nota: ya no expone la estructura interna (antes WeakHashMap).
     */
    public Map<String, Object> getMapCache() {
        Map<String, Object> snapshot = new HashMap<>();
        for (Map.Entry<String, Entry> en : mapCache.entrySet()) {
            Entry e = en.getValue();
            if (!e.isExpired()) {
                snapshot.put(en.getKey(), e.value);
            }
        }
        return Collections.unmodifiableMap(snapshot);
    }

    // ---------------------- Internos ----------------------

    private static boolean isJpaEntity(Object value) {
        return value != null && value.getClass().isAnnotationPresent(Entity.class);
    }

    private Duration effectiveTtl(Duration ttl) {
        if (ttl == null || ttl.isNegative() || ttl.isZero()) {
            return defaultTtl;
        }
        return ttl;
    }

    private void evictIfNeeded() {
        // Remueve expirados primero (límite para evitar O(n) costoso en cada put)
        removeExpiredEntries(512);

        int size = mapCache.size();
        if (size <= maxSize) return;

        // Si aún excede, eliminamos por orden de expiración (más antiguos primero)
        int toRemove = size - maxSize;
        if (toRemove <= 0) return;

        List<Map.Entry<String, Entry>> list = new ArrayList<>(mapCache.entrySet());
        list.sort(Comparator.comparingLong(e -> e.getValue().expireAt));

        int removed = 0;
        for (Map.Entry<String, Entry> e : list) {
            if (removed >= toRemove) break;
            if (mapCache.remove(e.getKey(), e.getValue())) {
                removed++;
            }
        }
    }

    private void removeExpiredEntries(int scanLimit) {
        int scanned = 0;
        Iterator<Map.Entry<String, Entry>> it = mapCache.entrySet().iterator();
        while (it.hasNext() && scanned < scanLimit) {
            Map.Entry<String, Entry> e = it.next();
            scanned++;
            if (e.getValue().isExpired()) {
                it.remove();
            }
        }
    }

    /**
     * Entrada del caché con caducidad.
     */
    private static final class Entry {
        final Object value;
        final long expireAt;

        Entry(Object value, long expireAt) {
            this.value = value;
            this.expireAt = expireAt;
        }

        boolean isExpired() {
            return System.currentTimeMillis() > expireAt;
        }
    }
}

