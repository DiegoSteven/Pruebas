/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi.valora;

import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.origami.catastro.extras.entities.ibarra.*;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Mantenimiento para las tablas de valoracion que son
 * {@link ValoraMnz}, {@link ValoraAfectacion}, {@link EjeComercialPredio}, {@link EjeComercial}
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class SimValoracionNueBienioView implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = -8711448364936567629L;

    private static final Logger LOG = Logger.getLogger(SimValoracionNueBienioView.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catastroServices;
    @Inject
    private UserSession userSession;
    private BaseLazyDataModel<SimValoracionBienio> valoracionBienio;
    private String claveCat;
    private SimValoracionBienio sinValoracioPredio;

    /**
     * Inicializa los Lazy para cada uno de los data table
     */
    @PostConstruct
    public void load() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
//                valoracionBienio = new BaseLazyDataModel<>(SimValoracionBienio.class, "claveTotal");
                Map<String, Object> pm = new HashMap<>();
                pm.put("claveCat", claveCat);
                sinValoracioPredio = manager.findObjectByParameter(SimValoracionBienio.class, pm);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    /**
     * Cerrar dialog framework
     */
    public void cerrar() {
        JsfUtil.closeDialog(null);
    }

    public String getClaveCat() {
        return claveCat;
    }

    public void setClaveCat(String claveCat) {
        this.claveCat = claveCat;
    }

    public BaseLazyDataModel<SimValoracionBienio> getValoracionBienio() {
        return valoracionBienio;
    }

    public void setValoracionBienio(BaseLazyDataModel<SimValoracionBienio> valoracionBienio) {
        this.valoracionBienio = valoracionBienio;
    }

    public SimValoracionBienio getSinValoracioPredio() {
        return sinValoracioPredio;
    }

    public void setSinValoracioPredio(SimValoracionBienio sinValoracioPredio) {
        this.sinValoracioPredio = sinValoracioPredio;
    }
}
