package com.origami.sgm.restful;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.CatPredioEdificacion;
import com.modulo.catastro.entities.view.SolicitudDetalle;
import com.modulo.catastro.entities.view.SolicitudServicio;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.services.PersonaService;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.modulo.catastro.utils.Variables;
import com.origami.catastro.extras.procesos.ventanilla.models.ArchivoDocs;
import com.origami.catastro.extras.procesos.ventanilla.models.ArchivoIndexDto;
import com.origami.catastro.extras.procesos.ventanilla.models.SolicitudCodigo;
import com.origami.catastro.extras.procesos.ventanilla.services.AppServices;
import com.origami.catastro.extras.procesos.ventanilla.services.BpmnService;
import com.origami.catastro.extras.procesos.ventanilla.services.DocumentalService;
import com.origami.catastro.extras.procesos.ventanilla.services.GenerarCertificadosService;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Envía los certificados catastrales
 * - Certificado de avalúo
 * - Certificado de bienes
 * - Certificado de edad de la edificación
 * - Ficha catastral
 *
 * @author Matthew García
 */
@Named
@RequestScoped
@Path("certificado")
@Produces(MediaType.APPLICATION_JSON)
public class CertificadosCatastrales implements Serializable {

    private static final Logger LOG = Logger.getLogger(CertificadosCatastrales.class.getName());
    @Inject
    private ServletSession ss;
    @Inject
    private CatastroServices catastroServices;
    @Inject
    private GenerarCertificadosService generarCertificadosService;
    @Inject
    private AppServices appServices;
    @Inject
    private DocumentalService documentalService;
    @Inject
    private BpmnService bpmnService;
    @Inject
    private PersonaService personaService;
    @Inject
    private RestService service;

    @Context
    private HttpServletRequest request;


