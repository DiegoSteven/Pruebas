/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos.ventanilla;

import com.modulo.catastro.entities.AclUser;
import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.entities.Observaciones;
import com.modulo.catastro.entities.ordentrabajo.OrdenDet;
import com.modulo.catastro.entities.ordentrabajo.OrdenTrabajo;
import com.modulo.catastro.entities.view.*;
import com.modulo.catastro.lazy.LazyModelWS;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.session.Correo;
import com.modulo.catastro.models.session.CorreoArchivo;
import com.modulo.catastro.services.FirmaElectronicaService;
import com.modulo.catastro.services.PersonaService;
import com.modulo.catastro.services.interfaces.ConfiguracionService;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.modulo.catastro.utils.Variables;
import com.origami.catastro.extras.procesos.ventanilla.models.*;
import com.origami.catastro.extras.procesos.ventanilla.services.AppServices;
import com.origami.catastro.extras.procesos.ventanilla.services.AsyncServices;
import com.origami.catastro.extras.procesos.ventanilla.services.DocumentalService;
import com.origami.catastro.extras.procesos.ventanilla.services.GenerarCertificadosService;
import com.origami.censocat.restful.EstadoMovil;
import com.origami.censocat.service.ordenes.OrdenService;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.file.UploadedFile;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Controlador para los procesos de ventanilla, permite administrar los siguientes procesos:
 * - Actualización de propietario
 * - Actualización de áreas y linderos
 * - Ingresar accionistas de un predio
 * - Actualización del registro de inquilinato
 * - Asignación individual de nomenclatura domiciliaria
 * - Ingresar y/o actualizar una edificación
 * - Revisión del avalúo
 * - Emisión de certificados de avalúos y catastros
 *
 * @author Matthew García
 */
