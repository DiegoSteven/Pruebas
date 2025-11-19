/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author AngelNavarro
 */



public class CatParroquia implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    

    @Expose
    private Long id;

    private BigInteger codigoParroquia;
    

    @Expose
    private String descripcion;
    

    private String tipo;

    private Boolean estado = true;

    @Expose
    private Short codNac;
    
    
    private CatCanton idCanton;

    /**
     *
     */
    public CatParroquia() {
    }

    /**
     *
     * @param id
     */
    public CatParroquia(Long id) {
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
    public BigInteger getCodigoParroquia() {
        return codigoParroquia;
    }

    /**
     *
     * @param codigoParroquia
     */
    public void setCodigoParroquia(BigInteger codigoParroquia) {
        this.codigoParroquia = codigoParroquia;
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
    public Short getCodNac() {
        return codNac;
    }

    /**
     *
     * @param codNac
     */
    public void setCodNac(Short codNac) {
        this.codNac = codNac;
    }

    /**
     *
     * @return
     */
    public String getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    /**
     *
     * @return
     */
    public CatCanton getIdCanton() {
        return idCanton;
    }

    /**
     *
     * @param idCanton
     */
    public void setIdCanton(CatCanton idCanton) {
        this.idCanton = idCanton;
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
        if (!(object instanceof CatParroquia)) {
            return false;
        }
        CatParroquia other = (CatParroquia) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "CatParroquia[ id=" + id + " ]";
    }

}