    @POST
    @Path(value = "/generar/{idSolicitud}/{director}/{responsable}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public SolicitudCodigo generarCertificado(@PathParam("idSolicitud") Long idSolicitud,
                                              @PathParam("director") String director,
                                              @PathParam("responsable") String responsable) {
        SolicitudServicio solicitudServicio = bpmnService.cargarDatosSolicitudById(idSolicitud);
        String nombreDirector = personaService.personaByCedulaAndId(new RespuestaWs(director)).getNombreCompleto();
        String nombreResponsable = personaService.personaByCedulaAndId(new RespuestaWs(responsable)).getNombreCompleto();
        ss.addParametro("DIRECTOR", nombreDirector);
        ss.addParametro("RESPONSABLE", nombreResponsable);

        String nombreDocumento = Utils.quitarTildes(getNombreCertificado(solicitudServicio.getCertificadoRpi())) +
                " " + solicitudServicio.getTramite() + ".pdf";
        SolicitudDetalle nuevoDetalle = new SolicitudDetalle();
        nuevoDetalle.setEstado(Variables.ACTIVO);
        nuevoDetalle.setTipo(Variables.ANEXO);
        nuevoDetalle.setRechazado(Boolean.FALSE);
        nuevoDetalle.setSolicitudId(solicitudServicio.getId());
        nuevoDetalle.setSolicitud(new SolicitudServicio(solicitudServicio.getId()));
        nuevoDetalle.setDescripcion(getNombreCertificado(solicitudServicio.getCertificadoRpi()));
        nuevoDetalle.setFechaRegistro(new Date());
        nuevoDetalle.setUsuarioRegistro(solicitudServicio.getUsuarioRegistro());
        nuevoDetalle.setFormato("pdf");
        nuevoDetalle.setId((appServices.guardarEntity(nuevoDetalle, SisVars.wsInterna)).getId());

        ss.addParametro("CODIGO_VERIFICACION", solicitudServicio.getCodigoVerificacion());

        CatPredio predio = catastroServices.getPredioId(solicitudServicio.getPredio());
        ServletContext servletContext = request.getServletContext();

        if (solicitudServicio.getCertificadoRpi() == null || solicitudServicio.getCertificadoRpi().isEmpty()) {
            System.out.println("No se ha ingresado el número de certificado.");
            return new SolicitudCodigo();
        }

        byte[] certificado = generarCertificadosService.imprimirCertificado(servletContext, false, Integer.parseInt(solicitudServicio.getCertificadoRpi()),
                predio, solicitudServicio.getPersona(), solicitudServicio.getTramite(), solicitudServicio.getTipo());

        ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
        archivoIndex.setReferenciaId(nuevoDetalle.getId());
        archivoIndex.setReferencia(SolicitudDetalle.class.getName());
        archivoIndex.setDetalleDocumento(Variables.archivoSolicitud);
        archivoIndex.setEstado(Boolean.TRUE);
        archivoIndex.setFormatoUpload("pdf");
        archivoIndex.setTipoIndexacion(Variables.archivoSolicitud);

        ArchivoDocs archivoDocs = documentalService.guardarArchivo(certificado, archivoIndex,
                nombreDocumento, ss.getContentType());

        nuevoDetalle.setArchivo(archivoDocs.getId());
        nuevoDetalle.setNombrearchivo(nombreDocumento);
        appServices.guardarEntity(nuevoDetalle, SisVars.wsInterna);

        BusquedaModel.Builder busquedaCodigo = BusquedaModel.builder("SolicitudCodigo")
                .where("solicitud.id", solicitudServicio.getId())
                .where("codigo", solicitudServicio.getCodigoVerificacion())
                .unicoResultado(Boolean.TRUE);

        SolicitudCodigo solCodExiste = (SolicitudCodigo) service.methodPOST(busquedaCodigo.build(),
                SisVars.wsInterna.concat("busquedas/findBy"), SolicitudCodigo.class);

        if (solCodExiste == null) {
            SolicitudCodigo solCod = new SolicitudCodigo();
            solCod.setSolicitud(new SolicitudServicio(solicitudServicio.getId()));
            solCod.setTipo(solicitudServicio.getTipo());
            solCod.setUsuarioRegistro(solicitudServicio.getUsuarioRegistro());
            solCod.setFechaRegistro(new Date());
            solCod.setCodigo(solicitudServicio.getCodigoVerificacion());
            solCod.setReferencia(((BigInteger) ss.getParametros().get("NUM_CERTIFICADO")).intValue());
            solCod.setDocumento(archivoDocs.getId());
            appServices.guardarEntity(solCod, SisVars.wsInterna);
        } else {
            solCodExiste.setFechaModifica(new Date());
            solCodExiste.setUsuarioModifica(solicitudServicio.getUsuarioRegistro());
            solCodExiste.setReferencia(((BigInteger) ss.getParametros().get("NUM_CERTIFICADO")).intValue());
            solCodExiste.setDocumento(archivoDocs.getId());
            appServices.guardarEntity(solCodExiste, SisVars.wsInterna);
        }

        solicitudServicio.setDocumento(archivoDocs.getId());
        appServices.guardarEntity(solicitudServicio, SisVars.wsInterna);
        ss.borrarDatos();

        try {
            return new SolicitudCodigo(archivoDocs.getId());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar certificado.", e);
        }
        return null;
    }

    public String getNombreCertificado(String idCertificado) {
        switch (idCertificado) {
            case "1":
                return "Certificado de avalúo";
            case "2":
                return "Certificado de bienes";
            case "3":
                return "Ficha catastral";
            case "9":
                return "Certificación edad de bloques de edificación";
            default:
                return "";
        }
    }


    @GET
    @Path(value = "/predioTieneEdificaciones/{idSolicitud}")
    @Produces(MediaType.APPLICATION_JSON)
    public Boolean generarCertificado(@PathParam("idSolicitud") Long idSolicitud) {
        CatPredio predio = catastroServices.getPredioId(idSolicitud);

        if (predio.getPropiedadHorizontal()) {
            if (Utils.isEmpty(predio.getCatPredioEdificacionCollection())) {
                Collection<CatPredioEdificacion> edificaciones = catastroServices.getEdificacionesPhs(new CatPredio(predio.getPredioRaiz().longValue()), predio.getBloque());
                predio.setCatPredioEdificacionCollection(edificaciones);
            }
        }

        if (Utils.isNotEmpty(predio.getCatPredioEdificacionCollection())) {
            return Boolean.TRUE;
        }

        return Boolean.FALSE;
    }
}
