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
 * Mensajes enviados por WebService a la ventalla virtual.
 *
 * @author supergold
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class ExtLog implements Serializable {

    private static final long serialVersionUID = 1l;

    private Integer tipo;
    private String mensaje;
    private String detalle;

    /**
     *
     */
    public ExtLog() {
    }

    /**
     *
     * @param tipo
     * @param mensaje
     * @param detalle
     */
    public ExtLog(Integer tipo, String mensaje, String detalle) {
        this.tipo = tipo;
        this.mensaje = mensaje;
        this.detalle = detalle;
    }

    /**
     *
     * @return
     */
    public Integer getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    /**
     *
     * @return
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     *
     * @param mensaje
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    /**
     *
     * @return
     */
    public String getDetalle() {
        return detalle;
    }

    /**
     *
     * @param detalle
     */
    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

}
