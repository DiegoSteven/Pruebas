/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi;

import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.sgm.lazymodels.BaseLazyDataModelIb;
import org.primefaces.event.SelectEvent;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class Ciudadanos implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    private static final Logger LOG = Logger.getLogger(Ciudadanos.class.getName());

    private CiuCiudadano ciudadano;
    private Boolean ver = false;
    private BaseLazyDataModelIb<CiuCiudadano> ciudadanosLazy;

    /**
     *
     */
    @PostConstruct
    public void load() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                ciudadanosLazy = new BaseLazyDataModelIb<>(CiuCiudadano.class, "ciuCedRuc");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    /**
     *
     * @param cd
     */
    public void nuevo(CiuCiudadano cd) {
        Map<String, List<String>> params = null;
        List<String> p = null;
        if (cd != null) {
            params = new HashMap<>();
            p = new ArrayList<>();
            p.add(cd.getCiuCedRuc());
            params.put("idCiudadano", p);
            if (ver) {
                p = new ArrayList<>();
                p.add(ver.toString());
                params.put("ver", p);
                ver = false;
            }
        } else {

        }
        Utils.openDialog("/dlgs/mantCiudadano", params, "330", "60");
    }

    /**
     *
     * @param event
     */
    public void procesarCiudadano(SelectEvent event) {
        try {

            JsfUtil.update("frmResponsableDialog");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "procesar ciudadano", e);
        }
    }

    /**
     *
     * @param ciudadano
     */
    public void onItemSelect(CiuCiudadano ciudadano) {
        org.primefaces.PrimeFaces.current().dialog().closeDynamic(ciudadano);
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
    public CiuCiudadano getCiudadano() {
        return ciudadano;
    }

    /**
     *
     * @param ciudadano
     */
    public void setCiudadano(CiuCiudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModelIb<CiuCiudadano> getCiudadanosLazy() {
        return ciudadanosLazy;
    }

    /**
     *
     * @param ciudadanosLazy
     */
    public void setCiudadanosLazy(BaseLazyDataModelIb<CiuCiudadano> ciudadanosLazy) {
        this.ciudadanosLazy = ciudadanosLazy;
    }

    /**
     *
     * @return
     */
    public Boolean getVer() {
        return ver;
    }

    /**
     *
     * @param ver
     */
    public void setVer(Boolean ver) {
        this.ver = ver;
    }

}
