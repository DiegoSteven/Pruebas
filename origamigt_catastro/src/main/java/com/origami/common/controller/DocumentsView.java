/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.controller;

import com.origami.app.config.CONFIG;
import com.origami.common.models.Documento;
import com.origami.common.service.interfaces.FileUploadDoc;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.ReflexionEntity;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ANGEL NAVARRO
 */
@Named
@ViewScoped
public class DocumentsView implements Serializable {

    @Inject
    private ServletSession ss;
    @Inject
    private FileUploadDoc uploadDoc;
    private List<Documento> files;

    /**
     * Busca los archivos asociados a esa entidad
     *
     * @param obj Entiti a buscar archivos
     * @return Listado de archivos asociados a la entidad
     */
    public List<Documento> files(Object obj) {
        if (obj == null) {
            return null;
        }
        Object id = ReflexionEntity.getIdFromEntity(obj);
        if (id == null) {
            return null;
        }
        files = uploadDoc.fileEntiti(obj);
        return files;
    }

    /**
     * Muestra el archivo en otra pestaña
     *
     * @param doc Archivo a visualizar
     */
    public void viewFile(Documento doc) {
        ss.addParametro("ContentType", doc.getExtension());
        ss.addParametro("oid", doc.getBlobData());
        ss.setNombreDocumento(doc.getArchivoNombre());
        JsfUtil.redirectNewTab(CONFIG.URL_APP + "FileDoc");
    }

    /**
     * Descarga el archivo
     *
     * @param doc Archivo a descargar
     */
    public void downloadFile(Documento doc) {
        ss.addParametro("ContentType", doc.getExtension());
        ss.addParametro("oid", doc.getBlobData());
        ss.addParametro("download", true);
        ss.setNombreDocumento(doc.getArchivoNombre());
        JsfUtil.redirectNewTab(CONFIG.URL_APP + "FileDoc");
    }

    /**
     * Elimina el archivo
     *
     * @param doc Archivo a eliminar
     */
    public void deleteFile(Documento doc) {
        try {
            this.uploadDoc.eliminar(doc);
            JsfUtil.addInformationMessage(doc.getArchivoNombre(), "Archivo eliminado correctamente");
        } catch (Exception e) {
            JsfUtil.addErrorMessage(doc.getArchivoNombre(), "Error el eliminar archivo.");
            Logger.getLogger(DocumentsView.class.getName()).log(Level.SEVERE, "deleteFile", e);
        }
    }

    /**
     * @param size
     * @return
     */
    public String getSize(Integer size) {
        if (size == null) {
            return "0";
        }
        try {
            return Utils.humanReadableByteCountSI(size);
        } catch (Exception e) {
            Logger.getLogger(DocumentsView.class.getName()).log(Level.SEVERE, "deleteFile", e);
        }
        return null;
    }

}
