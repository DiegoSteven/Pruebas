/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.service;

import com.origami.app.AppConfig;
import com.origami.app.config.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.managedbeans.DlgComunicacionMB;
import com.origami.catastro.extras.procesos.ventanilla.models.ArchivoDocs;
import com.origami.catastro.extras.procesos.ventanilla.models.FirmaDocumento;
import com.origami.catastro.extras.procesos.ventanilla.services.DocumentalService;
import com.origami.catastro.extras.procesos.ventanilla.services.FirmaDocumentoService;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.entities.FirmaElectronica;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;
import org.primefaces.event.SelectEvent;

import java.util.logging.Level;
import java.util.logging.Logger;

@Stateless
@jakarta.enterprise.context.Dependent
@TransactionAttribute(TransactionAttributeType.REQUIRED)
public class FirmaElectronicaService extends AbstractService<FirmaElectronica> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    

    @Inject
    private ServletSession ss;
    @Inject
    private FirmaDocumentoService firmaService;
    @Inject
    protected DocumentalService documentoService;
    @Inject
    private AppConfig appConfig;
    @Inject
    private UserSession session;
    private static final Logger LOGGER = Logger.getLogger(DlgComunicacionMB.class.getName());

    private com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica firmaElectronica;
    private FirmaDocumento documentoFirmar;

    /**
     *
     */
    public FirmaElectronicaService() {
        super(FirmaElectronica.class);
    }


    public void firmarDocumentoSinBloquear(FirmaDocumento firmaDocumento) {
        try {
            if (session.getFirmaElectronicaws() == null) {
                session.setFirmaElectronicaws(firmaService.obtenerFirma(session.getServidor().getId()));
            }
            ArchivoDocs docs = documentoService.consultarArchivo(new ArchivoDocs(firmaDocumento.getDocumento()));
            if (docs != null && Utils.isNotEmptyString(docs.getRuta())) {
                documentoFirmar = firmaDocumento;
                firmaElectronica = session.getFirmaElectronicaws();
                if (firmaElectronica != null) {
                    firmaElectronica.setMotivo(firmaDocumento.getMotivo());
                    firmaElectronica.setArchivoFirmar(docs.getRuta());
                    firmaElectronica.setMovimientoX(firmaDocumento.getMovimientoX());
                    firmaElectronica.setMovimientoY(firmaDocumento.getMovimientoY());
                    firmaElectronica.setPosicionX(firmaDocumento.getPosicionX() != null
                            ? firmaDocumento.getPosicionX().toString() : null);
                    firmaElectronica.setPosicionY(firmaDocumento.getPosicionY() != null
                            ? firmaDocumento.getPosicionY().toString() : null);

                    firmaElectronica.setUrlQr("");
                    ss.borrarDatos();
                    ss.borrarParametros();
                    ss.instanciarParametros();
                    ss.agregarParametro("firmaElectronica", firmaElectronica);
                    ss.agregarParametro("generaImagen", Boolean.FALSE);
                    ss.agregarParametro("palabraDesde", firmaDocumento.getPalabraDesde());
                    ss.agregarParametro("palabraHasta", firmaDocumento.getPalabraHasta());
                    JsfUtil.openDialogFrame("/resources/dialog/dlgFirmaElectronica.xhtml", "50%", "60%");
                } else {
                    JsfUtil.messageError(null, "No tiene cargada su firma electrónica en el sistema", "");
                }
            } else {
                JsfUtil.messageError(null, "Error de comunicación intente nuevamente.", "");
            }
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, null, ex);
        }
    }

    public void visualizarDocumento(String documento, String nombreDocumento) {
        if (Utils.isNotEmptyString(documento)) {
            ArchivoDocs docs = documentoService.consultarArchivo(new ArchivoDocs(documento));

            if (docs != null && Utils.isNotEmptyString(docs.getRuta())) {
                ss.borrarDatos();
                ss.setNombreDocumento(nombreDocumento);
                ss.setUrlWebService(Utils.getUrlDownloadFile(docs.getRuta()));
                JsfUtil.redirectNewTab(SisVars.urlbase + "ReporteWS");
            }
        } else {
            JsfUtil.addErrorMessage("Error", "No existe el documento.");
        }
    }

    public void archivoFirmado(SelectEvent event) {
        try {
            appConfig.unLock(documentoFirmar.getTipo().getCodigo() + "_" + documentoFirmar.getReferencia(), session.getName_user(), documentoFirmar.getReferencia());
            com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica fe = (com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica) event.getObject();
            if (fe != null) {
                String[] nombreArchivo = fe.getArchivoFirmado().split("_");
                String archivoDescarga = "";
                for (int i = 2; i < nombreArchivo.length; i++) {
                    archivoDescarga = archivoDescarga + " " + nombreArchivo[i];
                }

                String archivoDocs = documentoService.guardarGestorDocumental(documentoFirmar.getReferencia(), FirmaDocumento.class,
                        documentoFirmar.getMotivo(), documentoFirmar.getTipo().getCodigo(), fe.getArchivoFirmado(), null
                );

                if (Utils.isNotEmptyString(archivoDocs)) {
                    documentoFirmar.setDocumento(archivoDocs);
                    firmaService.actualizarFirmaDocumento(documentoFirmar);

                    ss.borrarDatos();
                    ss.setNombreDocumento(archivoDescarga);
                    ss.setUrlWebService(Utils.getUrlDownloadFile(fe.getArchivoFirmado()));
                    ss.setNombreDocumento(fe.getMotivo());
                    JsfUtil.redirectNewTab(SisVars.urlbase + "ReporteWS");
                } else {
                    JsfUtil.addErrorMessage("Error", "Intente nuevamente");
                }

            } else {
                JsfUtil.addErrorMessage("Error", "Error al firmar electrónicamente, intente nuevamente.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
