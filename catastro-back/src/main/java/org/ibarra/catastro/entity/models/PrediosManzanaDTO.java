/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 *
 * @author OrigamiV2
 */
public class PrediosManzanaDTO implements Serializable {

    private Integer id;
    private Short parroquia = Short.valueOf("0");
    private Short mz = Short.valueOf("0");
    private Short solar = Short.valueOf("0");
    private Short zona = Short.valueOf("0");
    private Short sector = Short.valueOf("0");
    private BigInteger cantidadsolar;
    private Integer edad;

    /**
     *
     */
    public PrediosManzanaDTO() {
    }

    /**
     *
     * @return
     */
    public Integer getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public BigInteger getCantidadsolar() {
        return cantidadsolar;
    }

    /**
     *
     * @param cantidadsolar
     */
    public void setCantidadsolar(BigInteger cantidadsolar) {
        this.cantidadsolar = cantidadsolar;
    }

    /**
     *
     * @param CANTIDADSOLAR
     */
    public void setCANTIDADSOLAR(BigDecimal CANTIDADSOLAR) {
        this.setCantidadsolar(CANTIDADSOLAR.toBigIntegerExact());
    }

    /**
     *
     * @return
     */
    public Short getParroquia() {
        return parroquia;
    }

    /**
     *
     * @param parroquia
     */
    public void setParroquia(Short parroquia) {
        this.parroquia = parroquia;
    }

    /**
     *
     * @param PARROQUIA
     */
    public void setPARROQUIA(BigDecimal PARROQUIA) {
        this.setParroquia(PARROQUIA.shortValueExact());
    }

    /**
     *
     * @return
     */
    public Short getMz() {
        return mz;
    }

    /**
     *
     * @param mz
     */
    public void setMz(Short mz) {
        this.mz = mz;
    }

    /**
     *
     * @param MZ
     */
    public void setMZ(BigDecimal MZ) {
        this.setMz(MZ.shortValueExact());
    }

    /**
     *
     * @return
     */
    public Short getSolar() {
        return solar;
    }

    /**
     *
     * @param solar
     */
    public void setSolar(Short solar) {
        this.solar = solar;
    }

    /**
     *
     * @param SOLAR
     */
    public void setSOLAR(BigDecimal SOLAR) {
        this.setSolar(SOLAR.shortValueExact());
    }

    /**
     *
     * @return
     */
    public Short getZona() {
        return zona;
    }

    /**
     *
     * @param zona
     */
    public void setZona(Short zona) {
        this.zona = zona;
    }

    /**
     *
     * @param ZONA
     */
    public void setZONA(BigDecimal ZONA) {
        this.setZona(ZONA.shortValueExact());
    }

    /**
     *
     * @return
     */
    public Short getSector() {
        return sector;
    }

    /**
     *
     * @param sector
     */
    public void setSector(Short sector) {
        this.sector = sector;
    }

    /**
     *
     * @param SECTOR
     */
    public void setSECTOR(BigDecimal SECTOR) {
        this.setSector(SECTOR.shortValueExact());
    }

    /**
     *
     * @return
     */
    public Integer getEdad() {
        return edad;
    }

    /**
     *
     * @param edad
     */
    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    /**
     *
     * @param EDAD
     */
    public void setEDAD(BigDecimal EDAD) {
        this.setEdad(EDAD.intValue());
    }

    @Override
    public String toString() {
        return "PrediosManzanaDTO{" + "parroquia=" + parroquia + ", zona=" + zona + ", sector=" + sector + ", mz=" + mz + ", solar=" + solar + ", cantidadSolar=" + cantidadsolar + '}';
    }

}
