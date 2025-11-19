/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.censocat;

import com.origami.sgm.entities.FotoPredio;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import org.apache.commons.fileupload2.core.DiskFileItemFactory;

import java.math.BigInteger;

/**
 *
 * @author Fernando
 */
@Named
@RequestScoped
public class UploadFotoBean {

    private String predioUUID;
    private Long predioId;
    private Long ordenId;
    private Long fileId;
    private String nombre;
    private String descripcion;
    private String contentType;
    private Long idPredio;
    private Long bloque;

    private Long fotoPredioId;

    private DiskFileItemFactory factory;

    private BigInteger inquilino;

    @jakarta.inject.Inject
    private FotosService fotosService;

    /**
     *
     */
    public void saveFotoId() {
        fotoPredioId = fotosService.persistFoto(fileId, nombre, contentType, predioId);
    }

    /**
     *
     */
    public void saveFoto() {
        fotoPredioId = fotosService.persistFoto(fileId, nombre, contentType, predioId, idPredio, descripcion);
    }

    public void saveFotoInquilinato() {
        fotoPredioId = fotosService.persistFotoInquilinato(fileId, nombre, contentType, predioId, idPredio,inquilino);
    }

    /**
     *
     * @return
     */
    public FotoPredio saveFotoBloque() {
        return fotosService.persistFoto(fileId, nombre, contentType, predioId, idPredio, bloque);
    }

    /**
     *
     */
    public UploadFotoBean() {
    }

    /**
     *
     * @return
     */
    public Long getPredioId() {
        return predioId;
    }

    /**
     *
     * @param predioId
     */
    public void setPredioId(Long predioId) {
        this.predioId = predioId;
    }

    /**
     *
     * @return
     */
    public DiskFileItemFactory getFactory() {
        return factory;
    }

    /**
     *
     * @param factory
     */
    public void setFactory(DiskFileItemFactory factory) {
        this.factory = factory;
    }

    /**
     *
     * @return
     */
    public Long getFileId() {
        return fileId;
    }

    /**
     *
     * @param fileId
     */
    public void setFileId(Long fileId) {
        this.fileId = fileId;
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
    public Long getFotoPredioId() {
        return fotoPredioId;
    }

    /**
     *
     * @return
     */
    public String getPredioUUID() {
        return predioUUID;
    }

    /**
     *
     * @param predioUUID
     */
    public void setPredioUUID(String predioUUID) {
        this.predioUUID = predioUUID;
    }

    /**
     *
     * @return
     */
    public Long getOrdenId() {
        return ordenId;
    }

    /**
     *
     * @param ordenId
     */
    public void setOrdenId(Long ordenId) {
        this.ordenId = ordenId;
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

    public BigInteger getInquilino() {
        return inquilino;
    }

    public void setInquilino(BigInteger inquilino) {
        this.inquilino = inquilino;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFotoPredioId(Long fotoPredioId) {
        this.fotoPredioId = fotoPredioId;
    }
}
