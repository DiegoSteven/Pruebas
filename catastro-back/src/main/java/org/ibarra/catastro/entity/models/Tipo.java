/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.models;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author Angel Navarro
 * @date 20/07/2016
 */
public class Tipo implements Serializable {

    private Integer id;
    private BigInteger idb;
    private String descripcion;

    /**
     *
     * @param id
     * @param descripcion
     */
    public Tipo(Integer id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    /**
     *
     * @param idb
     * @param descripcion
     */
    public Tipo(BigInteger idb, String descripcion) {
        this.idb = idb;
        this.descripcion = descripcion;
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
     * @return
     */
    public String getDescripcion() {
        return descripcion;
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
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     *
     * @return
     */
    public BigInteger getIdb() {
        return idb;
    }

    /**
     *
     * @param idb
     */
    public void setIdb(BigInteger idb) {
        this.idb = idb;
    }

}
