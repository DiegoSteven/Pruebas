/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Angel Navarro
 */
public class CtSectoresValor implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer gid;
    private String nZona;
    private BigDecimal areaZona;
    private BigDecimal costoDeZ;
    private BigDecimal totalZona;
    private Object geom;

    /**
     *
     */
    public CtSectoresValor() {
    }

    /**
     *
     * @param gid
     */
    public CtSectoresValor(Integer gid) {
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
    public String getNZona() {
        return nZona;
    }

    /**
     *
     * @param nZona
     */
    public void setNZona(String nZona) {
        this.nZona = nZona;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaZona() {
        return areaZona;
    }

    /**
     *
     * @param areaZona
     */
    public void setAreaZona(BigDecimal areaZona) {
        this.areaZona = areaZona;
    }

    /**
     *
     * @return
     */
    public BigDecimal getCostoDeZ() {
        return costoDeZ;
    }

    /**
     *
     * @param costoDeZ
     */
    public void setCostoDeZ(BigDecimal costoDeZ) {
        this.costoDeZ = costoDeZ;
    }

    /**
     *
     * @return
     */
    public BigDecimal getTotalZona() {
        return totalZona;
    }

    /**
     *
     * @param totalZona
     */
    public void setTotalZona(BigDecimal totalZona) {
        this.totalZona = totalZona;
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

    public String getnZona() {
        return nZona;
    }

    public void setnZona(String nZona) {
        this.nZona = nZona;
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
        if (!(object instanceof CtSectoresValor)) {
            return false;
        }
        CtSectoresValor other = (CtSectoresValor) object;
        if ((this.gid == null && other.gid != null) || (this.gid != null && !this.gid.equals(other.gid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CtSectoresValor{" + "gid=" + gid + ", nZona=" + nZona + ", areaZona=" + areaZona + ", costoDeZ=" + costoDeZ + ", totalZona=" + totalZona + ", geom=" + geom + '}';
    }

}
