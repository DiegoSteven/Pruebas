/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import java.io.Serializable;
import java.util.Map;
import java.util.Objects;

/**
 * Modelo de datos para el ingreso y modificacion de phs
 *
 * @author Angel Navarro
 */
public class ModelPhs implements Serializable {

    private Short piso;
    private Short numeracion;
    private Short bloque;
    private Integer numPhsHijas;
    private Map<Short, Short> phsHijas;

    /**
     *
     * @param piso
     * @param numPhsHijas
     * @param phsHijas
     */
    public ModelPhs(Short piso, Integer numPhsHijas, Map<Short, Short> phsHijas) {
        this.piso = piso;
        this.numPhsHijas = numPhsHijas;
        this.phsHijas = phsHijas;
    }

    /**
     *
     */
    public ModelPhs() {
    }

    /**
     *
     * @param piso
     * @param numeracion
     * @param bloque
     */
    public ModelPhs(Short piso, Short numeracion, Short bloque) {
        this.piso = piso;
        this.numeracion = numeracion;
        this.bloque = bloque;
    }

    /**
     *
     * @param piso
     */
    public ModelPhs(Short piso) {
        this.piso = piso;
    }

    /**
     *
     * @return
     */
    public Short getPiso() {
        return piso;
    }

    /**
     *
     * @param piso
     */
    public void setPiso(Short piso) {
        this.piso = piso;
    }

    /**
     *
     * @return
     */
    public Integer getNumPhsHijas() {
        return numPhsHijas;
    }

    /**
     *
     * @param numPhsHijas
     */
    public void setNumPhsHijas(Integer numPhsHijas) {
        this.numPhsHijas = numPhsHijas;
    }

    /**
     *
     * @return
     */
    public Map<Short, Short> getPhsHijas() {
        return phsHijas;
    }

    /**
     * El key es el orden de cada ph hija
     *
     * @param phsHijas
     */
    public void setPhsHijas(Map<Short, Short> phsHijas) {
        this.phsHijas = phsHijas;
    }

    /**
     *
     * @return
     */
    public Short getNumeracion() {
        return numeracion;
    }

    /**
     *
     * @param numeracion
     */
    public void setNumeracion(Short numeracion) {
        this.numeracion = numeracion;
    }

    /**
     *
     * @return
     */
    public Short getBloque() {
        return bloque;
    }

    /**
     *
     * @param bloque
     */
    public void setBloque(Short bloque) {
        this.bloque = bloque;
    }

    @Override
    public String toString() {
        return "COD PISO " + piso + " PHS " + numPhsHijas;
    }

    @Override
    public boolean equals(Object obj) {
        ModelPhs ob = (ModelPhs) obj;
        if (Objects.isNull(ob)) {
            return false;
        }

        return Objects.equals(this.piso, ob.piso);
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 89 * hash + Objects.hashCode(this.piso);
        return hash;
    }

}
