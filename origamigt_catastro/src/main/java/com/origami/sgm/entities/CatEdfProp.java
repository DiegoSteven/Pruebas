/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.catastro.extras.entities.CatEdfPropExtras;
import com.origami.enums.FieldType;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author AngelNavarro
 */
@Report(description = "Característica")



public class CatEdfProp implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    @Expose
    private Long id;
    @ReportField(description = "Nombre caracteristica")
    
    
    
    @Expose
    private String nombre;
    
    @ReportField(description = "Factor caracteristica")
    private BigDecimal peso;
    @ReportField(description = "Orden caracteristica")
    
    @Expose
    private BigInteger orden;
    
    @Expose
    private String tipoEstruc;
    
    @Expose
    protected CatEdfPropExtras extras;
    @ReportField(description = "Categoria", type = FieldType.COLLECTION_ONE_TO_ONE)
    @Expose
    
    
    
    private CatEdfCategProp categoria;

    /**
     *
     */
    public CatEdfProp() {
    }

    /**
     *
     * @param id
     */
    public CatEdfProp(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param nombre
     */
    public CatEdfProp(Long id, String nombre) {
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
    public BigDecimal getPeso() {
        return peso;
    }

    /**
     *
     * @param peso
     */
    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    /**
     *
     * @return
     */
    public CatEdfCategProp getCategoria() {
        return categoria;
    }

    /**
     *
     * @param categoria
     */
    public void setCategoria(CatEdfCategProp categoria) {
        this.categoria = categoria;
    }

    /**
     *
     * @return
     */
    public BigInteger getOrden() {
        return orden;
    }

    /**
     *
     * @param orden
     */
    public void setOrden(BigInteger orden) {
        this.orden = orden;
    }

    /**
     *
     * @return
     */
    public CatEdfPropExtras getExtras() {

        return extras != null ? extras : new CatEdfPropExtras();
    }

    /**
     *
     * @param extras
     */
    public void setExtras(CatEdfPropExtras extras) {
        this.extras = extras;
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
        if (!(object instanceof CatEdfProp)) {
            return false;
        }
        CatEdfProp other = (CatEdfProp) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatEdfProp[ id=" + id + " ]";
    }

    /**
     *
     * @return
     */
    public String getTipoEstruc() {
        return tipoEstruc;
    }

    /**
     *
     * @param tipoEstruc
     */
    public void setTipoEstruc(String tipoEstruc) {
        this.tipoEstruc = tipoEstruc;
    }

}
