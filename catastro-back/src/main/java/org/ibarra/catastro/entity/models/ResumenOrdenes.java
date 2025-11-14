/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.models;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */
public class ResumenOrdenes implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long orden;
    private String responsable;
    private Short finalizadas;
    private Short pendientes;
    private Short reprocesados;
    private Date fecha;

    /**
     *
     */
    public ResumenOrdenes() {
    }

    /**
     *
     * @param orden
     * @param responsable
     * @param finalizadas
     * @param pendientes
     * @param fecha
     */
    public ResumenOrdenes(Long orden, String responsable, Short finalizadas, Short pendientes, Date fecha) {
        this.orden = orden;
        this.responsable = responsable;
        this.finalizadas = finalizadas;
        this.pendientes = pendientes;
        this.fecha = fecha;
    }

    /**
     *
     * @param responsable
     * @param finalizadas
     * @param pendientes
     */
    public ResumenOrdenes(String responsable, Short finalizadas, Short pendientes) {
        this.responsable = responsable;
        this.finalizadas = finalizadas;
        this.pendientes = pendientes;
    }

    /**
     *
     * @param responsable
     * @param finalizadas
     * @param pendientes
     * @param reprocesados
     */
    public ResumenOrdenes(String responsable, Short finalizadas, Short pendientes, Short reprocesados) {
        this.responsable = responsable;
        this.finalizadas = finalizadas;
        this.pendientes = pendientes;
        this.reprocesados = reprocesados;
    }

    /**
     *
     * @return
     */
    public Long getOrden() {
        return orden;
    }

    /**
     *
     * @param orden
     */
    public void setOrden(Long orden) {
        this.orden = orden;
    }

    /**
     *
     * @return
     */
    public String getResponsable() {
        return responsable;
    }

    /**
     *
     * @param responsable
     */
    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    /**
     *
     * @return
     */
    public Short getFinalizadas() {
        return finalizadas;
    }

    /**
     *
     * @param finalizadas
     */
    public void setFinalizadas(Short finalizadas) {
        this.finalizadas = finalizadas;
    }

    /**
     *
     * @return
     */
    public Short getPendientes() {
        return pendientes;
    }

    /**
     *
     * @param pendientes
     */
    public void setPendientes(Short pendientes) {
        this.pendientes = pendientes;
    }

    /**
     *
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     *
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     *
     * @return
     */
    public Short getReprocesados() {
        return reprocesados;
    }

    /**
     *
     * @param reprocesados
     */
    public void setReprocesados(Short reprocesados) {
        this.reprocesados = reprocesados;
    }

}
