/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Angel Navarro
 * @date 05/09/2016
 */



public class CmMultas implements Serializable {

    private static final long serialVersionUID = 1L;

    
    


    private Long id;
    

    private String observacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation

    private BigDecimal valor;
    
    
    private CatEnte demandado;
    
    
    private CatEnte demandante;
    
    
    private CatPredio predio;
    

    private String usuarioIngreso;

    
    private Date fechaIngreso;
    
    
    private HistoricoTramites tramite;

    /**
     *
     */
    public CmMultas() {
    }

    /**
     *
     * @param id
     */
    public CmMultas(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     *
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     *
     * @param valor
     */
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    /**
     *
     * @return
     */
    public CatEnte getDemandado() {
        return demandado;
    }

    /**
     *
     * @param demandado
     */
    public void setDemandado(CatEnte demandado) {
        this.demandado = demandado;
    }

    /**
     *
     * @return
     */
    public CatEnte getDemandante() {
        return demandante;
    }

    /**
     *
     * @param demandante
     */
    public void setDemandante(CatEnte demandante) {
        this.demandante = demandante;
    }

    /**
     *
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     *
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     *
     * @return
     */
    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    /**
     *
     * @param usuarioIngreso
     */
    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    /**
     *
     * @return
     */
    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     *
     * @param fechaIngreso
     */
    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     *
     * @return
     */
    public HistoricoTramites getTramite() {
        return tramite;
    }

    /**
     *
     * @param tramite
     */
    public void setTramite(HistoricoTramites tramite) {
        this.tramite = tramite;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CmMultas)) {
            return false;
        }
        CmMultas other = (CmMultas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CmMultas[ id=" + id + " ]";
    }

}
