/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 *
 * @author Origami
 */


public class CemFoto implements Serializable {





    private Long id;

    private String contentType;

    private String descripcion;


    private Long fileOid;
    
    
    private CemInventario cementerio;


    private String nombre;


    private Boolean estado;

    
    private Date fechaCarga;

    private String usuarioCarga;

    
    private String url;

    public CemFoto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getFileOid() {
        return fileOid;
    }

    public void setFileOid(Long fileOid) {
        this.fileOid = fileOid;
    }

    public CemInventario getCementerio() {
        return cementerio;
    }

    public void setCementerio(CemInventario cementerio) {
        this.cementerio = cementerio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Date getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(Date fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public String getUsuarioCarga() {
        return usuarioCarga;
    }

    public void setUsuarioCarga(String usuarioCarga) {
        this.usuarioCarga = usuarioCarga;
    }

    public String getUrl() {
        url = "/OmegaDownDocs?code=" + this.getFileOid().toString() + "&name="
                + this.getNombre() + "&content=" + this.getContentType();
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 71 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final CemFoto other = (CemFoto) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CemFoto{");
        sb.append("id=").append(id);
        sb.append(", contentType=").append(contentType);
        sb.append(", descripcion=").append(descripcion);
        sb.append(", fileOid=").append(fileOid);
        sb.append(", cementerio=").append(cementerio);
        sb.append(", nombre=").append(nombre);
        sb.append(", estado=").append(estado);
        sb.append(", fechaCarga=").append(fechaCarga);
        sb.append(", usuarioCarga=").append(usuarioCarga);
        sb.append('}');
        return sb.toString();
    }

}
