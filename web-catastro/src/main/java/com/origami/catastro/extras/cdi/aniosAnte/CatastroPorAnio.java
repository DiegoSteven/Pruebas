/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi.aniosAnte;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.entities.ibarra.PredioAnio;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author PC
 */
@Named
@ViewScoped
public class CatastroPorAnio implements Serializable {

    private static final Logger LOG = Logger.getLogger(CatastroPorAnio.class.getName());
    public static final long serialVersionUID = 1l;

    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb services;
    @Inject
    private CatastroServices catastroService;

    /**
     *
     */
    protected String anio;

    /**
     *
     */
    protected List<String> anios;

    private LazyModel<PredioAnio> prediosAnios;
    private String claveCastastral;
    private String claveAnterior;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        try {

            if (anio == null) {
                anio = (Utils.getAnio(new Date()) - 1) + "";
            }
            anios = services.findAniosPredio(null);
            prediosAnios = new LazyModel<>(PredioAnio.class);
            prediosAnios.addFilter("prePh", 0);
            prediosAnios.addSorted("codCatastralPredio", "ASC");
            prediosAnios.addSorted("anioInt", "ASC");

        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "initView", e);
        }
    }

    public SelectItem[] getAniosOptions() {
        int cantRegis = anios.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(anios.get(i), anios.get(i));
        }
        return options;
    }

    public void buscarPredio() {
        try {
            System.out.println("claveCastastral " + claveCastastral + " claveAnterior " + claveAnterior);
            if (Utils.isNotEmptyString(claveCastastral)) {
                CatPredio predio = catastroService.getPredioByClaveCat(claveCastastral);
                if (predio != null) {
                    prediosAnios.addFilter("idPredio", predio.getId());
                } else {
                    System.out.println("Busqueda por clave catastral.");
                }
            }
            if (Utils.isNotEmptyString(claveAnterior)) {
                CatPredio predio = catastroService.getPredioByClaveCatAnt(claveAnterior);
                if (predio != null) {
                    prediosAnios.addFilter("idPredio", predio.getId());
                } else {
                    System.out.println("Busqueda por clave catastral anterior.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @return
     */
    public String getAnio() {
        return anio;
    }

    /**
     * @param anio
     */
    public void setAnio(String anio) {
        this.anio = anio;
    }

    /**
     * @return
     */
    public List<String> getAnios() {
        return anios;
    }

    /**
     * @param anios
     */
    public void setAnios(List<String> anios) {
        this.anios = anios;
    }

    /**
     * @return
     */
    public LazyModel<PredioAnio> getPrediosAnios() {
        return prediosAnios;
    }

    /**
     * @param prediosAnios
     */
    public void setPrediosAnios(LazyModel<PredioAnio> prediosAnios) {
        this.prediosAnios = prediosAnios;
    }

    public String getClaveCastastral() {
        return claveCastastral;
    }

    public void setClaveCastastral(String claveCastastral) {
        this.claveCastastral = claveCastastral;
    }

    public String getClaveAnterior() {
        return claveAnterior;
    }

    public void setClaveAnterior(String claveAnterior) {
        this.claveAnterior = claveAnterior;
    }
}
