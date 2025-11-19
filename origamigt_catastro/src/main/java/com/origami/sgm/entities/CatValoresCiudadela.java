/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author AngelNavarro
 */



public class CatValoresCiudadela implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    private Integer anioDesde;
    
    private Integer anioHasta;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    
    private BigDecimal valor;
    
    
    private CatCiudadela ciudadela;

    /**
     *
     */
    public CatValoresCiudadela() {
    }

    /**
     *
     * @param id
     */
    public CatValoresCiudadela(Long id) {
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
    public Integer getAnioDesde() {
        return anioDesde;
    }

    /**
     *
     * @param anioDesde
     */
    public void setAnioDesde(Integer anioDesde) {
        this.anioDesde = anioDesde;
    }

    /**
     *
     * @return
     */
    public Integer getAnioHasta() {
        return anioHasta;
    }

    /**
     *
     * @param anioHasta
     */
    public void setAnioHasta(Integer anioHasta) {
        this.anioHasta = anioHasta;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     *
     * @param valor
     */
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    /**
     *
     * @return
     */
    public CatCiudadela getCiudadela() {
        return ciudadela;
    }

    /**
     *
     * @param ciudadela
     */
    public void setCiudadela(CatCiudadela ciudadela) {
        this.ciudadela = ciudadela;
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
        if (!(object instanceof CatValoresCiudadela)) {
            return false;
        }
        CatValoresCiudadela other = (CatValoresCiudadela) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatValoresCiudadela[ id=" + id + " ]";
    }

}
