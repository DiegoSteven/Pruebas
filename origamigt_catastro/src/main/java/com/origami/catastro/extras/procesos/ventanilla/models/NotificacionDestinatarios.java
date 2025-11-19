/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.models;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author eduar
 */
public class NotificacionDestinatarios implements Serializable {

    private Long id;
    private NotificacionDoc notificacion;
    private Long persona;
    private Boolean estado;
    private String nombres;
    private String cedula;
    private String cargo;
    private String unidad;
    private String correo;
    private String tipoDestinatario;
    private Long idServidor;
    private Boolean leida;
    private String observacion;
    private String usuarioReasigna;
    private Date fechaReasigna;

    public NotificacionDestinatarios() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public NotificacionDoc getNotificacion() {
        return notificacion;
    }

    public void setNotificacion(NotificacionDoc notificacion) {
        this.notificacion = notificacion;
    }

    public Long getPersona() {
        return persona;
    }

    public void setPersona(Long persona) {
        this.persona = persona;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTipoDestinatario() {
        return tipoDestinatario;
    }

    public void setTipoDestinatario(String tipoDestinatario) {
        this.tipoDestinatario = tipoDestinatario;
    }

    public Long getIdServidor() {
        return idServidor;
    }

    public void setIdServidor(Long idServidor) {
        this.idServidor = idServidor;
    }

    public Boolean getLeida() {
        return leida;
    }

    public void setLeida(Boolean leida) {
        this.leida = leida;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Date getFechaReasigna() {
        return fechaReasigna;
    }

    public void setFechaReasigna(Date fechaReasigna) {
        this.fechaReasigna = fechaReasigna;
    }

    public String getUsuarioReasigna() {
        return usuarioReasigna;
    }

    public void setUsuarioReasigna(String usuarioReasigna) {
        this.usuarioReasigna = usuarioReasigna;
    }

    @Override
    public String toString() {
        return "NotificacionDestinatarios{" +
                "id=" + id +
                ", notificacion=" + notificacion +
                ", persona=" + persona +
                ", estado=" + estado +
                ", nombres='" + nombres + '\'' +
                ", cedula='" + cedula + '\'' +
                ", cargo='" + cargo + '\'' +
                ", unidad='" + unidad + '\'' +
                ", correo='" + correo + '\'' +
                ", tipoDestinatario='" + tipoDestinatario + '\'' +
                ", idServidor=" + idServidor +
                ", leida=" + leida +
                ", observacion='" + observacion + '\'' +
                ", usuarioReasigna='" + usuarioReasigna + '\'' +
                ", fechaReasigna=" + fechaReasigna +
                '}';
    }
}
