/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.modulo.catastro.models.session.Persona;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author eduar
 */
public class NotificacionDoc implements Serializable {

    private Long id;
    private String contenido;
    private TipoDocumento tipoDocumento;
    private String numeroDocumento;
    private String estado;
    private String asunto;
    private String motivo;
    private String notas;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date fechaCreacion;
    private Long usuarioCreacion;
    private Integer prioridad;
    private Persona remitente;
    private String remitenteCargo;
    private String remitenteUnidad;
    private String remitenteCorreo;
    private Long unidadAdministrativa;
    private Long idServidor;
    private String archivo;
    //para trami
    private String tramite;
    private String tipo;
    private String usertask;//tarea donde se debe firmar el documento
    private String estadoFirma;// si es ESTADO_FIRMA_FINALIZADA el documento ha sido firmado
    private Map<String, Object> parametros;
    private Integer margenTop;
    private Integer margenLeft;
    private Integer margenRight;
    private Integer margenBottom;
    private double zoom;
    private String codigoVerificacion;

    private List<NotificacionDestinatarios> destinatariosPara;

    public NotificacionDoc() {
    }

    public NotificacionDoc(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Long getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(Long usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Integer getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Integer prioridad) {
        this.prioridad = prioridad;
    }

    public Persona getRemitente() {
        return remitente;
    }

    public void setRemitente(Persona remitente) {
        this.remitente = remitente;
    }

    public String getRemitenteCargo() {
        return remitenteCargo;
    }

    public void setRemitenteCargo(String remitenteCargo) {
        this.remitenteCargo = remitenteCargo;
    }

    public String getRemitenteUnidad() {
        return remitenteUnidad;
    }

    public void setRemitenteUnidad(String remitenteUnidad) {
        this.remitenteUnidad = remitenteUnidad;
    }

    public String getRemitenteCorreo() {
        return remitenteCorreo;
    }

    public void setRemitenteCorreo(String remitenteCorreo) {
        this.remitenteCorreo = remitenteCorreo;
    }

    public Long getUnidadAdministrativa() {
        return unidadAdministrativa;
    }

    public void setUnidadAdministrativa(Long unidadAdministrativa) {
        this.unidadAdministrativa = unidadAdministrativa;
    }

    public Long getIdServidor() {
        return idServidor;
    }

    public void setIdServidor(Long idServidor) {
        this.idServidor = idServidor;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public String getTramite() {
        return tramite;
    }

    public void setTramite(String tramite) {
        this.tramite = tramite;
    }

    public String getUsertask() {
        return usertask;
    }

    public void setUsertask(String usertask) {
        this.usertask = usertask;
    }

    public String getEstadoFirma() {
        return estadoFirma;
    }

    public void setEstadoFirma(String estadoFirma) {
        this.estadoFirma = estadoFirma;
    }

    public Map<String, Object> getParametros() {
        return parametros;
    }

    public void setParametros(Map<String, Object> parametros) {
        this.parametros = parametros;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getMargenTop() {
        return margenTop;
    }

    public void setMargenTop(Integer margenTop) {
        this.margenTop = margenTop;
    }

    public Integer getMargenLeft() {
        return margenLeft;
    }

    public void setMargenLeft(Integer margenLeft) {
        this.margenLeft = margenLeft;
    }

    public Integer getMargenRight() {
        return margenRight;
    }

    public void setMargenRight(Integer margenRight) {
        this.margenRight = margenRight;
    }

    public Integer getMargenBottom() {
        return margenBottom;
    }

    public void setMargenBottom(Integer margenBottom) {
        this.margenBottom = margenBottom;
    }

    public double getZoom() {
        return zoom;
    }

    public void setZoom(double zoom) {
        this.zoom = zoom;
    }

    public List<NotificacionDestinatarios> getDestinatariosPara() {
        return destinatariosPara;
    }

    public void setDestinatariosPara(List<NotificacionDestinatarios> destinatariosPara) {
        this.destinatariosPara = destinatariosPara;
    }

    public String getCodigoVerificacion() {
        return codigoVerificacion;
    }

    public void setCodigoVerificacion(String codigoVerificacion) {
        this.codigoVerificacion = codigoVerificacion;
    }

    @Override
    public String toString() {
        return "NotificacionDoc{" +
                "id=" + id +
                ", contenido='" + contenido + '\'' +
                ", tipoDocumento=" + tipoDocumento +
                ", numeroDocumento='" + numeroDocumento + '\'' +
                ", estado='" + estado + '\'' +
                ", asunto='" + asunto + '\'' +
                ", motivo='" + motivo + '\'' +
                ", notas='" + notas + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", usuarioCreacion=" + usuarioCreacion +
                ", prioridad=" + prioridad +
                ", remitente=" + remitente +
                ", remitenteCargo='" + remitenteCargo + '\'' +
                ", remitenteUnidad='" + remitenteUnidad + '\'' +
                ", remitenteCorreo='" + remitenteCorreo + '\'' +
                ", unidadAdministrativa=" + unidadAdministrativa +
                ", idServidor=" + idServidor +
                ", archivo='" + archivo + '\'' +
                ", tramite='" + tramite + '\'' +
                ", tipo='" + tipo + '\'' +
                ", usertask='" + usertask + '\'' +
                ", estadoFirma='" + estadoFirma + '\'' +
                ", parametros=" + parametros +
                ", margenTop=" + margenTop +
                ", margenLeft=" + margenLeft +
                ", margenRight=" + margenRight +
                ", margenBottom=" + margenBottom +
                ", zoom=" + zoom +
                ", destinatariosPara=" + destinatariosPara +
                '}';
    }

}
