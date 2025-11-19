/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author AngelNavarro
 */



public class GeRequisitosTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private String nombre;
    
    private Boolean tieneComprobante;
    
    
    private String estado;
    
    private Boolean tieneArchivo;
    
    
    private String descripcion;

    
    private String stringValue;
    private Collection<GeTipoTramite> geTipoTramiteCollection;
    
    
    private GeTipoConsultas tipoConsultaId;

    /**
     *
     */
    public GeRequisitosTramite() {
    }

    /**
     *
     * @param id
     */
    public GeRequisitosTramite(Long id) {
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
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public Boolean getTieneComprobante() {
        return tieneComprobante;
    }

    /**
     *
     * @param tieneComprobante
     */
    public void setTieneComprobante(Boolean tieneComprobante) {
        this.tieneComprobante = tieneComprobante;
    }

    /**
     *
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public Boolean getTieneArchivo() {
        return tieneArchivo;
    }

    /**
     *
     * @param tieneArchivo
     */
    public void setTieneArchivo(Boolean tieneArchivo) {
        this.tieneArchivo = tieneArchivo;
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
    
    
    public Collection<GeTipoTramite> getGeTipoTramiteCollection() {
        return geTipoTramiteCollection;
    }

    /**
     *
     * @param geTipoTramiteCollection
     */
    public void setGeTipoTramiteCollection(Collection<GeTipoTramite> geTipoTramiteCollection) {
        this.geTipoTramiteCollection = geTipoTramiteCollection;
    }

    /**
     *
     * @return
     */
    public GeTipoConsultas getTipoConsultaId() {
        return tipoConsultaId;
    }

    /**
     *
     * @param tipoConsultaId
     */
    public void setTipoConsultaId(GeTipoConsultas tipoConsultaId) {
        this.tipoConsultaId = tipoConsultaId;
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
        if (!(object instanceof GeRequisitosTramite)) {
            return false;
        }
        GeRequisitosTramite other = (GeRequisitosTramite) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeRequisitosTramite[ id=" + id + " ]";
    }

    /**
     *
     * @return
     */
    public String getStringValue() {
        return stringValue;
    }

    /**
     *
     * @param stringValue
     */
    public void setStringValue(String stringValue) {
        this.stringValue = stringValue;
    }

}
