/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Collection;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "ge_requisitos_tramite", schema = EsquemaConfig.APP1)

public class GeRequisitosTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "nombre", length = 600)
    private String nombre;
    @Column(name = "tiene_comprobante")
    private Boolean tieneComprobante;
    @Column(name = "estado", length = 1)
    private String estado;
    @Column(name = "tiene_archivo")
    private Boolean tieneArchivo;
    @Column(name = "descripcion", length = 4000)
    private String descripcion;

    @Column(name = "string_value", length = 100)
    private String stringValue;
    @JoinTable(name = "ge_tipo_tramite_has_requisitos", joinColumns = {
            @JoinColumn(name = "requisito", referencedColumnName = "id", nullable = false)}, inverseJoinColumns = {
            @JoinColumn(name = "tipo_tramite", referencedColumnName = "id", nullable = false)})
    @ManyToMany(fetch = FetchType.LAZY)
    private Collection<GeTipoTramite> geTipoTramiteCollection;

    /**
     *
     */
    public GeRequisitosTramite() {
    }

    /**
     * @param id
     */
    public GeRequisitosTramite(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public Boolean getTieneComprobante() {
        return tieneComprobante;
    }

    /**
     * @param tieneComprobante
     */
    public void setTieneComprobante(Boolean tieneComprobante) {
        this.tieneComprobante = tieneComprobante;
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public Boolean getTieneArchivo() {
        return tieneArchivo;
    }

    /**
     * @param tieneArchivo
     */
    public void setTieneArchivo(Boolean tieneArchivo) {
        this.tieneArchivo = tieneArchivo;
    }

    /**
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return
     */


    public Collection<GeTipoTramite> getGeTipoTramiteCollection() {
        return geTipoTramiteCollection;
    }

    /**
     * @param geTipoTramiteCollection
     */
    public void setGeTipoTramiteCollection(Collection<GeTipoTramite> geTipoTramiteCollection) {
        this.geTipoTramiteCollection = geTipoTramiteCollection;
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
     * @return
     */
    public String getStringValue() {
        return stringValue;
    }

    /**
     * @param stringValue
     */
    public void setStringValue(String stringValue) {
        this.stringValue = stringValue;
    }

}
