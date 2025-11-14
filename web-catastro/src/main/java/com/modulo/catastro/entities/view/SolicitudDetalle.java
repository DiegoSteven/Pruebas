package com.modulo.catastro.entities.view;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;


public class SolicitudDetalle implements Serializable {

    private Long id;
    private SolicitudServicio solicitud;
    private ServicioInformacionDto servicioInformacion;
    private SolicitudNotificacion solicitudNotificacion;
    private ServicioAdjunto anexo;
    private Long comunicacion;
    private Long operacion;
    private String descripcion;
    private String nombrearchivo;
    private Boolean rechazado;
    private String archivo;
    private String estado;
    private String usuarioRegistro;
    private String usuarioModifica;
    private Date fechaRegistro;
    private Date fechaModifica;
    private String tipo;
    private String formato;
    private Long solicitudId;
    private String codigoVerificacion;
    private byte[] adjunto;

    public SolicitudDetalle() {
    }

    public SolicitudDetalle(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ServicioInformacionDto getServicioInformacion() {
        return servicioInformacion;
    }

    public void setServicioInformacion(ServicioInformacionDto servicioInformacion) {
        this.servicioInformacion = servicioInformacion;
    }

    public SolicitudServicio getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudServicio solicitud) {
        this.solicitud = solicitud;
    }

    public Boolean getRechazado() {
        return rechazado;
    }

    public void setRechazado(Boolean rechazado) {
        this.rechazado = rechazado;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public String getUsuarioModifica() {
        return usuarioModifica;
    }

    public void setUsuarioModifica(String usuarioModifica) {
        this.usuarioModifica = usuarioModifica;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getFechaModifica() {
        return fechaModifica;
    }

    public void setFechaModifica(Date fechaModifica) {
        this.fechaModifica = fechaModifica;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public SolicitudNotificacion getSolicitudNotificacion() {
        return solicitudNotificacion;
    }

    public void setSolicitudNotificacion(SolicitudNotificacion solicitudNotificacion) {
        this.solicitudNotificacion = solicitudNotificacion;
    }

    public String getNombrearchivo() {
        return nombrearchivo;
    }

    public void setNombrearchivo(String nombrearchivo) {
        this.nombrearchivo = nombrearchivo;
    }

    public ServicioAdjunto getAnexo() {
        return anexo;
    }

    public void setAnexo(ServicioAdjunto anexo) {
        this.anexo = anexo;
    }

    public Long getComunicacion() {
        return comunicacion;
    }

    public void setComunicacion(Long comunicacion) {
        this.comunicacion = comunicacion;
    }

    public Long getOperacion() {
        return operacion;
    }

    public void setOperacion(Long operacion) {
        this.operacion = operacion;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getCodigoVerificacion() {
        return codigoVerificacion;
    }

    public void setCodigoVerificacion(String codigoVerificacion) {
        this.codigoVerificacion = codigoVerificacion;
    }

    public Long getSolicitudId() {
        return solicitudId;
    }

    public void setSolicitudId(Long solicitudId) {
        this.solicitudId = solicitudId;
    }

    public byte[] getAdjunto() {
        return adjunto;
    }

    public void setAdjunto(byte[] adjunto) {
        this.adjunto = adjunto;
    }

    @Override
    public String toString() {
        return "SolicitudDetalle{" +
                "id=" + id +
                ", solicitud=" + solicitud +
                ", servicioInformacion=" + servicioInformacion +
                ", solicitudNotificacion=" + solicitudNotificacion +
                ", anexo=" + anexo +
                ", comunicacion=" + comunicacion +
                ", operacion=" + operacion +
                ", descripcion='" + descripcion + '\'' +
                ", nombrearchivo='" + nombrearchivo + '\'' +
                ", rechazado=" + rechazado +
                ", archivo='" + archivo + '\'' +
                ", estado='" + estado + '\'' +
                ", usuarioRegistro='" + usuarioRegistro + '\'' +
                ", usuarioModifica='" + usuarioModifica + '\'' +
                ", fechaRegistro=" + fechaRegistro +
                ", fechaModifica=" + fechaModifica +
                ", tipo='" + tipo + '\'' +
                ", formato='" + formato + '\'' +
                ", solicitudId=" + solicitudId +
                ", codigoVerificacion='" + codigoVerificacion + '\'' +
                ", adjunto=" + Arrays.toString(adjunto) +
                '}';
    }
}
