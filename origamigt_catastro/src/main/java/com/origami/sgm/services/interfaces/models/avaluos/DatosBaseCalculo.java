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
 * Modelos de datos para almacenar los coeficientes para el calculo del avaluo
 * de un predio.
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class DatosBaseCalculo implements Serializable {

    private static final Long serialVersionUID = 1L;
    private BigInteger id;
    private BigInteger numpredio;
    private String clavecat;
    private BigDecimal areasolar;
    private BigDecimal frente1;
    private Integer servicios;
    private BigInteger subsector;
    private BigDecimal valorm2;
    private BigDecimal areaconstruccion;
    private BigDecimal avaluoedificacion;

    /**
     *
     */
    public DatosBaseCalculo() {
    }

    /**
     *
     * @return
     */
    public BigInteger getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(BigInteger id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumpredio() {
        return numpredio;
    }

    /**
     *
     * @param numpredio
     */
    public void setNumpredio(BigInteger numpredio) {
        this.numpredio = numpredio;
    }

    /**
     *
     * @return
     */
    public String getClavecat() {
        return clavecat;
    }

    /**
     *
     * @param clavecat
     */
    public void setClavecat(String clavecat) {
        this.clavecat = clavecat;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreasolar() {
        return areasolar;
    }

    /**
     *
     * @param areasolar
     */
    public void setAreasolar(BigDecimal areasolar) {
        this.areasolar = areasolar;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFrente1() {
        return frente1;
    }

    /**
     *
     * @param frente1
     */
    public void setFrente1(BigDecimal frente1) {
        this.frente1 = frente1;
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
    public BigDecimal getValorm2() {
        return valorm2;
    }

    /**
     *
     * @param valorm2
     */
    public void setValorm2(BigDecimal valorm2) {
        this.valorm2 = valorm2;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaconstruccion() {
        return areaconstruccion;
    }

    /**
     *
     * @param areaconstruccion
     */
    public void setAreaconstruccion(BigDecimal areaconstruccion) {
        this.areaconstruccion = areaconstruccion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoedificacion() {
        return avaluoedificacion;
    }

    /**
     *
     * @param avaluoedificacion
     */
    public void setAvaluoedificacion(BigDecimal avaluoedificacion) {
        this.avaluoedificacion = avaluoedificacion;
    }

}
