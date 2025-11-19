/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.service.ordenes.model;

import java.io.Serializable;

/**
 *
 * @author Fernando
 */
public class ClaveLegacy implements Serializable {

    private Short zona;
    private Short sector;
    private Short mz;
    private Short solar;
    private Short div;

    /**
     *
     */
    public ClaveLegacy() {
    }

    /**
     *
     * @param zona
     * @param sector
     * @param mz
     * @param solar
     * @param div
     */
    public ClaveLegacy(Short zona, Short sector, Short mz, Short solar, Short div) {
        this.zona = zona;
        this.sector = sector;
        this.mz = mz;
        this.solar = solar;
        this.div = div;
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
     * @return
     */
    public Short getDiv() {
        return div;
    }

    /**
     *
     * @param div
     */
    public void setDiv(Short div) {
        this.div = div;
    }

}
