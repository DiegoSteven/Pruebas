package com.origami.sgm.entities.view;

import com.origami.catastro.extras.procesos.ventanilla.models.CatalogoItem;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;

import java.util.Date;

public class SolicitudServicio {

    private Long id;
    private Long predio;
    private String tramite;
    private String asignados;
    private String asunto;
    private String descripcion;
    private String informe;
    private Boolean asignado;
    private Boolean finalizado;
    private Integer referencia;
    private String tipo;
    private String estado;
    private String usuarioRegistro;
    private String usuarioModifica;
    private Date fechaRegistro;
    private Date fechaModifica;
    private Long elaborado;
    private Long revisado;
    private Long aprobado;
    private String documento;
    private String respuesta;
    private String caracteristica;
    private String inspeccion;
    private String codigoVerificacion;
    private String comentario;
    private String codigoVerificacionAprobado;
    private Integer operacion;
    private String estadoPago;
    private String certificadoRpi;
    private String tipoApp;
    private Servicio servicio;
    private Long servicioId;

    private CatalogoItem motivoFinalizado;
    private Long solicitante;

    private Persona persona;
    private Long usuarioCreacion;

    public SolicitudServicio() {
    }

    public SolicitudServicio(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAsignados() {
        return asignados;
    }

    public void setAsignados(String asignados) {
        this.asignados = asignados;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getFinalizado() {
        return finalizado;
    }

    public void setFinalizado(Boolean finalizado) {
        this.finalizado = finalizado;
    }

    public String getInforme() {
        return informe;
    }

    public void setInforme(String informe) {
        this.informe = informe;
    }

    public Long getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Long solicitante) {
        this.solicitante = solicitante;
    }

    public Boolean getAsignado() {
        return asignado;
    }

    public void setAsignado(Boolean asignado) {
        this.asignado = asignado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Integer getReferencia() {
        return referencia;
    }

    public void setReferencia(Integer referencia) {
        this.referencia = referencia;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTramite() {
        return tramite;
    }

    public void setTramite(String tramite) {
        this.tramite = tramite;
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

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public Long getElaborado() {
        return elaborado;
    }

    public void setElaborado(Long elaborado) {
        this.elaborado = elaborado;
    }

    public Long getRevisado() {
        return revisado;
    }

    public void setRevisado(Long revisado) {
        this.revisado = revisado;
    }

    public Long getAprobado() {
        return aprobado;
    }

    public void setAprobado(Long aprobado) {
        this.aprobado = aprobado;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getRespuesta() {
        return respuesta;
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public String getCaracteristica() {
        return caracteristica;
    }

    public void setCaracteristica(String caracteristica) {
        this.caracteristica = caracteristica;
    }

    public String getInspeccion() {
        return inspeccion;
    }

    public void setInspeccion(String inspeccion) {
        this.inspeccion = inspeccion;
    }

    public String getCodigoVerificacion() {
        return codigoVerificacion;
    }

    public void setCodigoVerificacion(String codigoVerificacion) {
        this.codigoVerificacion = codigoVerificacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Long getPredio() {
        return predio;
    }

    public void setPredio(Long predio) {
        this.predio = predio;
    }

    public String getCodigoVerificacionAprobado() {
        return codigoVerificacionAprobado;
    }

    public void setCodigoVerificacionAprobado(String codigoVerificacionAprobado) {
        this.codigoVerificacionAprobado = codigoVerificacionAprobado;
    }

    public Integer getOperacion() {
        return operacion;
    }

    public void setOperacion(Integer operacion) {
        this.operacion = operacion;
    }

    public String getCertificadoRpi() {
        return certificadoRpi;
    }

    public void setCertificadoRpi(String certificadoRpi) {
        this.certificadoRpi = certificadoRpi;
    }

    public CatalogoItem getMotivoFinalizado() {
        return motivoFinalizado;
    }

    public void setMotivoFinalizado(CatalogoItem motivoFinalizado) {
        this.motivoFinalizado = motivoFinalizado;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

    public String getTipoApp() {
        return tipoApp;
    }

    public void setTipoApp(String tipoApp) {
        this.tipoApp = tipoApp;
    }

    @Override
    public String toString() {
        return "SolicitudServicio{" +
                "id=" + id +
                ", predio=" + predio +
                ", tramite='" + tramite + '\'' +
                ", asignados='" + asignados + '\'' +
                ", asunto='" + asunto + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", informe='" + informe + '\'' +
                ", asignado=" + asignado +
                ", finalizado=" + finalizado +
                ", referencia=" + referencia +
                ", tipo='" + tipo + '\'' +
                ", estado='" + estado + '\'' +
                ", usuarioRegistro='" + usuarioRegistro + '\'' +
                ", usuarioModifica='" + usuarioModifica + '\'' +
                ", fechaRegistro=" + fechaRegistro +
                ", fechaModifica=" + fechaModifica +
                ", elaborado=" + elaborado +
                ", revisado=" + revisado +
                ", aprobado=" + aprobado +
                ", documento='" + documento + '\'' +
                ", respuesta='" + respuesta + '\'' +
                ", caracteristica='" + caracteristica + '\'' +
                ", inspeccion='" + inspeccion + '\'' +
                ", codigoVerificacion='" + codigoVerificacion + '\'' +
                ", comentario='" + comentario + '\'' +
                ", codigoVerificacionAprobado='" + codigoVerificacionAprobado + '\'' +
                ", operacion=" + operacion +
                ", estadoPago='" + estadoPago + '\'' +
                ", certificadoRpi='" + certificadoRpi + '\'' +
                ", tipoApp='" + tipoApp + '\'' +
                ", servicio=" + servicio +
                ", motivoFinalizado=" + motivoFinalizado +
                ", solicitante=" + solicitante +
                ", persona=" + persona +
                '}';
    }
}
