/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author AngelNavarro
 */



public class GeDocumentos implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private String nombre;
    
    
    
    
    private Date fechaCreacion;
    
    
    private Date fechaHasta;
    
    private Boolean estado;
    
    private Boolean reforma;
    
    
    private String descripcion;
    
    
    private String rutaDocumento;
    
    private BigInteger raiz;
    
    private BigInteger inquilino;
    
    
    private String identificacion;
    
    
    private String identDocum;
    
    
    private String departamento;
    
    private Boolean visible;
    
    private BigInteger tipoLegal;

    /**
     *
     */
    public GeDocumentos() {
    }

    /**
     * @param id
     */
    public GeDocumentos(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param fechaCreacion
     */
    public GeDocumentos(Long id, Date fechaCreacion) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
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
    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     * @param fechaCreacion
     */
    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    /**
     * @return
     */
    public Date getFechaHasta() {
        return fechaHasta;
    }

    /**
     * @param fechaHasta
     */
    public void setFechaHasta(Date fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    /**
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public Boolean getReforma() {
        return reforma;
    }

    /**
     * @param reforma
     */
    public void setReforma(Boolean reforma) {
        this.reforma = reforma;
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
    public String getRutaDocumento() {
        return rutaDocumento;
    }

    /**
     * @param rutaDocumento
     */
    public void setRutaDocumento(String rutaDocumento) {
        this.rutaDocumento = rutaDocumento;
    }

    /**
     * @return
     */
    public BigInteger getRaiz() {
        return raiz;
    }

    /**
     * @param raiz
     */
    public void setRaiz(BigInteger raiz) {
        this.raiz = raiz;
    }

    /**
     * @return
     */
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     * @param identificacion
     */
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    /**
     * @return
     */
    public String getIdentDocum() {
        return identDocum;
    }

    /**
     * @param identDocum
     */
    public void setIdentDocum(String identDocum) {
        this.identDocum = identDocum;
    }

    /**
     * @return
     */
    public String getDepartamento() {
        return departamento;
    }

    /**
     * @param departamento
     */
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    /**
     * @return
     */
    public Boolean getVisible() {
        return visible;
    }

    /**
     * @param visible
     */
    public void setVisible(Boolean visible) {
        this.visible = visible;
    }

    /**
     * @return
     */
    public BigInteger getTipoLegal() {
        return tipoLegal;
    }

    /**
     * @param tipoLegal
     */
    public void setTipoLegal(BigInteger tipoLegal) {
        this.tipoLegal = tipoLegal;
    }

    public BigInteger getInquilino() {
        return inquilino;
    }

    public void setInquilino(BigInteger inquilino) {
        this.inquilino = inquilino;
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
        if (!(object instanceof GeDocumentos)) {
            return false;
        }
        GeDocumentos other = (GeDocumentos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeDocumentos{" + "id=" + id + ", nombre=" + nombre + ", fechaCreacion=" + fechaCreacion + ", estado=" + estado + ", descripcion=" + descripcion + ", rutaDocumento=" + rutaDocumento + ", raiz=" + raiz + ", identificacion=" + identificacion + ", identDocum=" + identDocum + ", tipoLegal=" + tipoLegal + '}';
    }

}
