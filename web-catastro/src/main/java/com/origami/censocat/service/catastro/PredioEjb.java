/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.service.catastro;

import com.modulo.catastro.entities.*;
import com.modulo.catastro.entities.ordentrabajo.OrdenDet;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.Querys;
import jakarta.ejb.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
@Singleton
@Lock(LockType.READ)
@ConcurrencyManagement(ConcurrencyManagementType.CONTAINER)

@ApplicationScoped
public class PredioEjb {

    @Inject
    private Entitymanager manager;

    /**
     * @param nombre
     * @param Referencia
     * @return
     */
    public CtlgItem getValor(String nombre, Long Referencia) {
        CtlgItem gral = null;
        gral = manager.find(CtlgItem.class, Referencia);
        if (gral != null) {
            return gral;
        } else {
            gral = (CtlgItem) manager.find(Querys.getCatalogo, new String[]{"nombre", "referencia"}, new Object[]{nombre, Referencia});
        }
        return gral;
    }

    /**
     * @return
     */
    @Lock(LockType.WRITE)
    public Long getNumPredio() {
        Long x = 0L;
        try {
            x = (Long) manager.getNativeQuery("select max(num_predio+10000) from catastro.predio");
        } catch (Exception e) {
            x = 0L;
            Logger.getLogger(PredioEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return x;
    }

    /**
     * @param d
     * @return
     */
    @Lock(LockType.WRITE)
    public Boolean removerDetalle(OrdenDet d) {
        try {
            if (d != null) {
                if (d.getPredio() != null) {
                    CatPredio pred = d.getPredio();
//                    for (PredioUso pu : pred.getPredioUsoCollection()) {
//                        pu = manager.persist(pu);
//                        manager.delete(pu);
//                    }
                    for (CatPredioPropietario pp : pred.getCatPredioPropietarioCollection()) {
                        pp = (CatPredioPropietario) manager.persist(pp);
                        manager.delete(pp);
                    }
                    for (CatEscritura pes : pred.getCatEscrituraCollection()) {
                        pes = (CatEscritura) manager.persist(pes);
                        manager.delete(pes);
                    }
                    for (CatPredioEdificacion pe : pred.getCatPredioEdificacionCollection()) {
                        for (CatPredioEdificacionProp escrt : pe.getCatPredioEdificacionPropCollection()) {
                            escrt = (CatPredioEdificacionProp) manager.persist(escrt);
                            manager.delete(escrt);
                        }
                    }
                    d = (OrdenDet) manager.persist(d);
                    manager.delete(d);
                } else {
                    d = (OrdenDet) manager.persist(d);
                    manager.delete(d);
                }
                return true;

            }
        } catch (Exception e) {
            Logger.getLogger(PredioEjb.class
                    .getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }

    /**
     * @return
     */
    public Boolean reprocesarPropietarios() {
        try {
            List<OrdenDet> dts = manager.findAll(Querys.getPrediosPendientes);
            for (OrdenDet d : dts) {

            }
        } catch (Exception e) {
            Logger.getLogger(PredioEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return false;
    }
}
