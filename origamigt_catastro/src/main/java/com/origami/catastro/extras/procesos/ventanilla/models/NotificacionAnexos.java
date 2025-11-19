/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author eduar
 */
public class NotificacionAnexos implements Serializable {

    private Long id;
    private NotificacionDoc notificacion;
    private String nombreArchivo;
    private String codigo;
    private String referencia;
    private String observacion;
    private Boolean estado;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date fecha;

    public NotificacionAnexos() {
    }

    public NotificacionAnexos(Long id) {
        this.id = id;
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

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NotificacionAnexos{");
        sb.append("id=").append(id);
        sb.append(", notificacion=").append(notificacion);
        sb.append(", nombreArchivo=").append(nombreArchivo);
        sb.append(", codigo=").append(codigo);
        sb.append(", referencia=").append(referencia);
        sb.append(", observacion=").append(observacion);
        sb.append(", estado=").append(estado);
        sb.append(", fecha=").append(fecha);
        sb.append('}');
        return sb.toString();
    }

}
