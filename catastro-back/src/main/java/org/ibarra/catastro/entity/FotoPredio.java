/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "foto_predio", schema = EsquemaConfig.APP1)
@SequenceGenerator(name = "global_seq", sequenceName = EsquemaConfig.FLOW + ".global_seq", allocationSize = 1)
public class FotoPredio implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "global_seq")
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "file_oid", nullable = false)
    private Long fileOid;

    @Column(name = "idinquilino")
    private BigInteger idquilinino;

    @Column(name = "nombre", length = 255, nullable = false)
    private String nombre;

    @Column(name = "content_type", length = 255, nullable = true)
    private String contentType;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name = "sis_enabled", nullable = false)
    private Boolean sisEnabled;

    @Column(name = "cod_predio")
    private Long codPredio;

    @Column(name = "id_predio")
    private Long idPredio;
    @Column(name = "bloque")
    private Long bloque;
    @JoinColumn(name = "bloque", referencedColumnName = "id", insertable = false, updatable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredioEdificacion edificacion;

    /**
     *
     */
    public FotoPredio() {
    }

    /**
     * @param fileOid
     * @param nombre
     * @param contentType
     * @param descripcion
     * @param sisEnabled
     * @param codPredio
     */
    public FotoPredio(Long fileOid, String nombre, String contentType, String descripcion, Boolean sisEnabled, Long codPredio) {
        this.fileOid = fileOid;
        this.nombre = nombre;
        this.contentType = contentType;
        this.descripcion = descripcion;
        this.sisEnabled = sisEnabled;
        this.codPredio = codPredio;
    }

    /**
     * @param fileOid
     * @param nombre
     * @param contentType
     * @param descripcion
     * @param codPredio
     */
    public FotoPredio(Long fileOid, String nombre, String contentType, String descripcion, Long codPredio) {
        this.fileOid = fileOid;
        this.nombre = nombre;
        this.contentType = contentType;
        this.descripcion = descripcion;
        this.codPredio = codPredio;
    }

    /**
     * @param fileOid
     * @param nombre
     * @param contentType
     * @param descripcion
     * @param codPredio
     * @param idLong
     */
    public FotoPredio(Long fileOid, String nombre, String contentType, String descripcion, Long codPredio, Long idLong) {
        this.fileOid = fileOid;
        this.nombre = nombre;
        this.contentType = contentType;
        this.descripcion = descripcion;
        this.codPredio = codPredio;
        this.idPredio = idLong;
    }

    public FotoPredio(Long fileOid, String nombre, String contentType, String descripcion, Long codPredio, Long idLong, BigInteger inquilino) {
        this.fileOid = fileOid;
        this.nombre = nombre;
        this.contentType = contentType;
        this.descripcion = descripcion;
        this.codPredio = codPredio;
        this.idquilinino = inquilino;
    }

    /**
     * @param fileOid
     * @param nombre
     * @param contentType
     * @param descripcion
     * @param codPredio
     * @param idLong
     * @param bloque
     */
    public FotoPredio(Long fileOid, String nombre, String contentType, String descripcion, Long codPredio, Long idLong, Long bloque) {
        this.fileOid = fileOid;
        this.nombre = nombre;
        this.contentType = contentType;
        this.descripcion = descripcion;
        this.codPredio = codPredio;
        this.idPredio = idLong;
        this.bloque = bloque;
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public Long getFileOid() {
        return fileOid;
    }

    /**
     * @param fileOid
     */
    public void setFileOid(Long fileOid) {
        this.fileOid = fileOid;
    }

    /**
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public String getContentType() {
        return contentType;
    }

    /**
     * @param contentType
     */
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    /**
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return
     */
    public Boolean getSisEnabled() {
        return sisEnabled;
    }

    /**
     * @param sisEnabled
     */
    public void setSisEnabled(Boolean sisEnabled) {
        this.sisEnabled = sisEnabled;
    }

    /**
     * @return
     */
    public Long getCodPredio() {
        return codPredio;
    }

    /**
     * @param codPredio
     */
    public void setCodPredio(Long codPredio) {
        this.codPredio = codPredio;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 41 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final FotoPredio other = (FotoPredio) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    /**
     * @return
     */
    public Long getIdPredio() {
        return idPredio;
    }

    /**
     * @param idPredio
     */
    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    /**
     * @return
     */
    public Long getBloque() {
        return bloque;
    }

    /**
     * @param bloque
     */
    public void setBloque(Long bloque) {
        this.bloque = bloque;
    }

    public CatPredioEdificacion getEdificacion() {
        return edificacion;
    }

    public void setEdificacion(CatPredioEdificacion edificacion) {
        this.edificacion = edificacion;
    }

    public BigInteger getIdquilinino() {
        return idquilinino;
    }

    public void setIdquilinino(BigInteger idquilinino) {
        this.idquilinino = idquilinino;
    }

}
