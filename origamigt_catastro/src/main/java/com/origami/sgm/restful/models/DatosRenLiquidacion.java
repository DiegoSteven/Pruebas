/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.restful.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * Modelo de datos para le WebService para consultar informacion de deuda de
 * impuesto predial no usada en la version de ibarra.
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class DatosRenLiquidacion implements Serializable {

    private static final Long serialVersionUID = 1L;
    private Long id;
    private BigInteger numComprobante;
    private BigInteger numLiquidacion;
    private String idLiquidacion;
    private BigDecimal totalPago;
    private String usuarioIngreso;
    private String numReporte;
    private Date fechaIngreso;
    private String vendedor;
    private String codigoLocal;
    private BigDecimal costoAdq;
    private BigDecimal cuantia;
    private Date fechaContratoAnt;
    private Long predio;
    private String observacion;
    private Integer anio;
    private BigDecimal valorComercial;
    private BigDecimal valorCatastral;
    private BigDecimal valorHipoteca;
    private BigDecimal valorNominal;
    private BigDecimal valorMora;
    private BigDecimal totalAdicionales;
    private BigDecimal otros;
    private BigDecimal valorCompra;
    private BigDecimal valorVenta;
    private BigDecimal valorMejoras;
    private BigDecimal areaTotal;
    private BigDecimal patrimonio;
    private BigDecimal avaluoConstruccion;
    private BigDecimal avaluoSolar;
    private BigDecimal avaluoMunicipal;
    private BigDecimal valorCoactiva = new BigDecimal("0.00");
    private BigDecimal descuento = new BigDecimal("0.00");
    private BigDecimal recargo = new BigDecimal("0.00");
    private BigDecimal interes = new BigDecimal("0.00");
    private BigDecimal pagoFinal;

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
    public BigInteger getNumComprobante() {
        return numComprobante;
    }

    /**
     *
     * @param numComprobante
     */
    public void setNumComprobante(BigInteger numComprobante) {
        this.numComprobante = numComprobante;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumLiquidacion() {
        return numLiquidacion;
    }

    /**
     *
     * @param numLiquidacion
     */
    public void setNumLiquidacion(BigInteger numLiquidacion) {
        this.numLiquidacion = numLiquidacion;
    }

    /**
     *
     * @return
     */
    public String getIdLiquidacion() {
        return idLiquidacion;
    }

    /**
     *
     * @param idLiquidacion
     */
    public void setIdLiquidacion(String idLiquidacion) {
        this.idLiquidacion = idLiquidacion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getTotalPago() {
        return totalPago;
    }

    /**
     *
     * @param totalPago
     */
    public void setTotalPago(BigDecimal totalPago) {
        this.totalPago = totalPago;
    }

    /**
     *
     * @return
     */
    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    /**
     *
     * @param usuarioIngreso
     */
    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    /**
     *
     * @return
     */
    public String getNumReporte() {
        return numReporte;
    }

    /**
     *
     * @param numReporte
     */
    public void setNumReporte(String numReporte) {
        this.numReporte = numReporte;
    }

    /**
     *
     * @return
     */
    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     *
     * @param fechaIngreso
     */
    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     *
     * @return
     */
    public String getVendedor() {
        return vendedor;
    }

    /**
     *
     * @param vendedor
     */
    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }

    /**
     *
     * @return
     */
    public String getCodigoLocal() {
        return codigoLocal;
    }

    /**
     *
     * @param codigoLocal
     */
    public void setCodigoLocal(String codigoLocal) {
        this.codigoLocal = codigoLocal;
    }

    /**
     *
     * @return
     */
    public BigDecimal getCostoAdq() {
        return costoAdq;
    }

    /**
     *
     * @param costoAdq
     */
    public void setCostoAdq(BigDecimal costoAdq) {
        this.costoAdq = costoAdq;
    }

    /**
     *
     * @return
     */
    public BigDecimal getCuantia() {
        return cuantia;
    }

    /**
     *
     * @param cuantia
     */
    public void setCuantia(BigDecimal cuantia) {
        this.cuantia = cuantia;
    }

    /**
     *
     * @return
     */
    public Date getFechaContratoAnt() {
        return fechaContratoAnt;
    }

    /**
     *
     * @param fechaContratoAnt
     */
    public void setFechaContratoAnt(Date fechaContratoAnt) {
        this.fechaContratoAnt = fechaContratoAnt;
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

    /**
     *
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     *
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     *
     * @return
     */
    public Integer getAnio() {
        return anio;
    }

    /**
     *
     * @param anio
     */
    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorComercial() {
        return valorComercial;
    }

    /**
     *
     * @param valorComercial
     */
    public void setValorComercial(BigDecimal valorComercial) {
        this.valorComercial = valorComercial;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorCatastral() {
        return valorCatastral;
    }

    /**
     *
     * @param valorCatastral
     */
    public void setValorCatastral(BigDecimal valorCatastral) {
        this.valorCatastral = valorCatastral;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorHipoteca() {
        return valorHipoteca;
    }

    /**
     *
     * @param valorHipoteca
     */
    public void setValorHipoteca(BigDecimal valorHipoteca) {
        this.valorHipoteca = valorHipoteca;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorNominal() {
        return valorNominal;
    }

    /**
     *
     * @param valorNominal
     */
    public void setValorNominal(BigDecimal valorNominal) {
        this.valorNominal = valorNominal;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorMora() {
        return valorMora;
    }

    /**
     *
     * @param valorMora
     */
    public void setValorMora(BigDecimal valorMora) {
        this.valorMora = valorMora;
    }

    /**
     *
     * @return
     */
    public BigDecimal getTotalAdicionales() {
        return totalAdicionales;
    }

    /**
     *
     * @param totalAdicionales
     */
    public void setTotalAdicionales(BigDecimal totalAdicionales) {
        this.totalAdicionales = totalAdicionales;
    }

    /**
     *
     * @return
     */
    public BigDecimal getOtros() {
        return otros;
    }

    /**
     *
     * @param otros
     */
    public void setOtros(BigDecimal otros) {
        this.otros = otros;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorCompra() {
        return valorCompra;
    }

    /**
     *
     * @param valorCompra
     */
    public void setValorCompra(BigDecimal valorCompra) {
        this.valorCompra = valorCompra;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorVenta() {
        return valorVenta;
    }

    /**
     *
     * @param valorVenta
     */
    public void setValorVenta(BigDecimal valorVenta) {
        this.valorVenta = valorVenta;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorMejoras() {
        return valorMejoras;
    }

    /**
     *
     * @param valorMejoras
     */
    public void setValorMejoras(BigDecimal valorMejoras) {
        this.valorMejoras = valorMejoras;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaTotal() {
        return areaTotal;
    }

    /**
     *
     * @param areaTotal
     */
    public void setAreaTotal(BigDecimal areaTotal) {
        this.areaTotal = areaTotal;
    }

    /**
     *
     * @return
     */
    public BigDecimal getPatrimonio() {
        return patrimonio;
    }

    /**
     *
     * @param patrimonio
     */
    public void setPatrimonio(BigDecimal patrimonio) {
        this.patrimonio = patrimonio;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoConstruccion() {
        return avaluoConstruccion;
    }

    /**
     *
     * @param avaluoConstruccion
     */
    public void setAvaluoConstruccion(BigDecimal avaluoConstruccion) {
        this.avaluoConstruccion = avaluoConstruccion;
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
    public BigDecimal getValorCoactiva() {
        return valorCoactiva;
    }

    /**
     *
     * @param valorCoactiva
     */
    public void setValorCoactiva(BigDecimal valorCoactiva) {
        this.valorCoactiva = valorCoactiva;
    }

    /**
     *
     * @return
     */
    public BigDecimal getDescuento() {
        return descuento;
    }

    /**
     *
     * @param descuento
     */
    public void setDescuento(BigDecimal descuento) {
        this.descuento = descuento;
    }

    /**
     *
     * @return
     */
    public BigDecimal getRecargo() {
        return recargo;
    }

    /**
     *
     * @param recargo
     */
    public void setRecargo(BigDecimal recargo) {
        this.recargo = recargo;
    }

    /**
     *
     * @return
     */
    public BigDecimal getInteres() {
        return interes;
    }

    /**
     *
     * @param interes
     */
    public void setInteres(BigDecimal interes) {
        this.interes = interes;
    }

    /**
     *
     * @return
     */
    public BigDecimal getPagoFinal() {
        return pagoFinal;
    }

    /**
     *
     * @param pagoFinal
     */
    public void setPagoFinal(BigDecimal pagoFinal) {
        this.pagoFinal = pagoFinal;
    }

}
