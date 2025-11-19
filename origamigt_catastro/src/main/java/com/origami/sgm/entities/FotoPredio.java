/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/**
 *
 * @author AngelNavarro
 */



public class FotoPredio implements Serializable {

    
    
    

    private Long id;

    

    private Long fileOid;

    

    private BigInteger idquilinino;

    

    private String nombre;


    private String contentType;


    private String descripcion;

    

    private Boolean sisEnabled;


    private Long codPredio;


    private Long idPredio;

    private Long bloque;
    

    private CatPredioEdificacion edificacion;

    /**
     *
     */
    public FotoPredio() {
    }

    /**
     *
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
     *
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
     *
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
     *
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
     *
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public Long getFileOid() {
        return fileOid;
    }

    /**
     *
     * @param fileOid
     */
    public void setFileOid(Long fileOid) {
        this.fileOid = fileOid;
    }

    /**
     *
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public String getContentType() {
        return contentType;
    }

    /**
     *
     * @param contentType
     */
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    /**
     *
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     *
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     *
     * @return
     */
    public Boolean getSisEnabled() {
        return sisEnabled;
    }

    /**
     *
     * @param sisEnabled
     */
    public void setSisEnabled(Boolean sisEnabled) {
        this.sisEnabled = sisEnabled;
    }

    /**
     *
     * @return
     */
    public Long getCodPredio() {
        return codPredio;
    }

    /**
     *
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
     *
     * @return
     */
    public Long getIdPredio() {
        return idPredio;
    }

    /**
     *
     * @param idPredio
     */
    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    /**
     *
     * @return
     */
    public Long getBloque() {
        return bloque;
    }

    /**
     *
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
