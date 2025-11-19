/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.models;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Modelo de datos para guardar los datos temporales de las phs que se van
 * generar por cada nivel.
 *
 * @author OrigamiDi1
 */
public class NivelModel implements Serializable {

    Long serialVersionUID = 1L;
    private Long edificacion;
    private Short noEdificacion;
    private int nroNivel;
    private int cantDpto;
    private int cantBodegas;
    private int cantParqueos;
    private Short numeracion;
    private List<Short> hijas;

    /**
     *
     */
    public NivelModel() {
    }

    /**
     *
     * @param nroNivel
     * @param noEdificacion
     */
    public NivelModel(int nroNivel, Short noEdificacion) {
        this.nroNivel = nroNivel;
        this.noEdificacion = noEdificacion;
    }

    /**
     *
     * @return
     */
    public int getNroNivel() {
        return nroNivel;
    }

    /**
     *
     * @param nroNivel
     */
    public void setNroNivel(int nroNivel) {
        this.nroNivel = nroNivel;
    }

    /**
     *
     * @return
     */
    public Short getNoEdificacion() {
        return noEdificacion;
    }

    /**
     *
     * @param noEdificacion
     */
    public void setNoEdificacion(Short noEdificacion) {
        this.noEdificacion = noEdificacion;
    }

    /**
     *
     * @return
     */
    public Long getEdificacion() {
        return edificacion;
    }

    /**
     *
     * @param edificacion
     */
    public void setEdificacion(Long edificacion) {
        this.edificacion = edificacion;
    }

    /**
     *
     * @return
     */
    public int getCantDpto() {
        return cantDpto;
    }

    /**
     *
     * @param cantDpto
     */
    public void setCantDpto(int cantDpto) {
        this.cantDpto = cantDpto;
    }

    /**
     *
     * @return
     */
    public int getCantBodegas() {
        return cantBodegas;
    }

    /**
     *
     * @param cantBodegas
     */
    public void setCantBodegas(int cantBodegas) {
        this.cantBodegas = cantBodegas;
    }

    /**
     *
     * @return
     */
    public int getCantParqueos() {
        return cantParqueos;
    }

    /**
     *
     * @param cantParqueos
     */
    public void setCantParqueos(int cantParqueos) {
        this.cantParqueos = cantParqueos;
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
    public List<Short> getHijas() {
        if (hijas != null) {
            Collections.sort(hijas);
        }
        return hijas;
    }

    /**
     *
     * @param hijas
     */
    public void setHijas(List<Short> hijas) {
        this.hijas = hijas;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof NivelModel)) {
            return false;
        }
        NivelModel other = (NivelModel) obj;
        return Objects.equals(this.edificacion, other.getEdificacion()) && this.nroNivel == other.nroNivel;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 31 * hash + Objects.hashCode(this.edificacion);
        hash = 31 * hash + this.nroNivel;
        return hash;
    }

}
