/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modulo.catastro.models.session;

import java.io.Serializable;
import java.util.Date;

/**
 * @author ricar
 */
public class UsuarioVerificacion implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private UsuarioInicioSesion usuario;
    private Long codigoVerificacion;
    private Date fecha;
    private Boolean estado;

    private String codigoError;
    private String mensaje;

    public UsuarioVerificacion() {
    }

    public UsuarioVerificacion(UsuarioInicioSesion usuario, Long codigoVerificacion, Boolean estado) {
        this.usuario = usuario;
        this.codigoVerificacion = codigoVerificacion;
        this.estado = estado;
    }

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

    public UsuarioInicioSesion getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioInicioSesion usuario) {
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCodigoVerificacion() {
        return codigoVerificacion;
    }

    public void setCodigoVerificacion(Long codigoVerificacion) {
        this.codigoVerificacion = codigoVerificacion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "UsuarioVerificacion{" + "id=" + id + ", codigoVerificacion=" + codigoVerificacion + ", fecha=" + fecha + ", estado=" + estado + '}';
    }

}
