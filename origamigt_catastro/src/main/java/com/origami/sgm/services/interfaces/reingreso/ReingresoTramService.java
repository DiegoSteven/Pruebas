/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces.reingreso;

import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.EnteCorreo;
import com.origami.sgm.entities.EnteTelefono;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.Observaciones;
import jakarta.ejb.Local;

/**
 *
 * @author AngelNavarro
 */
@Local
public interface ReingresoTramService {

    /**
     *
     * @param ht
     * @param e
     * @param c
     * @param t
     * @param obs
     * @return
     */
    public HistoricoTramites reingresarTramite(HistoricoTramites ht, CatEnte e, EnteCorreo c, EnteTelefono t, Observaciones obs);

}
