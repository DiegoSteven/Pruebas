package org.ibarra.catastro.dto.documental;

import java.util.Date;

public class HistoricoOrigamigt {

    public String _id;
    private Long referenciaId;
    private Object object;
    private String clazz;
    private Date fechaRegistro;
    private String tipo;
    private String tiempoEjecucion;
    private UsuarioDocs usuario;

    public HistoricoOrigamigt() {
    }

    public HistoricoOrigamigt(String _id) {
        this._id = _id;
    }

    public HistoricoOrigamigt(Long referenciaId, Object object, String clazz, Date fechaRegistro, String tipo, UsuarioDocs usuario) {
        this.referenciaId = referenciaId;
        this.object = object;
        this.clazz = clazz;
        this.fechaRegistro = fechaRegistro;
        this.tipo = tipo;
        this.usuario = usuario;
    }

    public HistoricoOrigamigt(Long referenciaId, String tipo) {
        this.referenciaId = referenciaId;
        this.tipo = tipo;
    }

    public HistoricoOrigamigt(Long referenciaId, String clazz, String tipo) {
        this.referenciaId = referenciaId;
        this.clazz = clazz;
        this.tipo = tipo;
    }

    public HistoricoOrigamigt(Object object, String clazz, String tipo, UsuarioDocs usuario) {
        this.usuario = usuario;
        this.object = object;
        this.clazz = clazz;
        this.tipo = tipo;
    }

    public String getId() {
        return _id;
    }

    public void setId(String _id) {
        this._id = _id;
    }

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    public String getClazz() {
        return clazz;
    }

    public void setClazz(String clazz) {
        this.clazz = clazz;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public UsuarioDocs getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioDocs usuario) {
        this.usuario = usuario;
    }

    public Long getReferenciaId() {
        return referenciaId;
    }

    public void setReferenciaId(Long referenciaId) {
        this.referenciaId = referenciaId;
    }

    public String getTiempoEjecucion() {
        return tiempoEjecucion;
    }

    public void setTiempoEjecucion(String tiempoEjecucion) {
        this.tiempoEjecucion = tiempoEjecucion;
    }
}
