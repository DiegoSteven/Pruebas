/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.restful.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;

/**
 * Modelo de datos para el tipo de Identificaion para enpresas o personal
 * naturales.
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class TipoIdents implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id;
    private String descripcion;
    private String prefijo;

    /**
     *
     */
    public TipoIdents() {
    }

    /**
     *
     * @param id
     * @param descripcion
     * @param prefijo
     */
    public TipoIdents(Long id, String descripcion, String prefijo) {
        this.id = id;
        this.descripcion = descripcion;
        this.prefijo = prefijo;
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
    public String getDescripcion() {
        return descripcion;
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
    public String getPrefijo() {
        return prefijo;
    }

    /**
     *
     * @param prefijo
     */
    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

}
