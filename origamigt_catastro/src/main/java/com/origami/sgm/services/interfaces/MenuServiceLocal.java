/*
 *  Origami Solutions
 */
package com.origami.sgm.services.interfaces;

import com.origami.session.WfUserSession;
import com.origami.sgm.entities.AclRol;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.PubGuiMenu;
import com.origami.sgm.entities.PubGuiMenuRol;
import com.origami.sgm.entities.PubGuiMenuTipoAcceso;
import com.origami.sgm.entities.PubGuiMenubar;
import java.util.List;
import jakarta.ejb.Local;

/**
 *
 * @author fernando
 */
@Local
public interface MenuServiceLocal {

    /**
     *
     * @param menuPadre
     * @return
     */
    public List<PubGuiMenu> getMenusOrdenados(PubGuiMenu menuPadre);

    /**
     *
     * @param menuBar
     * @return
     */
    public List<PubGuiMenu> getMenusOrdenados(PubGuiMenubar menuBar);

    /**
     *
     * @param menubarIdent
     * @return
     */
    public PubGuiMenubar getMenuBarTree(String menubarIdent);

    /**
     *
     * @param menubarIdent
     * @return
     */
    public PubGuiMenubar getMenuBar(String menubarIdent);

    /**
     *
     * @param idMenu
     * @return
     */
    public PubGuiMenu getMenu(Integer idMenu);

    /**
     *
     * @param menu
     */
    public void menu_init(PubGuiMenu menu);

    /**
     *
     * @param menu
     * @return
     */
    public PubGuiMenu menu_associate(PubGuiMenu menu);

    /**
     *
     * @param menubarIdent
     * @param userSession
     * @return
     */
    public PubGuiMenubar genMenuStruct(String menubarIdent, WfUserSession userSession);

    //***************** Metodos para mantenimiento de menu *******************//

    /**
     *
     * @param menu
     * @return
     */
    public PubGuiMenu guardar(PubGuiMenu menu);

    /**
     *
     * @return
     */
    public List<PubGuiMenubar> getMenuBarList();

    /**
     *
     * @return
     */
    public List<PubGuiMenuTipoAcceso> getMenuAccesoList();

    /**
     *
     * @param menu
     * @return
     */
    public List<PubGuiMenuRol> getAccesosMenuRol(PubGuiMenu menu);

    /**
     *
     * @param idRol
     * @return
     */
    public AclRol getRol(Long idRol);

    /**
     *
     * @return
     */
    public List<GeDepartamento> getDepts();

    /**
     *
     * @param id
     * @return
     */
    public List<AclRol> getRolesDepartamento(Long id);

    /**
     *
     * @param menu
     * @return
     */
    public Boolean borrarMenu(PubGuiMenu menu);

    /**
     *
     * @param menuRol
     * @return
     */
    public Boolean borrarMenu(PubGuiMenuRol menuRol);

    /**
     *
     * @param PermisoMenu
     * @return
     */
    public PubGuiMenuRol guardarPubGuiMenuRol(PubGuiMenuRol PermisoMenu);

    /**
     *
     * @param menubarIdent
     * @param userSession
     * @param busqueda
     * @return
     */
    public PubGuiMenubar buscMenuStruct(String menubarIdent, WfUserSession userSession, String busqueda);

}
