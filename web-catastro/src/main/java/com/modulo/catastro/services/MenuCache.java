package com.modulo.catastro.services;


import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.menu.Menu;
import com.modulo.catastro.models.menu.Menubar;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

@ApplicationScoped
@Named("menuCacheApp")
public class MenuCache implements Serializable {

    private static final long serialVersionUID = 1L;


    private static final String cacheName = "workflow.main";
    private ConcurrentMap<String, Object> cache;

    @Inject
    private UserSession us;


    public void initialize(@Observes @Initialized(ApplicationScoped.class) Object init) {
        init(null);
    }

    public void init(String key) {
        cache = cache == null ? new ConcurrentHashMap<>() : cache;

        if (key == null) {
            return;
        }

        List<Menubar> modulos = getMenuBarList(key);
        if (Utils.isNotEmpty(modulos)) {
            List<Menu> mds = modulos.get(0).getMenuListSoyMenubar_byOrden();
            if (mds != null) {
                cache.put(key, mds);
            }
        }
    }

    @SuppressWarnings("unchecked")
    public <T> T getDataCache(String nameCache) {
        return (T) cache.get(nameCache != null ? nameCache : this.cacheName);
    }

    public List<Menubar> getMenuBarList(String user) {
        return (List<Menubar>) methodPOST(SisVars.wsSeguridad + "menusBar/find/" + user, Menubar[].class);
    }

    public void clearCache() {
        cache.remove(cacheName);
    }


    public void clearCache(String key) {
        try {
            if (cache != null) {
                cache.remove(key);
            }
        } catch (Exception e) {
            System.out.println("clearCache " + e.getMessage());
        }
    }

    public RespuestaWs limpiarCacheRedis() {
        return (RespuestaWs) methodPOST(SisVars.ws + "redis/reiniciarValores", RespuestaWs.class);
    }

    public Object methodPOST(String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(Utils.mapperDate()));
            HttpHeaders headers = Utils.setHttpHeaders(us);
            URI uri = new URI(url);
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                if (resultClass.isArray()) {
                    Object[] objs = (Object[]) response.getBody();
                    return Arrays.asList(objs);
                } else {
                    return response.getBody();
                }

            } else {
                return null;
            }
        } catch (HttpServerErrorException.InternalServerError i) {
            System.out.println("Error interno en el bakend " + i.getResponseBodyAsString());
        } catch (URISyntaxException | RestClientException e) {
            if (!url.startsWith(SisVars.wsLogs)) {
                Logger.getLogger(RestEjb.class.getName()).log(Level.SEVERE, "{0}", e);
            }
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

}

