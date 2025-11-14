/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;


/**
 * @author Origami13
 */
@Embeddable
public class CiuRelacionesPK implements Serializable {

    @Column(name = "rlf_ciudadano", nullable = false, length = 13)
    private String rlfCiudadano;
    @Column(name = "rlf_ced_ruc", nullable = false, length = 13)
    private String rlfCedRuc;

    /**
     *
     */
    public CiuRelacionesPK() {
    }

    /**
     * @param rlfCiudadano
     * @param rlfCedRuc
     */
    public CiuRelacionesPK(String rlfCiudadano, String rlfCedRuc) {
        this.rlfCiudadano = rlfCiudadano;
        this.rlfCedRuc = rlfCedRuc;
    }

    /**
     * @return
     */
    public String getRlfCiudadano() {
        return rlfCiudadano;
    }

    /**
     * @param rlfCiudadano
     */
    public void setRlfCiudadano(String rlfCiudadano) {
        this.rlfCiudadano = rlfCiudadano;
    }

    /**
     * @return
     */
    public String getRlfCedRuc() {
        return rlfCedRuc;
    }

    /**
     * @param rlfCedRuc
     */
    public void setRlfCedRuc(String rlfCedRuc) {
        this.rlfCedRuc = rlfCedRuc;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (rlfCiudadano != null ? rlfCiudadano.hashCode() : 0);
        hash += (rlfCedRuc != null ? rlfCedRuc.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CiuRelacionesPK other)) {
            return false;
        }
        if ((this.rlfCiudadano == null && other.rlfCiudadano != null) || (this.rlfCiudadano != null && !this.rlfCiudadano.equals(other.rlfCiudadano))) {
            return false;
        }
        return (this.rlfCedRuc != null || other.rlfCedRuc == null) && (this.rlfCedRuc == null || this.rlfCedRuc.equals(other.rlfCedRuc));
    }

    @Override
    public String toString() {
        return "CiuRelacionesPK[ rlfCiudadano=" + rlfCiudadano + ", rlfCedRuc=" + rlfCedRuc + " ]";
    }

}
