/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.censocat;

import com.origami.sgm.entities.GeDocumentos;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import org.apache.commons.fileupload2.core.DiskFileItemFactory;

import java.util.Date;

/**
 *
 * @author Xndy Sanchez
 */
@Named
@RequestScoped
public class UploadDocumento {

    private Date fechaCreacion;
    private String contentType;
    private Boolean estado = Boolean.TRUE;
    private Long raiz;
    private Long inquilino;
    private String nombre;
    private Long documentoId;
    private String identificacion;
    private String identDocum;

    private GeDocumentos documento;

    private DiskFileItemFactory factory;

    @jakarta.inject.Inject
    private DocumentoService documentoService;

    /**
     *
     * @return
     */
    public GeDocumentos saveDocumento() {
        return documento = documentoService.persistDocumento(this.fechaCreacion, this.contentType, this.raiz, this.nombre, this.identificacion, this.documentoId, this.identDocum);
    }

    public GeDocumentos saveDocumentoInquilinato() {
        return documento = documentoService.persistDocumento(this.fechaCreacion, this.contentType, this.raiz, this.nombre, this.identificacion, this.documentoId, this.identDocum, this.inquilino);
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
    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     *
     * @param fechaCreacion
     */
    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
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
    public Boolean getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public Long getRaiz() {
        return raiz;
    }

    /**
     *
     * @param raiz
     */
    public void setRaiz(Long raiz) {
        this.raiz = raiz;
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
    public Long getDocumentoId() {
        return documentoId;
    }

    /**
     *
     * @param documentoId
     */
    public void setDocumentoId(Long documentoId) {
        this.documentoId = documentoId;
    }

    /**
     *
     * @return
     */
    public DocumentoService getDocumentoService() {
        return documentoService;
    }

    /**
     *
     * @param documentoService
     */
    public void setDocumentoService(DocumentoService documentoService) {
        this.documentoService = documentoService;
    }

    /**
     *
     * @return
     */
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     *
     * @param identificacion
     */
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    /**
     *
     * @return
     */
    public GeDocumentos getDocumento() {
        return documento;
    }

    /**
     *
     * @param documento
     */
    public void setDocumento(GeDocumentos documento) {
        this.documento = documento;
    }

    public String getIdentDocum() {
        return identDocum;
    }

    public void setIdentDocum(String identDocum) {
        this.identDocum = identDocum;
    }

    public Long getInquilino() {
        return inquilino;
    }

    public void setInquilino(Long inquilino) {
        this.inquilino = inquilino;
    }

}
