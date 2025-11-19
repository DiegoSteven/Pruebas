/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;

import java.io.Serializable;

/**
 * @author AngelNavarro
 */


public class CatProvincia implements Serializable {

    private static final long serialVersionUID = 1L;


    @Expose
    private Long id;


    @Expose
    @ReportField(description = "Descripción")
    private String descripcion;


    private CatPais idPais;

    @Expose
    private Short codNac;

    private java.util.Collection<CatCanton> catCantonCollection;

    public java.util.Collection<CatCanton> getCatCantonCollection() {
        return catCantonCollection;
    }

    public void setCatCantonCollection(java.util.Collection<CatCanton> catCantonCollection) {
        this.catCantonCollection = catCantonCollection;
    }

    public CatProvincia() {
    }

    /**
     * @param id
     */
    public CatProvincia(Long id) {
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
    public CatPais getIdPais() {
        return idPais;
    }

    /**
     * @param idPais
     */
    public void setIdPais(CatPais idPais) {
        this.idPais = idPais;
    }

    /**
     * @return
     */
    public Short getCodNac() {
        return codNac;
    }

    /**
     * @param codNac
     */
    public void setCodNac(Short codNac) {
        this.codNac = codNac;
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
        if (!(object instanceof CatProvincia)) {
            return false;
        }
        CatProvincia other = (CatProvincia) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatProvincia[ id=" + id + " ]";
    }

}
