/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.util.managedbeans;

import com.origami.censocat.querys.Querys;
import com.origami.censocat.service.catastro.PredioEjb;
import com.origami.common.util.JsfUtil;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.ordentrabajo.OrdenDet;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Metodos para el prosamiento de las ordenes enviadas por las tablas.
 *
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class OtsUtil implements Serializable {

    private static final long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager manag;
    @jakarta.inject.Inject
    private PredioEjb preds;
    private List<OrdenDet> ldts;

    @PostConstruct
    private void init() {

    }

    /**
     *
     * @param p
     * @return
     */
    protected Boolean existe(CatPredio p) {
        if (p != null) {
            Object id = manag.find(Querys.getOrdenPredio, new String[]{"idPredio"}, new Object[]{p});
            return id != null;
        } else {
            return false;
        }
    }


    /**
     *
     * @param d
     * @return
     */
    public boolean removerDetalle(OrdenDet d) {
        if (d != null) {
            if (preds.removerDetalle(d)) {
                JsfUtil.addInformationMessage( "Nota!", "Predio y detalle de orden removidos satisfactoriamente");
            }
        } else {
            JsfUtil.addWarningMessage( "Advertencia!", "La orden debe tener un predio asociado");
        }
        return false;
    }

}
