/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.common.models.commons;

import java.io.Serializable;

public class RespuestaWsBddimi implements Serializable {

    private String codigoError;
    private String mensaje;
    private Object data;

    // Getters y Setters
    public String getCodigoError() {
        return codigoError;
    }

    public void setCodigoError(String codigoError) {
        this.codigoError = codigoError;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "RespuestaWsBddimi{" + "codigoError=" + codigoError + ", mensaje=" + mensaje + ", data=" + data + '}';
    }

}
