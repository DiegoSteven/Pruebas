/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.util;

/**
 * modelos de datos para almacenos los datos de la clave catastral del predio.
 *
 * @author dfcalderio
 */
public class OpcionesBusquedaPredio {

    private short provinciaCod;
    private short cantonCod;
    private short parroquiaCod;
    private short zonaCod;
    private short sectorCod;
    private short manzanaCod;
    private short solarCod;
    private short bloqueCod;
    private short pisoCod;
    private short unidadCod;

    private String palabraClave;

    private boolean buscando;
    private boolean ejecutandoAccion;

    /**
     *
     */
    public OpcionesBusquedaPredio() {
        buscando = false;
        ejecutandoAccion = false;
    }

    /**
     *
     * @return
     */
    public short getProvinciaCod() {
        return provinciaCod;
    }

    /**
     *
     * @param provinciaCod
     */
    public void setProvinciaCod(short provinciaCod) {
        this.provinciaCod = provinciaCod;
    }

    /**
     *
     * @return
     */
    public short getCantonCod() {
        return cantonCod;
    }

    /**
     *
     * @param cantonCod
     */
    public void setCantonCod(short cantonCod) {
        this.cantonCod = cantonCod;
    }

    /**
     *
     * @return
     */
    public short getParroquiaCod() {
        return parroquiaCod;
    }

    /**
     *
     * @param parroquiaCod
     */
    public void setParroquiaCod(short parroquiaCod) {
        this.parroquiaCod = parroquiaCod;
    }

    /**
     *
     * @return
     */
    public short getZonaCod() {
        return zonaCod;
    }

    /**
     *
     * @param zonaCod
     */
    public void setZonaCod(short zonaCod) {
        this.zonaCod = zonaCod;
    }

    /**
     *
     * @return
     */
    public short getSectorCod() {
        return sectorCod;
    }

    /**
     *
     * @param sectorCod
     */
    public void setSectorCod(short sectorCod) {
        this.sectorCod = sectorCod;
    }

    /**
     *
     * @return
     */
    public short getManzanaCod() {
        return manzanaCod;
    }

    /**
     *
     * @param manzanaCod
     */
    public void setManzanaCod(short manzanaCod) {
        this.manzanaCod = manzanaCod;
    }

    /**
     *
     * @return
     */
    public short getSolarCod() {
        return solarCod;
    }

    /**
     *
     * @param solarCod
     */
    public void setSolarCod(short solarCod) {
        this.solarCod = solarCod;
    }

    /**
     *
     * @return
     */
    public short getBloqueCod() {
        return bloqueCod;
    }

    /**
     *
     * @param bloqueCod
     */
    public void setBloqueCod(short bloqueCod) {
        this.bloqueCod = bloqueCod;
    }

    /**
     *
     * @return
     */
    public short getPisoCod() {
        return pisoCod;
    }

    /**
     *
     * @param pisoCod
     */
    public void setPisoCod(short pisoCod) {
        this.pisoCod = pisoCod;
    }

    /**
     *
     * @return
     */
    public short getUnidadCod() {
        return unidadCod;
    }

    /**
     *
     * @param unidadCod
     */
    public void setUnidadCod(short unidadCod) {
        this.unidadCod = unidadCod;
    }

    /**
     *
     * @return
     */
    public String getPalabraClave() {
        return palabraClave;
    }

    /**
     *
     * @param palabraClave
     */
    public void setPalabraClave(String palabraClave) {
        this.palabraClave = palabraClave;
    }

    /**
     *
     * @return
     */
    public boolean isBuscando() {
        return buscando;
    }

    /**
     *
     * @param buscando
     */
    public void setBuscando(boolean buscando) {
        this.buscando = buscando;
    }

    /**
     *
     * @return
     */
    public boolean isEjecutandoAccion() {
        return ejecutandoAccion;
    }

    /**
     *
     * @param ejecutandoAccion
     */
    public void setEjecutandoAccion(boolean ejecutandoAccion) {
        this.ejecutandoAccion = ejecutandoAccion;
    }

}
