/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi.aniosAnte;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.entities.ibarra.PredioAnio;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.entitymanager.Entitymanager;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Contiene la información de los años anteriores (Opcion no esta terminada
 * aun).
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class AniosAnterioresView implements Serializable {

    public static final long serialVersionUID = 1l;

    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb services;

    /**
     *
     */
    @Inject
    protected Entitymanager manager;

    /**
     *
     */
    @Inject
    protected ServletSession ss;

    /**
     *
     */
    protected PredioAnio predioAnio;

    /**
     *
     */
    protected String clave;
    /**
     * Id del predio
     */
    protected String idPredio;

    /**
     *
     */
    protected String anio;

    /**
     *
     */
    protected List<String> anios;

    private static final Logger LOG = Logger.getLogger(AniosAnterioresView.class.getName());

    /**
     *
     */
    public void initView() {
        try {
            if (clave != null) {
                if (anio == null) {
                    anio = (Utils.getAnio(new Date()) - 1) + "";
                }
                predioAnio = services.findPredioAnio(Long.valueOf(idPredio), anio);
                if (predioAnio == null) {
                    CatPredio predio = manager.find(CatPredio.class, Long.valueOf(idPredio));
                    predioAnio = services.findPredioAnio(predio.getPredialant(), anio);
                    if (predioAnio == null) {
                        predioAnio = services.findPredioAnio(predio.getPredialantAnt(), anio);
                    }
                }
                anios = services.findAniosPredio(null);
//                anios = services.findAniosPredio(clave);
            } else {
                this.close();
            }
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "initView", e);
        }
    }

    /**
     *
     */
    public void cargarDatosAnio() {
        if (anio != null) {
//            predioAnio = services.findPredioAnio(clave, anio);
            predioAnio = services.findPredioAnio(Long.valueOf(idPredio), anio);
            if (predioAnio == null) {
                CatPredio predio = manager.find(CatPredio.class, Long.valueOf(idPredio));
                predioAnio = services.findPredioAnio(predio.getPredialant(), anio);
                if (predioAnio == null) {
                    predioAnio = services.findPredioAnio(predio.getPredialantAnt(), anio);
                }
            }
        }
    }

    /**
     *
     */
    public void calcular() {
        JsfUtil.addInformationMessage("Info.", "calculando...");
    }

    /**
     *
     */
    public void close() {
        org.primefaces.PrimeFaces.current().dialog().closeDynamic(null);
    }

    /**
     * @return
     */
    public PredioAnio getPredioAnio() {
        return predioAnio;
    }

    /**
     * @param predioAnio
     */
    public void setPredioAnio(PredioAnio predioAnio) {
        this.predioAnio = predioAnio;
    }

    /**
     * @return
     */
    public String getClave() {
        return clave;
    }

    /**
     * @param clave
     */
    public void setClave(String clave) {
        this.clave = clave;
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

    public String getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(String idPredio) {
        this.idPredio = idPredio;
    }
}
