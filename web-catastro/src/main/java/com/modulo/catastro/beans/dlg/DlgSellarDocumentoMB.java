package com.modulo.catastro.beans.dlg;

import com.modulo.catastro.entities.view.SolicitudServicio;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.procesos.ventanilla.models.ArchivoDocs;
import com.origami.catastro.extras.procesos.ventanilla.models.SolicitudCodigo;
import com.origami.catastro.extras.procesos.ventanilla.services.AppServices;
import com.origami.catastro.extras.procesos.ventanilla.services.DocumentalService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.Date;

/**
 * @author asanc
 */
@Named
@ViewScoped
public class DlgSellarDocumentoMB implements Serializable {

    public static final long serialVersionUID = 1l;
    @Inject
    private UserSession session;
    @Inject
    private ServletSession ss;
    @Inject
    protected DocumentalService documentalService;
    @Inject
    protected RestService service;
    @Inject
    protected AppServices appServices;

    private String url, codigo, tipo, descripcion;
    private Boolean guardarCodigo;
    private Long id, solicitud;
    private ArchivoDocs docs;

    @PostConstruct
    public void init() {
        if (!Utils.isAjaxRequest()) {
            if (ss.tieneParametro("url")) {
                url = (String) ss.getParametros().get("url");
            }
            if (ss.tieneParametro("codigo")) {
                codigo = (String) ss.getParametros().get("codigo");
            }
            if (ss.tieneParametro("tipo")) {
                tipo = (String) ss.getParametros().get("tipo");
            }
            if (ss.tieneParametro("id")) {
                id = (Long) ss.getParametros().get("id");
            }
            if (ss.tieneParametro("solicitud")) {
                solicitud = (Long) ss.getParametros().get("solicitud");
            }
            if (ss.tieneParametro("descripcion")) {
                descripcion = (String) ss.getParametros().get("descripcion");
            }
            if (ss.tieneParametro("guardarCodigo")) {
                guardarCodigo = (Boolean) ss.getParametros().get("guardarCodigo");
            } else {
                guardarCodigo = Boolean.FALSE;
            }
        }
    }

    public void pdfSellado() {
        try {
            String base64Data = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("base64Data");
            // Convertir el base64 a un array de bytes
            byte[] byteArray = jakarta.xml.bind.DatatypeConverter.parseBase64Binary(base64Data);

            docs = documentalService.guardarArchivo(byteArray, tipo, SolicitudServicio.class, id, descripcion);

            if (docs != null) {
                if (guardarCodigo) {

                    BusquedaModel.Builder busquedaCodigo = BusquedaModel.builder("SolicitudCodigo")
                            .where("codigo", codigo).unicoResultado(Boolean.TRUE);

                    SolicitudCodigo solicitudCodigo = (SolicitudCodigo) service.methodPOST(busquedaCodigo.build(),
                            SisVars.wsInterna.concat("busquedas/findBy"), SolicitudCodigo.class);

                    if (solicitudCodigo == null) {
                        solicitudCodigo = new SolicitudCodigo();
                    }
                    if (solicitud != null) {
                        solicitudCodigo.setSolicitud(new SolicitudServicio(solicitud));
                    }
                    solicitudCodigo.setReferencia(id.intValue());
                    solicitudCodigo.setTipo(tipo);
                    solicitudCodigo.setCodigo(codigo);
                    solicitudCodigo.setDocumento(docs.getId());
                    solicitudCodigo.setFechaRegistro(new Date());
                    solicitudCodigo.setUsuarioRegistro(session.getName_user());

                    appServices.guardarEntity(solicitudCodigo, SisVars.wsInterna);

                }
                cerrarDialogo();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cerrarDialogo() {
        try {
            if (docs != null) {
                PrimeFaces.current().dialog().closeDynamic(docs.getId());
            } else {
                PrimeFaces.current().dialog().closeDynamic(null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

}

