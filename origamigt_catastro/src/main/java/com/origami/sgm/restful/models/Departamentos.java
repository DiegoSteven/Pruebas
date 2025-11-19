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
 * Modelo de datos con informacion del departamento al que pertenece un usuario
 * cuando se el modelos de datos Acceso.
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class Departamentos implements Serializable {

    private Long id;
    private String descripcion;
    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

}
