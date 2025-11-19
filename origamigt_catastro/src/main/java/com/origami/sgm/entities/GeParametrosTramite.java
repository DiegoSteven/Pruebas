/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author AngelNavarro
 */



public class GeParametrosTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private String parametro;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    
    private BigDecimal valor;
    
    
    private String descripcion;
    
    
    private GeTipoTramite tramiteTipo;

    /**
     *
     */
    public GeParametrosTramite() {
    }

    /**
     *
     * @param id
     */
    public GeParametrosTramite(Long id) {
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
    public String getParametro() {
        return parametro;
    }

    /**
     *
     * @param parametro
     */
    public void setParametro(String parametro) {
        this.parametro = parametro;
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
    public GeTipoTramite getTramiteTipo() {
        return tramiteTipo;
    }

    /**
     *
     * @param tramiteTipo
     */
    public void setTramiteTipo(GeTipoTramite tramiteTipo) {
        this.tramiteTipo = tramiteTipo;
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
        if (!(object instanceof GeParametrosTramite)) {
            return false;
        }
        GeParametrosTramite other = (GeParametrosTramite) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeParametrosTramite[ id=" + id + " ]";
    }

}
