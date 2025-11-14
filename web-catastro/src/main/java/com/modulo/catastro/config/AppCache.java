package com.modulo.catastro.config;


import jakarta.enterprise.context.ApplicationScoped;

import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;

@ApplicationScoped
public class AppCache {

    private static final Duration DEFAULT_TTL = Duration.ofMinutes(10);

    private final ConcurrentMap<String, ConcurrentMap<Object, Entry>> caches = new ConcurrentHashMap<>();

    public <V> V getOrLoad(String cacheName, Object key, Supplier<V> loader) {
        return getOrLoad(cacheName, key, loader, DEFAULT_TTL);
    }

    @SuppressWarnings("unchecked")
    public <V> V getOrLoad(String cacheName, Object key, Supplier<V> loader, Duration ttl) {
        Objects.requireNonNull(cacheName, "cacheName no puede ser null");
        Objects.requireNonNull(loader, "loader no puede ser null");
        if (key == null) return null;

        var map = caches.computeIfAbsent(cacheName, c -> new ConcurrentHashMap<>());
        Entry e = map.compute(key, (k, curr) -> {
            if (curr != null && !curr.isExpired()) {
                return curr;
            }
            V loaded = loader.get();
            return loaded == null ? null : Entry.of(loaded, ttl != null ? ttl : DEFAULT_TTL);
        });
        return e == null ? null : (V) e.value;
    }

    public <V> void put(String cacheName, Object key, V value) {
        put(cacheName, key, value, DEFAULT_TTL);
    }

    public <V> void put(String cacheName, Object key, V value, Duration ttl) {
        if (cacheName == null || key == null || value == null) return;
        var map = caches.computeIfAbsent(cacheName, c -> new ConcurrentHashMap<>());
        map.put(key, Entry.of(value, ttl != null ? ttl : DEFAULT_TTL));
    }

    public void evict(String cacheName, Object key) {
        if (cacheName == null || key == null) return;
        var map = caches.get(cacheName);
        if (map != null) {
            map.remove(key);
        }
    }

    public void clear(String cacheName) {
        var map = caches.get(cacheName);
        if (map != null) {
            map.clear();
        }
    }

    public void clearAll() {
        caches.values().forEach(ConcurrentMap::clear);
        caches.clear();
    }

    private static final class Entry {
        final Object value;
        final long expiresAt;

        private Entry(Object value, long expiresAt) {
            this.value = value;
            this.expiresAt = expiresAt;
        }

        static Entry of(Object value, Duration ttl) {
            long now = System.currentTimeMillis();
            return new Entry(value, now + ttl.toMillis());
        }

        boolean isExpired() {
            return System.currentTimeMillis() >= expiresAt;
        }
    }
}
