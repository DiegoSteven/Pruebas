/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import java.io.Serializable;

/**
 *
 * @author OrigamiV2
 */
public class ConfigFichaPredial implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 2522569892223642028L;
    private Boolean renderDialogUploadDocument = Boolean.FALSE;
    private Boolean mostrarPorcentajeEdificacion = Boolean.FALSE;
    private Boolean redenerFichaIb = Boolean.TRUE;
    private Boolean camposAdicionales = Boolean.FALSE;
    private Boolean aplicarExoneracionPredioRural = Boolean.FALSE;
    //LAS FOTOS DE LAS LIBERTAD SE LA OBTIENE POR MEDIO DE UN REST SERVICES
    //VARIABLE TAMBIEN ES UTILIZADA PARA EL CAMPO SECTOR
    private Boolean libertad = Boolean.FALSE;

    //IBARRA DEBE TENER FALSE :)
    private Boolean areaConstruccion = Boolean.FALSE;

    private Boolean renderSanVicente = Boolean.FALSE;

    /**
     *
     */
    public ConfigFichaPredial() {
    }

    /**
     *
     * @return
     */
    public Boolean getRenderDialogUploadDocument() {
        return renderDialogUploadDocument;
    }

    /**
     *
     * @param renderDialogUploadDocument
     */
    public void setRenderDialogUploadDocument(Boolean renderDialogUploadDocument) {
        this.renderDialogUploadDocument = renderDialogUploadDocument;
    }

    /**
     *
     * @return
     */
    public Boolean getMostrarPorcentajeEdificacion() {
        return mostrarPorcentajeEdificacion;
    }

    /**
     *
     * @param mostrarPorcentajeEdificacion
     */
    public void setMostrarPorcentajeEdificacion(Boolean mostrarPorcentajeEdificacion) {
        this.mostrarPorcentajeEdificacion = mostrarPorcentajeEdificacion;
    }

    /**
     *
     * @return
     */
    public Boolean getRedenerFichaIb() {
        return redenerFichaIb;
    }

    /**
     *
     * @param redenerFichaIb
     */
    public void setRedenerFichaIb(Boolean redenerFichaIb) {
        this.redenerFichaIb = redenerFichaIb;
    }

    /**
     *
     * @return
     */
    public Boolean getCamposAdicionales() {
        return camposAdicionales;
    }

    /**
     *
     * @param camposAdicionales
     */
    public void setCamposAdicionales(Boolean camposAdicionales) {
        this.camposAdicionales = camposAdicionales;
    }

    /**
     *
     * @return
     */
    public Boolean getLibertad() {
        return libertad;
    }

    /**
     *
     * @param libertad
     */
    public void setLibertad(Boolean libertad) {
        this.libertad = libertad;
    }

    /**
     *
     * @return
     */
    public Boolean getAplicarExoneracionPredioRural() {
        return aplicarExoneracionPredioRural;
    }

    /**
     *
     * @param aplicarExoneracionPredioRural
     */
    public void setAplicarExoneracionPredioRural(Boolean aplicarExoneracionPredioRural) {
        this.aplicarExoneracionPredioRural = aplicarExoneracionPredioRural;
    }

    /**
     *
     * @return
     */
    public Boolean getAreaConstruccion() {
        return areaConstruccion;
    }

    /**
     *
     * @param areaConstruccion
     */
    public void setAreaConstruccion(Boolean areaConstruccion) {
        this.areaConstruccion = areaConstruccion;
    }

    /**
     *
     * @return
     */
    public Boolean getRenderSanVicente() {
        return renderSanVicente;
    }

    /**
     *
     * @param renderSanVicente
     */
    public void setRenderSanVicente(Boolean renderSanVicente) {
        this.renderSanVicente = renderSanVicente;
    }

}
