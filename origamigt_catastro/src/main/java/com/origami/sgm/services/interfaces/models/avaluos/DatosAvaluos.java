/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces.models.avaluos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * Modelos de datos para enviar informacion de avaluo de predios.
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class DatosAvaluos implements Serializable {

    private BigInteger version;
    private Long id;
    private Integer periodo;
    private BigInteger numPredio;
    private String claveCat;
    private Boolean matriz;
    private BigInteger numMatriz;
    private BigDecimal areaSolar;
    private BigDecimal areaTipo;
    private BigDecimal frente;
    private BigDecimal frenteTipo;
    private Integer servicios;
    private BigInteger subsector;
    private BigDecimal valorM2;
    private BigDecimal alfa;
    private BigDecimal beta;
    private BigDecimal y;
    private BigDecimal factorExp;
    private BigDecimal factorFrente;
    private BigDecimal factorGeometrico;
    private BigDecimal factorServicios;
    private BigDecimal factorCorrelacion;
    private BigDecimal alicuota;
    private BigDecimal avaluoSolar;
    private BigDecimal avaluoEdificacion;
    private BigDecimal avaluoMunicipal;
    private BigDecimal avaluoMunicipalMatriz;

    /**
     *
     */
    public DatosAvaluos() {
    }

    /**
     *
     * @return
     */
    public BigInteger getVersion() {
        return version;
    }

    /**
     *
     * @param version
     */
    public void setVersion(BigInteger version) {
        this.version = version;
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
    public Integer getPeriodo() {
        return periodo;
    }

    /**
     *
     * @param periodo
     */
    public void setPeriodo(Integer periodo) {
        this.periodo = periodo;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumPredio() {
        return numPredio;
    }

    /**
     *
     * @param numPredio
     */
    public void setNumPredio(BigInteger numPredio) {
        this.numPredio = numPredio;
    }

    /**
     *
     * @return
     */
    public String getClaveCat() {
        return claveCat;
    }

    /**
     *
     * @param claveCat
     */
    public void setClaveCat(String claveCat) {
        this.claveCat = claveCat;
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
    public BigInteger getNumMatriz() {
        return numMatriz;
    }

    /**
     *
     * @param numMatriz
     */
    public void setNumMatriz(BigInteger numMatriz) {
        this.numMatriz = numMatriz;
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
    public BigDecimal getAreaTipo() {
        return areaTipo;
    }

    /**
     *
     * @param areaTipo
     */
    public void setAreaTipo(BigDecimal areaTipo) {
        this.areaTipo = areaTipo;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFrente() {
        return frente;
    }

    /**
     *
     * @param frente
     */
    public void setFrente(BigDecimal frente) {
        this.frente = frente;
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
    public Integer getServicios() {
        return servicios;
    }

    /**
     *
     * @param servicios
     */
    public void setServicios(Integer servicios) {
        this.servicios = servicios;
    }

    /**
     *
     * @return
     */
    public BigInteger getSubsector() {
        return subsector;
    }

    /**
     *
     * @param subsector
     */
    public void setSubsector(BigInteger subsector) {
        this.subsector = subsector;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorM2() {
        return valorM2;
    }

    /**
     *
     * @param valorM2
     */
    public void setValorM2(BigDecimal valorM2) {
        this.valorM2 = valorM2;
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
    public BigDecimal getFactorExp() {
        return factorExp;
    }

    /**
     *
     * @param factorExp
     */
    public void setFactorExp(BigDecimal factorExp) {
        this.factorExp = factorExp;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactorFrente() {
        return factorFrente;
    }

    /**
     *
     * @param factorFrente
     */
    public void setFactorFrente(BigDecimal factorFrente) {
        this.factorFrente = factorFrente;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactorGeometrico() {
        return factorGeometrico;
    }

    /**
     *
     * @param factorGeometrico
     */
    public void setFactorGeometrico(BigDecimal factorGeometrico) {
        this.factorGeometrico = factorGeometrico;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactorServicios() {
        return factorServicios;
    }

    /**
     *
     * @param factorServicios
     */
    public void setFactorServicios(BigDecimal factorServicios) {
        this.factorServicios = factorServicios;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFactorCorrelacion() {
        return factorCorrelacion;
    }

    /**
     *
     * @param FactorCorrelacion
     */
    public void setFactorCorrelacion(BigDecimal FactorCorrelacion) {
        this.factorCorrelacion = FactorCorrelacion;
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

}
