/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.controller;

import com.origami.common.service.interfaces.RestService;
import com.origami.common.util.JsfUtil;
import com.origami.app.config.SisVars;
import com.origami.session.UserSession;
import com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica;
import com.origami.catastro.extras.procesos.ventanilla.services.FirmaDocumentoService;
import com.origami.entitymanager.Entitymanager;
import org.primefaces.event.FileUploadEvent;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Date;
import java.util.logging.Logger;

/**
 * @author Luis Pozo Gonzabay
 */
@Named
@ViewScoped
public class CuentaController implements Serializable {

    private static final Logger LOG = Logger.getLogger(CuentaController.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private UserSession us;
    @Inject
    private RestService service;
    @Inject
    private FirmaDocumentoService firmaDocumentoService;
    private FirmaElectronica firmaElectronica;
    private Boolean firmaValidada;
    private String claveFirma;

    @PostConstruct
    public void init() {
        claveFirma = "";
        firmaElectronica = us.getFirmaElectronicaws();
        if (firmaElectronica == null) {
            firmaElectronica = new FirmaElectronica();
        }
    }

    public void guardarActualizarFirmaElectronica() {
        try {
            if (firmaValidada) {
                firmaElectronica.setEstado(Boolean.TRUE);
                if (firmaElectronica.getId() == null) {
                    firmaElectronica.setClave(null);
                    firmaElectronica.setFechaCreacion(new Date());
                    firmaElectronica.setUsuario(us.getUsuarioDocs());
                    firmaElectronica = (FirmaElectronica) service.methodPOST(firmaElectronica, SisVars.wsDocs + "firmaElectronicas/guardar", FirmaElectronica.class);
                    if (firmaElectronica != null) {
                        us.setFirmaElectronicaws(firmaElectronica);
                        JsfUtil.messageInfo(null, "Datos actualizados correctamente", "");
                    } else {
                        JsfUtil.messageError(null, "Intente nuevamente", "");
                    }

                } else {
                    firmaElectronica = (FirmaElectronica) service.methodPUT(firmaElectronica, SisVars.wsDocs + "firmaElectronicas/actualizar", FirmaElectronica.class);
                    JsfUtil.messageInfo(null, "Datos actualizados correctamente", "");
                }

                firmaValidada = Boolean.FALSE;
            } else {
                JsfUtil.messageError(null, "Debe validar la firma para poder editarla", "");
            }
        } catch (Exception e) {
            JsfUtil.messageError(null, "Intente nuevamente", "");
        }
    }

    public void upload(FileUploadEvent file) {
        System.out.println("upload:");
        try {
            if (firmaElectronica == null) {
                firmaElectronica = new FirmaElectronica();
            }
            ByteArrayOutputStream byteArrayOutputStream;
            try ( // Obtiene el archivo cargado del evento
                  InputStream inputStream = file.getFile().getInputStream()) {
                byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int length;
                while ((length = inputStream.read(buffer)) != -1) {
                    byteArrayOutputStream.write(buffer, 0, length);
                }
                // Cierra el InputStream
            }
            firmaElectronica.setFileByte(byteArrayOutputStream.toByteArray());
            System.out.println("firma>>>>> " + firmaElectronica.getFileByte());
            firmaElectronica = firmaDocumentoService.uploadFirma(firmaElectronica);
            if (firmaElectronica != null) {
                System.out.println("firma name>>>>> " + firmaElectronica.getArchivo());
            }
        } catch (Exception e) {
            e.printStackTrace();
            JsfUtil.messageError(null, "Ocurrió un error al subir el archivo de la Firma Electrónica", "");
        }
    }

    public void validarFirmaElectronica() {
        System.out.println("validarFirmaElectronica");
        if (firmaElectronica.getArchivo() != null && claveFirma != null && !claveFirma.isEmpty()) {
            firmaElectronica.setClave(claveFirma);
            try {
                FirmaElectronica firmaElectronicaValidar = new FirmaElectronica();
                firmaElectronicaValidar.setArchivo(firmaElectronica.getArchivo());
                firmaElectronicaValidar.setClave(claveFirma);
                firmaElectronicaValidar = (FirmaElectronica) service.methodPOST(firmaElectronicaValidar, SisVars.wsFirmaEC + "firmaElectronica/validar", FirmaElectronica.class);
                if (firmaElectronicaValidar != null && firmaElectronicaValidar.getUid() != null) {
                    firmaValidada = Boolean.TRUE;
                    firmaElectronica.setUbicacion(SisVars.ubicacion);
                    firmaElectronica.setUid(firmaElectronicaValidar.getUid());
                    firmaElectronica.setEstadoFirma(firmaElectronicaValidar.getEstadoFirma());
                    firmaElectronica.setCn(firmaElectronicaValidar.getCn());
                    firmaElectronica.setEmision(firmaElectronicaValidar.getEmision());
                    firmaElectronica.setFechaEmision(firmaElectronicaValidar.getFechaEmision());
                    firmaElectronica.setFechaExpiracion(firmaElectronicaValidar.getFechaExpiracion());
                    firmaElectronica.setIsuser(firmaElectronicaValidar.getIsuser());
                    firmaElectronica.setTipoFirma("QR");
                    firmaElectronica.setFirmaCaducada(firmaElectronicaValidar.getFirmaCaducada());
                    firmaElectronica.setEstadofirmaCaducada(firmaElectronicaValidar.getEstadofirmaCaducada());
                    JsfUtil.messageInfo(null, "Firma electrónica validada", "");
                } else {
                    firmaValidada = Boolean.FALSE;
                    JsfUtil.messageError(null, "No se pudo validar su firma electrónica", "Intente nuevamente");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            JsfUtil.messageError(null, "Debe subir el archivo P12 y escribir su clave", "");
        }

    }

    public FirmaElectronica getFirmaElectronica() {
        return firmaElectronica;
    }

    public void setFirmaElectronica(FirmaElectronica firmaElectronica) {
        this.firmaElectronica = firmaElectronica;
    }

    public Boolean getFirmaValidada() {
        return firmaValidada;
    }

    public void setFirmaValidada(Boolean firmaValidada) {
        this.firmaValidada = firmaValidada;
    }

    public String getClaveFirma() {
        return claveFirma;
    }

    public void setClaveFirma(String claveFirma) {
        this.claveFirma = claveFirma;
    }

}
