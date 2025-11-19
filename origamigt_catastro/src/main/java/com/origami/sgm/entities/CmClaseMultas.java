/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author Angel Navarro
 * @date 05/09/2016
 */



public class CmClaseMultas implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private String descripcion;
    
    
    private String observacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    
    private BigDecimal valorDesde;
    
    private BigDecimal valorHasta;
    
    
    private String usuarioIngreso;
    
    
    private Date fechaIngreso;
    
    private Collection<CmTipoMultas> cmClaseMultasCollection;

    /**
     *
     */
    public CmClaseMultas() {
    }

    /**
     *
     * @param id
     */
    public CmClaseMultas(Long id) {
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
    public String getDescripcion() {
        return descripcion;
    }

    /**
     *
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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
    public BigDecimal getValorDesde() {
        return valorDesde;
    }

    /**
     *
     * @param valorDesde
     */
    public void setValorDesde(BigDecimal valorDesde) {
        this.valorDesde = valorDesde;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorHasta() {
        return valorHasta;
    }

    /**
     *
     * @param valorHasta
     */
    public void setValorHasta(BigDecimal valorHasta) {
        this.valorHasta = valorHasta;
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
    public Collection<CmTipoMultas> getCmClaseMultasCollection() {
        return cmClaseMultasCollection;
    }

    /**
     *
     * @param cmClaseMultasCollection
     */
    public void setCmClaseMultasCollection(Collection<CmTipoMultas> cmClaseMultasCollection) {
        this.cmClaseMultasCollection = cmClaseMultasCollection;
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
        if (!(object instanceof CmClaseMultas)) {
            return false;
        }
        CmClaseMultas other = (CmClaseMultas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CmClaseMultas[ id=" + id + " ]";
    }

}
