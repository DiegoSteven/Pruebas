/*
 *  Origami Solutions
 */
package com.origami.sgm.services.ejbs;

import com.origami.app.config.RolesEspeciales;
import com.origami.app.config.TipoAccesoIdent;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.WfUserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.services.interfaces.MenuCacheLocal;
import com.origami.sgm.services.interfaces.MenuServiceLocal;
import jakarta.ejb.Stateless;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author fernando
 */
@Stateless
public class MenuService implements MenuServiceLocal {

    @jakarta.inject.Inject
    private MenuCacheLocal menuCache;
    @jakarta.inject.Inject
    private Entitymanager manager;

    /**
     * genera estructura de menu correspondiente al nivel de acceso del usuario
     * web
     *
     * @param menubarIdent
     * @param userSession
     * @return
     */
    @Override
    public PubGuiMenubar genMenuStruct(String menubarIdent, WfUserSession userSession) {
        PubGuiMenubar menubar1;
        try {
            menubar1 = menuCache.getMenuBar(menubarIdent);
            genMenuStruct_process(menubar1.getMenuListSoyMenubar_byOrden(), userSession);
        } catch (Exception e) {
            Logger.getLogger(MenuService.class.getName()).log(Level.SEVERE, null, e);
            menubar1 = null;
        }
        return menubar1;
    }

    /**
     *
     * @param menuList
     * @param userSession
     */
    protected void genMenuStruct_process(Collection<PubGuiMenu> menuList, WfUserSession userSession) {
        LinkedList<PubGuiMenu> listaRemover = new LinkedList<>();
        for (PubGuiMenu cadaMenu : menuList) {
            // Verificamos si es menú padre y filtramos cada uno de los items
            if (Utils.isNotEmpty(cadaMenu.getMenusHijos_byNumPosicion())) {
                genMenuStruct_process(cadaMenu.getMenusHijos_byNumPosicion(), userSession);
                if (cadaMenu.getMenusHijos_byNumPosicion().size() == 0) {
                    listaRemover.add(cadaMenu);
                }
            } else {
                if (!genMenuStruct_checkAccess(cadaMenu, userSession)) {
                    listaRemover.add(cadaMenu);
                }
            }
        }
//        System.out.println("listaRemover " + listaRemover);
        menuList.removeAll(listaRemover);
    }

    /**
     *
     * @param menu
     * @param userSession
     * @return
     */
    protected Boolean genMenuStruct_checkAccess(PubGuiMenu menu, WfUserSession userSession) {
        if (userSession.getRoles().contains(RolesEspeciales.ADMINISTRADOR)) {
            return true;
        }
        // chekear por tipo de acceso:
        if (menu.getTipoAcceso() == null) {
            return false;
        }

        if (menu.getTipoAcceso().getIdentificador().equals(TipoAccesoIdent.PUBLICO)) {
            return true;
        }
        if (menu.getTipoAcceso().getIdentificador().equals(TipoAccesoIdent.DIRECTOR)
                && userSession.getEsDirector()) {
            return true;
        }
        // Si Menú no tiene roles asignador Solo se filtra al administrador si no es publico
        if (menu.getPubGuiMenuRolCollection() == null) {
            return false;
        }
        for (PubGuiMenuRol cadaRol : menu.getPubGuiMenuRolCollection()) {
            if (genMenuStruct_compare(cadaRol, userSession)) {
                return true;
            }
        }
        return false;
    }

    /**
     *
     * @param rol
     * @param userSession
     * @return
     */
    protected Boolean genMenuStruct_compare(PubGuiMenuRol rol, WfUserSession userSession) {
        if (userSession.getRoles() == null) {
            return false;
        }
        return userSession.getRoles().contains(rol.getRol());
    }

    /**
     *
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
     *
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
     *
     * @param menu
     */
    @Override
    public void menu_init(PubGuiMenu menu) {
    }

    /**
     *
     * @param idMenu
     * @return
     */
    @Override
    public PubGuiMenu getMenu(Integer idMenu) {
        if (idMenu == null) {
            return null;
        }
        return manager.find(PubGuiMenu.class, idMenu);
//        Session sess = HiberUtil.getSession();
//
//        Query q1 = sess.createQuery("SELECT me1 FROM PubGuiMenu me1 WHERE me1.id=:id").setMaxResults(1);
//        q1.setInteger("id", idMenu);
//
//        PubGuiMenu menuResult = (PubGuiMenu) q1.uniqueResult();
//        
//        return menuResult;
    }

