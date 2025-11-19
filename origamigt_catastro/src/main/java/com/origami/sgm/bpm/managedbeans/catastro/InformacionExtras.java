/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import java.io.Serializable;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

/**
 *
 * @author dfcalderio
 */
@Named(value = "infoExtrasView")
@ApplicationScoped
public class InformacionExtras implements Serializable {

    private String labelEscrituraNoRegistro;

    private String viewCatPredioPropitarioExtra;
    private boolean renderviewCatPredioPropitarioExtra;

    private boolean renderFechasResponsables;

    private String labelBloqueAnioConstruccion;
    private boolean renderBloqueAnioFinal;

    /**
     *
     */
    @PostConstruct
    public void init() {
        defaultValues();
    }

    /**
     *
     */
    public void defaultValues() {

        labelEscrituraNoRegistro = "(*) No. Registro";
        viewCatPredioPropitarioExtra = "propietariosExtras.xhtml";
        renderviewCatPredioPropitarioExtra = false;
        renderFechasResponsables = false;
        labelBloqueAnioConstruccion = "(*) Año Construcción";
        renderBloqueAnioFinal = false;
    }

    /**
     *
     * @return
     */
    public String getLabelEscrituraNoRegistro() {
        return labelEscrituraNoRegistro;
    }

    /**
     *
     * @param labelEscrituraNoRegistro
     */
    public void setLabelEscrituraNoRegistro(String labelEscrituraNoRegistro) {
        this.labelEscrituraNoRegistro = labelEscrituraNoRegistro;
    }

    /**
     *
     * @return
     */
    public String getViewCatPredioPropitarioExtra() {
        return viewCatPredioPropitarioExtra;
    }

    /**
     *
     * @param viewCatPredioPropitarioExtra
     */
    public void setViewCatPredioPropitarioExtra(String viewCatPredioPropitarioExtra) {
        this.viewCatPredioPropitarioExtra = viewCatPredioPropitarioExtra;
    }

    /**
     *
     * @return
     */
    public boolean isRenderviewCatPredioPropitarioExtra() {
        return renderviewCatPredioPropitarioExtra;
    }

    /**
     *
     * @param renderviewCatPredioPropitarioExtra
     */
    public void setRenderviewCatPredioPropitarioExtra(boolean renderviewCatPredioPropitarioExtra) {
        this.renderviewCatPredioPropitarioExtra = renderviewCatPredioPropitarioExtra;
    }

    /**
     *
     * @return
     */
    public boolean isRenderFechasResponsables() {
        return renderFechasResponsables;
    }

    /**
     *
     * @param renderFechasResponsables
     */
    public void setRenderFechasResponsables(boolean renderFechasResponsables) {
        this.renderFechasResponsables = renderFechasResponsables;
    }

    /**
     *
     * @return
     */
    public String getLabelBloqueAnioConstruccion() {
        return labelBloqueAnioConstruccion;
    }

    /**
     *
     * @param labelBloqueAnioConstruccion
     */
    public void setLabelBloqueAnioConstruccion(String labelBloqueAnioConstruccion) {
        this.labelBloqueAnioConstruccion = labelBloqueAnioConstruccion;
    }

    /**
     *
     * @return
     */
    public boolean isRenderBloqueAnioFinal() {
        return renderBloqueAnioFinal;
    }

    /**
     *
     * @param renderBloqueAnioFinal
     */
    public void setRenderBloqueAnioFinal(boolean renderBloqueAnioFinal) {
        this.renderBloqueAnioFinal = renderBloqueAnioFinal;
    }

}
