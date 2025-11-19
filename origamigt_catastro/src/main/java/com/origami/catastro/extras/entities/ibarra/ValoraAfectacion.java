/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities.ibarra;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Angel Navarro
 * @date Jan 18, 2018
 */



public class ValoraAfectacion implements Serializable {

    private static final long serialVersionUID = 1L;
    
    private String codCatastralPredio;
    
    
    private String parroquia;
    
    
    private String zona;
    
    
    private String sector;
    
    
    private String manzana;
    
    private BigDecimal valorCalculado;
    private BigDecimal afectacion;
    
    
    
    
    private Long id;
    private BigDecimal costo;
    
    private String observaciones;

    /**
     *
     */
    public ValoraAfectacion() {
    }

    /**
     *
     * @param id
     */
    public ValoraAfectacion(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getCodCatastralPredio() {
        return this.codCatastralPredio;
    }

    /**
     *
     * @param codCatastralPredio
     */
    public void setCodCatastralPredio(String codCatastralPredio) {
        this.codCatastralPredio = codCatastralPredio;
    }

    /**
     *
     * @return
     */
    public String getParroquia() {
        return this.parroquia;
    }

    /**
     *
     * @param parroquia
     */
    public void setParroquia(String parroquia) {
        this.parroquia = parroquia;
    }

    /**
     *
     * @return
     */
    public String getZona() {
        return this.zona;
    }

    /**
     *
     * @param zona
     */
    public void setZona(String zona) {
        this.zona = zona;
    }

    /**
     *
     * @return
     */
    public String getSector() {
        return this.sector;
    }

    /**
     *
     * @param sector
     */
    public void setSector(String sector) {
        this.sector = sector;
    }

    /**
     *
     * @return
     */
    public String getManzana() {
        return this.manzana;
    }

    /**
     *
     * @param manzana
     */
    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorCalculado() {
        return this.valorCalculado;
    }

    /**
     *
     * @param valorCalculado
     */
    public void setValorCalculado(BigDecimal valorCalculado) {
        this.valorCalculado = valorCalculado;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAfectacion() {
        return this.afectacion;
    }

    /**
     *
     * @param afectacion
     */
    public void setAfectacion(BigDecimal afectacion) {
        this.afectacion = afectacion;
    }

    /**
     *
     * @return
     */
    public Long getId() {
        return this.id;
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
    public BigDecimal getCosto() {
        return this.costo;
    }

    /**
     *
     * @param costo
     */
    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    /**
     *
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     *
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (this.id != null ? this.id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ValoraAfectacion)) {
            return false;
        }
        ValoraAfectacion other = (ValoraAfectacion) object;
        if (((this.id == null) && (other.id != null)) || ((this.id != null) && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ValoraAfectacion[ id=" + this.id + " ]";
    }

}
