/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;

import jakarta.persistence.*;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author Angel Navarro
 */
@Entity
@Table(name = "sim_valoracion_bienio_22_23", schema = "tablas_sim_val")

public class SimValoracionBienio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;
    @Column(name = "clave_cat")
    private String claveCat;
    @Column(name = "predialant")
    private String predialant;
    @Column(name = "tipo_predio")
    private String tipoPredio;
    @Column(name = "ficha_madre")
    private Boolean fichaMadre;
    @Column(name = "propiedad_horizontal")
    private Boolean propiedadHorizontal;

    @Column(name = "alicuota_terreno")
    private BigDecimal alicuotaTerreno;
    @Column(name = "area_solar")
    private BigDecimal areaSolar;
    @Column(name = "area_declarada_const")
    private BigDecimal areaDeclaradaConst;
    @Column(name = "avaluo_solar")
    private BigDecimal avaluoSolar;
    @Column(name = "avaluo_construccion")
    private BigDecimal avaluoConstruccion;
    @Column(name = "avaluo_obra_complement")
    private BigDecimal avaluoObraComplement;
    @Column(name = "avaluo_municipal")
    private BigDecimal avaluoMunicipal;
    @Column(name = "avaluo_solar_2022_2023")
    private BigDecimal avaluoSolarNuevo;
    @Column(name = "avaluo_construccion_2022_2023")
    private BigDecimal avaluoConstruccionNuevo;
    @Column(name = "avaluo_obra_complement_2022_2023")
    private BigDecimal avaluoObraComplementNuevo;
    @Column(name = "avaluo_municipal_2022_2023")
    private BigDecimal avaluoMunicipalNuevo;
    @Column(name = "valorado")
    private Integer valorado;
    @Column(name = "valor_m2_mnz")
    private BigDecimal valorM2Mnz;
    @Column(name = "valor_m2_mnz_2022_2023")
    private BigDecimal valorM2MnzNuevo;
    @Column(name = "eje_comercial")
    private Boolean ejeComercial;
    @Column(name = "eje_comercial_2022_2023")
    private Boolean ejeComercialNuevo;
    @Column(name = "afectacion")
    private Boolean afectacion;
    @Column(name = "afectacion_2022_2023")
    private Boolean afectacionNuevo;

    /**
     *
     */
    public SimValoracionBienio() {
    }

    /**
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
        if (!(object instanceof SimValoracionBienio other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "SimValoracionBienio[ id=" + id + " ]";
    }

}
