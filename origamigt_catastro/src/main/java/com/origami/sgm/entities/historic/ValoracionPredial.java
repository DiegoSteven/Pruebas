/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.historic;

import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.SequenceGenerator;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */



public class ValoracionPredial implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    
    private long numVersion;
    
    
    
    private int periodo;
    
    
    
    private long numPredio;
    
    private Long idPredio;
    
    
    private String claveMz;
    
    
    private String codigoCatastral;
    
    private Boolean matriz;
    
    private BigInteger numeroMatriz;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    
    private BigDecimal areaSolar;
    
    private BigDecimal areaConstruccion;
    
    private BigDecimal areaSolarTipo;
    
    private BigDecimal frenteSolar;
    
    private BigDecimal frenteSolarTipo;
    
    private Integer cantServicios;
    
    private Integer subsector;
    
    private BigDecimal valorM2Subsector;
    
    private BigDecimal alfa;
    
    private BigDecimal beta;
    
    private BigDecimal y;
    
    private BigDecimal factExt;
    
    private BigDecimal factFrente;
    
    private BigDecimal factGeometrico;
    
    private BigDecimal factServicio;
    
    private BigDecimal factCorrelacion;
    
    private BigDecimal bandaImpositiva;
    
    private BigDecimal ipAnt;
    
    private BigDecimal ipAct;
    
    private BigDecimal rmjAnt;
    
    private BigDecimal rmjAct;
    
    private BigDecimal sneAnt;
    
    private BigDecimal sneAct;
    
    private BigDecimal rbAnt;
    
    private BigDecimal rbAct;
    
    private BigDecimal emisionAnt;
    
    private BigDecimal emisionAct;
    
    private BigDecimal avsolAnt;
    
    private BigDecimal avedifAnt;
    
    private BigDecimal avmunAnt;
    
    private BigDecimal tasaMant;
    
    private BigDecimal alicuota;
    
    private BigDecimal avaluoSolar;
    
    private BigDecimal avaluoEdificacion;
    
    private BigDecimal avaluoMunicipal;
    
    private BigDecimal avaluoMunicipalMatriz;
    
    
    private Date fecCre;
    
    
    private String usrCre;
    
    private String contribuyente;
    
    private Long liquidacion;

    /**
     *
     */
    public ValoracionPredial() {
    }

    /**
     *
     * @param id
     */
    public ValoracionPredial(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param numVersion
     * @param periodo
     * @param numPredio
     */
    public ValoracionPredial(Long id, long numVersion, int periodo, long numPredio) {
        this.id = id;
        this.numVersion = numVersion;
        this.periodo = periodo;
        this.numPredio = numPredio;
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
    public long getNumVersion() {
        return numVersion;
    }

    /**
     *
     * @param numVersion
     */
    public void setNumVersion(long numVersion) {
        this.numVersion = numVersion;
    }

    /**
     *
     * @return
     */
    public int getPeriodo() {
        return periodo;
    }

    /**
     *
     * @param periodo
     */
    public void setPeriodo(int periodo) {
        this.periodo = periodo;
    }

    /**
     *
     * @return
     */
    public long getNumPredio() {
        return numPredio;
    }

    /**
     *
     * @param numPredio
     */
    public void setNumPredio(long numPredio) {
        this.numPredio = numPredio;
    }

    /**
     *
     * @return
     */
    public String getClaveMz() {
        return claveMz;
    }

    /**
     *
     * @param claveMz
     */
    public void setClaveMz(String claveMz) {
        this.claveMz = claveMz;
    }

    /**
     *
     * @return
     */
    public String getCodigoCatastral() {
        return codigoCatastral;
    }

    /**
     *
     * @param codigoCatastral
     */
    public void setCodigoCatastral(String codigoCatastral) {
        this.codigoCatastral = codigoCatastral;
    }

    /**
     *
     * @return
     */
    public Boolean getMatriz() {
        return matriz;
    }

    /**
     *
     * @param matriz
     */
    public void setMatriz(Boolean matriz) {
        this.matriz = matriz;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumeroMatriz() {
        return numeroMatriz;
    }

    /**
     *
     * @param numeroMatriz
     */
    public void setNumeroMatriz(BigInteger numeroMatriz) {
        this.numeroMatriz = numeroMatriz;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    /**
     *
     * @param areaSolar
     */
    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaConstruccion() {
        return areaConstruccion;
    }

    /**
     *
     * @param areaConstruccion
     */
    public void setAreaConstruccion(BigDecimal areaConstruccion) {
        this.areaConstruccion = areaConstruccion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaSolarTipo() {
        return areaSolarTipo;
    }

    /**
     *
     * @param areaSolarTipo
     */
    public void setAreaSolarTipo(BigDecimal areaSolarTipo) {
        this.areaSolarTipo = areaSolarTipo;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFrenteSolar() {
        return frenteSolar;
    }

    /**
     *
     * @param frenteSolar
     */
    public void setFrenteSolar(BigDecimal frenteSolar) {
        this.frenteSolar = frenteSolar;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFrenteSolarTipo() {
        return frenteSolarTipo;
    }

    /**
     *
     * @param frenteSolarTipo
     */
    public void setFrenteSolarTipo(BigDecimal frenteSolarTipo) {
        this.frenteSolarTipo = frenteSolarTipo;
    }

    /**
     *
     * @return
     */
    public Integer getCantServicios() {
        return cantServicios;
    }

    /**
     *
     * @param cantServicios
     */
    public void setCantServicios(Integer cantServicios) {
        this.cantServicios = cantServicios;
    }

    /**
     *
     * @return
     */
    public Integer getSubsector() {
        return subsector;
    }

    /**
     *
     * @param subsector
     */
    public void setSubsector(Integer subsector) {
        this.subsector = subsector;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorM2Subsector() {
        return valorM2Subsector;
    }

    /**
     *
     * @param valorM2Subsector
     */
    public void setValorM2Subsector(BigDecimal valorM2Subsector) {
        this.valorM2Subsector = valorM2Subsector;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAlfa() {
        return alfa;
    }

    /**
     *
     * @param alfa
     */
    public void setAlfa(BigDecimal alfa) {
        this.alfa = alfa;
    }

    /**
     *
     * @return
     */
    public BigDecimal getBeta() {
        return beta;
    }

    /**
     *
     * @param beta
     */
    public void setBeta(BigDecimal beta) {
        this.beta = beta;
    }

    /**
     *
     * @return
     */
    public BigDecimal getY() {
        return y;
    }

    /**
     *
     * @param y
     */
    public void setY(BigDecimal y) {
        this.y = y;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactExt() {
        return factExt;
    }

    /**
     *
     * @param factExt
     */
    public void setFactExt(BigDecimal factExt) {
        this.factExt = factExt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactFrente() {
        return factFrente;
    }

    /**
     *
     * @param factFrente
     */
    public void setFactFrente(BigDecimal factFrente) {
        this.factFrente = factFrente;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactGeometrico() {
        return factGeometrico;
    }

    /**
     *
     * @param factGeometrico
     */
    public void setFactGeometrico(BigDecimal factGeometrico) {
        this.factGeometrico = factGeometrico;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactServicio() {
        return factServicio;
    }

    /**
     *
     * @param factServicio
     */
    public void setFactServicio(BigDecimal factServicio) {
        this.factServicio = factServicio;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactCorrelacion() {
        return factCorrelacion;
    }

    /**
     *
     * @param factCorrelacion
     */
    public void setFactCorrelacion(BigDecimal factCorrelacion) {
        this.factCorrelacion = factCorrelacion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getBandaImpositiva() {
        return bandaImpositiva;
    }

    /**
     *
     * @param bandaImpositiva
     */
    public void setBandaImpositiva(BigDecimal bandaImpositiva) {
        this.bandaImpositiva = bandaImpositiva;
    }

    /**
     *
     * @return
     */
    public BigDecimal getIpAnt() {
        return ipAnt;
    }

    /**
     *
     * @param ipAnt
     */
    public void setIpAnt(BigDecimal ipAnt) {
        this.ipAnt = ipAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getIpAct() {
        return ipAct;
    }

    /**
     *
     * @param ipAct
     */
    public void setIpAct(BigDecimal ipAct) {
        this.ipAct = ipAct;
    }

    /**
     *
     * @return
     */
    public BigDecimal getRmjAnt() {
        return rmjAnt;
    }

    /**
     *
     * @param rmjAnt
     */
    public void setRmjAnt(BigDecimal rmjAnt) {
        this.rmjAnt = rmjAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getRmjAct() {
        return rmjAct;
    }

    /**
     *
     * @param rmjAct
     */
    public void setRmjAct(BigDecimal rmjAct) {
        this.rmjAct = rmjAct;
    }

    /**
     *
     * @return
     */
    public BigDecimal getSneAnt() {
        return sneAnt;
    }

    /**
     *
     * @param sneAnt
     */
    public void setSneAnt(BigDecimal sneAnt) {
        this.sneAnt = sneAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getSneAct() {
        return sneAct;
    }

    /**
     *
     * @param sneAct
     */
    public void setSneAct(BigDecimal sneAct) {
        this.sneAct = sneAct;
    }

    /**
     *
     * @return
     */
    public BigDecimal getRbAnt() {
        return rbAnt;
    }

    /**
     *
     * @param rbAnt
     */
    public void setRbAnt(BigDecimal rbAnt) {
        this.rbAnt = rbAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getRbAct() {
        return rbAct;
    }

    /**
     *
     * @param rbAct
     */
    public void setRbAct(BigDecimal rbAct) {
        this.rbAct = rbAct;
    }

    /**
     *
     * @return
     */
    public BigDecimal getEmisionAnt() {
        return emisionAnt;
    }

    /**
     *
     * @param emisionAnt
     */
    public void setEmisionAnt(BigDecimal emisionAnt) {
        this.emisionAnt = emisionAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getEmisionAct() {
        return emisionAct;
    }

    /**
     *
     * @param emisionAct
     */
    public void setEmisionAct(BigDecimal emisionAct) {
        this.emisionAct = emisionAct;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvsolAnt() {
        return avsolAnt;
    }

    /**
     *
     * @param avsolAnt
     */
    public void setAvsolAnt(BigDecimal avsolAnt) {
        this.avsolAnt = avsolAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvedifAnt() {
        return avedifAnt;
    }

    /**
     *
     * @param avedifAnt
     */
    public void setAvedifAnt(BigDecimal avedifAnt) {
        this.avedifAnt = avedifAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvmunAnt() {
        return avmunAnt;
    }

    /**
     *
     * @param avmunAnt
     */
    public void setAvmunAnt(BigDecimal avmunAnt) {
        this.avmunAnt = avmunAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getTasaMant() {
        return tasaMant;
    }

    /**
     *
     * @param tasaMant
     */
    public void setTasaMant(BigDecimal tasaMant) {
        this.tasaMant = tasaMant;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAlicuota() {
        return alicuota;
    }

    /**
     *
     * @param alicuota
     */
    public void setAlicuota(BigDecimal alicuota) {
        this.alicuota = alicuota;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoSolar() {
        return avaluoSolar;
    }

    /**
     *
     * @param avaluoSolar
     */
    public void setAvaluoSolar(BigDecimal avaluoSolar) {
        this.avaluoSolar = avaluoSolar;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoEdificacion() {
        return avaluoEdificacion;
    }

    /**
     *
     * @param avaluoEdificacion
     */
    public void setAvaluoEdificacion(BigDecimal avaluoEdificacion) {
        this.avaluoEdificacion = avaluoEdificacion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoMunicipal() {
        return avaluoMunicipal;
    }

    /**
     *
     * @param avaluoMunicipal
     */
    public void setAvaluoMunicipal(BigDecimal avaluoMunicipal) {
        this.avaluoMunicipal = avaluoMunicipal;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoMunicipalMatriz() {
        return avaluoMunicipalMatriz;
    }

    /**
     *
     * @param avaluoMunicipalMatriz
     */
    public void setAvaluoMunicipalMatriz(BigDecimal avaluoMunicipalMatriz) {
        this.avaluoMunicipalMatriz = avaluoMunicipalMatriz;
    }

    /**
     *
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     *
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     *
     * @return
     */
    public String getUsrCre() {
        return usrCre;
    }

    /**
     *
     * @param usrCre
     */
    public void setUsrCre(String usrCre) {
        this.usrCre = usrCre;
    }

    /**
     *
     * @return
     */
    public Long getIdPredio() {
        return idPredio;
    }

    /**
     *
     * @param idPredio
     */
    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    /**
     *
     * @return
     */
    public String getContribuyente() {
        return contribuyente;
    }

    /**
     *
     * @param contribuyente
     */
    public void setContribuyente(String contribuyente) {
        this.contribuyente = contribuyente;
    }

    /**
     *
     * @return
     */
    public Long getLiquidacion() {
        return liquidacion;
    }

    /**
     *
     * @param liquidacion
     */
    public void setLiquidacion(Long liquidacion) {
        this.liquidacion = liquidacion;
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
        if (!(object instanceof ValoracionPredial)) {
            return false;
        }
        ValoracionPredial other = (ValoracionPredial) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "" + id + "";
    }

}
