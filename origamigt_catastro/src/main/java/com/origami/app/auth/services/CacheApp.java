/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.auth.services;

import com.origami.common.util.Utils;
import com.origami.session.UserSession;
import com.origami.sgm.entities.PubGuiMenu;
import com.origami.sgm.entities.PubGuiMenuRol;
import com.origami.sgm.entities.PubGuiMenubar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.ConcurrencyManagement;
import jakarta.ejb.ConcurrencyManagementType;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;

/**
 * Inicializa los datos en la cache cuando inicia la aplicacion.
 *
 * @author ANGEL NAVARRO
 */
@Singleton
@Startup
@ConcurrencyManagement(ConcurrencyManagementType.CONTAINER)
public class CacheApp {

    private static final Logger LOG = Logger.getLogger(CacheApp.class.getName());
    private ConcurrentMap<String, Object> cache;
    private final String cacheName = "MODULOS";
    @Inject
    private ModuloEjb moduloEjb;
    @Inject
    private MenuEjb menuEjb;
    @Inject
    private UserSession userSession;

    /**
     * Inicializa los modulos del menu en cache.
     */
    @PostConstruct
    public void initialize() {
        System.out.println("///////loadApplicationVariables()");
        loadApplicationVariables();
        Map<String, String> orders = new HashMap<>();
        orders.put("identificador", "ASC");
        List<PubGuiMenubar> modulos = moduloEjb.findAllOrder(orders);
        if (Utils.isNotEmpty(modulos)) {
            if (cache == null) {
                cache = new ConcurrentHashMap<>();
            }
//            List<Modulo> filter = modulos.stream().filter((m) -> m.getVisualizar().equals(true)).collect(Collectors.toList());
            List<PubGuiMenubar> filter = modulos;
            for (PubGuiMenubar mod : filter) {
                List<PubGuiMenu> items = mod.getMenuList();
                if (Utils.isEmpty(mod.getMenuList())) {
                    items = menuEjb.findByNamedQuery("PubGuiMenu.findByMenubar", mod);
                }
                if (Utils.isNotEmpty(items)) {
                    for (PubGuiMenu menu : items) {
                        Utils.isEmpty(menu.getMenuRolList());
                        this.loadItemMenu(menu);
                    }
                }
                if (items != null) {
                    mod.setMenuList(items);
                }
            }
            cache.put(cacheName, Utils.clone(filter));
        }
    }

    private void loadItemMenu(PubGuiMenu menu) {
        if (menu == null) {
            return;
        }
        List<PubGuiMenu> items = menu.getItemsMenu();
        if (Utils.isEmpty(items)) {
            items = menuEjb.findByMenuPadre(menu);
        }
        if (Utils.isNotEmpty(items)) {
            for (PubGuiMenu item : items) {
                Utils.isEmpty(item.getMenuRolList());
                this.loadItemMenu(item);
            }
        }
        if (items != null) {
            menu.setItemsMenu(items);
        }
    }

    /**
     * Devuelve los datos que estan en cache por nombre de la misma.
     *
     * @param <T> Tipo de dato
     * @param nameCache Nombre de la cache a buscar.
     * @return Objecto en cache si existe, caso contrario null.
     */
    public <T> T getDataCache(String nameCache) {
        return (T) cache.get(Objects.requireNonNullElse(nameCache, this.cacheName));
    }

    /**
     * Agrega un nuevo objecto a la cache.
     *
     * @param nameCache Nombre de la cache.
     * @param data Objecto a agregar a la cache.
     */
    public void addCache(String nameCache, Object data) {
        cache.put(nameCache, data);
    }

    /**
     *
     * @param nameCache
     */
    public void clear(String nameCache) {
        if (nameCache == null) {
            cache.remove(this.cacheName);
            initialize();
        } else {
            cache.remove(nameCache);
        }
    }

    /**
     *
     * @param url
     * @return
     */
    public int hasUrlRole(String url) {
        if (url == null) {
            return 1;
        }
        try {
            List<PubGuiMenubar> modulos = (List<PubGuiMenubar>) cache.get(cacheName);
            PubGuiMenu result = null;
            for (PubGuiMenubar mod : modulos) {
                PubGuiMenu m = filterUrl(mod.getMenuList(), url);
                if (m != null) {

                    result = m;
                    break;
                }
            }
            if (result != null) {
                if (result.isEsPublico()) {
                    return 0;
                }
                if (Utils.isNotEmpty(result.getMenuRolList())) {
                    for (PubGuiMenuRol mr : result.getMenuRolList()) {
                        Long roles = userSession.getRoles(mr);
                        if (roles != null) {
                            return 0;
                        }
                    }
                }
            } else {
                return 2;
            }
        } catch (Exception e) {
            Logger.getLogger(CacheApp.class.getName()).log(Level.SEVERE, url, e);
            return 3;
        }
        return 1;
    }

    public PubGuiMenu hasUrlPage(String url) {
        if (url == null) {
            return null;
        }
        try {
            List<PubGuiMenubar> modulos = (List<PubGuiMenubar>) cache.get(cacheName);
            PubGuiMenu result = null;
            for (PubGuiMenubar mod : modulos) {
                PubGuiMenu m = filterUrl(mod.getMenuList(), url);
                if (m != null) {

                    result = m;
                    break;
                }
            }
            return result;
        } catch (Exception e) {
            Logger.getLogger(CacheApp.class.getName()).log(Level.SEVERE, url, e);
            return null;
        }
    }

    private PubGuiMenu filterUrl(List<PubGuiMenu> menuList, String url) {
        if (Utils.isNotEmpty(menuList)) {
            for (PubGuiMenu m : menuList) {
                if (m != null) {
                    if (Utils.isNotEmpty(m.getItemsMenu())) {
                        PubGuiMenu mi = filterUrl(m.getItemsMenu(), url);
                        if (mi != null) {
                            return mi;
                        }
                    } else {
                        if (m.getPrettyPattern() != null) {
                            if (m.getPrettyPattern().trim().contains(url.trim())) {
                                return m;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /**
     *
     */
    public void loadApplicationVariables() {
        try {
//            CONFIG.SERVICE_URL = valService.findByCodigo(Constantes.DINARDAP_URL);
//            CONFIG.SERVICE_USER = valService.findByCodigo(Constantes.DINARDAP_USER);
//            CONFIG.SERVICE_PASS = valService.findByCodigo(Constantes.DINARDAP_PASS);
//            CONFIG.appQrServiceDesarrollo = valService.findByCodigo(Constantes.QrServiceDesarrollo);
//            CONFIG.appAtlantisUrlDesarrollo = valService.findByCodigo(Constantes.AtlantisUrlDesarrollo);
//            CONFIG.FACTURA_AMBIENTE = valService.findByCodigo("FACTURA_AMBIENTE");
//            String amb = valService.findByCodigo("AMBIENTE_APP");
//            System.out.println("///////" + amb);
//            if (amb.equalsIgnoreCase("DEV")) {
//                CONFIG.IP_TC_WEB = "/META-INF/wsdl/dev/TramitePortalWS.wsdl";
//                CONFIG.IP_TC_WEB1 = "/META-INF/wsdl/dev/IntegracionPortalWS.wsdl";
//            } else {
//                CONFIG.IP_TC_WEB = "/META-INF/wsdl/TramitePortalWS.wsdl";
//                CONFIG.IP_TC_WEB1 = "/META-INF/wsdl/IntegracionPortalWS.wsdl";
//            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, cacheName, e);
        }
    }
}
