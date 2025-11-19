/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.common.util.JsfUtil;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import java.io.Serializable;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 *
 * @author Anyelo
 */
@Named
@ViewScoped
public class TramitesIngresados implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

//    private HistoricoTramitesLazy tramitesLazy;
    private BaseLazyDataModel<HistoricoTramites> tramitesLazy;
    private HistoricoTramites ht;

    /**
     *
     */
    public void doPreRenderView() {
        if (!JsfUtil.isAjaxRequest()) {
            iniView();
        }
    }

    /**
     *
     */
    protected void iniView() {
        tramitesLazy = new BaseLazyDataModel<HistoricoTramites>(HistoricoTramites.class, "id", "DESC");
    }

    /**
     *
     * @param h
     */
    public void visualizarDatos(HistoricoTramites h) {
        ht = h;
        JsfUtil.update("formTramite");
        JsfUtil.executeJS("PF('datosTramite').show();");
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<HistoricoTramites> getTramitesLazy() {
        return tramitesLazy;
    }

    /**
     *
     * @param tramitesLazy
     */
    public void setTramitesLazy(BaseLazyDataModel<HistoricoTramites> tramitesLazy) {
        this.tramitesLazy = tramitesLazy;
    }

    /**
     *
     * @return
     */
    public HistoricoTramites getHt() {
        return ht;
    }

    /**
     *
     * @param ht
     */
    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

}
