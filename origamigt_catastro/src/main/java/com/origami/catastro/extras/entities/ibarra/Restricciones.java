/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities.ibarra;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

/**
 *
 * @author Origami13
 */


public class Restricciones implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Integer codigoRestriccion;
    
    private String descripcionRestriccion;
    
    private String estadoRestricion;
    
    private BigInteger exoIpu;
    
    private BigInteger exoBomberos;
    
    private BigInteger exoSeguridad;
    
    private String exoComentario;
    
    private List<RestricionPredio> restricionPredioList;

    /**
     *
     */
    public Restricciones() {
    }

    /**
     *
     * @param codigoRestriccion
     */
    public Restricciones(Integer codigoRestriccion) {
        this.codigoRestriccion = codigoRestriccion;
    }

    /**
     *
     * @return
     */
    public Integer getCodigoRestriccion() {
        return codigoRestriccion;
    }

    /**
     *
     * @param codigoRestriccion
     */
    public void setCodigoRestriccion(Integer codigoRestriccion) {
        this.codigoRestriccion = codigoRestriccion;
    }

    /**
     *
     * @return
     */
    public String getDescripcionRestriccion() {
        return descripcionRestriccion;
    }

    /**
     *
     * @param descripcionRestriccion
     */
    public void setDescripcionRestriccion(String descripcionRestriccion) {
        this.descripcionRestriccion = descripcionRestriccion;
    }

    /**
     *
     * @return
     */
    public String getEstadoRestricion() {
        return estadoRestricion;
    }

    /**
     *
     * @param estadoRestricion
     */
    public void setEstadoRestricion(String estadoRestricion) {
        this.estadoRestricion = estadoRestricion;
    }

    /**
     *
     * @return
     */
    public BigInteger getExoIpu() {
        return exoIpu;
    }

    /**
     *
     * @param exoIpu
     */
    public void setExoIpu(BigInteger exoIpu) {
        this.exoIpu = exoIpu;
    }

    /**
     *
     * @return
     */
    public BigInteger getExoBomberos() {
        return exoBomberos;
    }

    /**
     *
     * @param exoBomberos
     */
    public void setExoBomberos(BigInteger exoBomberos) {
        this.exoBomberos = exoBomberos;
    }

    /**
     *
     * @return
     */
    public BigInteger getExoSeguridad() {
        return exoSeguridad;
    }

    /**
     *
     * @param exoSeguridad
     */
    public void setExoSeguridad(BigInteger exoSeguridad) {
        this.exoSeguridad = exoSeguridad;
    }

    /**
     *
     * @return
     */
    public String getExoComentario() {
        return exoComentario;
    }

    /**
     *
     * @param exoComentario
     */
    public void setExoComentario(String exoComentario) {
        this.exoComentario = exoComentario;
    }

    /**
     *
     * @return
     */
    public List<RestricionPredio> getRestricionPredioList() {
        return restricionPredioList;
    }

    /**
     *
     * @param restricionPredioList
     */
    public void setRestricionPredioList(List<RestricionPredio> restricionPredioList) {
        this.restricionPredioList = restricionPredioList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigoRestriccion != null ? codigoRestriccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Restricciones)) {
            return false;
        }
        Restricciones other = (Restricciones) object;
        if ((this.codigoRestriccion == null && other.codigoRestriccion != null) || (this.codigoRestriccion != null && !this.codigoRestriccion.equals(other.codigoRestriccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Restricciones[ codigoRestriccion=" + codigoRestriccion + " ]";
    }

}
