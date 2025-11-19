/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.auth.services;

import com.origami.common.service.AbstractService;
import com.origami.common.util.Utils;
import com.origami.session.UserSession;
import com.origami.sgm.entities.PubGuiMenu;
import com.origami.sgm.entities.PubGuiMenubar;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Angel Navarro
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class ModuloEjb extends AbstractService<PubGuiMenubar> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(ModuloEjb.class.getName());

    @Inject
    private CacheApp cache;
    @Inject
    private MenuEjb menuEjb;
    @Inject
    private UserSession userSession;

    /**
     *
     */
    public ModuloEjb() {
        super(PubGuiMenubar.class);
    }

    /**
     *
     * @param rol
     * @return
     */
    public PubGuiMenubar save(PubGuiMenubar rol) {
        if (rol != null) {
            if (rol.getId() == null) {
                return this.create(rol);
            } else {
                this.edit(rol);
                return rol;
            }
        }
        return null;
    }

    /**
     *
     * @return
     */
    public TreeNode loadMenu() {
        List<PubGuiMenubar> modulos = cache.getDataCache(null);
        // ADD FILTER MENU USERS
        return new DefaultTreeNode(modulos, null);

    }

    /**
     *
     * @return
     */
    public List<PubGuiMenubar> loadModulos() {
        List<PubGuiMenubar> modulos = cache.getDataCache(null);
        // ADD FILTER MENU USERS
        return filterModuloRol(modulos);

    }

    /**
     *
     */
    public void clearReloadMenu() {
        cache.clear(null);
    }

    private List<PubGuiMenubar> filterModuloRol(List<PubGuiMenubar> modulos) {
        try {
            List<PubGuiMenubar> userAccess = new ArrayList<>(modulos.size());
            for (PubGuiMenubar modulo : modulos) {
                PubGuiMenubar temp = Utils.clone(modulo);
                if (temp.getVisualizar()) {
                    List<PubGuiMenu> menuList;
                    // si es Administrador le damos todas las opciones
                    if (userSession.hasRole("admin")) {
                        menuList = modulo.getMenuList();
                    } else {
                        menuList = filterMenuRol(modulo.getMenuList());
                    }
                    if (Utils.isNotEmpty(menuList)) {
                        temp.setMenuList(Utils.clone(menuList));
                        userAccess.add(temp);
                    }
                }
            }
            return userAccess;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Filter Modulo rol", e);
            return null;
        }
    }

    /**
     * Verifica cada uno de los menu si tiene el rol del usuario logeado.
     *
     * @param menus Listado de menu que se chequeara
     * @return Listado filtrado
     */
    private List<PubGuiMenu> filterMenuRol(List<PubGuiMenu> menus) {
        try {
            if (Utils.isEmpty(menus)) {
                return null;
            }
            List<PubGuiMenu> userAccessMenu = new ArrayList<>(menus.size());
            for (PubGuiMenu menuItem : menus) {
                if (menuItem != null) {
                    if (menuItem.isEsPublico()) {
                        userAccessMenu.add(menuItem);
                    } else {
                        PubGuiMenu menu = Utils.clone(menuItem);
                        List<String> nameRoles = null;
                        // Chequeamos que existan roles y extraemos los nombres
                        nameRoles = menuEjb.getNameRoles(menuItem);
                        // Si hay menu hijos filtramos si contine el rol
                        if (Utils.isEmpty(menu.getItemsMenu())) {
                            if (Utils.isEmpty(nameRoles)) {
                                continue;
                            }
                            // Si es un menu cualquiera verificamos que tenga el rol
                            if (userSession.hasAnyRoles(nameRoles)) {
                                userAccessMenu.add(menu);
                            }
                        } else {
                            // enviamos verificar si los hijos tambien tienen el rol
                            menu.setItemsMenu(this.filterMenuRol(menu.getItemsMenu()));
                            if (Utils.isNotEmpty(menu.getItemsMenu())) {
                                userAccessMenu.add(menu);
                            }
                        }
                    }
                }
            }
            return userAccessMenu;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Filter Menu rol", e);
            return null;
        }
    }

    /**
     *
     * @return
     */
    public CacheApp getCache() {
        return this.cache;
    }
}
