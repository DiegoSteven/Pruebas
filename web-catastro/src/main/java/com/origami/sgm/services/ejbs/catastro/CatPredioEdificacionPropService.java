/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.catastro;

import com.modulo.catastro.entities.CatPredioEdificacionProp;
import com.modulo.catastro.services.AbstractService;
import com.modulo.catastro.utils.Utils;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
@Stateless
@jakarta.enterprise.context.Dependent
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class CatPredioEdificacionPropService extends AbstractService<CatPredioEdificacionProp> {

    private static final Logger LOG = Logger.getLogger(CatPredioEdificacionPropService.class.getName());

    /**
     *
     */
    private static final long serialVersionUID = 1L;


    /**
     *
     */
    public CatPredioEdificacionPropService() {
        super(CatPredioEdificacionProp.class);
    }

    /**
     * @return
     */


    public void eliminarCaracteristicas(List<CatPredioEdificacionProp> especificacionPisoDel) {
        try {
            if (Utils.isNotEmpty(especificacionPisoDel)) {
                for (CatPredioEdificacionProp p : especificacionPisoDel) {
                    p.setEstado(false);
                    edit(p);
                }

            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }
}
