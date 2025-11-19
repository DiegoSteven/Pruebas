/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * Modelo de datos para Ct_manzanas
 *
 * @author Angel Navarro
 */
public class CtManzanas implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer gid;
    private String mznCod;
    private String mznFte;
    private String txt;
    private String mznCodAnt;
    private BigDecimal mznArea;
    private Object geom;
    private BigDecimal mznPond;

    /**
     *
     */
    public CtManzanas() {
    }

    /**
     *
     * @param gid
     */
    public CtManzanas(Integer gid) {
        this.gid = gid;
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
    public String getMznCod() {
        return mznCod;
    }

    /**
     *
     * @param mznCod
     */
    public void setMznCod(String mznCod) {
        this.mznCod = mznCod;
    }

    /**
     *
     * @return
     */
    public String getMznFte() {
        return mznFte;
    }

    /**
     *
     * @param mznFte
     */
    public void setMznFte(String mznFte) {
        this.mznFte = mznFte;
    }

    /**
     *
     * @return
     */
    public String getTxt() {
        return txt;
    }

    /**
     *
     * @param txt
     */
    public void setTxt(String txt) {
        this.txt = txt;
    }

    /**
     *
     * @return
     */
    public String getMznCodAnt() {
        return mznCodAnt;
    }

    /**
     *
     * @param mznCodAnt
     */
    public void setMznCodAnt(String mznCodAnt) {
        this.mznCodAnt = mznCodAnt;
    }

    /**
     *
     * @return
     */
    public BigDecimal getMznArea() {
        return mznArea;
    }

    /**
     *
     * @param mznArea
     */
    public void setMznArea(BigDecimal mznArea) {
        this.mznArea = mznArea;
    }

    /**
     *
     * @return
     */
    public Object getGeom() {
        return geom;
    }

    /**
     *
     * @param geom
     */
    public void setGeom(Object geom) {
        this.geom = geom;
    }

    public BigDecimal getMznPond() {
        return mznPond;
    }

    public void setMznPond(BigDecimal mznPond) {
        this.mznPond = mznPond;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (gid != null ? gid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtManzanas)) {
            return false;
        }
        CtManzanas other = (CtManzanas) object;
        if ((this.gid == null && other.gid != null) || (this.gid != null && !this.gid.equals(other.gid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CtManzanas[ gid=" + gid + " ]";
    }

}
