/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.catastro;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.GeDocumentos;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.FilesUtil;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.ejbs.censocat.DocumentoService;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FileUploadEvent;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Mantenimiento para las tablas de expropiacion
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class PredioUtilidadPublicaMb implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = -8711448364936567629L;

    private static final Logger LOG = Logger.getLogger(PredioUtilidadPublicaMb.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catastroServices;
    @Inject
    private UserSession userSession;
    @Inject
    protected ServletSession ss;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    @Inject
    protected OmegaUploader fserv;
    @Inject
    protected DocumentoService fotoBean;

    private Boolean ver = true;
    private BaseLazyDataModel<CatPredio> prediosUtilidadPublica;
    private BaseLazyDataModel<CatPredio> predios;
    private LazyModel<GeDocumentos> documentosLazy;
    private CatPredio predio;
    private String tipo = "DECLARACION UTILIDAD PUBLICA";
    private Boolean nuevo;
    private String jsAnterior;
    private List<Long> fileIds;
    private List<GeDocumentos> documentos;

    /**
     * Inicializa los Lazy para cada uno de los data table
     */
    @PostConstruct
    public void load() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                nuevo = false;
                prediosUtilidadPublica = new BaseLazyDataModel<>(CatPredio.class, "claveCat");
                prediosUtilidadPublica.addFilter("utilidadPublica", true);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    public void agregar(CatPredio dt) {
        try {
            if (dt == null) {
                nuevo = true;
                predios = new BaseLazyDataModel<>(CatPredio.class, "claveCat");
                predios.addFilter("utilidadPublica", false);
                predios.addFilter("estado", "A");
            } else {
                nuevo = false;
                if (dt.getUtilidadPublica() == null) {
                    dt.setUtilidadPublica(false);
                }
                predio = dt;

                documentosLazy = new LazyModel<>(GeDocumentos.class);
                documentosLazy.addFilter("raiz", BigInteger.valueOf(predio.getId()));
                documentosLazy.addFilter("identificacion", tipo);
                documentosLazy.addSorted("fechaCreacion", "ASC");
            }
            JsfUtil.executeJS("PF('dlgView').show()");
            JsfUtil.update("frmView");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Nuevo", e);
        }
    }

    public void eliminar(CatPredio dt) {
        this.predio = dt;
        com.origami.censocat.restful.JsonUtils jsonUtils = new com.origami.censocat.restful.JsonUtils();
        jsAnterior = jsonUtils.generarJson(predio);
        dt.setUtilidadPublica(false);
        boolean update = manager.update(dt);
        String js = jsonUtils.generarJson(predio);
        if (update) {
            catastroServices.guardarHistoricoPredio(predio.getNumPredio().longValue(), jsAnterior, js, this.userSession.getName_user(), tipo, tipo);
        }
        predio = null;
        predios = null;
        jsAnterior = null;
        JsfUtil.addInformationMessage("", "Predio fue actualizado exito, ya no es de utilidad publica");
    }

    public void handleFileUpload(FileUploadEvent event) {
        try {
            Long fileId = fserv.uploadFile( FilesUtil.copyFileServer1(event), event.getFile().getFileName(), event.getFile().getContentType());
            if (fileIds == null) {
                fileIds = new ArrayList<>();
            }
            fileIds.add(fileId);
            GeDocumentos documento = fotoBean.persistDocumento(new Date(), event.getFile().getContentType(), predio.getId(), event.getFile().getFileName(), tipo, fileId);
            if (documentos == null) {
                documentos = new ArrayList<>();
            }
            documentos.add(documento);
            System.out.println("Archivo guardado correctamente..." + event.getFile().getFileName() + " oid " + fileId);
            JsfUtil.addInformationMessage("Nota1", "Foto guardada satisfactoriamente");
        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void guardar() {
        try {
            if (predio == null) {
                JsfUtil.addErrorMessage("", "Debe seleccionar un predio");
                return;
            }
            if (Utils.isEmpty(fileIds) && Boolean.TRUE.equals(predio.getUtilidadPublica())) {
                JsfUtil.addErrorMessage("", "Debe por lo menos un archivo");
                return;
            }
            com.origami.censocat.restful.JsonUtils jsonUtils = new com.origami.censocat.restful.JsonUtils();
            String js = jsonUtils.generarJson(predio);
            boolean update = manager.update(predio);
            if (update) {
                JsfUtil.executeJS("PF('dlgView').hide()");
                JsfUtil.update("dtPredioUtilidadPub");
                catastroServices.guardarHistoricoPredio(predio.getNumPredio().longValue(), jsAnterior, js, this.userSession.getName_user(), tipo, tipo);

                predio = null;
                predios = null;
                jsAnterior = null;
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cancelar() {
        predio = null;
        predios = null;
        documentosLazy = null;
        if (Utils.isEmpty(documentos)) {
            boolean ok = fotoBean.eliminar(documentos);
        }
        JsfUtil.executeJS("PF('dlgView').hide()");
    }

    public void showDocument1(String url, String type, String nombre) {
        if (url != null && url.trim().length() > 0) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "showDocuments?idDoc=" + url + "&type=" + type + "&type=" + type + "&nm=" + nombre);
        }
    }

    /**
     * @return
     */
    public Boolean getVer() {
        return ver;
    }

    /**
     * @param ver
     */
    public void setVer(Boolean ver) {
        this.ver = ver;
    }

    public BaseLazyDataModel<CatPredio> getPrediosUtilidadPublica() {
        return prediosUtilidadPublica;
    }

    public void setPrediosUtilidadPublica(BaseLazyDataModel<CatPredio> prediosUtilidadPublica) {
        this.prediosUtilidadPublica = prediosUtilidadPublica;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
        com.origami.censocat.restful.JsonUtils jsonUtils = new com.origami.censocat.restful.JsonUtils();
        jsAnterior = jsonUtils.generarJson(predio);
    }

    public BaseLazyDataModel<CatPredio> getPredios() {
        return predios;
    }

    public void setPredios(BaseLazyDataModel<CatPredio> predios) {
        this.predios = predios;
    }

    public Boolean getNuevo() {
        return nuevo;
    }

    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    public List<GeDocumentos> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<GeDocumentos> documentos) {
        this.documentos = documentos;
    }

    public LazyModel<GeDocumentos> getDocumentosLazy() {
        return documentosLazy;
    }

    public void setDocumentosLazy(LazyModel<GeDocumentos> documentosLazy) {
        this.documentosLazy = documentosLazy;
    }
}
