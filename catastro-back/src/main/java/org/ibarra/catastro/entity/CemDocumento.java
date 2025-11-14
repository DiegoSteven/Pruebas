/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * @author Origami
 */
@Entity
@Table(name = "cem_documento", schema = EsquemaConfig.APP1)
public class CemDocumento implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "descripcion", length = 500)
    private String descripcion = "Documento";
    @Column(name = "nombre", length = 255, nullable = false)
    private String nombre;
    @Column(name = "ruta_documento", length = 255, nullable = false)
    private String rutaDocumento;
    @Column(name = "file_oid", nullable = false)
    private Long fileOid;
    @Column(name = "content_type", length = 255, nullable = true)
    private String contentType;
    @Column(name = "estado", nullable = false)
    private Boolean estado;
    @Column(name = "fecha_carga")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCarga;
    @Column(name = "usuario_carga", length = 500)
    private String usuarioCarga;
    @JoinColumn(name = "cementerio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CemInventario cementerio;

    public CemDocumento() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRutaDocumento() {
        return rutaDocumento;
    }

    public void setRutaDocumento(String rutaDocumento) {
        this.rutaDocumento = rutaDocumento;
    }

    public Long getFileOid() {
        return fileOid;
    }

    public void setFileOid(Long fileOid) {
        this.fileOid = fileOid;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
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

    public CemInventario getCementerio() {
        return cementerio;
    }

    public void setCementerio(CemInventario cementerio) {
        this.cementerio = cementerio;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 17 * hash + Objects.hashCode(this.id);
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
        final CemDocumento other = (CemDocumento) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CemDocumento{");
        sb.append("id=").append(id);
        sb.append(", descripcion=").append(descripcion);
        sb.append(", nombre=").append(nombre);
        sb.append(", rutaDocumento=").append(rutaDocumento);
        sb.append(", fileOid=").append(fileOid);
        sb.append(", contentType=").append(contentType);
        sb.append(", estado=").append(estado);
        sb.append(", fechaCarga=").append(fechaCarga);
        sb.append(", usuarioCarga=").append(usuarioCarga);
        sb.append(", cementerio=").append(cementerio);
        sb.append('}');
        return sb.toString();
    }

}
