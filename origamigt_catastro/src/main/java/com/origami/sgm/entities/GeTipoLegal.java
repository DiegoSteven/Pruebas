/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author AngelNavarro
 */



public class GeTipoLegal implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private String descripcion;
    
    private Boolean estado;
    
    private Collection<GeDocumentos> geDocumentosCollection;

    /**
     *
     */
    public GeTipoLegal() {
    }

    /**
     *
     * @param id
     */
    public GeTipoLegal(Long id) {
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
    
    
    public Collection<GeDocumentos> getGeDocumentosCollection() {
        return geDocumentosCollection;
    }

    /**
     *
     * @param geDocumentosCollection
     */
    public void setGeDocumentosCollection(Collection<GeDocumentos> geDocumentosCollection) {
        this.geDocumentosCollection = geDocumentosCollection;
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
        if (!(object instanceof GeTipoLegal)) {
            return false;
        }
        GeTipoLegal other = (GeTipoLegal) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeTipoLegal[ id=" + id + " ]";
    }

}
