/*
 *  Origami Solutions
 */
package com.origami.sgm.services.ejbs;

import com.origami.common.util.EntityBeanCopy;
import com.origami.sgm.entities.PubGuiMenubar;
import com.origami.sgm.services.interfaces.MenuCacheLocal;
import com.origami.sgm.services.interfaces.MenuServiceLocal;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.ConcurrencyManagement;
import jakarta.ejb.ConcurrencyManagementType;
import jakarta.ejb.Singleton;
import jakarta.inject.Inject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * Cache del menu.
 *
 * @author fernando
 */
@Singleton
@ConcurrencyManagement(ConcurrencyManagementType.BEAN)
public class MenuCache implements MenuCacheLocal {

    @Inject
    private MenuServiceLocal menuService;

    /**
     *
     */
    protected ConcurrentMap<String, PubGuiMenubar> menubarsMap;

    /**
     *
     */
    protected ConcurrentMap<String, String> lockerMap = new ConcurrentHashMap<>();

    /**
     *
     * @param identificador
     */
    @Override
    public void clearCache(String identificador) {
        menubarsMap.remove(identificador);
    }

    /**
     * devuelve el menuBar correspondiente, en caso de no estar cacheado lo
     * genera.
     *
     * @param identificador
     * @return
     */
    @Override
    public PubGuiMenubar getMenuBar(String identificador) {
        if (identificador == null) {
            return null;
        }

        PubGuiMenubar menubar1 = menubarsMap.get(identificador);
        // si no ha sido inicializado, hacerlo:
        if (menubar1 == null) {
            generarMenubar(identificador);
            return getMenuBar(identificador);
        }
        PubGuiMenubar menu = (PubGuiMenubar) EntityBeanCopy.clone(menubar1);
        return menu;
    }

    /**
     *
     * @param identificador
     */
    protected void generarMenubar(String identificador) {

        synchronized (getLockerObject(identificador)) {

            // comprobar si no se entró en espera y ya existe el identificador mapeado:
            PubGuiMenubar menubar1 = menubarsMap.get(identificador);
            if (menubar1 != null) {

            } else {
                this.loadMenuBar(identificador);
            }

        }
    }

    private void loadMenuBar(String identificador) {

        PubGuiMenubar menuBar1 = menuService.getMenuBarTree(identificador);
        // si se encontro menubar, realizar la clonacion
        if (menuBar1 != null) {
            PubGuiMenubar menubar2 = (PubGuiMenubar) EntityBeanCopy.clone(menuBar1);
            menubarsMap.putIfAbsent(identificador, menubar2);
        }
    }

    /**
     *
     * @param identificador
     * @return
     */
    protected String getLockerObject(String identificador) {
        lockerMap.putIfAbsent(identificador, identificador);

        return lockerMap.get(identificador);
    }

    /**
     * Inicializa el map de menubars en vacio
     */
    protected void initMenubarsMap() {
        this.menubarsMap = new ConcurrentHashMap<>();
    }

    /**
     * Inicializa el singleton query
     */
    @PostConstruct
    protected void init() {
        this.initMenubarsMap();
    }

}
