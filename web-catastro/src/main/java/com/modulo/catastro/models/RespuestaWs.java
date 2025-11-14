/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modulo.catastro.models;

import com.modulo.catastro.entities.view.ServicioInformacionDto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author ORIGAMI
 */
public class RespuestaWs implements Serializable {

    private Long id;
    private Boolean estado;
    private String data;
    private String dataAux;
    private String mensaje;
    private String xError;
    private List result;
    private String codVerificacionComprobante;
    private String codVerificacionCertificadoNoAdeudar;


    private String referencia;
    private Date fechaRespuesta;
    private String ip;
    private List<ServicioInformacionDto> adjuntos;
    private String email;

    public RespuestaWs() {

    }

    public RespuestaWs(Long id) {
        this.id = id;
    }

    public RespuestaWs(String data) {
        this.data = data;
    }

    public RespuestaWs(Boolean estado, String data) {
        this.estado = estado;
        this.data = data;
    }

    public RespuestaWs(Boolean estado, String data, String mensaje) {
        this.data = data;
        this.estado = estado;
        this.mensaje = mensaje;
    }

    public RespuestaWs(Long id, String data) {
        this.id = id;
        this.data = data;
    }

    public RespuestaWs(Long id, String data, String mensaje) {
        this.id = id;
        this.data = data;
        this.mensaje = mensaje;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDataAux() {
        return dataAux;
    }

    public void setDataAux(String dataAux) {
        this.dataAux = dataAux;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public List getResult() {
        return result;
    }

    public void setResult(List result) {
        this.result = result;
    }

    public String getxError() {
        return xError;
    }

    public void setxError(String xError) {
        this.xError = xError;
    }

    public String getCodVerificacionComprobante() {
        return codVerificacionComprobante;
    }

    public void setCodVerificacionComprobante(String codVerificacionComprobante) {
        this.codVerificacionComprobante = codVerificacionComprobante;
    }

    public String getCodVerificacionCertificadoNoAdeudar() {
        return codVerificacionCertificadoNoAdeudar;
    }

    public void setCodVerificacionCertificadoNoAdeudar(String codVerificacionCertificadoNoAdeudar) {
        this.codVerificacionCertificadoNoAdeudar = codVerificacionCertificadoNoAdeudar;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public Date getFechaRespuesta() {
        return fechaRespuesta;
    }

    public void setFechaRespuesta(Date fechaRespuesta) {
        this.fechaRespuesta = fechaRespuesta;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public List<ServicioInformacionDto> getAdjuntos() {
        return adjuntos;
    }

    public void setAdjuntos(List<ServicioInformacionDto> adjuntos) {
        this.adjuntos = adjuntos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "RespuestaWs{" + "id=" + id + ", estado=" + estado + ", data=" + data + ", mensaje=" + mensaje + '}';
    }

}
