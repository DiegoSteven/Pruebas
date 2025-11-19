/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.managedbeans;


import com.origami.common.lazy.LazyModelWS;
import com.origami.common.models.Correo;
import com.origami.common.models.commons.Busqueda;
import com.origami.common.service.FirmaElectronicaService;
import com.origami.common.service.interfaces.RestService;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.common.util.Variables;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatEscritura;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.view.SolicitudServicio;
import com.origami.sgm.entities.view.Tarea;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.procesos.ventanilla.models.*;
import com.origami.catastro.extras.procesos.ventanilla.services.*;
import org.primefaces.PrimeFaces;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.file.UploadedFile;

import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Copia del proceso de la ventanilla
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class DlgComunicacionMB implements Serializable {

    private static final Logger LOGGER = Logger.getLogger(DlgComunicacionMB.class.getName());
    @Inject
    private UserSession us;
    @Inject
    private ServletSession ss;
    @Inject
    protected UserSession session;
    @Inject
    protected DocumentalService documentoService;
    @Inject
    private NotificacionesService service;
    @Inject
    private FirmaDocumentoService firmaService;
    @Inject
    private TalentoHumanoService talentoHumanoService;
    @Inject
    private BpmnService bpmnService;
    @Inject
    private FirmaElectronicaService firmaEService;
    @Inject
    protected AsyncServices asyncServices;
    @Inject
    private RestService restService;
    @Inject
    private CatastroServices catastroService;
    @Inject
    AppServices appServices;

    private LazyModelWS<NotificacionDoc> lazy;
    private LazyModelWS<Servidor> lazyServidor;
    private Busqueda filterLazy;
    private String solicitud;
    private NotificacionDoc notificacion;
    private String seccion;
    private String descripcion;
    private UploadedFile file;
    private NotificacionDoc entity;
    private ServidorDatos servidor;
    private FirmaDocumento documentoFirmar;
    private FirmaElectronica firmaElectronica;
    private NotificacionDestinatarios objeto;

    private List<TipoDocumento> tiposDocumentos;
    private List<FirmaDocumento> firmaDocumentos;
    private List<NotificacionAnexos> anexos;
    private List<NotificacionDestinatarios> responsables;
    private List<NotificacionDestinatarios> destinatarios;
    private List<NotificacionDestinatarios> destinatariosCC;
    private List<NotificacionReferencias> referencias;
    // documentos de procesos de contratacion

    private String tipoCargaAnexo;

    private Long idUSerLogeado;
    // tareas
    protected Tarea tarea;
    private Long idNotificacion;
    private String tramite;
    private List<PlantillaReporte> plantillas;
    private List<PlantillaReporte> plants;
    private CatPredio predio;
    private Persona persona;
    private SolicitudServicio solServ;

    @PostConstruct
    public void init() {
        if (!JsfUtil.isAjaxRequest()) {
            if (session.getServidor() == null) {
                session.iniciarDatosServidor();
            }
            servidor = us.getServidor();
            solicitud = "Memorando";
            seccion = "NUEVA_COMUNICACION";
            idUSerLogeado = us.getServidor().getId();
            if (ss.tieneParametro("TAREA")) {
                tarea = (Tarea) ss.getParametros().get("TAREA");
            }
            if (ss.tieneParametro("TRAMITE")) {
                tramite = (String) ss.getParametros().get("TRAMITE");
            }
            if (ss.tieneParametro("IDNOTIFICACION")) {
                idNotificacion = (Long) ss.getParametros().get("IDNOTIFICACION"); // va a editarlo
                entity = new NotificacionDoc();
                entity.setId(idNotificacion);
                seccion = "NUEVA_COMUNICACION";
            }

            String[] listaIdPredio = FacesContext.getCurrentInstance()
                    .getExternalContext().getRequestParameterValuesMap().get("idPredio");

            List<String> idPredio = Arrays.asList(listaIdPredio);

            predio = catastroService.getPredioId(Long.valueOf(idPredio.get(0)));

            String[] listaIdSolServ = FacesContext.getCurrentInstance()
                    .getExternalContext().getRequestParameterValuesMap().get("idSolServ");

            List<String> idSolServ = Arrays.asList(listaIdSolServ);

            solServ = bpmnService.cargarDatosSolicitudById(Long.valueOf(idSolServ.get(0)));

            cargarBandeja();
            cargarDatosComunicaciones();
            cargarSolicitante();
        }
    }

    public void loadList() {
        firmaDocumentos = new ArrayList<>();
        anexos = new ArrayList<>();
        responsables = new ArrayList<>();
        destinatarios = new ArrayList<>();
        destinatariosCC = new ArrayList<>();
        referencias = new ArrayList<>();
    }

    public void nuevaComunicacion() {
        if (entity != null) {
            entity = null;
        }
        seccion = "NUEVA_COMUNICACION";
        cargarDatosComunicaciones();
    }

    public void cargarDatosContenido() {

        try {

            reemplazar(CodigoPlantilla.NUM_IDENTIFICACION_PROP.getNombre(),
                    predio.getIdentificacionPropietarios(), "*** identificación no registrada ***");

            reemplazar(CodigoPlantilla.CIUDADANO.getNombre(),
                    solServ.getPersona().getNombreCompleto(), "*** nombre no registrado ***");

            reemplazar(CodigoPlantilla.NUM_IDENTIFICACION.getNombre(),
                    solServ.getPersona().getNumIdentificacion(), "*** identificación no registrada ***");

            reemplazar(CodigoPlantilla.CLAVE_CATASTRAL.getNombre(),
                    predio.getClaveCat(), "*** clave catastral no registrada ***");

            reemplazar(CodigoPlantilla.DIRECCION.getNombre(),
                    predio.getDireccionPredio(), "*** dirección no registrada ***");

            reemplazar(CodigoPlantilla.NUM_TRAMITE.getNombre(),
                    solServ.getTramite(), "*** No. trámite no registrado ***");

            reemplazar(CodigoPlantilla.PARROQUIA.getNombre(),
                    predio.getCatParroquia().getDescripcion(), "*** parroquia no registrada ***");

            String sector = predio.getCiudadela() != null ? predio.getCiudadela().getNombre() :
                    Utils.isNotEmptyString(predio.getUrbSecnew()) ? predio.getUrbSecnew() :
                            "*** barrio o sector no registrado ***";

            reemplazar(CodigoPlantilla.SECTOR.getNombre(), sector, "*** barrio o sector no registrado ***");

            reemplazar(CodigoPlantilla.PROPIETARIO.getNombre(),
                    predio.getNombrePropietarios(), "*** nombre no registrado ***");

            CatEscritura ultima = predio.getCatEscrituraCollection() != null
                    ? predio.getCatEscrituraCollection().stream()
                    .max(Comparator.comparing(CatEscritura::getIdEscritura))
                    .orElse(null)
                    : null;

            reemplazar(CodigoPlantilla.NOTARIA.getNombre(),
                    ultima != null ? ultima.getNotaria() : null, "*** no registrada ***");

            reemplazar(CodigoPlantilla.FECHA_ESCRITURA.getNombre(),
                    ultima != null && ultima.getFecEscritura() != null
                            ? Utils.dateFormatPattern("dd/MM/yyyy", ultima.getFecEscritura())
                            : null,
                    "*** no registrada ***");

            reemplazar(CodigoPlantilla.FECHA_INCRIPCION.getNombre(),
                    ultima != null && ultima.getFecInscripcion() != null
                            ? Utils.dateFormatPattern("dd/MM/yyyy", ultima.getFecInscripcion())
                            : null,
                    "*** no registrada ***");


            reemplazar(CodigoPlantilla.CEDULA_PROP_ANTERIOR.getNombre(),
                    predio.getCedulaPropAnterior(), "*** cédula propietario anterior no registrado ***");

            reemplazar(CodigoPlantilla.PROP_ANTERIOR.getNombre(),
                    predio.getPropAnteriorPredio(), "*** nombre propietario anterior no registrado ***");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void reemplazar(String etiqueta, String valor, String mensajeSiNulo) {
        entity.setContenido(entity.getContenido().replace(etiqueta, Utils.isEmptyString(valor) ? mensajeSiNulo : valor));
    }

    public void cargarAnexos() {
        if (!Utils.isNotEmpty(anexos)) {

        }
    }

    public void cargarDatosComunicaciones() {
        try {
            firmaDocumentos = new ArrayList<>();
            destinatarios = new ArrayList<>();
            destinatariosCC = new ArrayList<>();
            anexos = new ArrayList<>();
            referencias = new ArrayList<>();
            responsables = new ArrayList<>();

            if (ss.tieneParametro("SOLICITANTE")) {
                Long idPersona = (Long) ss.getParametros().get("SOLICITANTE");
                persona = appServices.consultarPersonaXid(idPersona);
            }

            if (entity != null && entity.getId() != null) {
                entity = service.findNotificacion(entity.getId());
                servidor = service.findServidorDatos(new Servidor(entity.getIdServidor()));
                this.getArchivosParaFirma();

                List<NotificacionDestinatarios> lista = service.findResponsables(entity.getId());
                if (Utils.isNotEmpty(lista)) {
                    responsables.addAll(lista);
                }

                List<NotificacionDestinatarios> lista1 = service.findDestinatariosPara(entity.getId());
                if (Utils.isNotEmpty(lista1)) {
                    destinatarios.addAll(lista1);
                }

                List<NotificacionDestinatarios> lista2 = service.findDestinatariosCC(entity.getId());
                if (Utils.isNotEmpty(lista2)) {
                    destinatariosCC.addAll(lista2);
                }

                List<NotificacionAnexos> lista3 = service.findAnexos(entity.getId());
                if (Utils.isNotEmpty(lista3)) {
                    anexos.addAll(lista3);
                }

                List<NotificacionReferencias> lista4 = service.findReferencias(entity.getId());
                if (Utils.isNotEmpty(lista4)) {
                    referencias.addAll(lista4);
                }

                //JsfUtil.update("pnlDatos");
            } else {
                entity = new NotificacionDoc();
                this.loadList();
                // Campos por defecto
                entity.setMargenTop(30);
                entity.setMargenLeft(20);
                entity.setMargenRight(20);
                entity.setMargenBottom(20);
                entity.setZoom(0.9);
                entity.setMotivo("RESPUESTA");
                entity.setPrioridad(1); //PERSONAL  

                if (ss.tieneParametro("IDPERSDIRECTOR")) {
                    Servidor s = talentoHumanoService.obtenerServidorXidPersona((Long) ss.getParametros().get("IDPERSDIRECTOR"));
                    servidor = talentoHumanoService.findServidorDatosById(s.getId());
                    System.out.println("// IDPERSDIRECTOR servidor " + servidor.getNombresCompletos());
                } else {
                    servidor = us.getServidor();
                    System.out.println("us.getServidor() " + servidor.getId());
                }
                // En caso de necesitar poner el director como remitente
//                try {
//                    if (us.getServidor().getDireccionAdministrativa() != null) {
//                        if (us.getServidor().getDireccionAdministrativa().getDirector() != null) {
//
//                            ServidorDatos director = us.getServidor().getDireccionAdministrativa().getDirector();
//                            servidor = service.findServidorDatos(new Servidor(director.getId()));
//                            entity.setRemitente(new Persona(director.getId(), director.getIdentificacion(),
//                                    director.getNombres(), director.getApellidos()));
//                        }
//                    }
//                } catch (Exception e) {
//                }

                if (entity.getRemitente() == null || entity.getRemitente().getId() == null) {
                    entity.setRemitente(new Persona(servidor.getPersonaID(), servidor.getIdentificacion(),
                            servidor.getNombres(), servidor.getApellidos()));

                }

                entity.setRemitenteCargo(servidor.getCargo());
                entity.setRemitenteCorreo(servidor.getCorreoInstitucional());
                entity.setRemitenteUnidad(servidor.getUnidadAdministrativa());
                entity.setUnidadAdministrativa(servidor.getUnidadAdministrativaID());

                if (ss.tieneParametro("ASUNTO")) {
                    String asunto = (String) ss.getParametros().get("ASUNTO");
                    entity.setAsunto(asunto + " " + tramite);
                }
                if (ss.tieneParametro("PLANTILLA")) {
                    entity.setContenido((String) ss.getParametros().get("PLANTILLA"));
                    if (Utils.isNotEmptyString(entity.getContenido())) {
                        cargarDatosContenido();
                    }
                }

                if (Utils.isNotEmptyString(tramite)) {
                    entity.setTramite(tramite);
                }

                if (ss.tieneParametro("PARA")) {
                    Servidor s = talentoHumanoService.obtenerServidorXidPersona((Long) ss.getParametros().get("PARA"));
                    agregarPara(s);
                }
                if (ss.tieneParametro("PARA_SERVIDORES")) {
                    List<Servidor> servidores = ((List<Servidor>) ss.getParametros().get("PARA_SERVIDORES"));
                    for (Servidor s : servidores) {
                        agregarPara(s);
                    }
                }
                if (ss.tieneParametro("CC_PARA")) {
                    agregarCC((Servidor) ss.getParametros().get("CC_PARA"));
                }
            }

            tiposDocumentos = new ArrayList<>();
            tiposDocumentos = service.findTiposDocumentoActivos();
            if (!Utils.isNotEmpty(tiposDocumentos)) {
                tiposDocumentos = new ArrayList<>();
            }
//            ss.borrarDatos();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void cargarSolicitante() {
        try {
            if (ss.tieneParametro("SOLICITANTE")) {
                Long idPersona = (Long) ss.getParametros().get("SOLICITANTE");
                persona = appServices.consultarPersonaXid(idPersona);
                Servidor servirdorTemp = new Servidor();
                servirdorTemp.setPersona(persona);
                agregarPara(servirdorTemp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void updateDesde(SelectEvent event) {
        try {
            Servidor s = ((Servidor) event.getObject());
            if (s != null) {
                servidor = service.findServidorDatos(new Servidor(s.getId()));
                entity.setRemitente(new Persona(servidor.getIdentificacion(),
                        servidor.getNombres(), servidor.getApellidos()));
                entity.setRemitenteCargo(servidor.getCargo());
                entity.setRemitenteCorreo(servidor.getCorreoInstitucional());
                entity.setRemitenteUnidad(servidor.getUnidadAdministrativa());
                entity.setUnidadAdministrativa(servidor.getUnidadAdministrativaID());
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void agregarResponsable(SelectEvent event) {
        try {
            Servidor s = ((Servidor) event.getObject());
            if (this.entity.getRemitente().getNumIdentificacion().strip().equals(s.getPersona().getNumIdentificacion().strip())) {
                JsfUtil.addWarningMessage("No se puede agregar al mismo remitente para firmar como responsable.", "");
                return;
            }
            if (s != null) {
                ServidorDatos temp = service.findServidorDatos(new Servidor(s.getId()));
                if (Utils.isEmpty(responsables)) {
                    responsables = new ArrayList<>();
                }
                if (temp != null) {
                    objeto = new NotificacionDestinatarios();
                    objeto.setCargo(temp.getCargo());
                    objeto.setCedula(temp.getIdentificacion());
                    objeto.setCorreo(temp.getCorreoInstitucional());
                    objeto.setEstado(Boolean.TRUE);
                    objeto.setNombres(temp.getNombres().trim() + " " + temp.getApellidos().trim());
                    objeto.setPersona(temp.getPersonaID());
                    objeto.setTipoDestinatario("FIRMA");
                    objeto.setUnidad(temp.getUnidadAdministrativa());
                    objeto.setIdServidor(temp.getId());
                    responsables.add(objeto);
                }
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void agregarDestinatario(SelectEvent event) {
        try {
            Servidor s = ((Servidor) event.getObject());
            agregarPara(s);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void agregarPara(Servidor s) {
        if (s != null) {
            ServidorDatos temp = service.findServidorDatos(new Servidor(s.getId()));
            if (temp != null) {
                objeto = new NotificacionDestinatarios();
                objeto.setCargo(temp.getCargo());
                objeto.setCedula(temp.getIdentificacion());
                objeto.setCorreo(temp.getCorreoInstitucional());
                objeto.setEstado(Boolean.TRUE);
                objeto.setNombres(temp.getNombres().trim() + " " + temp.getApellidos().trim());
                objeto.setPersona(temp.getPersonaID());
                objeto.setTipoDestinatario("PARA");
                objeto.setUnidad(temp.getUnidadAdministrativa());
                objeto.setIdServidor(temp.getId());
                destinatarios.add(objeto);
            } else if (s.getPersona() != null) { //para el ciudadano
                objeto = new NotificacionDestinatarios();
                objeto.setCargo("CIUDADANO");
                objeto.setCedula(s.getPersona().getNumIdentificacion());
                objeto.setCorreo(s.getPersona().getCorreo());
                objeto.setEstado(Boolean.TRUE);
                
                if (s.getPersona().getApellido() != null) {
                    objeto.setNombres(s.getPersona().getNombre().trim() + " " + s.getPersona().getApellido().trim());
                } else {
                    objeto.setNombres(s.getPersona().getNombre().trim());
                }

                objeto.setPersona(s.getPersona().getId());
                objeto.setTipoDestinatario("PARA");
                destinatarios.add(objeto);
            }
        }
    }

    public void agregarDestinatarioCC(SelectEvent event) {
        try {
            Servidor s = ((Servidor) event.getObject());
            if (s != null) {
                ServidorDatos temp = service.findServidorDatos(new Servidor(s.getId()));
                if (temp != null) {
                    objeto = new NotificacionDestinatarios();
                    objeto.setCargo(temp.getCargo());
                    objeto.setCedula(temp.getIdentificacion());
                    objeto.setCorreo(temp.getCorreoInstitucional());
                    objeto.setEstado(Boolean.TRUE);
                    objeto.setNombres(temp.getNombres().trim() + " " + temp.getApellidos().trim());
                    objeto.setPersona(temp.getPersonaID());
                    objeto.setTipoDestinatario("CC");
                    objeto.setUnidad(temp.getUnidadAdministrativa());
                    objeto.setIdServidor(temp.getId());
                    destinatariosCC.add(objeto);
                }
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void agregarCC(Servidor s) {
        try {
            if (s != null) {
                ServidorDatos temp = service.findServidorDatos(new Servidor(s.getId()));
                if (temp != null) {
                    objeto = new NotificacionDestinatarios();
                    objeto.setCargo(temp.getCargo());
                    objeto.setCedula(temp.getIdentificacion());
                    objeto.setCorreo(temp.getCorreoInstitucional());
                    objeto.setEstado(Boolean.TRUE);
                    objeto.setNombres(temp.getNombres().trim() + " " + temp.getApellidos().trim());
                    objeto.setPersona(temp.getPersonaID());
                    objeto.setTipoDestinatario("CC");
                    objeto.setUnidad(temp.getUnidadAdministrativa());
                    objeto.setIdServidor(temp.getId());
                    destinatariosCC.add(objeto);
                }
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void removeResponsable(int indice) {
        try {
            NotificacionDestinatarios temp = responsables.remove(indice);
            if (temp.getId() != null) {
                temp.setEstado(Boolean.FALSE);
                service.guardarDestinatario(temp);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void removeDestinatario(int indice, NotificacionDestinatarios para) {
        try {
            NotificacionDestinatarios temp = destinatarios.remove(indice);
            if (temp.getId() != null) {
                temp.setEstado(Boolean.FALSE);
                service.guardarDestinatario(temp);
            }
            destinatarios.remove(para);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void removeDestinatarioCC(int indice) {
        try {
            NotificacionDestinatarios temp = destinatariosCC.remove(indice);
            if (temp.getId() != null) {
                temp.setEstado(Boolean.FALSE);
                service.guardarDestinatario(temp);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void vistaPrevia() {
        try {
            if (entity.getId() == null) {
                JsfUtil.messageError(null, "El documento debe estar guardado.", "");
            } else {
                guardarComunicacion();

                HtmlPdf htmlPdf = new HtmlPdf();
                htmlPdf.setId(entity.getId());
                htmlPdf.setMargenBottom(entity.getMargenBottom());
                htmlPdf.setMargenLeft(entity.getMargenLeft());
                htmlPdf.setMargenRight(entity.getMargenRight());
                htmlPdf.setMargenTop(entity.getMargenTop());
                htmlPdf.setZoom(entity.getZoom());

                byte[] reporte = (byte[]) restService.methodPOST(htmlPdf, SisVars.wsNotificaciones + "htmlPdf/generarPDF", byte[].class);
                ss.setContentType(ReporteFormato.PDF.getExtension());
                ss.setNombreDocumento(entity.getNumeroDocumento());
                ss.setReportePDF(reporte);

                JsfUtil.redirectNewTab(SisVars.urlbase + "ReporteWS");

            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void guardarComunicacionRegistrarFirma(Boolean aprobar) {
        guardarComunicacion();
        if (entity != null && entity.getId() != null) {
            registrarArchivo();
            if (aprobar) {
                enviarNotificacion();
            } else {
                seccion = "FIRMA_ELECTRONICA";
            }
        }
    }

    public void guardarComunicacion() {
        try {
            if (this.validarUnidadAdministrativa()) {
                JsfUtil.messageError(null, "No se pudo guardar el documento.", "");
                return;
            }
            if (destinatarios.isEmpty()) {
                JsfUtil.messageWarning(null, "La lista de destinatarios esta vacía.", "");
                return;
            }
            if (entity.getTipoDocumento() == null) {
                JsfUtil.messageWarning(null, "Es obligatorio seleccionar el tipo de documento.", "");
                return;
            }
            if (entity.getAsunto().isEmpty()) {
                JsfUtil.messageWarning(null, "Es obligatorio el campo asunto.", "");
                return;
            }
            if (entity.getContenido().isEmpty()) {
                JsfUtil.messageWarning(null, "Es obligatorio ingresar el contenido del documento.", "");
                return;
            }
            entity.setEstado(Variables.ESTADO_ELABORADO);
            entity.setFechaCreacion(new Date());
            entity.setIdServidor(servidor.getId());

            if (idNotificacion == null) { //add 31 d marzo
                entity.setUsuarioCreacion(us.getUserId());
            } else if (idNotificacion != null && entity.getUsuarioCreacion() == null) { //se agrega para evitar que se cmabie e
                entity.setUsuarioCreacion(us.getUserId());
            }

            entity.setRemitente(new Persona(servidor.getPersonaID()));
            entity.setRemitenteCargo(servidor.getCargo());
            entity.setRemitenteCorreo(servidor.getCorreoInstitucional());
            entity.setRemitenteUnidad(servidor.getUnidadAdministrativa());
            entity.setUnidadAdministrativa(servidor.getUnidadAdministrativaID());

            if (Utils.isEmptyString(entity.getTipo())) {
                entity.setTipo(Variables.ventanilla);
            }

            entity = service.guardarNotificacion(entity);
            if (entity != null && entity.getId() != null) {
                this.guardarNotificacionDestinatarios();
                JsfUtil.messageInfo(null, "Documento guardado con éxito.", "");
            } else {
                JsfUtil.messageError(null, "ERROR AL GUARDAR EL DOCUMENTO.", "");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
            JsfUtil.messageError(null, "ERROR AL GUARDAR DATOS.", "");
        }
    }

    public void guardarNotificacionDestinatarios() {
        try {

            if (Utils.isNotEmpty(responsables)) {
                for (NotificacionDestinatarios ob : responsables) {
                    ob.setNotificacion(entity);
                }
                List<NotificacionDestinatarios> lista = service.guardarDestinatarios(responsables);
                responsables = new ArrayList<>();
                responsables.addAll(lista);
            }

            if (Utils.isNotEmpty(destinatarios)) {
                for (NotificacionDestinatarios ob : destinatarios) {
                    ob.setNotificacion(entity);
                }
                List<NotificacionDestinatarios> lista1 = service.guardarDestinatarios(destinatarios);
                destinatarios = new ArrayList<>();
                destinatarios.addAll(lista1);
            }

            if (Utils.isNotEmpty(destinatariosCC)) {
                for (NotificacionDestinatarios ob : destinatariosCC) {
                    ob.setNotificacion(entity);
                }
                List<NotificacionDestinatarios> lista2 = service.guardarDestinatarios(destinatariosCC);
                destinatariosCC = new ArrayList<>();
                destinatariosCC.addAll(lista2);
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void openDlg(String dlg, String form, String ciudadanos) {
        try {
            Map<String, List<String>> params = new HashMap<>();
            params.put("ciudadanos", List.of(ciudadanos));
            Utils.openDialog("/resources/dialog/" + dlg, "60%", "450", params);
            //          PrimeFaces.current().ajax().update(form);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void registrarArchivo() {
        try {
            if (entity.getId() == null) {
                JsfUtil.messageWarning(null, "Se debe guardar primero el documento.", "");
            } else {
                if (Utils.isNotEmpty(firmaDocumentos)) {
                    for (FirmaDocumento f : firmaDocumentos) {
                        FirmaDocumento eliminarReferencias = new FirmaDocumento();
                        eliminarReferencias.setReferencia(f.getReferencia());
                        eliminarReferencias.setTipo(f.getTipo());
                        eliminarReferencias.setEstado(f.getEstado());
                        firmaService.eliminarDocumentos(eliminarReferencias);
                    }
                }

                this.setearTramite();
                if (ss.tieneParametro("DETALLE")) {
                    Map<String, Object> parametros = new HashMap<>();
                    parametros.put("DETALLE", "cert_secretaria");
                    entity.setParametros(parametros);

                }
                entity = service.registrarArchivo(entity);
                if (entity.getArchivo() != null) {
                    this.getArchivosParaFirma();
                    JsfUtil.messageInfo(null, "El documento se registró con éxito.", "");
                } else {
                    JsfUtil.messageError(null, "Error al registrar el documento.", "");
                }
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void getArchivosParaFirma() {
        try {
            if (entity.getId() != null) {
                firmaDocumentos = firmaService.consultarDocumentos(new FirmaDocumento(new CatalogoItem(
                        Variables.firmaDocumentalComunicaciones), entity.getId()));
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void verArchivoDocumental(FirmaDocumento doc) {
        try {
            ArchivoDocs docs = documentoService.consultarArchivo(new ArchivoDocs(doc.getDocumento()));
            if (docs != null && Utils.isNotEmptyString(docs.getRuta())) {
                ss.borrarDatos();
                ss.setNombreDocumento(doc.getMotivo());
                ss.setUrlWebService(Utils.getUrlDownloadFile(docs.getRuta()));
                JsfUtil.redirectNewTab(SisVars.urlbase + "ReporteWS");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void firmarDocumentoSinBloquear(FirmaDocumento firmaDocumento) {
        firmaEService.firmarDocumentoSinBloquear(firmaDocumento);
    }

    public void archivoFirmado(SelectEvent event) {
        try {
            this.firmarArchivo(event);
            this.getArchivosParaFirma();
            entity = service.findNotificacion(entity.getId());
            this.enviarNotificacion();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void firmarArchivo(SelectEvent event) {
        try {
            FirmaElectronica fe = (FirmaElectronica) event.getObject();
            if (fe != null) {
                String[] nombreArchivo = fe.getArchivoFirmado().split("_");
                String archivoDescarga = "";
                for (int i = 2; i < nombreArchivo.length; i++) {
                    archivoDescarga = archivoDescarga + " " + nombreArchivo[i];
                }

                ArchivoDocs archivoDocs = documentoService.guardarDocumentoProyecto(documentoFirmar.getMotivo(),
                        documentoFirmar.getDetalle(), fe.getArchivoFirmado(), documentoFirmar.getReferencia(),
                        documentoFirmar.getDetalle(), Variables.INDEX_DOCUMENTAL_COMUNICACION);
                if (archivoDocs != null) {
                    documentoFirmar.setDocumento(archivoDocs.getId());
                    firmaService.actualizarFirmaDocumento(documentoFirmar);
                    ss.borrarDatos();
                    ss.setNombreDocumento(archivoDescarga);
                    ss.setUrlWebService(Utils.getUrlDownloadFile(archivoDocs.getRuta()));
                    ss.setNombreDocumento(documentoFirmar.getMotivo());
                    JsfUtil.redirectNewTab(SisVars.urlbase + "ReporteWS");
                } else {
                    JsfUtil.messageError(null, "Intente nuevamente.", "");
                }
            } else {
                JsfUtil.messageError(null, "Error al firmar documento.", "Intente nuevamente.");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
            System.out.println("exception archivoFirmado " + e.getMessage());
        }
    }

    public void cancelarDocumento() {
        try {
            if (entity.getId() != null) {
                entity.setEstado(Variables.ESTADO_NO_ENVIADO);
                entity = service.updateComunicacion(entity);
                if (entity != null) {
                    seccion = "NUEVA_COMUNICACION";
                    entity = null;
                    cargarDatosComunicaciones();
                }
            } else {
                JsfUtil.messageWarning(null, "Para Cancelar la comunicación debe el documento estar guardado.", "");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void cargarArchivo(FileUploadEvent event) {
        try {
            if (entity.getId() == null) {
                JsfUtil.messageError(null, "Debe guardar la comunicación antes de subir anexos.", "");
                return;
            }
            UploadedFile upfile = event.getFile();
            if (upfile != null && upfile.getContent() != null && upfile.getContent().length > 0 && upfile.getFileName() != null) {
                this.file = upfile;
                JsfUtil.messageInfo(null, "Archivo cargado correctamente.", "");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void registrarAnexo() {
        try {
            if (entity.getId() == null) {
                JsfUtil.messageError(null, "Debe guardar la comunicación antes de subir anexos.", "");
                return;
            }
            if (file == null) {
                JsfUtil.messageWarning(null, "Debe cargar el archivo anexo.", "");
                return;
            }
            if (descripcion == null || descripcion.isEmpty()) {
                JsfUtil.messageWarning(null, "Debe ingresar la descripción del documento.", "");
                return;
            }
            ArchivoDocs archivo = documentoService.guardarArchivo(file, this.crearAchivoDto());
            if (archivo != null) {
                NotificacionAnexos anexo = new NotificacionAnexos();
                anexo.setCodigo(archivo.getId());
                anexo.setEstado(Boolean.TRUE);
                anexo.setFecha(new Date());
                anexo.setNombreArchivo(file.getFileName());
                anexo.setNotificacion(new NotificacionDoc(entity.getId()));
                anexo.setObservacion(descripcion);
                anexo = service.guardarAnexo(anexo);
                if (anexo != null && anexo.getId() != null) {
                    List<NotificacionAnexos> temp = service.findAnexos(entity.getId());
                    anexos = new ArrayList<>(temp);
                } else {
                    JsfUtil.messageError(null, "No se pudo grabar anexo, intente nuevamente.", "");
                }
            } else {
                JsfUtil.messageError(null, "No se pudo grabar anexo, intente nuevamente.", "");
            }
            this.inicializaArchivo();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public ArchivoIndexDto crearAchivoDto() {
        try {
            Indexacion indice = documentoService.getIndice(Variables.INDEX_DOCUMENTAL_ANEXOS);
            ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
            archivoIndex.setDetalleDocumento(descripcion);
            archivoIndex.setEstado(Boolean.TRUE);
            archivoIndex.setFormatoUpload(file.getContentType());
            List<ArchivoIndexCampoDto> detalles = new ArrayList<>();
            if (indice != null) {
                archivoIndex.setDetalleDocumento(indice.getDescripcionArchivo());
                archivoIndex.setTipoIndexacion(indice.getDescripcion());
                archivoIndex.setProceso(indice.getProceso());
                archivoIndex.setSubproceso(indice.getSubproceso());
                for (IndexacionCampo ic : indice.getCampos()) {
                    if (ic.getDescripcion().contains("Nro Documento")) {
                        ic.setDetalle(entity.getNumeroDocumento());
                        detalles.add(new ArchivoIndexCampoDto(ic.getTipoDato(), ic.getDescripcion(),
                                ic.getCategorias(), ic.getDetalle(), ic.getObligatorio()));
                    }
                }
            } else {
                archivoIndex.setTipoIndexacion(Variables.INDEX_DOCUMENTAL_ANEXOS);
            }
            archivoIndex.setDetalles(detalles);
            return archivoIndex;

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
            ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
            archivoIndex.setDetalleDocumento(descripcion);
            archivoIndex.setEstado(Boolean.TRUE);
            archivoIndex.setTipoIndexacion(Variables.INDEX_DOCUMENTAL_ANEXOS);
            return archivoIndex;
        }
    }

    public void inicializaArchivo() {
        this.file = null;
        this.descripcion = "";
    }

    public void removerAnexo(int indice) {
        try {
            NotificacionAnexos temp = anexos.remove(indice);
            if (temp.getId() != null) {
                temp.setEstado(Boolean.FALSE);
                service.guardarAnexo(temp);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void agregarReferencia(SelectEvent event) {
        try {
            if (entity.getId() == null) {
                JsfUtil.messageError(null, "Debe guardar la comunicación antes de seleccionar las referencias.", "");
                return;
            }
            NotificacionDoc ob = ((NotificacionDoc) event.getObject());
            if (ob != null) {
                NotificacionReferencias temp = new NotificacionReferencias();
                temp.setNotificacion(entity);
                temp.setNroDocumento(ob.getNumeroDocumento());
                temp.setEstado(Boolean.TRUE);
                temp = service.guardarReferencia(temp);
                if (temp.getId() != null) {
                    referencias = new ArrayList<>();
                    List<NotificacionReferencias> lista = service.findReferencias(entity.getId());
                    referencias.addAll(lista);
                } else {
                    JsfUtil.messageError(null, "No se pudo agregar la referencia, intente nuevamente.", "");
                }
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void removerReferencia(int indice) {
        try {
            NotificacionReferencias temp = referencias.remove(indice);
            if (temp.getId() != null) {
                temp.setEstado(Boolean.FALSE);
                service.guardarReferencia(temp);
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void visualizarAnexo(NotificacionAnexos nexo) {
        try {
            ArchivoDocs docs = documentoService.consultarArchivo(new ArchivoDocs(nexo.getCodigo()));
            if (docs != null && Utils.isNotEmptyString(docs.getRuta())) {
                ss.borrarDatos();
                ss.setNombreDocumento(nexo.getNombreArchivo());
                ss.setUrlWebService(Utils.getUrlDownloadFile(docs.getRuta()));
                JsfUtil.redirectNewTab(SisVars.urlbase + "ReporteWS");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void enviarNotificacion() {
        try {
            if (entity.getId() != null) {
                if (Utils.isEmpty(firmaDocumentos)) {
                    JsfUtil.addWarningMessage("Debe generar el documeto a firmar para enviar notificación", "");
                    return;
                }
                entity.setEstado(Variables.ESTADO_ENVIADO);
                entity = service.updateComunicacion(entity);
                if (entity != null) {
                    Servidor s = talentoHumanoService.obtenerServidorXidPersona(entity.getRemitente().getId());
                    this.enviarCorreos(Arrays.asList(s), "Notificación ERP firma Documentos", "Se ha generado " + entity.getTipoDocumento().getNombre() + " N° " + entity.getNumeroDocumento() + " a su respectiva firma...");
                    JsfUtil.addSuccessMessage("La notificación a sido generada y enviada", "");
                    if (idNotificacion != null) { //agregado el 29 de marzo
                        PrimeFaces.current().dialog().closeDynamic(entity);
                    } else {
                        closeNot(entity);
                    }
                }
            } else {
                JsfUtil.messageWarning(null, "Para Enviar la comunicación debe el documento estar guardado.", "");
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void enviarCorreos(List<Servidor> servidores, String asunto, String mensaje) {
        System.out.println("////////////// servidores ");
        List<Correo> correos = new ArrayList<>();
        //List<CorreoArchivo> archivosDocumentos = new ArrayList<>();
        if (Utils.isNotEmpty(servidores)) {
            for (Servidor temp : servidores) {
                Correo correo = new Correo();
                correo.setAsunto(asunto);
                correo.setMensaje(mensaje);
                if (temp != null && !temp.getEmailInstitucion().trim().isEmpty()) {
                    correo.setDestinatario(temp.getEmailInstitucion());
                    // correo.setDestinatario("matthew_garcia10@hotmail.com");
                    correos.add(correo);
                }
            }

            if (Utils.isNotEmpty(correos)) {
                for (Correo correo : correos) {
                    System.out.println("/////////////// correo " + correo.toString());
                }
                asyncServices.enviarCorreos(correos);
            }

        }
    }

    public void responder(NotificacionDoc objeto) {
        try {
            seccion = "NUEVA_COMUNICACION";
            entity = objeto;
            cargarBandeja();
            cargarDatosComunicaciones();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }


    public void cargarBandeja() {
        try {
            System.out.println("cargarBandeja()");
            filterLazy = Busqueda.builder("Notificacion").build();
            filterLazy.setDistinct(Boolean.FALSE);
            lazy
                    = new LazyModelWS<>(NotificacionDoc[].class,
                    filterLazy, us.getToken(), us.getName_user(), SisVars.wsNotificaciones);
            switch (seccion) {
                case "ELABORACION":
                    lazy.addFilter("usuarioCreacion", us.getUserId());
                    lazy.addFilter("estado", Variables.ESTADO_ELABORADO);
                    break;
                case "REVISION":
                    lazy.addFilter("idServidor", us.getServidor().getId());
                    lazy.addFilter("estado", Variables.ESTADO_ELABORADO);
                    break;
                case "RECIBIDOS":
                    lazy.addFilter("usuarioCreacion", us.getUserId());
                    lazy.addFilter("estado", "RECIBIDOS");
                    break;
                case "NO_ENVIADOS":
                    lazy.addFilter("usuarioCreacion", us.getUserId());
                    lazy.addFilter("estado", Variables.ESTADO_NO_ENVIADO);
                    break;
                case "ENVIADOS":
                    lazy.addFilter("usuarioCreacion", us.getUserId());
                    lazy.addFilter("estado", Variables.ESTADO_ENVIADO);
                    break;
                default:
                    break;
            }
            lazy.addOrder("fechaCreacion", "DESC");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void closeNot(NotificacionDoc n) {
        List<FirmaDocumento> firmas;
        firmas = firmaService.consultarDocumentosPendientes(new FirmaDocumento(new CatalogoItem(Variables.firmaDocumentalComunicaciones),
                new CatalogoItem(Variables.firmaEstadoPendiente), n.getId()));
        if (!Utils.isNotEmpty(firmas)) {
            n.setEstadoFirma(SisVars.ESTADO_FIRMA_FINALIZADA);
        } else {
            n.setEstadoFirma(SisVars.ESTADO_FIRMA_PENDIENTE);
        }
        System.out.println("//estado de documento>>>" + n.getEstadoFirma());
        PrimeFaces.current().dialog().closeDynamic(n);
    }

    public void visualizarDocumento(NotificacionDoc notificacion) {
        if (notificacion.getArchivo() == null) {
            JsfUtil.addWarningMessage("No existe registro de documento.", "");
            return;
        }
        ArchivoDocs doc = documentoService.consultarArchivo(new ArchivoDocs(notificacion.getArchivo()));
        if (doc != null && Utils.isNotEmptyString(doc.getRuta())) {
            ss.borrarDatos();
            ss.borrarParametros();
            ss.instanciarParametros();
            ss.setNombreDocumento(Utils.quitarTildes(notificacion.getNumeroDocumento()));
            ss.setUrlWebService(Utils.getUrlDownloadFile(doc.getRuta()));
            ss.getParametros().put("EXTEN", Utils.obtenerExtensionDoc(doc.getRuta()));
            JsfUtil.redirectNewTab(SisVars.urlbase + "ReporteWS");
        }
    }

    public void verDocumento(String document) {
        ArchivoDocs doc = documentoService.consultarArchivo(new ArchivoDocs(document));
        if (doc != null && Utils.isNotEmptyString(doc.getRuta())) {
            ss.borrarDatos();
            ss.borrarParametros();
            ss.instanciarParametros();
            ss.setNombreDocumento(Utils.quitarTildes(doc.getNombre()));
            ss.setUrlWebService(Utils.getUrlDownloadFile(doc.getRuta()));
            ss.getParametros().put("EXTEN", Utils.obtenerExtensionDoc(doc.getRuta()));
            JsfUtil.redirectNewTab(SisVars.urlbase + "ReporteWS");
        }
    }

    public void escogerOpcion(String accion) {
        try {
            System.out.println("accion: " + accion);
            seccion = accion;
            switch (seccion) {
                case "CARGAR_ANEXOS":
                    tipoCargaAnexo = "FILEUPLOAD";
                    break;
                case "ELABORACION":
                case "REVISION":
                case "RECIBIDOS":
                case "NO_ENVIADOS":
                case "ENVIADOS":
                    if (entity != null && entity.getId() != null) {
                        entity = new NotificacionDoc();
                        this.loadList();
                    }
                    break;
                default:
                    break;
            }
            cargarBandeja();
            //  JsfUti.update("pnlDatos");
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
        }
    }

    public void setearTramite() {
        if (this.tarea != null && this.tarea.getTaskId() != null) {
            entity.setTramite(this.tarea.getTramite().getTramite());
            switch (this.tarea.getTaskDefinitionKey()) {
                case "usertaskAutInicioProceso":
                    entity.setUsertask(tarea.getTaskDefinitionKey());
                    break;
                case "usertaskPliegoResolucion":
                    entity.setUsertask("usertaskLegalizacionPliegoReso");
                    break;
                case "usertaskFasePrecontractual":
                    entity.setUsertask("usertaskSolLegalizarOrdenCompra");
                    break;
                case "usertaskGenerarMemoNotificacion":
                    entity.setUsertask("usertaskRevisarNotificacionAdministradorOrdenCompra");
                    break;
            }
        }
    }

    public void closeComunicaciones(NotificacionDoc nd) {
        List<FirmaDocumento> firmas;
        //String estadoFirma = "";
        firmas = firmaService.consultarDocumentosPendientes(new FirmaDocumento(new CatalogoItem(Variables.firmaDocumentalComunicaciones),
                new CatalogoItem(Variables.firmaEstadoPendiente), nd.getId()));
        if (!Utils.isNotEmpty(firmas)) {
            nd.setEstadoFirma(SisVars.ESTADO_FIRMA_FINALIZADA);
        } else {
            nd.setEstadoFirma(SisVars.ESTADO_FIRMA_PENDIENTE);
        }
        PrimeFaces.current().dialog().closeDynamic(nd);
    }

    public boolean validarUnidadAdministrativa() {
        try {
            UnidadAdministrativa unidad = talentoHumanoService.getUnidadAdministrativaById(servidor.getUnidadAdministrativaID());
            if (unidad == null) {
                JsfUtil.messageError(null, "No se encuentra la unidad administrativa del remitente.", "");
                return true;
            }
            if (unidad.getCodigo() == null || unidad.getCodigo().isEmpty()) {
                JsfUtil.messageError(null, "La unidad administrativa del remitente no tiene abreviatura registrada.", "");
                return true;
            }
            return false;
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, null, e);
            return true;
        }
    }

    public LazyModelWS<NotificacionDoc> getLazy() {
        return lazy;
    }

    public void setLazy(LazyModelWS<NotificacionDoc> lazy) {
        this.lazy = lazy;
    }

    public String getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(String solicitud) {
        this.solicitud = solicitud;
    }

    public NotificacionDoc getNotificacion() {
        return notificacion;
    }

    public void setNotificacion(NotificacionDoc notificacion) {
        this.notificacion = notificacion;
    }

    public LazyModelWS<Servidor> getLazyServidor() {
        return lazyServidor;
    }

    public void setLazyServidor(LazyModelWS<Servidor> lazyServidor) {
        this.lazyServidor = lazyServidor;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public ServidorDatos getServidor() {
        return servidor;
    }

    public void setServidor(ServidorDatos servidor) {
        this.servidor = servidor;
    }

    public NotificacionDoc getEntity() {
        return entity;
    }

    public void setEntity(NotificacionDoc entity) {
        this.entity = entity;
    }

    public List<NotificacionDestinatarios> getDestinatarios() {
        return destinatarios;
    }

    public void setDestinatarios(List<NotificacionDestinatarios> destinatarios) {
        this.destinatarios = destinatarios;
    }

    public List<NotificacionDestinatarios> getDestinatariosCC() {
        return destinatariosCC;
    }

    public void setDestinatariosCC(List<NotificacionDestinatarios> destinatariosCC) {
        this.destinatariosCC = destinatariosCC;
    }

    public List<TipoDocumento> getTiposDocumentos() {
        return tiposDocumentos;
    }

    public void setTiposDocumentos(List<TipoDocumento> tiposDocumentos) {
        this.tiposDocumentos = tiposDocumentos;
    }

    public List<FirmaDocumento> getFirmaDocumentos() {
        return firmaDocumentos;
    }

    public void setFirmaDocumentos(List<FirmaDocumento> firmaDocumentos) {
        this.firmaDocumentos = firmaDocumentos;
    }

    public List<NotificacionAnexos> getAnexos() {
        return anexos;
    }

    public void setAnexos(List<NotificacionAnexos> anexos) {
        this.anexos = anexos;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public UploadedFile getFile() {
        return file;
    }

    public void setFile(UploadedFile file) {
        this.file = file;
    }

    public List<NotificacionReferencias> getReferencias() {
        return referencias;
    }

    public void setReferencias(List<NotificacionReferencias> referencias) {
        this.referencias = referencias;
    }

    public String getTipoCargaAnexo() {
        return tipoCargaAnexo;
    }

    public void setTipoCargaAnexo(String tipoCargaAnexo) {
        this.tipoCargaAnexo = tipoCargaAnexo;
    }

    public Long getIdUSerLogeado() {
        return idUSerLogeado;
    }

    public void setIdUSerLogeado(Long idUSerLogeado) {
        this.idUSerLogeado = idUSerLogeado;
    }

    public List<NotificacionDestinatarios> getResponsables() {
        return responsables;
    }

    public void setResponsables(List<NotificacionDestinatarios> responsables) {
        this.responsables = responsables;
    }

    public UserSession getSession() {
        return session;
    }

    public void setSession(UserSession session) {
        this.session = session;
    }

}
