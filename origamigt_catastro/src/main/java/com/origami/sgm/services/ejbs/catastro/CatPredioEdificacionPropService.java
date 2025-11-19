/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.catastro;

import com.origami.common.service.AbstractService;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.CatPredioEdificacionProp;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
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
     *
     * @return
     */
    

    public void eliminarCaracteristicas(List<CatPredioEdificacionProp> especificacionPisoDel) {
        try {
            if (Utils.isNotEmpty(especificacionPisoDel)) {
                List<Long> updates = new ArrayList<>(especificacionPisoDel.size());
                for (int i = 0; i < especificacionPisoDel.size(); i++) {
                    updates.add(especificacionPisoDel.get(i).getId());
                }
//                getEntityManager().createQuery("UPDATE CatPredioEdificacionProp SET estado = false WHERE id IN (:list)").setParameter("list", updates).executeUpdate();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }
}
