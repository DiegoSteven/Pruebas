/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.restful.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de datos con los tipo de tramites y listado de requisitos para iniciar
 * desde la ventanilla virtual.
 *
 * @author Joao Sanga
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class GeTipoTramiteModel implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Long id;
    private String descripcion;
    private String actkey;
    private List<GeRequisitosTramitesModel> requisitos;

    /**
     *
     */
    public GeTipoTramiteModel() {
        requisitos = new ArrayList<>();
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
    public String getActkey() {
        return actkey;
    }

    /**
     *
     * @param actkey
     */
    public void setActkey(String actkey) {
        this.actkey = actkey;
    }

    /**
     *
     * @return
     */
    public List<GeRequisitosTramitesModel> getRequisitos() {
        return requisitos;
    }

    /**
     *
     * @param requisitos
     */
    public void setRequisitos(List<GeRequisitosTramitesModel> requisitos) {
        this.requisitos = requisitos;
    }

}