    /**
     *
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
     *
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
     *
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

    //***************** Metodos para mantenimiento de menu *******************//
    /**
     *
     * @param menu
     * @return
     */
    @Override
    public PubGuiMenu guardar(PubGuiMenu menu) {
        try {
            if (menu.getId() == null) {
                menu = (PubGuiMenu) manager.persist(menu);
            } else {
                manager.persist(menu);
            }
        } catch (Exception e) {
            return null;
        }
//        menu_init(menu);
        return menu;
    }

    /**
     *
     * @return
     */
    @Override
    public List<PubGuiMenubar> getMenuBarList() {
        return manager.findAllObjectOrder(PubGuiMenubar.class, new String[]{"identificador"}, Boolean.TRUE);
    }

    /**
     *
     * @return
     */
    @Override
    public List<PubGuiMenuTipoAcceso> getMenuAccesoList() {
        return manager.findAllObjectOrder(PubGuiMenuTipoAcceso.class, new String[]{"identificador"}, Boolean.TRUE);
    }

    /**
     *
     * @param menu
     * @return
     */
    @Override
    public List<PubGuiMenuRol> getAccesosMenuRol(PubGuiMenu menu) {
        Map<String, Object> map = new HashMap<>();
        map.put("menu", menu);
        return manager.findObjectByParameterList(PubGuiMenuRol.class, map);
    }

    /**
     *
     * @param idRol
     * @return
     */
    @Override
    public AclRol getRol(Long idRol) {
        return manager.find(AclRol.class, idRol);
    }

    /**
     *
     * @return
     */
    @Override
    public List<GeDepartamento> getDepts() {
        return manager.findAllOrdEntCopy(GeDepartamento.class, new String[]{"nombre"}, new Boolean[]{true});
    }

    /**
     *
     * @param id
     * @return
     */
    @Override
    public List<AclRol> getRolesDepartamento(Long id) {
        if (id == null) {
            return manager.findAll(Querys.getListAclRolByDepNull);
        } else {
            return manager.findAll(Querys.getListAclRolByDep, new String[]{"departamento"}, new Object[]{id});
        }
    }

    /**
     *
     * @param menu
     * @return
     */
    @Override
    public Boolean borrarMenu(PubGuiMenu menu) {

        return manager.delete(menu);
    }

    /**
     *
     * @param menuRol
     * @return
     */
    @Override
    public Boolean borrarMenu(PubGuiMenuRol menuRol) {

        return manager.delete(menuRol);
    }

    /**
     *
     * @param PermisoMenu
     * @return
     */
    @Override
    public PubGuiMenuRol guardarPubGuiMenuRol(PubGuiMenuRol PermisoMenu) {
        if (PermisoMenu == null) {
            return null;
        }

        if (PermisoMenu.getId() == null) {
            return (PubGuiMenuRol) manager.persist(PermisoMenu);
        } else {
            manager.persist(PermisoMenu);
            return PermisoMenu;
        }
    }

    /**
     *
     * @param menubarIdent
     * @param userSession
     * @param busqueda
     * @return
     */
    @Override
    public PubGuiMenubar buscMenuStruct(String menubarIdent, WfUserSession userSession, String busqueda) {
        PubGuiMenubar menubar1;
        List<PubGuiMenu> menusTemp = new ArrayList<>();
        try {
            menubar1 = menuCache.getMenuBar(menubarIdent);
            for (PubGuiMenu menu : menubar1.getMenuListSoyMenubar_byOrden()) {
                if (menu.getNombre().toUpperCase().contains(busqueda.toUpperCase())) {
                    menusTemp.add(menu);
                } else if (menu.getMenusHijos_byNumPosicion() != null && menu.getMenusHijos_byNumPosicion().size() > 0) {
                    for (PubGuiMenu hijos : menu.getMenusHijos_byNumPosicion()) {
                        if (hijos.getNombre().toUpperCase().contains(busqueda.toUpperCase())) {
                            if (!menusTemp.contains(menu)) {
                                menusTemp.add(menu);
                            }
                        }
                    }
                }
            }
            menubar1.setMenuListSoyMenubar_byOrden(menusTemp);
            genMenuStruct_process(menubar1.getMenuListSoyMenubar_byOrden(), userSession);
        } catch (Exception e) {
            Logger.getLogger(MenuService.class.getName()).log(Level.SEVERE, null, e);
            menubar1 = null;
        }
        return menubar1;
    }
}
