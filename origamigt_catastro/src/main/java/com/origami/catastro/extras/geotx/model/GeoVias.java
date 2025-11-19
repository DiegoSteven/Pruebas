/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author PC
 */
public class GeoVias implements Serializable {

    private BigInteger gid;
    private String nombre;
    private String claveCata;

    /**
     *
     * @return
     */
    public BigInteger getGid() {
        return gid;
    }

    /**
     *
     * @param gid
     */
    public void setGid(BigInteger gid) {
        this.gid = gid;
    }

    /**
     *
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public String getClaveCata() {
        return claveCata;
    }

    /**
     *
     * @param claveCata
     */
    public void setClaveCata(String claveCata) {
        this.claveCata = claveCata;
    }

    @Override
    public String toString() {
        return "GeoVias{" + "gid=" + gid + ", nombre=" + nombre + ", claveCata=" + claveCata + '}';
    }

}
