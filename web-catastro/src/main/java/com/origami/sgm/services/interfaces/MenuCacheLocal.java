/*
 *  Origami Solutions
 */
package com.origami.sgm.services.interfaces;

import com.modulo.catastro.entities.PubGuiMenubar;
import jakarta.ejb.Local;

/**
 * Interfaz con los metodos para el mantemiento del menu.
 *
 * @author fernando
 */
@Local
public interface MenuCacheLocal {

    /**
     * @param identificador
     * @return
     */
    public PubGuiMenubar getMenuBar(String identificador);


}
