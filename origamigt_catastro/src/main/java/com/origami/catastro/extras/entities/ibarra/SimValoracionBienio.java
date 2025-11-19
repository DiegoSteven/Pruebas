/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities.ibarra;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Angel Navarro
 */



public class SimValoracionBienio implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Long id;
    
    private String claveCat;
    
    private String predialant ;
    
    private String tipoPredio;
    
    private Boolean fichaMadre;
    
    private Boolean propiedadHorizontal;

    
    private BigDecimal alicuotaTerreno;
    
    private BigDecimal areaSolar;
    
    private BigDecimal areaDeclaradaConst;
    
    private BigDecimal avaluoSolar;
    
    private BigDecimal avaluoConstruccion;
    
    private BigDecimal avaluoObraComplement;
    
    private BigDecimal avaluoMunicipal;
    
    private BigDecimal avaluoSolarNuevo;
    
    private BigDecimal avaluoConstruccionNuevo;
    
    private BigDecimal avaluoObraComplementNuevo;
    
    private BigDecimal avaluoMunicipalNuevo ;
    
    private Integer valorado;
    
    private BigDecimal valorM2Mnz;
    
    private BigDecimal valorM2MnzNuevo ;
    
    private Boolean ejeComercial;
    
    private Boolean ejeComercialNuevo ;
    
    private Boolean afectacion;
    
    private Boolean afectacionNuevo ;
    /**
     *
     */
    public SimValoracionBienio() {
    }

    /**
     *
     * @param id
     */
    public SimValoracionBienio(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClaveCat() {
        return claveCat;
    }

    public void setClaveCat(String claveCat) {
        this.claveCat = claveCat;
    }

    public String getPredialant() {
        return predialant;
    }

    public void setPredialant(String predialant) {
        this.predialant = predialant;
    }

    public String getTipoPredio() {
        return tipoPredio;
    }

    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    public Boolean getFichaMadre() {
        return fichaMadre;
    }

    public void setFichaMadre(Boolean fichaMadre) {
        this.fichaMadre = fichaMadre;
    }

    public Boolean getPropiedadHorizontal() {
        return propiedadHorizontal;
    }

    public void setPropiedadHorizontal(Boolean propiedadHorizontal) {
        this.propiedadHorizontal = propiedadHorizontal;
    }

    public BigDecimal getAlicuotaTerreno() {
        return alicuotaTerreno;
    }

    public void setAlicuotaTerreno(BigDecimal alicuotaTerreno) {
        this.alicuotaTerreno = alicuotaTerreno;
    }

    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
    }

    public BigDecimal getAreaDeclaradaConst() {
        return areaDeclaradaConst;
    }

    public void setAreaDeclaradaConst(BigDecimal areaDeclaradaConst) {
        this.areaDeclaradaConst = areaDeclaradaConst;
    }

    public BigDecimal getAvaluoSolar() {
        return avaluoSolar;
    }

    public void setAvaluoSolar(BigDecimal avaluoSolar) {
        this.avaluoSolar = avaluoSolar;
    }

    public BigDecimal getAvaluoConstruccion() {
        return avaluoConstruccion;
    }

    public void setAvaluoConstruccion(BigDecimal avaluoConstruccion) {
        this.avaluoConstruccion = avaluoConstruccion;
    }

    public BigDecimal getAvaluoObraComplement() {
        return avaluoObraComplement;
    }

    public void setAvaluoObraComplement(BigDecimal avaluoObraComplement) {
        this.avaluoObraComplement = avaluoObraComplement;
    }

    public BigDecimal getAvaluoMunicipal() {
        return avaluoMunicipal;
    }

    public void setAvaluoMunicipal(BigDecimal avaluoMunicipal) {
        this.avaluoMunicipal = avaluoMunicipal;
    }

    public BigDecimal getAvaluoSolarNuevo() {
        return avaluoSolarNuevo;
    }

    public void setAvaluoSolarNuevo(BigDecimal avaluoSolarNuevo) {
        this.avaluoSolarNuevo = avaluoSolarNuevo;
    }

    public BigDecimal getAvaluoConstruccionNuevo() {
        return avaluoConstruccionNuevo;
    }

    public void setAvaluoConstruccionNuevo(BigDecimal avaluoConstruccionNuevo) {
        this.avaluoConstruccionNuevo = avaluoConstruccionNuevo;
    }

    public BigDecimal getAvaluoObraComplementNuevo() {
        return avaluoObraComplementNuevo;
    }

    public void setAvaluoObraComplementNuevo(BigDecimal avaluoObraComplementNuevo) {
        this.avaluoObraComplementNuevo = avaluoObraComplementNuevo;
    }

    public BigDecimal getAvaluoMunicipalNuevo() {
        return avaluoMunicipalNuevo;
    }

    public void setAvaluoMunicipalNuevo(BigDecimal avaluoMunicipalNuevo) {
        this.avaluoMunicipalNuevo = avaluoMunicipalNuevo;
    }

    public Integer getValorado() {
        return valorado;
    }

    public void setValorado(Integer valorado) {
        this.valorado = valorado;
    }

    public BigDecimal getValorM2Mnz() {
        return valorM2Mnz;
    }

    public void setValorM2Mnz(BigDecimal valorM2Mnz) {
        this.valorM2Mnz = valorM2Mnz;
    }

    public BigDecimal getValorM2MnzNuevo() {
        return valorM2MnzNuevo;
    }

    public void setValorM2MnzNuevo(BigDecimal valorM2MnzNuevo) {
        this.valorM2MnzNuevo = valorM2MnzNuevo;
    }

    public Boolean getEjeComercial() {
        return ejeComercial;
    }

    public void setEjeComercial(Boolean ejeComercial) {
        this.ejeComercial = ejeComercial;
    }

    public Boolean getEjeComercialNuevo() {
        return ejeComercialNuevo;
    }

    public void setEjeComercialNuevo(Boolean ejeComercialNuevo) {
        this.ejeComercialNuevo = ejeComercialNuevo;
    }

    public Boolean getAfectacion() {
        return afectacion;
    }

    public void setAfectacion(Boolean afectacion) {
        this.afectacion = afectacion;
    }

    public Boolean getAfectacionNuevo() {
        return afectacionNuevo;
    }

    public void setAfectacionNuevo(Boolean afectacionNuevo) {
        this.afectacionNuevo = afectacionNuevo;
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
        if (!(object instanceof SimValoracionBienio)) {
            return false;
        }
        SimValoracionBienio other = (SimValoracionBienio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SimValoracionBienio[ id=" + id + " ]";
    }

}
