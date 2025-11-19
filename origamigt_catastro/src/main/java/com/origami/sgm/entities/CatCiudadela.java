/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author AngelNavarro
 */
@Report(description = "Espacio urbano / rural", isCatatalog = true, showTree = false)



public class CatCiudadela implements Serializable {

    
    private static final long serialVersionUID = 1L;
    
    
    
    
    
    @Expose
    private Long id;
    
    
    private CatUbicacion ubicacion;
    
    private BigDecimal fondoTipo;
    
    private BigDecimal frenteTipo;
    
    private Short codigo;
    @ReportField(description = "Nombre")
    
    @Expose
    private String nombre;
    
    private Boolean estado = true;
    
    
    private CatTipoConjunto codTipoConjunto;
    
    
    private CatParroquia codParroquia;

    /**
     *
     */
    public CatCiudadela() {
    }

    /**
     *
     * @param id
     */
    public CatCiudadela(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param nombre
     */
    public CatCiudadela(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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
    public Short getCodigo() {
        return codigo;
    }

    /**
     *
     * @param codigo
     */
    public void setCodigo(Short codigo) {
        this.codigo = codigo;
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
    public CatTipoConjunto getCodTipoConjunto() {
        return codTipoConjunto;
    }

    /**
     *
     * @param codTipoConjunto
     */
    public void setCodTipoConjunto(CatTipoConjunto codTipoConjunto) {
        this.codTipoConjunto = codTipoConjunto;
    }

    /**
     *
     * @return
     */
    public CatParroquia getCodParroquia() {
        return codParroquia;
    }

    /**
     *
     * @param codParroquia
     */
    public void setCodParroquia(CatParroquia codParroquia) {
        this.codParroquia = codParroquia;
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
        if (!(object instanceof CatCiudadela)) {
            return false;
        }
        CatCiudadela other = (CatCiudadela) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "" + id + " ";
    }

    /**
     *
     * @return
     */
    public BigDecimal getFondoTipo() {
        return fondoTipo;
    }

    /**
     *
     * @param fondoTipo
     */
    public void setFondoTipo(BigDecimal fondoTipo) {
        this.fondoTipo = fondoTipo;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFrenteTipo() {
        return frenteTipo;
    }

    /**
     *
     * @param frenteTipo
     */
    public void setFrenteTipo(BigDecimal frenteTipo) {
        this.frenteTipo = frenteTipo;
    }

    /**
     *
     * @return
     */
    public CatUbicacion getUbicacion() {
        return ubicacion;
    }

    /**
     *
     * @param ubicacion
     */
    public void setUbicacion(CatUbicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

}
