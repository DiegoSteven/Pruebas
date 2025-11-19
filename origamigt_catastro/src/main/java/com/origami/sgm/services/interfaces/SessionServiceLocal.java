/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces;

import com.origami.session.UserSession;
import jakarta.ejb.Local;

/**
 * Obtiene Datos guardados en session.
 *
 * @author Anyelo
 */
@Local
public interface SessionServiceLocal {

    /**
     *
     * @param key
     * @return
     */
    public Object getExternalContextObject(String key);

    /**
     *
     * @return
     */
    public UserSession getSessionContext();

}