@Named("procesosVentanillaMb")
@ViewScoped
public class ProcesosVentanillaMB extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(ProcesosVentanillaMB.class.getName());
    private static final long serialVersionUID = 1L;

    @Inject
    private ServletSession ss;
    @Inject
    private ConfiguracionService usuarioService;
    @Inject
    private ConfiguracionService rolService;
    @Inject
    protected OrdenService ots;
    @Inject
    private DocumentalService documentalService;
    @Inject
    private PersonaService personaService;
    @Inject
    private AsyncServices asyncServices;
    @Inject
    private FirmaElectronicaService firmaEService;
    @Inject
    private GenerarCertificadosService generarCertificadosService;
    @Inject
    private AppServices appServices;

    protected HistoricoTramites ht;
    protected CatPredio predio;
    protected String claveCatastral;
    private String observacion;
    private List<Observaciones> observacionesGenerales;
    private Integer opcion;
    private AclUser usuarioSeleccionado;
    private List<AclUser> usuarios;
    private OrdenTrabajo orden;
    private List<SolicitudDetalle> comunicaciones;
    private List<FirmaDocumento> firmaDocumentos;
    private List<FirmaDocumento> firmaDocumentosFinalizados;
    private List<ServicioInformacionDto> adjuntosCorregir;
    private String rechazo;
    private Date fechaMaximaRespuesta;
    private RespuestaWs correosSolicitante;
    private boolean mantenerEstado = false;
    private SolicitudDetalle anexoQR;
    private List<SolicitudDetalle> adjuntos;
    private String descripcionAdjunto;
    private UploadedFile archivoCargado;
    private List<SolicitudDetalle> anexos;
    private String urlQR;
    private List<SolicitudDetalle> documentosSeleccionados;
    private List<SolicitudDetalle> documentosSolicitud;
    private List<ServicioInformacionDto> servicioInformacionTramite;
    private ServicioFormato servicioFormato;
    private List<ServicioFormato> formatosEncontrados;
    private SolicitudServicio solicitudServicio;
    private String correoAdicional;
    private String opcionArchivo = "nuevo";
    private String subprocesoSeleccionado;
    private boolean escogerSubproceso = false;

    @PostConstruct
    public void initView() {
        if (!JsfUtil.isAjaxRequest()) {
            observacionesGenerales = new LinkedList<>();
            if (session != null && session.getTaskID() != null) {
                ht = new HistoricoTramites();
                setTaskId(session.getTaskID());
                if (tareaSeleccionada.getTramite() != null) {
                    ht = tareaSeleccionada.getTramite();
                }

                if (ht != null) {
                    observacionesGenerales = bpmnService.buscarObservacionesTramite(ht.getId());
                    solicitudServicio = bpmnService.cargarDatosSolicitudById(ht.getReferenciaId());
                    if (solicitudServicio != null) {
                        predio = catastroServices.getPredioId(solicitudServicio.getPredio());
                        this.cargarCorreos(solicitudServicio.getPersona().getNumIdentificacion());
                    }
                }

                consultarAdjuntosSolicitud();

                if ("revisarInformacion".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                    usuarios = this.usuarioService.findAllOrderActivos();
                    consultarServicioInformacion();
                } else if ("agendarRealizarInspeccion".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                    consultarAnexos();
                    orden = ots.buscarOrder(tareaSeleccionada.getProcInstId());
                    usuarios = this.usuarioService.findAllOrderActivos();
                    if (orden == null) {
                        orden = new OrdenTrabajo();
                        orden.setEstado(Boolean.TRUE);
                        orden.setFecCre(new Date());
                        orden.setFecIni(new Date());
                        orden.setFecFin(Utils.sumarRestarDiasFecha(orden.getFecIni(), 3));
                        orden.setZona(predio.getZona() + "");
                        orden.setSector(predio.getSector() + "");
                        orden.setMz(predio.getMz() + "");
                        orden.setNumTramite(tareaSeleccionada.getTramite().getId() + "");
                        orden.setOrdenDetCollection(new ArrayList<>());
                        orden.setResponsable(usuarioService.findByUsuario(session.getNameUser()));
                        OrdenDet od = new OrdenDet();
                        od.setPredio(predio);
                        od.setUuid(tareaSeleccionada.getProcInstId());
                        od.setEstado(Boolean.TRUE);
                        od.setFecCre(new Date());
                        od.setDatoRef(Utils.generarJson(predio));
                        od.setNumPredio(predio.getNumPredio().longValue());
                        od.setEstadoDet(EstadoMovil.PENDIENTE);
                        orden.getOrdenDetCollection().add(od);
                    }
                } else if ("editarFicha".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                    consultarAnexos();
                } else if ("informeTecnicoRespuesta".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                    formatosEncontrados = consultarServicioFormato();
                    consultarComunicaciones();
                    consultarAnexos();
                    consultarFirmaDocsFinalizados();
                    consultarFirmaDocsPendientes();
                } else if ("revisarLegalizarInforme".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                    consultarComunicaciones();
                    consultarAnexos();
                    consultarFirmaDocsFinalizados();
                    consultarFirmaDocsPendientes();
                } else if ("firmaDireccion".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                    consultarComunicaciones();
                    consultarAnexos();
                    consultarFirmaDocsFinalizados();
                    consultarFirmaDocsPendientes();
                } else if ("notificarRespuesta".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                    consultarComunicaciones();
                    consultarAnexos();
                    consultarFirmaDocsFinalizados();
                    consultarFirmaDocsPendientes();
                    consultarDocumentos();
                } else if ("generarCertificado".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                    consultarAnexos();
                    consultarFirmaDocsFinalizados();
                    consultarFirmaDocsPendientes();
                    consultarDocumentos();
                }
            }
        }
    }

    public void completar() {
        try {
            if (observacion == null) {
                JsfUtil.addWarningMessage("Advertencia", "Debe ingresar una observación");
                return;
            }

            if (mantenerEstado) {
                this.mantenerEstadoTarea();
                return;
            }
            Tarea tarea = new Tarea();
            HistoricoTramites h = new HistoricoTramites();
            h.setIdProceso(tareaSeleccionada.getTramite().getIdProceso());
            h.setTramite(tareaSeleccionada.getSolicitudServicio().getTramite());
            h.setId(tareaSeleccionada.getId());
            tarea.setTramite(h);
            tarea.getTramite().setSolicitante(null);
            tarea.setObservacionUsuario(this.session.getNameUser());
            tarea.setObservacion(observacion);
            tarea.setTaskDefinitionKey(tareaSeleccionada.getTaskDefKey());
            tarea.setProcessInstanceID(tareaSeleccionada.getProcInstId());
            tarea.setTaskId(tareaSeleccionada.getTaskId());
            tarea.setTaskName(tareaSeleccionada.getName());
            tarea.setParametros(new HashMap<>());

            if ("revisarInformacion".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {

                switch (opcion) {
                    case 1:
                        // Para actualización del registro de inquilinato
                        if (solicitudServicio.getServicio().getId() == 209) {
                            tarea.getParametros().put("tecnico", session.getNameUser());
                        } else { // Para los demás trámites que tienen subproceso
                            if (subprocesoSeleccionado == null) {
                                JsfUtil.addErrorMessage("Error", "Debe seleccionar un subproceso.");
                                return;
                            }

                            if (predio != null && subprocesoSeleccionado.equalsIgnoreCase("CP")) {
                                JsfUtil.addErrorMessage("Error", "El trámite ya tiene un predio relacionado. No es posible seleccionar este subproceso.");
                                return;
                            }

                            if (predio == null && !subprocesoSeleccionado.equalsIgnoreCase("CP")) {
                                JsfUtil.addErrorMessage("Error", "Debe asociarse un predio al trámite para continuar con este subproceso.");
                                return;
                            }

                            Map<String, Object> params = iniciarDatosSubproceso(tarea.getParametros(), session.getNameUser(), subprocesoSeleccionado);
                            tarea.setParametros(params);
                        }
                        break;

                    case 2:
                        if (this.usuarioSeleccionado == null) {
                            JsfUtil.addErrorMessage("Error", "Debe seleccionar un inspector.");
                            return;
                        }
                        tarea.getParametros().put("inspector", this.usuarioSeleccionado.getUsuario());
                        break;
                    default:
                        tarea.getParametros().put("tecnico", session.getNameUser());
                        break;
                }
                tarea.getParametros().put("generaOrdenTrabajo", opcion);
            } else if ("agendarRealizarInspeccion".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                if (orden.getNumOrden() == null) {
                    JsfUtil.addErrorMessage("Error", "Debe generar una orden antes de continuar.");
                    return;
                }

                // Para actualización del registro de inquilinato
                if (solicitudServicio.getServicio().getId() == 209) {
                    tarea.getParametros().put("tecnico", buscarUsuarioTarea("Revisar documentación/plano"));
                } else { // Para los demás trámites que tienen subproceso
                    if (subprocesoSeleccionado == null) {
                        JsfUtil.addErrorMessage("Error", "Debe seleccionar un subproceso.");
                        return;
                    }

                    if (predio != null) {
                        Map<String, Object> params = iniciarDatosSubproceso(tarea.getParametros(), buscarUsuarioTarea("Revisar documentación/plano"), subprocesoSeleccionado);
                        tarea.setParametros(params);
                    } else {
                        JsfUtil.addErrorMessage("Error", "Se necesita que un predio esté ligado a este trámite para comenzar con el subproceos.");
                        return;
                    }

                }

            } else if ("editarFicha".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                tarea.getParametros().put("tecnico", session.getNameUser());
            } else if ("informeTecnicoRespuesta".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                List<FirmaDocumento> firmasPendientes = consultarFirmasPendientes();

                if (Utils.isNotEmpty(firmasPendientes)) {
                    JsfUtil.addErrorMessage("Error", "Tiene firmas pendientes en esta tarea.");
                    return;
                }

                tarea.getParametros().put("responsableAvaluo", this.getUsuarioResponsableCatastro());

            } else if ("revisarLegalizarInforme".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                if (opcion == 2) {
                    List<FirmaDocumento> firmasPendientes = consultarFirmasPendientes();

                    if (Utils.isNotEmpty(firmasPendientes)) {
                        JsfUtil.addErrorMessage("Error", "Tiene firmas pendientes en esta tarea.");
                        return;
                    }

                    tarea.getParametros().put("directorDDOT", this.getUsuarioDirectorCatastro());
                } else {
                    tarea.getParametros().put("tecnico", buscarUsuarioTarea("Revisar documentación/plano"));
                }

                tarea.getParametros().put("tieneCorreccionesInf", opcion);
            } else if ("firmaDireccion".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                if (opcion == 2) {
                    List<FirmaDocumento> firmasPendientes = consultarFirmasPendientes();

                    if (Utils.isNotEmpty(firmasPendientes)) {
                        JsfUtil.addErrorMessage("Error", "Tiene firmas pendientes en esta tarea.");
                        return;
                    }

                    tarea.getParametros().put("asistenteArchivo", session.getNameUser());
                } else {
                    tarea.getParametros().put("tecnico", buscarUsuarioTarea("Revisar documentación/plano"));
                }

                tarea.getParametros().put("tieneCorreccionesInfL", opcion);
            } else if ("notificarRespuesta".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                finalizarTramite();

            } else if ("generarCertificado".equalsIgnoreCase(tareaSeleccionada.getTaskDefKey())) {
                finalizarTramite();
            }

            String mensaje = bpmnService.completarTarea(tarea);
            if ("Tarea fue completada con exito".equalsIgnoreCase(mensaje)) {
                JsfUtil.addInformationMessage("Info", tareaSeleccionada.getName() + "  " + mensaje);
                this.continuar();
            } else {
                JsfUtil.addErrorMessage("Error", tareaSeleccionada.getName() + "  " + mensaje);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Map<String, Object> iniciarDatosSubproceso(Map<String, Object> parametros, String dibujante, String subproceso) {

        switch (subproceso) {
            case "AD": // Subproceso de actualización de datos
                parametros.put("subProceso", "process_updateDatos");
                parametros.put("formEdicionGrafica", "/procesos/bpm/actualizarDatos/edicionFlujo.xhtml");
                parametros.put("formEdicionAlfanumerica", "/procesos/bpm/actualizarDatos/edicionFlujo.xhtml");
                parametros.put("formRevision", "/procesos/bpm/actualizarDatos/revisionFlujo.xhtml");
                break;
            case "AAL": // Subproceso de actualización de áreas y linderos
                parametros.put("subProceso", "process_actualizarLinderosAreas");
                parametros.put("formEdicionAlfanumerica", "/procesos/bpm/actualizarAreasLinderos/edicionFlujo.xhtml");
                parametros.put("formEdicionGrafica", "/procesos/bpm/actualizarAreasLinderos/edicionFlujo.xhtml");
                parametros.put("formRevision", "/procesos/bpm/actualizarAreasLinderos/revisionFlujo.xhtml");
                break;
            default: //Subproceso de creación de predios
                parametros.put("subProceso", "process_crearPredio");
                parametros.put("formEdicionAlfanumerica", "/procesos/bpm/crear/edicionFlujo.xhtml");
                parametros.put("formEdicionGrafica", "/procesos/bpm/crear/edicionFlujo.xhtml");
                parametros.put("formRevision", "/procesos/bpm/crear/revisionFlujo.xhtml");
                break;
        }

        if (subproceso.equalsIgnoreCase("AD")) { // Subproceso de actualización de datos

        } else if (subproceso.equalsIgnoreCase("AAL")) { // Subproceso de actualización de áreas y linderos

        } else if (subproceso.equalsIgnoreCase("CP")) { // Subproceso de creación de predio

        }

        parametros.put("servicio", solicitudServicio.getServicio().getId());
        parametros.put("descripcion", ht.getTipoTramite().getDescripcion());
        parametros.put("prioridad", 50);
        parametros.put("tramite", ht.getId());
        parametros.put("ventanilla", true);
        parametros.put("dibujante", dibujante);
        parametros.put("revisor", this.getUsuarioResponsableCatastro());

        return parametros;
    }

    public String buscarUsuarioTarea(String tarea) {

        Observaciones observacionReciente = this.observacionesGenerales.stream()
                .filter(o -> tarea.equalsIgnoreCase(o.getTarea()))
                .max(Comparator.comparing(Observaciones::getFechaCreacion))
                .orElse(null);

        if (observacionReciente != null) {
            return observacionReciente.getUsuarioCreacion();
        }
        return session.getNameUser();
    }

    public void agregarFirmaCertificado(SolicitudDetalle anexoFirma) {
        try {
            if (firmaDocumentosFinalizados.size() == 1) {
                JsfUtil.addErrorMessage("Error", "El certificado ya ha sido firmado.");
                return;
            }

            if (firmaDocumentos.size() < 1) {
                BusquedaModel busqueda = BusquedaModel.builder("CatalogoItem")
                        .where("codigo", Variables.FIRMA_ANEXO_SOLICITUD).unicoResultado(Boolean.TRUE).build();

                CatalogoItem anexoSolicitud = (CatalogoItem) this.service.methodPOST(busqueda,
                        SisVars.wsInterna.concat("busquedas/findBy"), CatalogoItem.class
                );

                busqueda = BusquedaModel.builder("CatalogoItem")
                        .where("codigo", Variables.firmaEstadoPendiente).unicoResultado(Boolean.TRUE).build();

                CatalogoItem pendiente = (CatalogoItem) this.service.methodPOST(busqueda,
                        SisVars.wsInterna.concat("busquedas/findBy"), CatalogoItem.class
                );

                FirmaDocumento firmaDocumento = new FirmaDocumento();
                firmaDocumento.setManual(Boolean.FALSE);
                firmaDocumento.setTipo(anexoSolicitud);
                firmaDocumento.setEstado(pendiente);
                firmaDocumento.setUsuario(session.getName_user());
                firmaDocumento.setMotivo(this.getNombreCertificado() + " " + solicitudServicio.getTramite());
                firmaDocumento.setFecha(new Date());
                firmaDocumento.setReferencia(anexoFirma.getId());

                firmaDocumento.setPalabraDesde(session.getUsuario().getEnte().getNombres() + " " + session.getUsuario().getEnte().getApellidos());
                firmaDocumento.setTramite(solicitudServicio.getTramite());
                firmaDocumento.setDocumento(anexoFirma.getArchivo());
                firmaDocumento.setServidor(session.getServidor().getId());
                firmaDocumento.setModulo(Variables.ventanilla);

                firmaDocumento.setMovimientoX(32);
                firmaDocumento.setMovimientoY(60);

                firmaDocumento.setId(guardar(firmaDocumento, SisVars.wsAdministrativo));
                consultarFirmaDocsPendientes();
            }

            this.firmarDocumentoSinBloquear(firmaDocumentos.get(0));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void finalizarTramite() {
        try {
            solicitudServicio.setFinalizado(Boolean.TRUE);
            solicitudServicio.setUsuarioModifica(session.getName_user());
            solicitudServicio.setFechaModifica(new Date());
            solicitudServicio.setEstado(Variables.APROBADO);

            guardar(solicitudServicio);

            String mensaje
                    = "<p>Estimado/a <b>👤 " + solicitudServicio.getPersona().getNombreCompleto() + "</b>,</p>"
                    + "<p>📢 Le informamos que su solicitud para el servicio <b>" + solicitudServicio.getServicio().getNombre() + "</b>, asociada al trámite <b>"
                    + tareaSeleccionada.getTramite().getTramite() + "</b>, ha sido revisada.</p>"
                    + "<p>📝 A continuación, encontrará el informe correspondiente:</p>"
                    + "<div style=\"border:1px solid #ccc; padding:10px; border-radius:5px; background-color:#f9f9f9;\">"
                    + solicitudServicio.getInforme() + "</div>"
                    + "<p style=\"margin-top:20px;font-size:16px;line-height:24px;font-family:Montserrat;\">"
                    + "🙏 Agradecemos su atención y quedamos a su disposición para cualquier consulta adicional."
                    + "</p><br/>"
                    + "<p style=\"font-size:12px; color:#888;\">"
                    + "⚠️ Este correo fue enviado de forma automática y no requiere respuesta."
                    + "</p>";

            enviarCorreo(mensaje, "Trámite aprobado");

            SolicitudNotificacion notificacion = new SolicitudNotificacion();
            notificacion.setSolicitud(solicitudServicio);
            notificacion.setFechaRegistro(new Date());
            notificacion.setUsuarioRegistro(session.getName_user());
            notificacion.setTipo(Variables.INFORMATIVO);
            notificacion.setEstado(Variables.ACTIVO);
            notificacion.setDescripcion(solicitudServicio.getServicio().getNombre() + " " + solicitudServicio.getTramite());
            notificacion.setCodigo(Utils.codigoVerificacion(12));
            notificacion.setMensaje(mensaje);
            guardar(notificacion);
        } catch (Exception e) {
            e.printStackTrace();
            JsfUtil.addErrorMessage("Error al crear", "No fue posible guardar");
        }
    }

    private void enviarCorreo(String mensaje, String tipo) {
        Correo correo = new Correo();
        if (solicitudServicio.getServicio() != null) {
            correo.setAsunto(solicitudServicio.getServicio().getNombre() + " " + solicitudServicio.getTramite());
        } else {
            correo.setAsunto(ht.getTipoTramite().getDescripcion() + " " + solicitudServicio.getTramite());
        }

        correo.setDestinatario(correosSolicitante.getData());
        correo.setMensaje(mensaje);
        correo.setCorreoModulo(Variables.ventanilla);

        if (Utils.isNotEmpty(documentosSeleccionados)) {
            List<CorreoArchivo> archivos = new ArrayList<>();
            for (SolicitudDetalle sd : documentosSeleccionados) {
                if (Utils.isNotEmptyString(sd.getArchivo())) {
                    ArchivoDocs documentoPermiso = documentalService.consultarArchivo(new ArchivoDocs(sd.getArchivo()));
                    CorreoArchivo archivo = new CorreoArchivo(documentoPermiso.getRuta(), documentoPermiso.getFormato());
                    archivos.add(archivo);
                }
            }
            correo.setArchivos(archivos);
        }
        asyncServices.enviarCorreo(correo);

        if (Utils.isNotEmptyString(tipo)) {
            // enviarSms(tipo);
        }
    }

    public void establecerInspector(AclUser usuarioSeleccionado) {
        this.setUsuarioSeleccionado(usuarioSeleccionado);
        JsfUtil.addInformationMessage("Info", "Se ha seleccionado a " + usuarioSeleccionado.getEnte().getNombreCompleto() + " como técnico.");
    }

    public void mantenerEstadoTarea() {
        tareaSeleccionada.setObservacion(observacion);
        bpmnService.guardarObservacion(tareaSeleccionada);
        this.continuar();
        JsfUtil.addInformationMessage("Info", tareaSeleccionada.getName() + "  tarea fue completada con éxito.");
    }

    public void cargarCorreos(String identificacion) {
        correosSolicitante = personaService.listadoCorreos(new RespuestaWs(identificacion));
    }

    public void rechazarAdjuntos() {
        StringJoiner documentos = new StringJoiner("\n");

        try {
            if (Utils.isEmptyString(rechazo)) {
                JsfUtil.addErrorMessage("Error", "Debe ingresar el motivo del rechazo");
                return;
            }


            // Se comenta para que el componente sirva para notificar aún sin adjuntos
//            if (Utils.isEmpty(adjuntosCorregir)) {
//                JsfUtil.messageError("msgrequisito", "Debe seleccionar los adjuntos a corregir", "");
//                return;
//            }

            String numTramite = ht.getTipoTramite().getDescripcion() + " " + tareaSeleccionada.getTramite().getTramite();
            if (Utils.isNotEmpty(adjuntosCorregir)) {
                for (ServicioInformacionDto adicional : adjuntosCorregir) {
                    documentos.add("<li>" + adicional.getDescripcion() + "</li>");
                }
            }

            String mensajeDocumento = "";
            String realizarCorreccion = "";
            if (Utils.isNotEmptyString(documentos.toString())) {
                mensajeDocumento = "<b>Documentos pendientes:</b><br/>"
                        + "<ul>" + documentos + "</ul><br/>"
                        + "<p style=\"margin:0 0 12px 0;font-size:16px;line-height:24px;font-family:Montserrat\">";
            }

            if (fechaMaximaRespuesta != null) {
                realizarCorreccion = "Puede realizar las correcciones necesarias y actualizar su solicitud hasta <b>." + Utils.dateFormatPattern("dd-MM-yyyy", fechaMaximaRespuesta) + "</b><br/>";
            }

            String mensajeCorreo = "<p>Estimado/a <b>"
                    + solicitudServicio.getPersona().getNombreCompleto()
                    + "</b> 😊,</p>" // Emoji de sonrisa
                    + "<p>Le informamos que su solicitud de <b>" + solicitudServicio.getServicio().getNombre() + "</b>, "
                    + "correspondiente al trámite <b>" + tareaSeleccionada.getTramite().getTramite() + "</b>, presenta las siguientes novedades:</p>"
                    + "<p><b>" + rechazo + " ⚠️</b></p>" // Emoji de advertencia
                    + "<p>" + mensajeDocumento + "</p>"
                    + "<p>" + realizarCorreccion + " ✍️</p>" // Emoji de escribir/corrección
                    + "<p>Gracias por la atención brindada. 🙏</p>" // Emoji de gracias
                    + "<p><span style=\"opacity: 0.5;\">Este correo fue enviado de forma automática y no requiere respuesta.</span></p>";

            enviarSms("Novedades del trámite");

            RespuestaWs rw = new RespuestaWs();
            rw.setId(solicitudServicio.getId());
            rw.setReferencia(session.getName_user());
            rw.setData(rechazo);
            rw.setMensaje(mensajeCorreo);
            rw.setIp(numTramite);
            rw.setEmail(correosSolicitante.getData());
            // rw.setEmail("matthew_garcia10@hotmail.com");
            rw.setFechaRespuesta(fechaMaximaRespuesta);

            rw.setAdjuntos(adjuntosCorregir);

            service.methodPOST(rw, SisVars.wsInterna + "solicitud/rechazarAdjuntos", RespuestaWs.class);

            String correosSinrepetir = Arrays.stream(correosSolicitante.getData().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .distinct()
                    .collect(Collectors.joining(", "));

            String comentarioTarea = "Envío de notificación por correo: " +
                    correosSinrepetir + ". " +
                    "Mensaje: " + rechazo;

            tareaSeleccionada.setObservacion(comentarioTarea);
            bpmnService.guardarObservacion(tareaSeleccionada);

            rechazo = "";
            adjuntosCorregir = new ArrayList<>();
            JsfUtil.addInformationMessage("Info", "Correo enviado correctamente.");

            observacionesGenerales = bpmnService.buscarObservacionesTramite(ht.getId());
            consultarAdjuntosSolicitud();
        } catch (Exception e) {
            e.printStackTrace();
            JsfUtil.addErrorMessage("Error", "No fue posible rechazar los adjuntos.");
        }
    }

    protected void enviarSms(String tipo) {
        try {
            if (Utils.isNotEmptyString(solicitudServicio.getPersona().getCelular())) {
                MensajeSms mensajeSms = new MensajeSms();
                mensajeSms.setTelefono(solicitudServicio.getPersona().getCelular());
                // mensajeSms.setTelefono("0969241447");
                mensajeSms.setDatos(tipo + " " + solicitudServicio.getTramite());
                mensajeSms.setDni(solicitudServicio.getPersona().getNumIdentificacion());
                mensajeSms.setReceptor(solicitudServicio.getPersona().getNombre());
                appServices.enviarSms(mensajeSms);
            }
        } catch (Exception e) {
            Logger.getLogger(ProcesosVentanillaMB.class.getName()).log(Level.SEVERE, null, e);
        }

    }

    public void agregarCorreoAdicional() {
        cargarCorreos(solicitudServicio.getPersona().getNumIdentificacion());
        try {
            if (!Utils.isEmptyString(correoAdicional)) {
                if (Utils.validacionCorreos(correoAdicional)) {
                    correosSolicitante.setData(correosSolicitante.getData().concat("," + correoAdicional));
                } else {
                    JsfUtil.addErrorMessage("Error", "Formato incorrecto de correo.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void selectPredios() {
        try {
            if (orden.getActividades() == null) {
                JsfUtil.addWarningMessage("Advertencia", "Debe Ingresar las actividades a realizar");
                return;
            }
            if (orden.getActividades().trim().length() <= 1) {
                JsfUtil.addWarningMessage("Advertencia", "Debe Ingresar las actividades a realizar");
                return;
            }
            int cont = 0;
            AclUser sup = null;
            if (orden.getFecIni() != null && orden.getFecFin() != null && orden.getResponsable() != null) {
                /*List<OrdenTrabajo> orders = (List<OrdenTrabajo>) manager.getEntityManager().createQuery("SELECT ot FROM OrdenTrabajo ot WHERE ot.responsable.id = :user AND ot.fecIni >= :fec AND ot.estadoOt IN ('P','A')")
                        .setParameter("user", orden.getResponsable().getId())
                        .setParameter("fec", orden.getFecIni()).getResultList();*/

                if (session.getUserId() != null) {
                    sup = manager.find(AclUser.class, session.getUserId());
                    if (sup == null) {
                        JsfUtil.addWarningMessage("Advertencia", "El supervisor de la orden debe estar asociado");
                        return;
                    } else {
                        orden.setSupervisor(sup);
                    }
                    orden.setUsrCre(session.getNameUser());

                }
                orden.setEstadoOt(EstadoMovil.PENDIENTE);
                Collection<OrdenDet> dets = orden.getOrdenDetCollection();
                orden.setOrdenDetCollection(null);
                OrdenTrabajo ot = ots.guardarOrden(orden, (List<OrdenDet>) dets);
                if (ot != null) {
                    JsfUtil.addInformationMessage("Nota", "Orden # " + ot.getNumOrden() + ", creada satisfactoriamente");
                    JsfUtil.executeJS("PF('dlgNuevo').hide()");
                    orden = ot;
                }
            } else {
                JsfUtil.addWarningMessage("Advertencia", "Los campos marcados con * son obligatorios");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getUsuarioResponsableCatastro() {
        return rolService.buscarUsuarioRol("responsable").stream()
                .findFirst()
                .map(AclUser::getUsuario)
                .orElse("");
    }

    public String getUsuarioDirectorCatastro() {
        return rolService.buscarUsuarioRol("director_catastro").stream()
                .findFirst()
                .map(AclUser::getUsuario)
                .orElse("");
    }

    public List<SolicitudDetalle> consultarDetallesSolicitud(String tipo) {

        BusquedaModel.Builder busqueda = BusquedaModel.builder("SolicitudDetalle")
                .where("solicitud.id", solicitudServicio.getId())
                .where("tipo", tipo)
                .order("fechaRegistro", "DESC");

        if (!tipo.equals(Variables.ADJUNTO)) {
            busqueda.where("estado", Variables.ACTIVO);
        } else {
            busqueda.where("estado", new BusquedaModel.WhereCondition("IN", Arrays.asList(Variables.ACTIVO, Variables.RECHAZADO, Variables.PENDIENTE)));
        }

        List<SolicitudDetalle> resultado = (List<SolicitudDetalle>) this.service.methodListPOST(busqueda.build(),
                SisVars.wsInterna.concat("busquedas/findBy"), SolicitudDetalle[].class);

        return (resultado != null) ? new ArrayList<>(resultado) : new ArrayList<>();
    }

    public void consultarServicioInformacion() {
        SolicitudServicio solicitud = this.bpmnService.cargarDatosSolicitudById(ht.getReferenciaId());
        BusquedaModel.Builder busqueda = BusquedaModel.builder("ServicioInformacion")
                .where("servicio.id", solicitud.getServicio().getId())
                .where("tipo", Variables.ADJUNTO)
                .where("estado", Variables.ACTIVO);

        servicioInformacionTramite = (List<ServicioInformacionDto>) this.service.methodListPOST(busqueda.build(),
                SisVars.wsInterna.concat("busquedas/findBy"), ServicioInformacionDto[].class);
    }

    // Anexos
    public void consultarAnexos() {
        try {
            anexos = new ArrayList<>();
            if (solicitudServicio.getId() != null) {
                List<SolicitudDetalle> temp = consultarDetallesSolicitud(Variables.ANEXO);
                if (Utils.isNotEmpty(temp)) {
                    anexos.addAll(temp);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void consultarDocumentos() {
        documentosSeleccionados = new ArrayList<>();
        documentosSolicitud = new ArrayList<>();
        if (Utils.isNotEmpty(comunicaciones)) {
            documentosSolicitud.addAll(comunicaciones);
        }
        if (Utils.isNotEmpty(anexos)) {
            documentosSolicitud.addAll(anexos);
        }
    }

    public void consultarAdjuntosSolicitud() {
        adjuntos = consultarDetallesSolicitud(Variables.ADJUNTO);
    }

    public void handleFileUploadAnexo(FileUploadEvent event) {
        this.archivoCargado = event.getFile();

        if (Utils.isEmptyString(descripcionAdjunto)) {
            JsfUtil.addErrorMessage("Error", "Debe ingresar una descripción del adjunto.");
            return;
        }

        SolicitudDetalle nuevoDetalle = new SolicitudDetalle();
        nuevoDetalle.setEstado(Variables.ACTIVO);
        nuevoDetalle.setTipo(Variables.ANEXO);
        nuevoDetalle.setRechazado(Boolean.FALSE);
        nuevoDetalle.setSolicitudId(solicitudServicio.getId());
        nuevoDetalle.setSolicitud(new SolicitudServicio(solicitudServicio.getId()));
        nuevoDetalle.setDescripcion(descripcionAdjunto);
        nuevoDetalle.setFechaRegistro(new Date());
        nuevoDetalle.setUsuarioRegistro(session.getName_user());

        String fileName = this.archivoCargado.getFileName();
        String[] tipo = fileName.split("\\.");
        nuevoDetalle.setNombrearchivo(archivoCargado.getFileName());
        nuevoDetalle.setFormato(tipo[tipo.length - 1]);
        nuevoDetalle.setArchivo(tipo[tipo.length - 2]);

        nuevoDetalle.setId(guardar(nuevoDetalle));
        if (nuevoDetalle.getId() != null) {

            ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
            archivoIndex.setReferenciaId(nuevoDetalle.getId());
            archivoIndex.setReferencia(SolicitudDetalle.class.getName());
            archivoIndex.setDetalleDocumento(Variables.archivoSolicitud);
            archivoIndex.setEstado(Boolean.TRUE);
            archivoIndex.setFormatoUpload(nuevoDetalle.getFormato());

            archivoIndex.setTipoIndexacion(Variables.archivoSolicitud);

            ArchivoDocs archivoDocs = documentalService.guardarArchivo(archivoCargado, archivoIndex);
            if (archivoDocs != null) {
                nuevoDetalle.setArchivo(archivoDocs.getId());
                guardar(nuevoDetalle);
                anexos.add(nuevoDetalle);
                this.descripcionAdjunto = "";
                this.archivoCargado = null;

                consultarDocumentos();

                JsfUtil.addInformationMessage("Info", "Archivo cargado correctamente.");
            }
        }
    }

    public void agregarAdjunto() {
        try {
            if (Utils.isEmptyString(descripcionAdjunto)) {
                JsfUtil.addErrorMessage("Error", "Debe ingresar una descripción del adjunto.");
                return;
            }

            if (anexoQR == null) {
                JsfUtil.addErrorMessage("Error", "Debe seleccionar un adjunto del trámite.");
                return;
            }

            if (Utils.isEmptyString(anexoQR.getArchivo())) {
                JsfUtil.addErrorMessage("Error", "Este requisito no ha sido subido por el ciudadano.");
                return;
            }

            SolicitudDetalle nuevoDetalle = new SolicitudDetalle();
            nuevoDetalle.setEstado(Variables.ACTIVO);
            nuevoDetalle.setTipo(Variables.ANEXO);
            nuevoDetalle.setRechazado(Boolean.FALSE);
            nuevoDetalle.setSolicitudId(solicitudServicio.getId());
            nuevoDetalle.setSolicitud(new SolicitudServicio(solicitudServicio.getId()));
            nuevoDetalle.setDescripcion(descripcionAdjunto);
            nuevoDetalle.setFechaRegistro(new Date());
            nuevoDetalle.setUsuarioRegistro(session.getName_user());

            nuevoDetalle.setArchivo(anexoQR.getArchivo());
            nuevoDetalle.setId(guardar(nuevoDetalle));
            anexos.add(nuevoDetalle);
            this.descripcionAdjunto = "";
            this.archivoCargado = null;
            this.anexoQR = null;

            consultarDocumentos();

            JsfUtil.addInformationMessage("Info", "Archivo cargado correctamente.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getNombreCertificado() {
        if (solicitudServicio == null || solicitudServicio.getCertificadoRpi() == null) {
            return "";
        }
        switch (solicitudServicio.getCertificadoRpi()) {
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

    public void generarCertificado(boolean previsualizar) {
        try {
            if (anexos.size() == 1) {
                JsfUtil.addErrorMessage("Error", "Ya se ha generado el certificado, debe eliminar el existente para generar otro.");
                return;
            }
            ss.instanciarParametros();
            ss.borrarDatos();
            byte[] certificado;
            String nombreDocumento = Utils.quitarTildes(this.getNombreCertificado()) + " " + solicitudServicio.getTramite() + ".pdf";
            ss.addParametro("FUNCIONARIO", session.getUsuario().getEnte().getNombres() + " " + session.getUsuario().getEnte().getApellidos());
            if (!previsualizar) {
                SolicitudDetalle nuevoDetalle = new SolicitudDetalle();
                nuevoDetalle.setEstado(Variables.ACTIVO);
                nuevoDetalle.setTipo(Variables.ANEXO);
                nuevoDetalle.setRechazado(Boolean.FALSE);
                nuevoDetalle.setSolicitudId(solicitudServicio.getId());
                nuevoDetalle.setSolicitud(new SolicitudServicio(solicitudServicio.getId()));
                nuevoDetalle.setDescripcion(this.getNombreCertificado());
                nuevoDetalle.setFechaRegistro(new Date());
                nuevoDetalle.setUsuarioRegistro(session.getName_user());
                nuevoDetalle.setFormato("pdf");
                nuevoDetalle.setId(guardar(nuevoDetalle));

                ss.addParametro("CODIGO_VERIFICACION", solicitudServicio.getCodigoVerificacion());

                certificado = generarCertificadosService.imprimirCertificado(null, previsualizar, Integer.parseInt(solicitudServicio.getCertificadoRpi()),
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
                guardar(nuevoDetalle);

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
                    solCod.setUsuarioRegistro(session.getName_user());
                    solCod.setFechaRegistro(new Date());
                    solCod.setCodigo(solicitudServicio.getCodigoVerificacion());
                    solCod.setReferencia(((BigInteger) ss.getParametros().get("NUM_CERTIFICADO")).intValue());
                    solCod.setDocumento(archivoDocs.getId());
                    solCod.setId(guardar(solCod));
                } else {
                    solCodExiste.setFechaModifica(new Date());
                    solCodExiste.setUsuarioModifica(session.getName_user());
                    solCodExiste.setReferencia(((BigInteger) ss.getParametros().get("NUM_CERTIFICADO")).intValue());
                    solCodExiste.setDocumento(archivoDocs.getId());
                    guardar(solCodExiste);
                }

                JsfUtil.addInformationMessage("Info", "Archivo cargado correctamente.");
                anexos.add(nuevoDetalle);
                consultarDocumentos();
                ss.borrarDatos();
            } else {
                ss.setReportePDF(generarCertificadosService.imprimirCertificado(null, previsualizar, Integer.parseInt(solicitudServicio.getCertificadoRpi()),
                        predio, solicitudServicio.getPersona(), solicitudServicio.getTramite(), solicitudServicio.getTipo()));
                ss.setNombreDocumento("Certificado");
                ss.setContentType(ReporteFormato.PDF.getExtension());
                JsfUtil.redirectNewTab(SisVars.urlbase + "archivoWS");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminarAdjunto(SolicitudDetalle adjuntoAEliminar) {
        anexos.remove(adjuntoAEliminar);
        if (adjuntoAEliminar.getId() != null) {
            adjuntoAEliminar.setUsuarioModifica(session.getName_user());
            adjuntoAEliminar.setFechaModifica(new Date());
            adjuntoAEliminar.setEstado(Variables.INACTIVO);
            guardar(adjuntoAEliminar);
        }
        consultarFirmaDocsFinalizados();
        consultarFirmaDocsPendientes();
        consultarDocumentos();
    }

    public void anexoPDF(SolicitudDetalle detalle) {
        if (detalle.getArchivo() != null && Utils.isNotEmptyString(detalle.getArchivo())) {

            BusquedaModel.Builder busquedaCodigo = BusquedaModel.builder("SolicitudCodigo")
                    .where("solicitud.id", solicitudServicio.getId())
                    .where("referencia", detalle.getId())
                    .where("tipo", Variables.ANEXO)
                    .unicoResultado(Boolean.TRUE);

            SolicitudCodigo solicitudCodigo = (SolicitudCodigo) service.methodPOST(busquedaCodigo.build(),
                    SisVars.wsInterna.concat("busquedas/findBy"), SolicitudCodigo.class);

            if (solicitudCodigo != null) {
                JsfUtil.addErrorMessage("Error", "Ya se ha agregado un código QR para este documento.");
                return;
            }

            this.anexoQR = detalle;
            this.anexoQR.setCodigoVerificacion(Utils.codigoVerificacion(12));

            ArchivoDocs docs = documentalService.consultarArchivo(new ArchivoDocs(anexoQR.getArchivo()));

            if (!docs.getFormato().equalsIgnoreCase("PDF")) {
                JsfUtil.addErrorMessage("Error", "Solamente se pueden generar códigos QR en archivos PDF.");
                return;
            }

            if (docs != null && Utils.isNotEmptyString(docs.getRuta())) {

                urlQR = JsfUtil.getHostContextUrl() + "public/pdfjs/viewer.html?file=" + JsfUtil.getHostContextUrl() + "archivoWS&imagen=" + JsfUtil.getHostContextUrl() + "rest/imagenCP/qr/" + anexoQR.getCodigoVerificacion();

                ss.setNombreDocumento(anexoQR.getDescripcion());
                ss.setUrlWebService(Utils.getUrlDownloadFile(docs.getRuta()));
                ss.setContentType("application/pdf");

                ss.agregarParametro("id", anexoQR.getId());
                ss.agregarParametro("tipo", Variables.ANEXO);
                ss.agregarParametro("solicitud", anexoQR.getSolicitud().getId());
                ss.agregarParametro("guardarCodigo", Boolean.TRUE);
                ss.agregarParametro("codigo", anexoQR.getCodigoVerificacion());
                ss.agregarParametro("descripcion", anexoQR.getNombrearchivo());
                ss.agregarParametro("url", urlQR);

                JsfUtil.openDialog("/resources/dialog/dlgSellarDocumento.xhtml", null, "80%", "95%");
            }
        } else {
            JsfUtil.addErrorMessage("Error", "No existe el documento generado.");
        }
    }

    public void seleccionarPdfSellado(SelectEvent event) {
        String docs = (String) event.getObject();
        if (docs != null) {
            anexoQR.setArchivo(docs);
            anexoQR.setFormato(SisVars.PDF);
            anexoQR.setUsuarioModifica(session.getName_user());
            anexoQR.setFechaModifica(new Date());
            guardar(anexoQR);
        }
    }

    // Comunicaciones
    public void crearComunicado() {

        Map<String, List<String>> params = new HashMap<>();
        params.put("idPredio", List.of(predio.getId().toString()));
        params.put("idSolServ", List.of(solicitudServicio.getId().toString()));

        ss.agregarParametro("SOLICITANTE", solicitudServicio.getPersona().getId());
        if (servicioFormato != null) {
            ss.agregarParametro("ASUNTO", servicioFormato.getCodigo());
            ss.agregarParametro("PLANTILLA", servicioFormato.getTexto());
            ss.agregarParametro("TRAMITE", solicitudServicio.getTramite());
        }

//        ss.addParametro("SOLICITANTE", solicitudServicio.getPersonaSolicitante().getId());

        Utils.openDialog("/resources/dialog/dlgComunicaciones", "80%", "95%", params);
    }

    public List<ServicioFormato> consultarServicioFormato() {
        BusquedaModel.Builder busqueda = BusquedaModel.builder("ServicioFormato")
                .where("servicio.id", solicitudServicio.getServicio().getId())
                .where("estado", Variables.ACTIVO)
                .order("id", "DESC");

        List<ServicioFormato> temp = (List<ServicioFormato>) this.service.methodListPOST(busqueda.build(),
                SisVars.wsInterna.concat("busquedas/findBy"), ServicioFormato[].class);
        List<ServicioFormato> formatos = new ArrayList<>();
        if (Utils.isNotEmpty(temp)) {

            formatos.addAll(temp);

            for (ServicioFormato sf : formatos) {
                if (sf.getFormato() != null) {
                    busqueda = BusquedaModel.builder("PlantillaReporte")
                            .where("id", sf.getFormato())
                            .where("estado", Variables.ACTIVO)
                            .order("id", "DESC").unicoResultado(Boolean.TRUE);

                    PlantillaReporte p = (PlantillaReporte) this.service.methodPOST(busqueda.build(),
                            SisVars.wsAdministrativo.concat("busquedas/findBy"), PlantillaReporte.class);
                    if (p != null) {
                        sf.setTexto(p.getTexto());
                        sf.setCodigo(p.getCode());
                    }
                }
            }

        }

        return formatos;
    }

    public void consultarComunicaciones() {
        comunicaciones = consultarDetallesSolicitud(Variables.COMUNICACION);
    }

    public void seleccionarComunicacion(SelectEvent event) {
        NotificacionDoc comunicacion = null;
        try {
            comunicacion = (NotificacionDoc) event.getObject();
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (Utils.isNotEmpty(comunicaciones)) {
            for (SolicitudDetalle sd : comunicaciones) {
                if (sd.getComunicacion().equals(comunicacion.getId())) {
                    JsfUtil.addErrorMessage("Error", "El documento " + comunicacion.getAsunto() + " ya ha sido agregado a este trámite.");
                    return;
                }
            }
        }

        BusquedaModel.Builder busqueda = BusquedaModel.builder("SolicitudDetalle")
                .where("comunicacion", comunicacion.getId())
                .where("tipo", Variables.COMUNICACION)
                .where("estado", Variables.ACTIVO).unicoResultado(Boolean.TRUE);

        SolicitudDetalle existe = (SolicitudDetalle) this.service.methodPOST(busqueda.build(),
                SisVars.wsInterna.concat("busquedas/findBy"), SolicitudDetalle.class);

        if (existe != null) {
            JsfUtil.addErrorMessage("Error", "El documento " + comunicacion.getAsunto() + " ya ha sido agregado en otro trámite.");
            return;
        }

        try {
            SolicitudDetalle nuevoDetalle = new SolicitudDetalle();

            nuevoDetalle.setFormato(ReporteFormato.PDF.getDescripcion());
            nuevoDetalle.setArchivo(comunicacion.getArchivo());
            nuevoDetalle.setNombrearchivo(comunicacion.getAsunto());
            nuevoDetalle.setEstado(Variables.ACTIVO);
            nuevoDetalle.setTipo(Variables.COMUNICACION);
            nuevoDetalle.setRechazado(Boolean.FALSE);
            nuevoDetalle.setSolicitud(new SolicitudServicio(solicitudServicio.getId()));
            nuevoDetalle.setAnexo(new ServicioAdjunto(14L));
            nuevoDetalle.setComunicacion(comunicacion.getId());
            nuevoDetalle.setDescripcion(comunicacion.getAsunto());
            nuevoDetalle.setFechaRegistro(new Date());
            nuevoDetalle.setUsuarioRegistro(session.getName_user());
            nuevoDetalle.setId(guardar(nuevoDetalle));
            JsfUtil.addInformationMessage("Info", "La comunicación ha sido agregada al trámite.");
        } catch (Exception e) {
            e.printStackTrace();
        }

        consultarComunicaciones();
        consultarFirmaDocsPendientes();
        consultarFirmaDocsFinalizados();
    }

    public void visualizarDocumentoDetalle(SolicitudDetalle documento) {

        if (documento.getArchivo() != null && Utils.isNotEmptyString(documento.getArchivo())) {
            ArchivoDocs docs = documentalService.consultarArchivo(new ArchivoDocs(documento.getArchivo()));
            if (docs != null && Utils.isNotEmptyString(docs.getRuta())) {
                ss.borrarDatos();
                ss.setContentType(Utils.getExtension(docs.getRuta()).getExtension());
                ss.setNombreDocumento(docs.getNombre());
                ss.setUrlWebService(Utils.getUrlDownloadFile(docs.getRuta()));
                JsfUtil.redirectNewTab(SisVars.urlbase + "archivoWS");
            }
        } else {
            JsfUtil.addErrorMessage("Error", "No existe el documento.");
        }
    }

    public void descargarDocumentoDetalle(SolicitudDetalle documento) {
        if (documento != null && Utils.isNotEmptyString(documento.getArchivo())) {
            ArchivoDocs docs = documentalService.consultarArchivo(new ArchivoDocs(documento.getArchivo()));
            if (docs != null && Utils.isNotEmptyString(docs.getRuta())) {
                JsfUtil.redirectNewTab(Utils.getUrlDownloadFile(docs.getRuta()));
            }
        }
    }

    public void eliminarComunicacion(SolicitudDetalle comunicacion) {
        if (comunicacion.getId() != null) {
            comunicacion.setUsuarioModifica(session.getName_user());
            comunicacion.setFechaModifica(new Date());
            comunicacion.setEstado(Variables.INACTIVO);
            guardar(comunicacion);
        }
        consultarComunicaciones();
        consultarFirmaDocsPendientes();
        consultarFirmaDocsFinalizados();
        JsfUtil.addInformationMessage("Info", "La comunicación ha sido eliminada del trámite.");
    }

    public void editarComunicacion(SolicitudDetalle documento) {
        ss.agregarParametro("IDNOTIFICACION", documento.getComunicacion());
        Map<String, List<String>> params = new HashMap<>();
        params.put("idPredio", List.of(predio.getId().toString()));
        params.put("idSolServ", List.of(solicitudServicio.getId().toString()));

        Utils.openDialog("/resources/dialog/dlgComunicaciones", "80%", "95%", params);
    }

    public void seleccionarComunicacionEditada(SelectEvent event) {
        NotificacionDoc comunicacion = null;
        try {
            comunicacion = (NotificacionDoc) event.getObject();
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (Utils.isNotEmpty(comunicaciones)) {
            SolicitudDetalle detalleComunicacion = null;
            for (SolicitudDetalle sd : comunicaciones) {
                if (sd.getComunicacion().equals(comunicacion.getId())) {
                    detalleComunicacion = sd;
                    break;
                }
            }
            if (detalleComunicacion != null) {
                detalleComunicacion.setArchivo(comunicacion.getArchivo());
                detalleComunicacion.setNombrearchivo(comunicacion.getAsunto());
                detalleComunicacion.setDescripcion(comunicacion.getAsunto());
                detalleComunicacion.setFechaModifica(new Date());
                detalleComunicacion.setUsuarioModifica(session.getName_user());
                detalleComunicacion.setId(guardar(detalleComunicacion));
                JsfUtil.addInformationMessage("Info", "La comunicación ha sido editada correctamente.");
            }
        }
        consultarComunicaciones();
        consultarFirmaDocsPendientes();
        consultarFirmaDocsFinalizados();
    }

    // Firmas electrónicas
    public List<FirmaDocumento> consultarDocumentos(String estado) {
        List<FirmaDocumento> firmas = new ArrayList<>();

        //Consulta de firmas de documentos del tramite
        if (Utils.isNotEmpty(anexos)) {
            for (SolicitudDetalle sd : anexos) {
                BusquedaModel busqueda =  BusquedaModel.builder("FirmaDocumento")
                        .where("estado.codigo", estado)
                        .where("referencia", sd.getId())
                        .where("tipo.codigo", new BusquedaModel.WhereCondition("EQ", Arrays.asList(Variables.FIRMA_ANEXO_SOLICITUD)))
                        .order("id", "DESC")
                        .build();

                LazyModelWS dets = new LazyModelWS<>(FirmaDocumento[].class,
                        busqueda, session.getToken(), session.getName_user(), SisVars.wsInterna);

                List temp = dets.getAllData();

                if (Utils.isNotEmpty(temp)) {
                    firmas.addAll(temp);
                }
            }
        }

        //Consulta de firmas de documentos de las comunicaciones si es que existen
        if (Utils.isNotEmpty(comunicaciones)) {
            List<Object> idscomunicaciones = comunicaciones.stream()
                    .map(SolicitudDetalle::getComunicacion)
                    .collect(Collectors.toList());

            BusquedaModel busqueda =  BusquedaModel.builder("FirmaDocumento")
                    .where("estado.codigo", estado)
                    .where("tipo.codigo", new BusquedaModel.WhereCondition("EQ", Arrays.asList(Variables.FIRMA_DOCUMENTAL_COMUNICACIONES)))
                    .where("referencia", new BusquedaModel.WhereCondition("IN", idscomunicaciones))
                    .order("id", "DESC")
                    .build();

            LazyModelWS dets = new LazyModelWS<>(FirmaDocumento[].class, busqueda, session.getToken(), session.getName_user(), SisVars.wsInterna);

            List temp = dets.getAllData();

            if (Utils.isNotEmpty(temp)) {
                firmas.addAll(temp);
            }
        }
        return firmas;
    }

    public void consultarFirmaDocsPendientes() {
        firmaDocumentos = new ArrayList<>();
        firmaDocumentos.addAll(consultarDocumentos(Variables.firmaEstadoPendiente));
    }

    public void consultarFirmaDocsFinalizados() {
        firmaDocumentosFinalizados = new ArrayList<>();
        firmaDocumentosFinalizados.addAll(consultarDocumentos(Variables.firmaEstadoFinalizada));
    }

    public void firmarDocumentoSinBloquear(FirmaDocumento firmaDocumento) {
        firmaEService.firmarDocumentoSinBloquear(firmaDocumento);
    }

    public void verDocumento(FirmaDocumento firmaDocumento) {
        firmaEService.visualizarDocumento(firmaDocumento.getDocumento(), firmaDocumento.getMotivo());
    }

    public void archivoFirmado(SelectEvent event) {
        firmaEService.archivoFirmado(event);
        consultarAnexos();
        consultarComunicaciones();
        consultarFirmaDocsPendientes();
        consultarFirmaDocsFinalizados();
        consultarDocumentos();
        JsfUtil.addInformationMessage("Info", "El archivo ha sido firmado correctamente.");
    }

    private List<FirmaDocumento> consultarFirmasPendientes() {
        return firmaDocumentos.stream()
                .filter(f -> f.getServidor().equals(session.getServidor().getId()))
                .collect(Collectors.toList());
    }

    public void actualizarPredio() {
        if (Utils.isEmptyString(claveCatastral)) {
            JsfUtil.addErrorMessage("Error", "Debe ingresar una clave catastral.");
            return;
        }

        try {
            CatPredio px = this.catastroServices.getPredioByClaveCat(this.claveCatastral);
            if (px != null) {
                this.predio = px;
                JsfUtil.addInformationMessage("Info", "El predio ha sido actualizado correctamente.");

                this.solicitudServicio.setPredio(predio.getId());
                this.solicitudServicio.setUsuarioModifica(this.session.getNameUser());
                this.solicitudServicio.setFechaModifica(new Date());

                guardar(solicitudServicio);

                this.claveCatastral = null;
            } else {
                JsfUtil.addErrorMessage("Error", "No se ha encontrado el predio con clave catastral " + this.claveCatastral);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void abrirGisimi() {
        if (predio != null) {
            if (predio.getClaveCat() != null) {
                if (Utils.isNotEmptyString(predio.getClaveCat())) {
                    /*String url = "https://gisimi.ibarra.gob.ec/GsVisor.php/sfGuardAuth/IngresoExternoEmb?username=SISAC&password=SISAC&clave_catastral="
                          + predio.getClaveCatastral();*/
                    String url = "https://gisimi.ibarra.gob.ec/GsVisor.php/sfGuardAuth/IngresoExternoEmb?username=VENTANILLAU&password=VENTANILLAU&clave_catastral="
                            + predio.getClaveCat();
                    JsfUtil.redirectNewTab(url);
                } else {
                    JsfUtil.messageError(null, "No existe la clave catastral.", "");
                }
            } else {
                JsfUtil.messageError(null, "No existe la clave catastral.", "");
            }
        } else {
            JsfUtil.messageError(null, "El predio no existe.", "");
        }
    }

    public void openDlgObservaciones(String tipo) {
        switch (tipo) {
            case "RECHAZAR":
                setOpcion(3);
                mantenerEstado = false;
                escogerSubproceso = false;
                break;
            case "APROBAR_INFORME":
            case "INSPECCION":
                setOpcion(2);
                mantenerEstado = false;
                escogerSubproceso = false;
                break;
            case "CORREGIR_INFORME":
            case "ACTUALIZACION_PREDIAL":
                setOpcion(1);
                mantenerEstado = false;
                escogerSubproceso = true;
                break;
            case "MANTENER_ESTADO":
                setOpcion(null);
                mantenerEstado = true;
                escogerSubproceso = false;
                break;
            case "FINALIZAR_TRAMITE":
                if (Utils.isEmptyString(solicitudServicio.getInforme())) {
                    JsfUtil.addErrorMessage("Error", "Debe ingresar la respuesta a la solicitud.");
                    return;
                }

                if (Utils.isEmpty(documentosSeleccionados)) {
                    JsfUtil.addErrorMessage("Error", "Debe seleccionar el documento para ser enviado.");
                    return;
                }
                break;
            case "CERTIFICADO":
                if (Utils.isEmpty(anexos)) {
                    JsfUtil.addErrorMessage("Error", "Debe generar el certificado antes de finalizar el trámite.");
                    return;
                }

                if (Utils.isEmpty(firmaDocumentosFinalizados)) {
                    JsfUtil.addErrorMessage("Error", "Tiene firmas pendientes en esta tarea.");
                    return;
                }

                if (Utils.isEmptyString(solicitudServicio.getInforme())) {
                    JsfUtil.addErrorMessage("Error", "Debe ingresar la respuesta a la solicitud.");
                    return;
                }

                if (Utils.isEmpty(documentosSeleccionados)) {
                    JsfUtil.addErrorMessage("Error", "Debe seleccionar el documento para ser enviado.");
                    return;
                }
                break;
            default:
                mantenerEstado = false;
                setOpcion(null);
                escogerSubproceso = false;
                break;
        }
        JsfUtil.executeJS("PF('obs').show();");
    }


    // <editor-fold defaultstate="collapsed" desc="Getter and Setter">

    public HistoricoTramites getHt() {
        return ht;
    }

    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

    public ServletSession getSs() {
        return ss;
    }

    public void setSs(ServletSession ss) {
        this.ss = ss;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public List<Observaciones> getObservacionesGenerales() {
        return observacionesGenerales;
    }

    public void setObservacionesGenerales(List<Observaciones> observacionesGenerales) {
        this.observacionesGenerales = observacionesGenerales;
    }

    public TareasActivas getTareaSeleccionada() {
        return tareaSeleccionada;
    }

    public void setTareaSeleccionada(TareasActivas tareaSeleccionada) {
        this.tareaSeleccionada = tareaSeleccionada;
    }

    public void setOpcion(Integer opcion) {
        this.opcion = opcion;
    }

    public Integer getOpcion() {
        return opcion;
    }

    public List<AclUser> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<AclUser> usuarios) {
        this.usuarios = usuarios;
    }

    public AclUser getUsuarioSeleccionado() {
        return usuarioSeleccionado;
    }

    public void setUsuarioSeleccionado(AclUser usuarioSeleccionado) {
        this.usuarioSeleccionado = usuarioSeleccionado;
    }

    public OrdenTrabajo getOrden() {
        return orden;
    }

    public void setOrden(OrdenTrabajo orden) {
        this.orden = orden;
    }

    public List<SolicitudDetalle> getComunicaciones() {
        return comunicaciones;
    }

    public void setComunicaciones(List<SolicitudDetalle> comunicaciones) {
        this.comunicaciones = comunicaciones;
    }

    public List<FirmaDocumento> getFirmaDocumentosFinalizados() {
        return firmaDocumentosFinalizados;
    }

    public void setFirmaDocumentosFinalizados(List<FirmaDocumento> firmaDocumentosFinalizados) {
        this.firmaDocumentosFinalizados = firmaDocumentosFinalizados;
    }

    public List<FirmaDocumento> getFirmaDocumentos() {
        return firmaDocumentos;
    }

    public void setFirmaDocumentos(List<FirmaDocumento> firmaDocumentos) {
        this.firmaDocumentos = firmaDocumentos;
    }

    public List<ServicioInformacionDto> getAdjuntosCorregir() {
        return adjuntosCorregir;
    }

    public void setAdjuntosCorregir(List<ServicioInformacionDto> adjuntosCorregir) {
        this.adjuntosCorregir = adjuntosCorregir;
    }

    public String getRechazo() {
        return rechazo;
    }

    public void setRechazo(String rechazo) {
        this.rechazo = rechazo;
    }

    public Date getFechaMaximaRespuesta() {
        return fechaMaximaRespuesta;
    }

    public void setFechaMaximaRespuesta(Date fechaMaximaRespuesta) {
        this.fechaMaximaRespuesta = fechaMaximaRespuesta;
    }

    public boolean isMantenerEstado() {
        return mantenerEstado;
    }

    public void setMantenerEstado(boolean mantenerEstado) {
        this.mantenerEstado = mantenerEstado;
    }

    public RespuestaWs getCorreosSolicitante() {
        return correosSolicitante;
    }

    public void setCorreosSolicitante(RespuestaWs correosSolicitante) {
        this.correosSolicitante = correosSolicitante;
    }

    public SolicitudDetalle getAnexoQR() {
        return anexoQR;
    }

    public void setAnexoQR(SolicitudDetalle anexoQR) {
        this.anexoQR = anexoQR;
    }

    public List<SolicitudDetalle> getAdjuntos() {
        return adjuntos;
    }

    public void setAdjuntos(List<SolicitudDetalle> adjuntos) {
        this.adjuntos = adjuntos;
    }

    public String getDescripcionAdjunto() {
        return descripcionAdjunto;
    }

    public void setDescripcionAdjunto(String descripcionAdjunto) {
        this.descripcionAdjunto = descripcionAdjunto;
    }

    public UploadedFile getArchivoCargado() {
        return archivoCargado;
    }

    public void setArchivoCargado(UploadedFile archivoCargado) {
        this.archivoCargado = archivoCargado;
    }

    public List<SolicitudDetalle> getAnexos() {
        return anexos;
    }

    public void setAnexos(List<SolicitudDetalle> anexos) {
        this.anexos = anexos;
    }

    public String getUrlQR() {
        return urlQR;
    }

    public void setUrlQR(String urlQR) {
        this.urlQR = urlQR;
    }

    public List<SolicitudDetalle> getDocumentosSeleccionados() {
        return documentosSeleccionados;
    }

    public void setDocumentosSeleccionados(List<SolicitudDetalle> documentosSeleccionados) {
        this.documentosSeleccionados = documentosSeleccionados;
    }

    public List<SolicitudDetalle> getDocumentosSolicitud() {
        return documentosSolicitud;
    }

    public void setDocumentosSolicitud(List<SolicitudDetalle> documentosSolicitud) {
        this.documentosSolicitud = documentosSolicitud;
    }

    public List<ServicioInformacionDto> getServicioInformacionTramite() {
        return servicioInformacionTramite;
    }

    public void setServicioInformacionTramite(List<ServicioInformacionDto> servicioInformacionTramite) {
        this.servicioInformacionTramite = servicioInformacionTramite;
    }

    public ServicioFormato getServicioFormato() {
        return servicioFormato;
    }

    public void setServicioFormato(ServicioFormato servicioFormato) {
        this.servicioFormato = servicioFormato;
    }

    public List<ServicioFormato> getFormatosEncontrados() {
        return formatosEncontrados;
    }

    public void setFormatosEncontrados(List<ServicioFormato> formatosEncontrados) {
        this.formatosEncontrados = formatosEncontrados;
    }

    public SolicitudServicio getSolicitudServicio() {
        return solicitudServicio;
    }

    public void setSolicitudServicio(SolicitudServicio solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
    }

    public String getClaveCatastral() {
        return claveCatastral;
    }

    public void setClaveCatastral(String claveCatastral) {
        this.claveCatastral = claveCatastral;
    }

    public String getCorreoAdicional() {
        return correoAdicional;
    }

    public void setCorreoAdicional(String correoAdicional) {
        this.correoAdicional = correoAdicional;
    }

    public String getOpcionArchivo() {
        return opcionArchivo;
    }

    public void setOpcionArchivo(String opcionArchivo) {
        this.opcionArchivo = opcionArchivo;
    }

    public String getSubprocesoSeleccionado() {
        return subprocesoSeleccionado;
    }

    public void setSubprocesoSeleccionado(String subprocesoSeleccionado) {
        this.subprocesoSeleccionado = subprocesoSeleccionado;
    }

    public boolean isEscogerSubproceso() {
        return escogerSubproceso;
    }

    public void setEscogerSubproceso(boolean escogerSubproceso) {
        this.escogerSubproceso = escogerSubproceso;
    }

    // </editor-fold>

}
