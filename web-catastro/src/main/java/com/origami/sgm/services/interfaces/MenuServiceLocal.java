/*
 *  Origami Solutions
 */
package com.origami.sgm.services.interfaces;

import com.modulo.catastro.entities.PubGuiMenu;
import com.modulo.catastro.entities.PubGuiMenubar;
import jakarta.ejb.Local;

import java.util.List;

/**
 * @author fernando
 */
@Local
public interface MenuServiceLocal {

    /**
     * @param menuPadre
     * @return
     */
    public List<PubGuiMenu> getMenusOrdenados(PubGuiMenu menuPadre);

    /**
     * @param menuBar
     * @return
     */
    public List<PubGuiMenu> getMenusOrdenados(PubGuiMenubar menuBar);

    /**
     * @param menubarIdent
     * @return
     */
    public PubGuiMenubar getMenuBarTree(String menubarIdent);

    /**
     * @param menubarIdent
     * @return
     */
    public PubGuiMenubar getMenuBar(String menubarIdent);

    /**
     * @param menu
     */
    public void menu_init(PubGuiMenu menu);

    /**
     * @param menu
     * @return
     */
    public PubGuiMenu menu_associate(PubGuiMenu menu);

}
