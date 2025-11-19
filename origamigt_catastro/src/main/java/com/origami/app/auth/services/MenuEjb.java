/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.auth.services;

import com.origami.common.service.AbstractService;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.PubGuiMenu;
import com.origami.sgm.entities.PubGuiMenuRol;
import com.origami.sgm.entities.PubGuiMenubar;
import jakarta.ejb.Stateless;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Edwin Castro
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class MenuEjb extends AbstractService<PubGuiMenu> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(MenuEjb.class.getName());


    /**
     *
     */
    public MenuEjb() {
        super(PubGuiMenu.class);
    }


    /**
     * @param rol
     * @return
     */
    public PubGuiMenu save(PubGuiMenu rol) {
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
     * @param mn
     * @param roles
     * @return
     */
    public PubGuiMenu save(PubGuiMenu mn, List<PubGuiMenuRol> roles) {
        if (mn != null) {
            if (mn.getId() == null) {
                mn = this.create(mn);
            } else {
                mn.setPubGuiMenuRolCollection(null);
                this.edit(mn);
            }
            if (Utils.isNotEmpty(roles)) {
                for (PubGuiMenuRol r : roles) {
                    if (r.getId() == null) {
                        r.setMenu(mn);
//                        persist(r);
                    } else {
//                        merge(r);
                    }
                }
            }
        }
        return mn;
    }

    /**
     * @param mod
     * @return
     */
    public TreeNode createNode(PubGuiMenubar mod) {
        PubGuiMenu root = new PubGuiMenu();
        root.setId(mod.getId());
        root.setNombre(mod.getIdentificador());
//        root.setPrettyId("-");
        root.setHrefUrl("#");
        TreeNode nodeMenus = new DefaultTreeNode("Módulo " + mod.getIdentificador(), root, null);
        if (Utils.isNotEmpty(mod.getPubGuiMenuCollection())) {
            for (PubGuiMenu menu : mod.getPubGuiMenuCollection()) {
                createItemsMenu(nodeMenus, menu);
            }
        }
        mod.setNodeMenus(nodeMenus);
        return nodeMenus;
    }

    private void createItemsMenu(TreeNode node, PubGuiMenu menu) {
        if (menu != null) {
            TreeNode menus = new DefaultTreeNode(menu, node);
            menus.setSelectable(true);
            List<PubGuiMenu> items = menu.getItemsMenu();
            if (Utils.isEmpty(items)) {
                items = this.findByMenuPadre(menu);
            }
            System.out.println("Menu " + menu.getDescripcion() + " Items " + items);
            if (Utils.isNotEmpty(items)) {
                for (PubGuiMenu item : items) {
                    createItemsMenu(menus, item);
                }
            }
        }
    }

    /**
     * @param menu
     * @return
     */
    public List<PubGuiMenu> findByMenuPadre(PubGuiMenu menu) {
        PubGuiMenu m = new PubGuiMenu();
        m.setMenuPadre(menu);
        return findByExample(m);
    }

    /**
     * @param menuRol
     * @return
     */
    public boolean removeMenuRol(PubGuiMenuRol menuRol) {
        try {
//            remove(menuRol);
            return true;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Eliminar menu rol", e);
        }
        return false;
    }

    /**
     * @param menu
     * @return
     */
    public List<PubGuiMenuRol> getRoles(PubGuiMenu menu) {
        try {
//            TypedQuery<PubGuiMenuRol> createNamedQuery = getEntityManager().createNamedQuery("MenuRol.findAllMenu", PubGuiMenuRol.class);
//            createNamedQuery.setParameter(1, menu);
//            return createNamedQuery.getResultList();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Eliminar menu rol", e);
        }
        return null;
    }

    /**
     * @param menu
     * @return
     */
    public List<String> getNameRoles(PubGuiMenu menu) {
        try {
//            Query createNamedQuery = getEntityManager().createNamedQuery("MenuRol.findAllNameRolMenu");
//            createNamedQuery.setParameter(1, menu);
//            return createNamedQuery.getResultList();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Eliminar menu rol", e);
            return null;
        }
        return null;
    }

}
