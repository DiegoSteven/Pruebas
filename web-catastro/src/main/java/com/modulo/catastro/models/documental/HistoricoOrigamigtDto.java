package com.modulo.catastro.models.documental;

import com.google.gson.GsonBuilder;
import com.modulo.catastro.models.session.UsuarioDocs;

import java.util.Date;
import java.util.HashMap;

/**
 * @author Administrator
 */
public class HistoricoOrigamigtDto {

    public String _id;
    private Long referenciaId;
    private Object object;
    private String clazz;
    private Date fechaRegistro;
    private String tipo;
    private UsuarioDocs usuario;

    public HistoricoOrigamigtDto() {
    }

    public HistoricoOrigamigtDto(String _id) {
        this._id = _id;
    }

    public HistoricoOrigamigtDto(Object object, String clazz, String tipo, UsuarioDocs usuario) {
        this.usuario = usuario;
        this.object = object;
        this.clazz = clazz;
        this.tipo = tipo;
    }

    public HistoricoOrigamigtDto(Long referenciaId, Object object, String clazz, String tipo, UsuarioDocs usuario) {
        this.referenciaId = referenciaId;
        this.usuario = usuario;
        this.object = object;
        this.clazz = clazz;
        this.tipo = tipo;
    }

    public HistoricoOrigamigtDto(Long referenciaId, String clazz, String tipo) {
        this.referenciaId = referenciaId;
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

    public Long getReferenciaId() {
        return referenciaId;
    }

    public void setReferenciaId(Long referenciaId) {
        this.referenciaId = referenciaId;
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

    public String getObjectJs() {
        System.out.println("object " + (object instanceof HashMap));
        return new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create().toJson(object);
//        return new GsonBuilder().disableHtmlEscaping().create().fromJson(new StringReader(object.toString()), HashMap.class);
    }

}
