/*
 *  Origami Solutions
 */
package com.origami.sgm.services.ejbs;

import com.modulo.catastro.entities.PubGuiMenu;
import com.modulo.catastro.entities.PubGuiMenuRol;
import com.modulo.catastro.entities.PubGuiMenubar;
import com.modulo.catastro.session.UserSession;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.Querys;
import com.origami.sgm.services.interfaces.MenuServiceLocal;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.util.List;

/**
 * @author fernando
 */
@Stateless
public class MenuService implements MenuServiceLocal {

    @Inject
    private Entitymanager manager;

    /**
     * @param rol
     * @param userSession
     * @return
     */
    protected Boolean genMenuStruct_compare(PubGuiMenuRol rol, UserSession userSession) {
        if (userSession.getRoles() == null) {
            return false;
        }
        return userSession.getRoles().contains(rol.getRol());
    }

    /**
     * @param menubarIdent
     * @return
     */
    @Override
    public PubGuiMenubar getMenuBarTree(String menubarIdent) {

        PubGuiMenubar menubar1 = this.getMenuBar(menubarIdent);
        if (menubar1 == null) {
            return null; // si no existe el menubar,, null
        }
        menubar1.setMenuListSoyMenubar_byOrden(this.getMenusOrdenados(menubar1));

        this.getMenuBarTree_initMenuList(menubar1.getMenuListSoyMenubar_byOrden());

        return menubar1;
    }

    private void getMenuBarTree_initMenuList(List<PubGuiMenu> menus) {
        for (PubGuiMenu cadaMenu : menus) {
            cadaMenu = this.menu_associate(cadaMenu);
            this.getMenuBarTree_initmenu(cadaMenu);
            this.menu_init(cadaMenu);
        }
    }

    /**
     * @param menu
     * @return
     */
    @Override
    public PubGuiMenu menu_associate(PubGuiMenu menu) {
        menu = this.manager.find(PubGuiMenu.class, menu.getId());
        return menu;
    }

    private void getMenuBarTree_initmenu(PubGuiMenu menu) {
        menu.setMenusHijos_byNumPosicion(this.getMenusOrdenados(menu));
        //menu.getRolesPermitidos().toArray();
        menu.getPubGuiMenuRolCollection().toArray();
        // generacion recursiva:
        this.getMenuBarTree_initMenuList(menu.getMenusHijos_byNumPosicion());
    }

    /**
     * @param menu
     */
    @Override
    public void menu_init(PubGuiMenu menu) {
    }

    /**
     * @param menubarIdent
     * @return
     */
    @Override
    public PubGuiMenubar getMenuBar(String menubarIdent) {
        return (PubGuiMenubar) manager.find(Querys.getMenuBar, new String[]{"ident"}, new Object[]{menubarIdent});
//        Session sess = HiberUtil.getSession();
//        Query q1 = sess.createQuery("SELECT mb1 FROM PubGuiMenubar mb1 WHERE mb1.identificador = :ident").setMaxResults(1);
//        q1.setString("ident", menubarIdent);
//
//        PubGuiMenubar result = (PubGuiMenubar) q1.uniqueResult();
//        
//        return result;
    }

    /**
     * @param menuPadre
     * @return
     */
    @Override
    public List<PubGuiMenu> getMenusOrdenados(PubGuiMenu menuPadre) {
        return manager.findAllByEntities(Querys.getMenusOrdenadosPadre, new String[]{"menuPadre"}, new Object[]{menuPadre});
//        Session sess = HiberUtil.getSession();
//        Query q1 = sess.createQuery("SELECT m1 FROM PubGuiMenu m1 WHERE m1.menuPadre = :menuPadre ORDER BY m1.numPosicion ASC ");
//        q1.setEntity("menuPadre", menuPadre);
//        List<PubGuiMenu> result = q1.list();
//        
//        return result;
    }

    /**
     * @param menuBar
     * @return
     */
    @Override
    public List<PubGuiMenu> getMenusOrdenados(PubGuiMenubar menuBar) {
        return manager.findAllByEntities(Querys.getMenusOrdenadosBar, new String[]{"menuBar"}, new Object[]{menuBar});
//        List result = null;
//        Session sess = HiberUtil.getSession();
//        Query q1 = sess.createQuery("SELECT m1 FROM PubGuiMenu m1 WHERE m1.menubar = :menuBar ORDER BY m1.numPosicion ASC ");
//        q1.setEntity("menuBar", menuBar);
//        result = q1.list();
//        
//        return result;
    }


}
