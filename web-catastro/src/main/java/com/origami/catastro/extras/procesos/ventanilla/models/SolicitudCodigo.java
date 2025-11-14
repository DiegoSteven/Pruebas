package com.origami.catastro.extras.procesos.ventanilla.models;


import com.modulo.catastro.entities.view.SolicitudServicio;

import java.util.Date;

/**
 * @author asanc
 */
public class SolicitudCodigo {

    private Long id;
    private SolicitudServicio solicitud;
    private Integer referencia;
    private String tipo;
    private String codigo;
    private String documento;
    private String usuarioRegistro;
    private String usuarioModifica;
    private Date fechaRegistro;
    private Date fechaModifica;

    public SolicitudCodigo() {
    }

    public SolicitudCodigo(String documento) {
        this.documento = documento;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SolicitudServicio getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudServicio solicitud) {
        this.solicitud = solicitud;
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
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

    @Override
    public String toString() {
        return "SolicitudCodigo{"
                + "id=" + id
                + ", solicitud=" + solicitud
                + ", referencia=" + referencia
                + ", tipo='" + tipo + '\''
                + ", codigo='" + codigo + '\''
                + ", documento='" + documento + '\''
                + ", usuarioRegistro='" + usuarioRegistro + '\''
                + ", usuarioModifica='" + usuarioModifica + '\''
                + ", fechaRegistro=" + fechaRegistro
                + ", fechaModifica=" + fechaModifica
                + '}';
    }
}

