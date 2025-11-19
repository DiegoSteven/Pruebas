/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template files, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi;

import com.origami.common.util.FilesUtil;
import com.origami.common.util.JsfUtil;
import com.origami.app.config.SisVars;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import migrarprops.models.PredioClave;
import migrarprops.services.OmegaConfigs;
import migrarprops.subirFotos.MigrarFotos;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.file.UploadedFile;
//import org.primefaces.commons.file.UploadedFile;

/**
 * Controlador que permite subir las fotos por lotes
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class SubirFotos implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    /**
     *
     */
    private static final Logger LOG = Logger.getLogger(SubirFotos.class.getName());
    private List<PredioClave> prediosError;
    private Date nombreDirectorio;
    private String directorio;
    private String directorioAbsolute;
    private List<UploadedFile> files;
    private Integer count = 0;
    private Integer countUploads = 0;
    private Boolean subidos = false;

    @Inject
    private com.origami.sgm.services.ejbs.censocat.OmegaConfigs configsFotos;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        if (!JsfUtil.isAjaxRequest()) {
            this.prediosError = new ArrayList<>();
            this.directorio = "" + new Date().getTime();
        }
    }

    /**
     *
     */
    public void nuevasFotos() {
        this.prediosError = new ArrayList<>();
        this.directorio = "" + new Date().getTime();
        this.count = 0;
        this.countUploads = 0;
        this.subidos = false;
        this.directorioAbsolute = null;
    }

    /**
     *
     * @param event
     */
    public void handleFileUpload(FileUploadEvent event) {
        this.files = new ArrayList<>();
        this.files.add(event.getFile());
        this.uploadFotos();
        this.count++;
    }

    /**
     *
     */
    public void uploadFotos() {
        try {
            // long currentTimeMillis1 = System.currentTimeMillis();
            File copyFileServer = FilesUtil.copyFileServer1(this.files, this.directorio);
            // System.out.println("Ciclo de subida >> " + (System.currentTimeMillis() -
            // currentTimeMillis1));
            if (this.directorioAbsolute == null) {
                this.directorioAbsolute = copyFileServer.getAbsolutePath();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "subiendo Fotos.", e);
        }
    }

    /**
     *
     */
    public void uploadDataBase() {
        try {
            MigrarFotos mg = new MigrarFotos();
            OmegaConfigs config = new OmegaConfigs();
            // Configuraciones para base de fotos
            config.setDburl(this.configsFotos.getDburl());
            config.setDbuser(this.configsFotos.getDbuser());
            config.setDbpass(this.configsFotos.getDbpass());
            config.setTableName(this.configsFotos.getTableName());

            // Base predios
            config.setDbType("POSTGRES");
            config.setDburlTemp(SisVars.url);
            config.setDbuserTemp(SisVars.userName);
            config.setDbpassTemp(SisVars.password);
            config.setTableNameTemp("sgm_app.foto_predio");
            mg.setConfig(config);
            // SUBIMOS TODAS LAS FOTOS QUE ESTEN EN EL DIRECTORIO CREADO directorioAbsolute
            mg.upload(this.directorioAbsolute);
            // LISTADO DE FOTOS QUE NO FUERON SUBIDAS
            this.prediosError = mg.getWithoutpredio();
            // Obtenemos el numero que fueron subidas
            this.countUploads = mg.getCount();
            this.subidos = true;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "subiendo Fotos.", e);
        }
    }

    /**
     *
     * @return
     */
    public List<PredioClave> getPrediosError() {
        return this.prediosError;
    }

    /**
     *
     * @param prediosError
     */
    public void setPrediosError(List<PredioClave> prediosError) {
        this.prediosError = prediosError;
    }

    /**
     *
     * @return
     */
    public Date getNombreDirectorio() {
        return this.nombreDirectorio;
    }

    /**
     *
     * @param nombreDirectorio
     */
    public void setNombreDirectorio(Date nombreDirectorio) {
        this.nombreDirectorio = nombreDirectorio;
    }

    /**
     *
     * @return
     */
    public List<UploadedFile> getFiles() {
        return this.files;
    }

    /**
     *
     * @param files
     */
    public void setFiles(List<UploadedFile> files) {
        this.files = files;
    }

    /**
     *
     * @return
     */
    public String getDirectorioAbsolute() {
        return this.directorioAbsolute;
    }

    /**
     *
     * @param directorioAbsolute
     */
    public void setDirectorioAbsolute(String directorioAbsolute) {
        this.directorioAbsolute = directorioAbsolute;
    }

    /**
     *
     * @return
     */
    public Integer getCount() {
        return this.count;
    }

    /**
     *
     * @param count
     */
    public void setCount(Integer count) {
        this.count = count;
    }

    /**
     *
     * @return
     */
    public Integer getCountUploads() {
        return this.countUploads;
    }

    /**
     *
     * @param countUploads
     */
    public void setCountUploads(Integer countUploads) {
        this.countUploads = countUploads;
    }

    /**
     *
     * @return
     */
    public Boolean getSubidos() {
        return this.subidos;
    }

    /**
     *
     * @param subidos
     */
    public void setSubidos(Boolean subidos) {
        this.subidos = subidos;
    }

}
