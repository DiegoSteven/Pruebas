/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi.restricciones;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.catastro.extras.entities.ibarra.Restricciones;
import com.origami.common.util.JsfUtil;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 * Controlar para el dialogo de edicion y agregacion de restricciones.
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class MantRestriccion implements Serializable {

    private static final Logger LOG = Logger.getLogger(MantRestriccion.class.getName());

    @Inject
    private ServiceDataBaseIb service;

    private Restricciones restriccion;
    private Boolean esVer;
    private String ver;
    private String idRestriccion;
    private String noPersist;

//    @PostConstruct

    /**
     *
     */
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                if (idRestriccion != null) {
                    restriccion = service.findRestricciones(idRestriccion);
                } else {
                    restriccion = new Restricciones();
                }
            }
            esVer = Boolean.valueOf(ver);
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    /**
     *
     */
    public void guardar() {
        if (restriccion == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Hubo un error al procesar el registro.");
            return;
        }
        if (restriccion.getDescripcionRestriccion() == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe ingresar la descripción.");
            return;
        }
        try {
            org.primefaces.PrimeFaces.current().dialog().closeDynamic(service.saveUpdateRestriccion(restriccion));
        } catch (Exception e) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Ocurrio un error en al intentar Guardar.");
            LOG.log(Level.SEVERE, "Guarda Restriccion", e);
        }
    }

    /**
     *
     */
    public void cerrar() {
        org.primefaces.PrimeFaces.current().dialog().closeDynamic(null);
    }

    /**
     *
     * @return
     */
    public String getVer() {
        return ver;
    }

    /**
     *
     * @param ver
     */
    public void setVer(String ver) {
        this.ver = ver;
    }

    /**
     *
     * @return
     */
    public String getNoPersist() {
        return noPersist;
    }

    /**
     *
     * @param noPersist
     */
    public void setNoPersist(String noPersist) {
        this.noPersist = noPersist;
    }

    /**
     *
     * @return
     */
    public Restricciones getRestriccion() {
        return restriccion;
    }

    /**
     *
     * @param restriccion
     */
    public void setRestriccion(Restricciones restriccion) {
        this.restriccion = restriccion;
    }

    /**
     *
     * @return
     */
    public String getIdRestriccion() {
        return idRestriccion;
    }

    /**
     *
     * @param idRestriccion
     */
    public void setIdRestriccion(String idRestriccion) {
        this.idRestriccion = idRestriccion;
    }

    /**
     *
     * @return
     */
    public Boolean getEsVer() {
        return esVer;
    }

    /**
     *
     * @param esVer
     */
    public void setEsVer(Boolean esVer) {
        this.esVer = esVer;
    }

}
