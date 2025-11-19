/*
 *  Origami Solutions
 */
package com.origami.sgm.services.interfaces;

import com.origami.sgm.entities.PubGuiMenubar;
import jakarta.ejb.Local;

/**
 * Interfaz con los metodos para el mantemiento del menu.
 *
 * @author fernando
 */
@Local
public interface MenuCacheLocal {

    /**
     *
     * @param identificador
     * @return
     */
    public PubGuiMenubar getMenuBar(String identificador);

    /**
     *
     * @param identificador
     */
    public void clearCache(String identificador);

}
