/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.entities;

import com.google.gson.annotations.Expose;
import com.modulo.catastro.utils.Utils;
import com.origami.annotations.ReportField;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * @author AngelNavarro
 */


public class CatCanton implements Serializable {


    private BigInteger idSire;
    private static final long serialVersionUID = 1L;


    @Expose
    private Long id;


    @Expose
    @ReportField(description = "Nombre")
    private String nombre;

    private Boolean estado = true;

    @Expose
    private BigInteger codigoNacional;

    private BigInteger idCantonRegistro;

    @Expose
    private Short codNac;


    private CatProvincia idProvincia;

    /**
     *
     */
    public CatCanton() {
    }

    /**
     * @param id
     */
    public CatCanton(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     */
    public CatCanton(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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
    public BigInteger getCodigoNacional() {
        return codigoNacional;
    }

    /**
     * @param codigoNacional
     */
    public void setCodigoNacional(BigInteger codigoNacional) {
        this.codigoNacional = codigoNacional;
    }

    /**
     * @return
     */
    public BigInteger getIdCantonRegistro() {
        return idCantonRegistro;
    }

    /**
     * @param idCantonRegistro
     */
    public void setIdCantonRegistro(BigInteger idCantonRegistro) {
        this.idCantonRegistro = idCantonRegistro;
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


    /**
     * @return
     */
    public CatProvincia getIdProvincia() {
        return idProvincia;
    }

    /**
     * @param idProvincia
     */
    public void setIdProvincia(CatProvincia idProvincia) {
        this.idProvincia = idProvincia;
    }

    /**
     * @return
     */


//    public Collection<CatParroquia> getCatParroquiaCollection() {
//        return catParroquiaCollection;
//    }
//
//    /**
//     *
//     * @param catParroquiaCollection
//     */
//    public void setCatParroquiaCollection(Collection<CatParroquia> catParroquiaCollection) {
//        this.catParroquiaCollection = catParroquiaCollection;
//    }

    private java.util.Collection<CatParroquia> catParroquiaCollection;

    public java.util.Collection<CatParroquia> getCatParroquiaCollection() {
        return catParroquiaCollection;
    }

    public void setCatParroquiaCollection(java.util.Collection<CatParroquia> catParroquiaCollection) {
        this.catParroquiaCollection = catParroquiaCollection;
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
        if (!(object instanceof CatCanton)) {
            return false;
        }
        CatCanton other = (CatCanton) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "CatCanton[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public BigInteger getIdSire() {
        return idSire;
    }

    /**
     * @param idSire
     */
    public void setIdSire(BigInteger idSire) {
        this.idSire = idSire;
    }

    /**
     * @return
     */
    public String cantoncodNac() {
        if (idProvincia != null && this.codNac != null) {
            String retornar = Utils.completarCadenaConCeros(idProvincia.getCodNac().toString(), 2)
                    + Utils.completarCadenaConCeros(this.codNac.toString(), 2);

            return retornar;
        } else if (idProvincia != null && this.codNac == null) {
            return Utils.completarCadenaConCeros(idProvincia.getCodNac().toString(), 2) + "00";
        }
        return "0000";
    }
}
