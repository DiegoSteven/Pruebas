/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.procesos;

import com.origami.app.AppConfig;
import com.origami.common.lazy.LazyModelWS;
import com.origami.common.models.commons.Busqueda;
import com.origami.common.service.FirmaElectronicaService;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.common.util.Variables;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.catastro.extras.procesos.ventanilla.models.ArchivoDocs;
import com.origami.catastro.extras.procesos.ventanilla.models.CatalogoItem;
import com.origami.catastro.extras.procesos.ventanilla.models.FirmaDocumento;
import com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica;
import com.origami.catastro.extras.procesos.ventanilla.services.BpmnService;
import com.origami.catastro.extras.procesos.ventanilla.services.DocumentalService;
import org.primefaces.event.SelectEvent;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ORIGAMI
 */
@Named
@ViewScoped
public class FirmaDocumentoMB implements Serializable {

    @Inject
    private UserSession us;

    @Inject
    protected ServletSession ss;
    @Inject
    private DocumentalService documentalService;
    @Inject
    private BpmnService bpmnService;
    @Inject
    private  AppConfig appConfig;
    @Inject
    private FirmaElectronicaService firmaEService;

    private LazyModelWS<FirmaDocumento> lazy;
    private LazyModelWS<FirmaDocumento> lazyFirmados;
    private FirmaDocumento documentoFirmar;
    private FirmaElectronica firmaElectronica;

    @PostConstruct
    public void init() {
        Busqueda filterLazy = new Busqueda("FirmaDocumento");
        lazy = new LazyModelWS<>(FirmaDocumento[].class, filterLazy, us.getToken(), us.getName_user(), SisVars.wsAdministrativo);
        lazy.addOrder("id", "DESC");
        lazy.addFilter("estado.codigo", Variables.firmaEstadoPendiente);
        lazy.addFilter("servidor", us.getServidor().getId());
        lazy.addFilter("modulo", "NOTIFICACION");

        Busqueda filterLazy2 = new Busqueda("FirmaDocumento");
        lazyFirmados = new LazyModelWS<>(FirmaDocumento[].class, filterLazy2, us.getToken(), us.getName_user(), SisVars.wsAdministrativo);
        lazyFirmados.addOrder("id", "DESC");
        lazyFirmados.addFilter("estado.codigo", Variables.firmaEstadoFinalizada);
        lazyFirmados.addFilter("servidor", us.getServidor().getId());
        lazy.addFilter("modulo", "NOTIFICACION");
    }
    public void verDocumento(FirmaDocumento firmaDocumento) {
        firmaEService.visualizarDocumento(firmaDocumento.getDocumento(), firmaDocumento.getMotivo());
    }

    public void firmarDocumento(FirmaDocumento firmaDocumento) {
        try {
            ArchivoDocs docs = documentalService.consultarArchivo(new ArchivoDocs(firmaDocumento.getDocumento()));
            if (docs != null && Utils.isNotEmptyString(docs.getRuta())) {
                documentoFirmar = firmaDocumento;
                firmaElectronica = us.getFirmaElectronicaws();
                if (firmaElectronica != null) {
                    if (firmaDocumento.getTipo() == null) {
                        firmaDocumento.setTipo(new CatalogoItem());
                    }
                    if (!appConfig.isLocked(firmaDocumento.getTipo().getCodigo() + "_" + firmaDocumento.getReferencia(), us.getName_user(), firmaDocumento.getReferencia())) {
                        appConfig.lockObj(firmaDocumento.getTipo().getCodigo() + "_" + firmaDocumento.getReferencia(), us.getName_user(), firmaDocumento.getReferencia());

                        firmaElectronica.setMotivo(firmaDocumento.getMotivo());
                        firmaElectronica.setArchivoFirmar(docs.getRuta());
                        firmaElectronica.setMovimientoX(firmaDocumento.getMovimientoX());
                        firmaElectronica.setMovimientoY(firmaDocumento.getMovimientoY());
                        firmaElectronica.setPosicionX(firmaDocumento.getPosicionX() != null ? firmaDocumento.getPosicionX().toString() : null);
                        firmaElectronica.setPosicionY(firmaDocumento.getPosicionY() != null ? firmaDocumento.getPosicionY().toString() : null);

                        firmaElectronica.setUrlQr("");
                        ss.borrarDatos();
                        ss.borrarParametros();
                        ss.instanciarParametros();
                        ss.agregarParametro("firmaElectronica", firmaElectronica);
                        ss.agregarParametro("generaImagen", Boolean.FALSE);
                        ss.agregarParametro("palabraDesde", firmaDocumento.getPalabraDesde());
                        ss.agregarParametro("palabraHasta", firmaDocumento.getPalabraHasta());
                        JsfUtil.openDialogFrameCloseEscape("/resources/dialog/dlgFirmaElectronica.xhtml", "50%", "60%", false);

                    } else {
                        JsfUtil.messageError(null, "Este documento esta siendo firmado por otro usuario, intente en unos momentos porfavor ", "");
                    }
                } else {
                    JsfUtil.messageError(null, "No tiene cargada su firma electrónica en el sistema", "");
                }
            } else {
                JsfUtil.messageError(null, "Intente nuevamente", "");
            }
        } catch (Exception ex) {
            Logger.getLogger(FirmaDocumentoMB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void archivoFirmado(SelectEvent event) {
        firmaEService.archivoFirmado(event);
    }

    public LazyModelWS<FirmaDocumento> getLazy() {
        return lazy;
    }

    public void setLazy(LazyModelWS<FirmaDocumento> lazy) {
        this.lazy = lazy;
    }

    public LazyModelWS<FirmaDocumento> getLazyFirmados() {
        return lazyFirmados;
    }

    public void setLazyFirmados(LazyModelWS<FirmaDocumento> lazyFirmados) {
        this.lazyFirmados = lazyFirmados;
    }

}
