/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;

/**
 *
 * @author AngelNavarro
 */



public class GeTramiteBaseLegal implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    private Boolean estado;
    
    
    private GeTipoTramite tramite;
    
    
    private GeDocumentos baseLegal;

    /**
     *
     */
    public GeTramiteBaseLegal() {
    }

    /**
     *
     * @param id
     */
    public GeTramiteBaseLegal(Long id) {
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
    public Boolean getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public GeTipoTramite getTramite() {
        return tramite;
    }

    /**
     *
     * @param tramite
     */
    public void setTramite(GeTipoTramite tramite) {
        this.tramite = tramite;
    }

    /**
     *
     * @return
     */
    public GeDocumentos getBaseLegal() {
        return baseLegal;
    }

    /**
     *
     * @param baseLegal
     */
    public void setBaseLegal(GeDocumentos baseLegal) {
        this.baseLegal = baseLegal;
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
        if (!(object instanceof GeTramiteBaseLegal)) {
            return false;
        }
        GeTramiteBaseLegal other = (GeTramiteBaseLegal) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeTramiteBaseLegal[ id=" + id + " ]";
    }

}
