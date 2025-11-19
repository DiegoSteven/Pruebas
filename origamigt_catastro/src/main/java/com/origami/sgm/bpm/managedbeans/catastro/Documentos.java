/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.app.config.SisVars;
import com.origami.common.util.JsfUtil;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.entities.GeDocumentos;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Mariuly
 */
@Named
@ViewScoped
public class Documentos implements Serializable {

    /**
     *
     */
    public static final long serialVersionUID = 1l;
    @jakarta.inject.Inject
    private Entitymanager manager;

    @jakarta.inject.Inject
    private OmegaUploader servicesDoc;

    /**
     *
     */
    protected BaseLazyDataModel<GeDocumentos> documentos;

    /**
     *
     */
    protected GeDocumentos documento;

    /**
     *
     */
    @PostConstruct
    public void init() {
        try {
            documentos = new BaseLazyDataModel<GeDocumentos>(GeDocumentos.class, "fechaCreacion", "DESC");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param editar
     */
    public void editar(GeDocumentos editar) {
        try {
            this.documento = editar;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void nuevo() {
        documento = new GeDocumentos();
    }

    /**
     *
     */
    public void guardar() {
        try {
            if (documento.getId() == null) {
                documento.setFechaCreacion(new Date());
            } else {
                documento.setFechaCreacion(new Date());
            }
            this.manager.persist(documento);
        } catch (Exception e) {
        }

    }

    /**
     *
     * @param delete
     */
    public void eliminar(GeDocumentos delete) {
        try {
            this.manager.delete(delete);
            this.servicesDoc.deleteFile(delete.getTipoLegal().longValue());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<GeDocumentos> getDocumentos() {
        return documentos;
    }

    /**
     *
     * @param documentos
     */
    public void setDocumentos(BaseLazyDataModel<GeDocumentos> documentos) {
        this.documentos = documentos;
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

    /**
     *
     * @param url
     * @param type
     */
    public void descargarDocumento(String url, String type, String nombre) {
        if (url != null && url.trim().length() > 0) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "DescargarDocsRepositorio?idDoc=" + url + "&type=" + type + "&nm=" + nombre);
        }
    }

    /**
     *
     * @param url
     * @param type
     */
    public void showDocument1(String url, String type, String nombre) {
        if (url != null && url.trim().length() > 0) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "showDocuments?idDoc=" + url + "&type=" + type + "&type=" + type + "&nm=" + nombre);
        }
    }

    public void downloadDoc(Long oid, String contentType) {
        if (oid != null && contentType.trim().length() > 0) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "DescargarDocsRepositorio?idDoc=" + oid.toString() + "&type=" + contentType);
        }
    }

    public void showDocumento(Long oid, String contentType) {
        if (oid != null && contentType.trim().length() > 0) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "showDocuments?idDoc=" + oid.toString() + "&type=" + contentType);
        }
    }

}
