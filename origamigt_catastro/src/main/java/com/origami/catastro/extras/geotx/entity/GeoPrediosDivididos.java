/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.entity;

import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.SequenceGenerator;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * Entiti que permite almacenar los datos necesarios de los nuevos poligonos
 * creados a pertir de un fracionamiento o afectacion.
 *
 * @author Fernando
 *
 */



public class GeoPrediosDivididos implements Serializable, Comparable {

    private static final long serialVersionUID = 1L;

    
    
    
    private Long id;

    
    private Short numeracion;

    
    private BigDecimal area;

    
    private Integer gid;

    
    
    private GeoProcesoDivision procesoDiv;

    
    private String codigoNuevo;

    
    private BigInteger numPredio;

//    
    
    private Long predio;

    
    private PredioAllService poly;

    /**
     *
     */
    public GeoPrediosDivididos() {
        super();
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
    public Short getNumeracion() {
        return numeracion;
    }

    /**
     *
     * @param numeracion
     */
    public void setNumeracion(Short numeracion) {
        this.numeracion = numeracion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getArea() {
        return area;
    }

    /**
     *
     * @param area
     */
    public void setArea(BigDecimal area) {
        this.area = area;
    }

    /**
     *
     * @return
     */
    public Integer getGid() {
        return gid;
    }

    /**
     *
     * @param gid
     */
    public void setGid(Integer gid) {
        this.gid = gid;
    }

    /**
     *
     * @return
     */
    public GeoProcesoDivision getProcesoDiv() {
        return procesoDiv;
    }

    /**
     *
     * @param procesoDiv
     */
    public void setProcesoDiv(GeoProcesoDivision procesoDiv) {
        this.procesoDiv = procesoDiv;
    }

    /**
     *
     * @return
     */
    public String getCodigoNuevo() {
        return codigoNuevo;
    }

    /**
     *
     * @param codigoNuevo
     */
    public void setCodigoNuevo(String codigoNuevo) {
        this.codigoNuevo = codigoNuevo;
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
    public Long getPredio() {
        return predio;
    }

    /**
     *
     * @param predio
     */
    public void setPredio(Long predio) {
        this.predio = predio;
    }

    @Override
    public int compareTo(Object o) {
        Short compareNumeracion = ((GeoPrediosDivididos) o).getNumeracion();
        return this.numeracion - compareNumeracion;

    }

    @Override
    public String toString() {
        return "GeoPrediosDivididos{" + "id=" + id + ", numeracion=" + numeracion + ", gid=" + gid + ", codigoNuevo=" + codigoNuevo + ", numPredio=" + numPredio + '}';
    }

    public PredioAllService getPoly() {
        return poly;
    }

    public void setPoly(PredioAllService poly) {
        this.poly = poly;
    }

}
