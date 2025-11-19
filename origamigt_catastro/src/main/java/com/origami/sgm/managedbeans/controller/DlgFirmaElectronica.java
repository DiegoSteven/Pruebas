/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.controller;

import com.google.gson.Gson;
import com.origami.common.service.FirmaElectronicaService;
import com.origami.common.service.interfaces.RestService;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.models.Imagenes;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica;
import com.origami.catastro.extras.procesos.ventanilla.services.FirmaDocumentoService;
import org.primefaces.PrimeFaces;
import org.primefaces.extensions.event.ImageAreaSelectEvent;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author ORIGAMI1
 */
@Named
@ViewScoped
public class DlgFirmaElectronica implements Serializable {

    @Inject
    private UserSession us;
    @Inject
    private ServletSession ss;
    @Inject
    private FirmaDocumentoService firmaDocumentoService;
    @Inject
    private RestService service;

    private FirmaElectronica firmaElectronica;
    private String clave;
    // //SIRVE PARA CONDICIONAR SI YA LA CLAVE INGRESADA ESTA VALIDADA PARA QUE SE PROCEDA A MOSTRAR LAS URL DE LAS IMAGENES DEL PDF
    private Boolean generaImagen;
    private Boolean existenImagenes;
    private List<Imagenes> imagenesPdfs;
    private String palabraDesde; //FIRMA HACIA ABAJO
    private String palabraHasta; //FIRMA HACIA ARRIBA
    @Inject
    private FirmaElectronicaService firmaElectronicaService;

    @PostConstruct
    protected void initView() {
        generaImagen = Boolean.valueOf(ss.getParametros().get("generaImagen").toString());
        if (ss.tieneParametro("palabraDesde")) {
            if (!Objects.isNull(ss.getParametros().get("palabraDesde"))) {
                palabraDesde = ss.getParametros().get("palabraDesde").toString();
            }
        }
        if (ss.tieneParametro("palabraHasta")) {
            if (!Objects.isNull(ss.getParametros().get("palabraHasta"))) {
                palabraHasta = ss.getParametros().get("palabraHasta").toString();
            }
        }
        if (generaImagen == null) {
            generaImagen = Boolean.FALSE;
        }
        firmaElectronica = (FirmaElectronica) ss.getParametros().get("firmaElectronica");
        firmaElectronica.setUsuario(us.getUsuarioDocs());
        firmaElectronica.setPalabraDesde(null);
        firmaElectronica.setPalabraHasta(null);
        clave = "";
        imagenesPdfs = new ArrayList<>();
        existenImagenes = Boolean.FALSE;
    }

    public void validarFirmarDocumento() {
        if (validarFirma()) {
            firmaElectronica.setClave(clave);
            if (palabraDesde != null) {
                firmaElectronica.setPalabraDesde(palabraDesde);
            } else if (palabraHasta != null) {
                firmaElectronica.setPalabraHasta(palabraHasta);
            }
            firmaElectronica.setEsToken(Boolean.FALSE);
            System.out.println("firma electronica:" + new Gson().toJson(firmaElectronica));
            FirmaElectronica archivoGenerado = firmaDocumentoService.firmarElectronicamente(firmaElectronica);
            if (archivoGenerado != null) {
                JsfUtil.messageInfo(null, "Datos guardados con éxito", "");
            } else {
                JsfUtil.messageInfo(null, "No se pudo firmar el documento", "");
            }
            PrimeFaces.current().dialog().closeDynamic(archivoGenerado);
        }
    }

    /**
     * *
     * ESTE METODO SIRVE PARA VALIDAR LA FIRMA ELECTRONICA Y VER SI PROCEDE A
     * QUE SE GENEREN LAS URLS (IMAGENES) DEL PDF SUBIDO Y ASI PODER OBTENER LA
     * POSICION DONDE SERÁ FIRMADO EL PDF
     */
    public void validarFirmaImagenPDF() {
        if (validarFirma()) {
            imagenesPdfs = firmaDocumentoService.obtenerImagenesDesdePDF(firmaElectronica.getArchivoFirmar(), 1);
            if (Utils.isNotEmpty(imagenesPdfs)) {
                existenImagenes = Boolean.TRUE;
                System.out.println("existen imagenes:" + existenImagenes);
            }
        }
    }

    /**
     * Obtiene la posicion de la imagen en dond se necesita que la firma sea
     * puesta
     *
     * @param e
     */
    public void selectEndListener(ImageAreaSelectEvent e) {
        if (e.getWidth() == 150 && e.getHeight() == 50) {
            String pagina = e.getComponent().getClientId().replace("dtPdfs:", "").replace(":areaSelect", "");
            firmaElectronica.setClave(clave);
            firmaElectronica.setEsToken(Boolean.FALSE);
            firmaElectronica.setNumeroPagina(Integer.valueOf(pagina) + 1);
            firmaElectronica.setPosicionX("" + (e.getX1()));
            firmaElectronica.setPosicionY(((e.getImgHeight() - e.getY1())) + "");
            // firmaElectronica.setWidth(e.getImgWidth() + "");
            // firmaElectronica.setHeight(e.getImgHeight() + "");

            FirmaElectronica archivoGenerado = firmaDocumentoService.firmarElectronicamente(firmaElectronica);
            firmaElectronica.setClave(Utils.encriptaEnMD5(clave));//SE LA ENCRIPTA NUEVAMENTE
            PrimeFaces.current().dialog().closeDynamic(archivoGenerado);
        } else {
            JsfUtil.messageError(null, "Debe seleccionar el tamaño completo del rectángulo para la firma electrónica", "");
        }
    }
    private Boolean validarFirma() {
        try {
            if (!clave.isEmpty()) {
                if (us.getFirmaElectronicaws() != null) {
                    if (!us.getFirmaElectronicaws().getFirmaCaducada()) {
                        String archivo = us.getFirmaElectronicaws().getArchivo();
                        FirmaElectronica firmaValidada = firmaDocumentoService.validarFirmaElectronica(archivo, clave);
                        if (firmaValidada != null && firmaValidada.getUid() != null) {
                            return Boolean.TRUE;
                        } else {
                            JsfUtil.messageError(null, "Clave incorrecta intente nuevamente", "");
                            return Boolean.FALSE;
                        }
                    } else {
                        JsfUtil.messageError(null, "Su firma electrónica esta caducada", "");
                        return Boolean.FALSE;
                    }
                } else {
                    JsfUtil.messageError(null, "Suba su firma electrónica, primero", "");
                    return Boolean.FALSE;
                }
            } else {
                JsfUtil.messageError(null, "Ingrese su clave ", "");
                return Boolean.FALSE;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Boolean.FALSE;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public List<Imagenes> getImagenesPdfs() {
        return imagenesPdfs;
    }

    public void setImagenesPdfs(List<Imagenes> imagenesPdfs) {
        this.imagenesPdfs = imagenesPdfs;
    }

    public Boolean getExistenImagenes() {
        return existenImagenes;
    }

    public void setExistenImagenes(Boolean existenImagenes) {
        this.existenImagenes = existenImagenes;
    }

    public Boolean getGeneraImagen() {
        return generaImagen;
    }

    public void setGeneraImagen(Boolean generaImagen) {
        this.generaImagen = generaImagen;
    }

}
