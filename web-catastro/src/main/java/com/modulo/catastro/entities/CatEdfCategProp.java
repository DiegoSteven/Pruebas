/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.catastro.extras.entities.CatEdfCategPropExtras;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;

/**
 * @author AngelNavarro
 */

@JsonIgnoreProperties(value = {"extras"}, ignoreUnknown = true)
public class CatEdfCategProp implements Serializable {

    private static final long serialVersionUID = 1L;


    @Expose
    private Long id;


    @Expose
    @ReportField(description = "Nombre categoria")
    private String nombre;


    private boolean isPorcentual;


    @Expose
    private short guiOrden;

    private BigDecimal peso;


    private Collection<CatEdfProp> catEdfPropCollection;

    @Expose
    private String tipoEstruc;

    /**
     *
     */

    @Expose
    @JsonIgnore  // Ignorar durante serialización Jackson (RestTemplate usa Jackson, no Gson)
    protected CatEdfCategPropExtras extras;


    private Collection<CatEdfProp> catEdfPropCollection1;

    /**
     *
     */
    public CatEdfCategProp() {
    }

    /**
     * @param id
     */
    public CatEdfCategProp(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     * @param isPorcentual
     * @param guiOrden
     */
    public CatEdfCategProp(Long id, String nombre, boolean isPorcentual, short guiOrden) {
        this.id = id;
        this.nombre = nombre;
        this.isPorcentual = isPorcentual;
        this.guiOrden = guiOrden;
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
    public boolean getIsPorcentual() {
        return isPorcentual;
    }

    /**
     * @param isPorcentual
     */
    public void setIsPorcentual(boolean isPorcentual) {
        this.isPorcentual = isPorcentual;
    }

    /**
     * @return
     */
    public short getGuiOrden() {
        return guiOrden;
    }

    /**
     * @param guiOrden
     */
    public void setGuiOrden(short guiOrden) {
        this.guiOrden = guiOrden;
    }

    /**
     * @return
     */
    public BigDecimal getPeso() {
        return peso;
    }

    /**
     * @param peso
     */
    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public Collection<CatEdfProp> getCatEdfPropCollection() {
        return catEdfPropCollection;
    }

    /**
     * @param catEdfPropCollection
     */
    public void setCatEdfPropCollection(Collection<CatEdfProp> catEdfPropCollection) {
        this.catEdfPropCollection = catEdfPropCollection;
    }

    /**
     * @return
     */
    public String getTipoEstruc() {
        return tipoEstruc;
    }

    /**
     * @param tipoEstruc
     */
    public void setTipoEstruc(String tipoEstruc) {
        this.tipoEstruc = tipoEstruc;
    }

    /**
     * @return
     */
    @JsonIgnore  // Ignorar durante serialización Jackson
    public CatEdfCategPropExtras getExtras() {
        return extras != null ? extras : new CatEdfCategPropExtras();
    }

    /**
     * @param extras
     */
    public void setExtras(CatEdfCategPropExtras extras) {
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
        if (!(object instanceof CatEdfCategProp)) {
            return false;
        }
        CatEdfCategProp other = (CatEdfCategProp) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatEdfCategProp[ id=" + id + " ]";
    }


    /**
     * @return
     */
    public Collection<CatEdfProp> getCatEdfPropCollection1() {
        return catEdfPropCollection1;
    }

    /**
     * @param catEdfPropCollection1
     */
    public void setCatEdfPropCollection1(Collection<CatEdfProp> catEdfPropCollection1) {
        this.catEdfPropCollection1 = catEdfPropCollection1;
    }

}
