/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.models;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author Joao Sanga
 */
public class EstadisticaModel implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    private String tipoTramite;
    private BigInteger finalizados;
    private BigInteger pendientes;
    private BigInteger inactivos;
    private BigInteger muertos;

    /**
     *
     * @param tipoNombre
     * @param finalizados
     * @param pendientes
     * @param inactivos
     * @param muertos
     */
    public EstadisticaModel(String tipoNombre, BigInteger finalizados, BigInteger pendientes, BigInteger inactivos, BigInteger muertos) {
        this.tipoTramite = tipoNombre;
        this.finalizados = finalizados;
        this.pendientes = pendientes;
        this.inactivos = inactivos;
        this.muertos = muertos;
    }

    /**
     *
     * @return
     */
    public String getTipoTramite() {
        return tipoTramite;
    }

    /**
     *
     * @param tipoTramite
     */
    public void setTipoTramite(String tipoTramite) {
        this.tipoTramite = tipoTramite;
    }

    /**
     *
     * @return
     */
    public BigInteger getFinalizados() {
        return finalizados;
    }

    /**
     *
     * @param finalizados
     */
    public void setFinalizados(BigInteger finalizados) {
        this.finalizados = finalizados;
    }

    /**
     *
     * @return
     */
    public BigInteger getPendientes() {
        return pendientes;
    }

    /**
     *
     * @param pendientes
     */
    public void setPendientes(BigInteger pendientes) {
        this.pendientes = pendientes;
    }

    /**
     *
     * @return
     */
    public BigInteger getInactivos() {
        return inactivos;
    }

    /**
     *
     * @param inactivos
     */
    public void setInactivos(BigInteger inactivos) {
        this.inactivos = inactivos;
    }

    /**
     *
     * @return
     */
    public BigInteger getMuertos() {
        return muertos;
    }

    /**
     *
     * @param muertos
     */
    public void setMuertos(BigInteger muertos) {
        this.muertos = muertos;
    }

}
