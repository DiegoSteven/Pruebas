package com.origami.catastro.extras.procesos.ventanilla.services;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.origami.common.models.commons.RespuestaWs;
import com.origami.common.service.interfaces.RestService;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.sgm.entities.models.Imagenes;
import com.origami.catastro.extras.procesos.ventanilla.models.FirmaDocumento;
import com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica;

import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

@Stateless
@Dependent
public class FirmaDocumentoService {
    @Inject
    private RestService service;

    public List<FirmaDocumento> consultarDocumentos(FirmaDocumento firmaDocumento) {
        try {
            RespuestaWs rw = (RespuestaWs) service.methodPOST(firmaDocumento, SisVars.wsBddimi + "firmaDocumento/consultarDocumentos", RespuestaWs.class);
            if (rw != null && !rw.getEstado()) {
                Type listType = new TypeToken<ArrayList<FirmaDocumento>>() {
                }.getType();
                GsonBuilder builder = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").disableHtmlEscaping();
                Gson gson = builder.create();
                System.out.println("Revisar si da error en FirmaDocumentoService.consultarDocumentos rw.getData()");
                List<FirmaDocumento> documentos = gson.fromJson(rw.getData().toString(), listType);
                return documentos;
            } else {
                return new ArrayList<>();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public RespuestaWs actualizarFirmaDocumento(FirmaDocumento firmaDocumento) {
        String modulo = firmaDocumento.getModulo();
        String urlBase;

        if (Utils.isNotEmptyString(modulo)) {
            switch (modulo) {
                case "BDDIMI":
                    urlBase = SisVars.wsBddimi;
                    break;
                case "VENTANILLA":
                    urlBase = SisVars.wsInterna;
                    break;
                case "NOTIFICACION":
                    urlBase = SisVars.wsNotificaciones;
                    break;
                case "COMPRAS_PUBLICAS":
                    urlBase = SisVars.wsComprasPublicas;
                    break;
                case "TALENTO_HUMANO":
                    urlBase = SisVars.wsTalentoHumano;
                    break;
                case "DOCUMENTAL":
                case "ADMINISTRATIVO":
                    urlBase = SisVars.wsAdministrativo;
                    break;
                default:
                    urlBase = SisVars.wsComprasPublicas;
                    break;
            }
        } else {
            urlBase = SisVars.wsInterna;
        }

        return (RespuestaWs) service.methodPOST(firmaDocumento, urlBase + "firmaDocumento/actualizar", RespuestaWs.class);
    }

    public List<FirmaDocumento> consultarDocumentosPendientes(FirmaDocumento firmaDocumento) {
        return service.methodListPOST(firmaDocumento, SisVars.wsComprasPublicas + "firmaDocumento/pendiente/firma", FirmaDocumento[].class);
    }

    public FirmaElectronica obtenerFirma(Long idServidor) {
        try {
            FirmaElectronica firmaElectronica = (FirmaElectronica) service.methodGET(SisVars.wsDocs + "firmaElectronica/find?usuario.referenceId=" + idServidor, FirmaElectronica.class);
            System.out.println("Firma del servidor " + firmaElectronica);
            return firmaElectronica;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public FirmaElectronica firmarElectronicamente(FirmaElectronica firmaElectronica) {
        return (FirmaElectronica) service.methodPOST(firmaElectronica, SisVars.wsFirmaEC.replace("8712", "8722") + "firmaElectronica/generar", FirmaElectronica.class);
    }
    public FirmaElectronica uploadFirma(FirmaElectronica firmaElectronica) {
        return (FirmaElectronica) service.methodPOST(firmaElectronica, SisVars.wsFirmaEC.replace("8712", "8722") + "firmaElectronica/cargar", FirmaElectronica.class);
    }

    public List<Imagenes> obtenerImagenesDesdePDF(String ruta, Integer pagina) {
        return (List <Imagenes>) service.methodListGET(SisVars.wsMedia + "resource/pdfImagenes/" + Utils.getFilterRuta(ruta) + "/pagina/" + pagina, Imagenes[].class);
    }

    public FirmaElectronica validarFirmaElectronica(String archivo, String clave) {
        FirmaElectronica firmaElectronicaValidar = new FirmaElectronica();
        firmaElectronicaValidar.setArchivo(archivo);
        firmaElectronicaValidar.setClave(clave);
        firmaElectronicaValidar = (FirmaElectronica) service.methodPOST(firmaElectronicaValidar, SisVars.wsFirmaEC.replace("8712", "8722") + "firmaElectronica/validar", FirmaElectronica.class);
        return firmaElectronicaValidar;
    }

    public FirmaDocumento eliminarDocumentos(FirmaDocumento firmaDocumento) {
        return (FirmaDocumento) service.methodPOST(firmaDocumento, SisVars.wsAdministrativo + "firmaDocumento/eliminarDocumentos", FirmaDocumento.class);
    }
}
