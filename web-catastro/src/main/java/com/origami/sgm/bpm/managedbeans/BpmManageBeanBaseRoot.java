/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans;

import com.modulo.catastro.entities.*;
import com.modulo.catastro.entities.historic.Predio;
import com.modulo.catastro.entities.view.Tarea;
import com.modulo.catastro.entities.view.TareasActivas;
import com.modulo.catastro.models.Archivo;
import com.modulo.catastro.models.GuardarModel;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.bpm.*;
import com.modulo.catastro.services.interfaces.BpmBaseEngine;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.procesos.ventanilla.services.BpmnService;
import com.origami.censocat.restful.JsonUtils;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.Querys;
import com.origami.sgm.services.interfaces.SeqGenMan;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jodd.net.MimeTypes;
import org.primefaces.event.FileUploadEvent;

import java.io.*;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Fernando
 */
public abstract class BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(BpmManageBeanBaseRoot.class.getName());
    private static final long serialVersionUID = 1L;
    /**
     *
     */
    @Inject
    protected BpmBaseEngine engine;
    protected TareasActivas tareaSeleccionada;
    /**
     * Para la comunicacion por servicio
     */
    @Inject
    protected BpmnService bpmnService;

    /**
     *
     */
    @Inject
    protected Entitymanager manager;
    @Inject
    private SeqGenMan secuenciaReporte;
    @Inject
    protected CatastroServices catastroServices;
    /**
     *
     */
    @Inject
    protected UserSession session;
    @Inject
    protected RestService service;

    /**
     *
     */
    protected Map<String, Object> params;

    private ArrayList<Archivo> files = new ArrayList<>();
    private ArrayList<Archivo> cartaAdosamiento = new ArrayList<>();
    private String taskId;
    private HistoricoTramites bpmTramite;

    /**
     * Llama al metodo que genera el numero de secuencia para los tramites.
     *
     * @return Numero de tramite
     */
    public synchronized Long generarIdTramite() {
        return secuenciaReporte.getSecuenciasTram("SGM");
    }

    /**
     * @return
     */
    public String getTaskId() {
        return this.taskId;
    }

    /**
     * @param taskId
     */
    public void setTaskId(String taskId) {
        if (session.getVarTemp() != null) {
            if (session.getVarTemp() instanceof TareasActivas) {
                tareaSeleccionada = (TareasActivas) session.getVarTemp();
                if (!esTramiteInterno()) {
                    tareaSeleccionada.getTramite().setObservacionesCollection(bpmnService.buscarObservacionesTramite(tareaSeleccionada.getId()));
                    if (tareaSeleccionada.getPredio() != null) {
                        tareaSeleccionada.getTramite().setHistoricoTramiteDetCollection(new ArrayList<>());
                        HistoricoTramiteDet det = new HistoricoTramiteDet();
                        det.setEstado(true);
                        CatPredio p = this.manager.find(CatPredio.class, tareaSeleccionada.getPredio());
                        det.setPredio(p);
                        tareaSeleccionada.getTramite().getHistoricoTramiteDetCollection().add(det);
                    }
                }
            }
        }
        this.taskId = taskId;
    }

    /**
     * @return
     */
    public List<ProcessDefinition> getProcesosDesplegados() {
        return this.engine.getProcessDesployedList();
    }

    /**
     * @return
     */
    public Map<String, String> getProcesos() {
        Map<String, String> lproc = new HashMap<>();
        for (ProcessDefinition p : this.getProcesosDesplegados()) {
            lproc.put(p.getName(), p.getName());
        }
        return lproc;
    }

    /**
     * @param usuario
     * @return
     */
    public Integer getCantidadTareasUser(String usuario) {
//        return this.engine.getNumberTasksUser(usuario));
        return 0;
    }

    /**
     * @param id
     * @param usuario
     * @return
     * @throws Exception
     */
    public Boolean reasignarTarea(String id, String usuario) throws Exception {
        return this.engine.setAssigneeTask(id, usuario);
    }

    /**
     * @param tareas
     * @param prioridad
     * @throws Exception
     */
    public void asignarTareaPriority(List<Task> tareas, Integer prioridad) throws Exception {
        for (Task t : tareas) {
            this.engine.setTaskPriority(t.getId(), prioridad);
        }
    }

    /**
     * @param event
     */
    public void handleFileUpload(FileUploadEvent event) {
        FacesContext.getCurrentInstance();
        try {
            Date d = new Date();
            String rutaArchivo = SisVars.rutaRepotiorioArchivo + d.getTime() + event.getFile().getFileName();
            File file = new File(rutaArchivo);
            InputStream is;
            is = event.getFile().getInputStream();
            OutputStream out = new FileOutputStream(file);
            byte buf[] = new byte[1024];
            int len;
            while ((len = is.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            is.close();
            out.close();
            Archivo documento = new Archivo();
            documento.setNombre(d.getTime() + "_" + event.getFile().getFileName());
            if (this.bpmTramite != null /* && this.bpmTramite.getId()!=null && this.bpmTramite.getSolicitante()!=null */) {
                // VERIFICAR QUE NO EXISTAN CARACTERES ESPECIALES PARA LOS ARCHIVOS (PUNTOS,
                // COMAS, DOBLE COMILLAS)
                String nombreSolicitante = "";
                if (this.bpmTramite.getSolicitante().getApellidos() != null) {
                    nombreSolicitante = nombreSolicitante + this.bpmTramite.getSolicitante().getApellidos() + "_";
                }
                if (this.bpmTramite.getSolicitante().getNombres() != null) {
                    nombreSolicitante = nombreSolicitante + this.bpmTramite.getSolicitante().getNombres() + "_";
                }
                if (this.bpmTramite.getSolicitante().getRazonSocial() != null) {
                    nombreSolicitante = nombreSolicitante + this.bpmTramite.getSolicitante().getRazonSocial() + "_";
                }
                if (this.bpmTramite.getSolicitante().getNombreComercial() != null) {
                    nombreSolicitante = nombreSolicitante + this.bpmTramite.getSolicitante().getNombreComercial() + "_";
                }
                nombreSolicitante = nombreSolicitante.replace('.', '_');
                nombreSolicitante = nombreSolicitante.replace(',', '_');
                nombreSolicitante = nombreSolicitante.replace('\"', '_');
                documento.setNombre(nombreSolicitante + "_" + d.getTime() + "_" + event.getFile().getFileName());
            }
            documento.setTipo(event.getFile().getContentType());
            documento.setRuta(rutaArchivo);
            MimeTypes.registerMimeType(event.getFile().getContentType(),
                    MimeTypes.findExtensionsByMimeTypes(event.getFile().getFileName(), false)[0]);
            this.files.add(documento);

        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param processDefinitionKey
     * @param parameters
     * @return
     */
    public ProcessInstance startProcessByDefinitionKey(String processDefinitionKey,
                                                       HashMap<String, Object> parameters) {
        ProcessInstance f;
        try {
            f = this.engine.startProcessByDefinitionKey(processDefinitionKey, parameters);
        } catch (Exception e) {
            f = null;
            LOG.log(Level.SEVERE, null, e);
        }
        return f;
    }

    /**
     * @param taskId
     * @return
     */
    public Task getTaskDataByTaskID(String taskId) {
        return this.engine.getTaskDataByTaskID(taskId);
    }

    /**
     * @return
     */
    public Task getTaskDataByTaskID() {
        if (this.taskId != null) {
            if (tareaSeleccionada != null) {
                return tareaSeleccionada.getTask();
            }
            return this.engine.getTaskDataByTaskID(this.taskId);
        }
        return null;
    }

    /**
     * @param taskid
     * @param parameters
     */
    public void completeTask(String taskid, HashMap<String, Object> parameters) {
        try {
            if (!esTramiteInterno()) {
                Tarea tarea = new Tarea();
                tarea.setFechaFin(null);
                tarea.setFechaInicio(null);
                HistoricoTramites h = new HistoricoTramites();
                h.setIdProceso(tareaSeleccionada.getTramite().getIdProceso());
                h.setTramite(tareaSeleccionada.getSolicitudServicio().getTramite());
                h.setId(tareaSeleccionada.getId());
                tarea.setTramite(h);
                tarea.getTramite().setHistoricoTramiteDetCollection(null);
                tarea.getTramite().setObservacionesCollection(null);
                tarea.getTramite().setSolicitante(null);
                tarea.setObservacionUsuario(this.session.getNameUser());
                tarea.setObservacion(tareaSeleccionada.getObservacion());
                tarea.setTaskDefinitionKey(tareaSeleccionada.getTaskDefKey());
                tarea.setProcessInstanceID(tareaSeleccionada.getProcInstId());
                tarea.setTaskId(tareaSeleccionada.getTaskId());
                tarea.setTaskName(tareaSeleccionada.getName());
                tarea.setParametros(parameters);
                tarea.setNotificacionAsignacion(true);
                this.bpmnService.completarTarea(tarea);
            } else {
                this.engine.completeTask(taskid, parameters);
            }
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    public void jsInicialPredio(CatPredio predio) {
        if (params == null) {
            params = new HashMap();
        }
        // Generamos el json inicial antes de la edicion
        if (predio != null) {
            String key = getTaskId() + "_" + predio.getId();
            params.put(key, Utils.generarJson(predio));
        }
    }

    public void guardarHistoricoPredioTarea(CatPredio predio, String taskName) {
        try {

            if (params == null) {
                params = new HashMap();
            }
            if (predio != null) {
                // Generamos el json inicial antes de la edicion
                String key = getTaskId() + "_" + predio.getId();
                String object = (String) params.get(key);
                if (object != null) {
                    String jsActual = Utils.generarJson(predio);
                    catastroServices.guardarHistoricoPredio(predio.getNumPredio().longValue(), object, jsActual, null, session.getName_user(), "Nro. Seguimiento: " + this.bpmTramite.getId() + " - " + taskName);
                    params.remove(key);
                }
            }
        } catch (Exception e) {
            System.out.println("Error al guardar historico predio " + e.getMessage());
        }
    }

    public void guardarHistoricoPredioTareaRev(CatPredio predio, String taskName) {
        try {
            if (params == null) {
                params = new HashMap();
            }
            // Generamos el json inicial antes de la edicion
            String key = getTaskId() + "_" + predio.getId();
            Predio predioHist = catastroServices.buscarHistoricoTarea("Nro. Seguimiento: " + this.bpmTramite.getId() + " - edicionGrafico", predio);
            String object = (String) params.get(key);
            if (object != null) {
                String jsActual = Utils.generarJson(predio);
                catastroServices.guardarHistoricoPredio(predio.getNumPredio().longValue(), (predioHist == null ? object : predioHist.getFichaAnt()), jsActual, null, session.getName_user(), taskName);
            }
        } catch (Exception e) {
            System.out.println("Error al guardar historico predio " + e.getMessage());
        }
    }

    /**
     *
     */
    public void continuar() {
        JsfUtil.redirectFaces("/procesos/tareasPendientes.xhtml");
    }

    /**
     * @return
     */
    public boolean emptyCartaAdos() {
        return Utils.isEmpty(this.cartaAdosamiento);
    }

    public Long guardar(Object obj) {
        RespuestaWs rw = guardarEntity(obj, SisVars.wsInterna);
        if (rw != null && rw.getId() != null) {
            return rw.getId();
        } else {
            JsfUtil.addErrorMessage("Servicio", "Intente nuevamente");
        }
        return null;
    }

    protected Long guardar(Object obj, String url) {
        RespuestaWs rw = guardarEntity(obj, url);
        if (rw != null && rw.getId() != null) {
            return rw.getId();
        } else {
            JsfUtil.addErrorMessage("Servicio", "Intente nuevamente");
        }
        return null;
    }

    public RespuestaWs guardarEntity(Object obj, String ws) {
        try {
            GuardarModel gm = new GuardarModel(obj.getClass().getSimpleName());
            gm.setData(Utils.toJson(obj));
            return (RespuestaWs) service.methodPOST(gm, ws + "busquedas/save/entiti", RespuestaWs.class);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespuestaWs(Boolean.TRUE, e.getMessage());
        }
    }

    /**
     * @return
     */
    public String getMensaje() {
        if (this.emptyCartaAdos()) {
            return "Esta seguro de guardar la liquidación sin la carta de adosamiento.";
        } else {
            return "Se ha adjuntado carta de adosamiento a la liquidación.";
        }
    }

    /**
     * @return
     */
    public ArrayList<Archivo> getFiles() {
        return this.files;
    }

    /**
     * @param files
     */
    public void setFiles(ArrayList<Archivo> files) {
        this.files = files;
    }

    /**
     * @return
     */
    public UserSession getSession() {
        return this.session;
    }

    /**
     * @param session
     */
    public void setSession(UserSession session) {
        this.session = session;
    }

    /**
     * @param taskid
     * @param varName
     * @return
     */
    public Object getVariable(String taskid, String varName) {
//        if (esTramiteInterno()) {
//            return this.engine.getvariable(taskid, varName);
//        } else {
//            return bpmnService.getVariable(tareaSeleccionada, varName);
//        }
        return null;
    }

    public boolean esTramiteInterno() {
        boolean esInterno = true;
        if (tareaSeleccionada != null) {
            if (tareaSeleccionada.getSolicitudServicio() != null) {
                esInterno = false;
            }
        }
        return esInterno;
    }

    /**
     * @param processInstanceId
     * @param varName
     * @return
     */
    public Object getVariableByPorcessIntance(String processInstanceId, String varName) {
        return this.engine.getVariableByProcessInstance(processInstanceId, varName);
    }

    /**
     * @param processInstanceId
     * @param varName
     * @param value
     */
    public void setVariableByProcessInstance(String processInstanceId, String varName, Object value) {
        this.engine.setVariableProcessInstance(processInstanceId, varName, value);
    }

    /**
     * @param asignee
     * @return
     */
    public List<HistoricTaskInstance> getEndedUsertasksList(String asignee) {
        return this.engine.getEndedUsertasksList(asignee);
    }

    /**
     * @param processInstanceId
     * @return
     */
    public List<HistoricTaskInstance> getTaskByProcessInstanceIdMain(String processInstanceId) {
        return this.engine.getTaskByProcessInstanceIdMain(processInstanceId);
    }

    /**
     * @param url
     */
    public void showDocument(String url) {
        if ((url != null) && (url.trim().length() > 0)) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "/FotosServlet?fotoId=" + url);
        }
    }

    /**
     * @param url
     */
    public void descargarDocumento(String url) {
        try {
            if ((url != null) && (url.trim().length() > 0)) {
                JsfUtil.redirectNewTab(SisVars.urlbase + "DescargarDocsRepositorio?idDoc=" + url + "&type=pdf");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param url
     * @param type
     */
    public void descargarDocumento(String url, String type) {
        try {
            if ((url != null) && (url.trim().length() > 0)) {
                JsfUtil.redirectNewTab(SisVars.urlbase + "DescargarDocsRepositorio?idDoc=" + url + "&type=" + type);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param processInstanceId
     * @return
     */
    public List<Task> obtenerTareasActivasProcessInstance(String processInstanceId) {
        return this.engine.getListTaskActiveByProcessInstance(processInstanceId);
    }

    /**
     * @param taskId
     * @return
     */
    public List<IdentityLink> obtenerIdentityLinkByIdTask(String taskId) {
        return this.engine.identityLinkPorTareaId(taskId);
    }

    /**
     * @param taskId
     * @return
     */
    public List<HistoricIdentityLink> obtenerHistoricIdentityLinkByIdTask(String taskId) {
        return this.engine.HistoricidentityLinkPorTareaId(taskId);
    }

    /**
     * @param processInstaceId
     * @return
     */
    public List<String> obtenerProcessInstanceByProcessInstaceIdMain(String processInstaceId) {
        return this.engine.getListProcessInstanceIdsByProcessInstanceIdMain(processInstaceId);
    }

    /**
     * @param enteCorreoCollection
     * @return
     */
    public String getCorreos(List<EnteCorreo> enteCorreoCollection) {
        String corroes = null;
        if (!enteCorreoCollection.isEmpty()) {
            for (EnteCorreo c : enteCorreoCollection) {
                if (corroes == null) {
                    corroes = c.getEmail();
                } else {
                    corroes = corroes + "," + c.getEmail();
                }
            }
        }
        return corroes;
    }

    /**
     * Si id_tramite es nulo envia persistir el registro caso contrario realiza
     * un update
     *
     * @param ht
     * @return
     */
    public HistoricoTramites guardarHistoricoTranites(HistoricoTramites ht) {
        try {
            ht.setLiquidacionAprobada(Boolean.FALSE);
            if (ht.getIdTramite() != null) {
                if (manager.update(ht)) {
                    return ht;
                }
            } else {
                return (HistoricoTramites) manager.persist(ht);
            }
        } catch (Exception e) {
            Logger.getLogger(BpmManageBeanBaseRoot.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param ht
     * @return
     */
    public HistoricoTramiteDet guardarHistoricoTranitesDetalle(HistoricoTramiteDet ht) {
        try {
            if (ht.getId() != null) {
                if (manager.update(ht)) {
                    return ht;
                }
            } else {
                return (HistoricoTramiteDet) manager.persist(ht);
            }
        } catch (Exception e) {
            Logger.getLogger(BpmManageBeanBaseRoot.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param tipoTramite
     * @param ciSolicitante
     * @param NombresSol
     * @param sol
     * @param predios
     * @return
     */
    public HistoricoTramites registrarHistoricoTramites(GeTipoTramite tipoTramite, String ciSolicitante,
                                                        String NombresSol, CatEnte sol, List<CatPredio> predios) {
        HistoricoTramites hts = new HistoricoTramites();
        hts.setEstado("Pendiente");
        hts.setFecha(new Date());
        hts.setTipoTramite(tipoTramite);

        hts.setTipoTramiteNombre(tipoTramite.getDescripcion());
        if (sol != null) {
            hts.setSolicitante(sol);
            hts.setCorreos(this.getCorreos(sol.getEnteCorreoCollection()));
            if (!sol.getEnteTelefonoCollection().isEmpty()) {
                hts.setTelefonos(sol.getEnteTelefonoCollection().get(0).getTelefono());
            }
            hts.setNombrePropietario(sol.getNombreCompleto());
        }
        hts.setUserCreador(this.session.getUserId());
        hts.setId(this.generarIdTramite());
        List<HistoricoTramiteDet> detalles = new LinkedList<>();
        if (!predios.isEmpty()) {
            hts.setNumPredio(predios.get(0).getNumPredio());
            for (CatPredio p : predios) {
                HistoricoTramiteDet detalle = new HistoricoTramiteDet();
                detalle.setPredio(p);
                detalle.setTramite(hts);
                detalle.setEstado(Boolean.FALSE);
                detalle.setNumTasa(BigInteger.valueOf(2));
                detalles.add(detalle);
            }
        }
        hts.setHistoricoTramiteDetCollection(detalles);
        hts = this.guardarHistoricoTranites(hts);

        return hts;
    }

    /**
     * @param tipoTramite
     * @param ciSolicitante
     * @param NombresSol
     * @param sol
     * @param predio
     * @param byPredio
     * @return
     */
    public HistoricoTramites registrarHistoricoTramites(GeTipoTramite tipoTramite, String ciSolicitante,
                                                        String NombresSol, CatEnte sol, CatPredio predio, boolean byPredio) {
        HistoricoTramites hts = new HistoricoTramites();
        hts.setEstado("Pendiente");
        hts.setFecha(new Date());
        hts.setTipoTramite(tipoTramite);
        hts.setTipoTramiteNombre(tipoTramite.getDescripcion());
        if (sol != null) {
            hts.setSolicitante(sol);
            hts.setCorreos(this.getCorreos(sol.getEnteCorreoCollection()));
            if (!sol.getEnteTelefonoCollection().isEmpty()) {
                hts.setTelefonos(sol.getEnteTelefonoCollection().get(0).getTelefono());
            }
            hts.setNombrePropietario(sol.getNombreCompleto());
        }
        hts.setUserCreador(this.session.getUserId());
        hts.setId(this.generarIdTramite());
        if (!byPredio) {
            List<HistoricoTramiteDet> detalles = new LinkedList<>();
            JsonUtils jsonUtil = new JsonUtils();
            if (predio.getCatPredioEdificacionCollection() != null) {

                for (CatPredioEdificacion e : predio.getCatPredioEdificacionCollection()) {
                    HistoricoTramiteDet detalle = new HistoricoTramiteDet();
                    detalle.setPredio(predio);
                    detalle.setTramite(hts);
                    detalle.setJson(jsonUtil.generarJson(e));
                    detalles.add(detalle);
                }
            }

            hts.setHistoricoTramiteDetCollection(detalles);
        } else {
            hts.setNumPredio(predio != null ? predio.getNumPredio() : null);
        }
        hts = this.guardarHistoricoTranites(hts);

        return hts;
    }

    /**
     * @param ht
     * @param p
     * @param json
     * @return
     */
    public HistoricoTramiteDet registrarDetalle(HistoricoTramites ht, CatPredio p, String json) {
        HistoricoTramiteDet det = new HistoricoTramiteDet();
        det.setTramite(ht);
        det.setPredio(p);
        det.setJson(json);
        det.setFecCre(new Date());
        det.setCartaAdosamiento(Boolean.FALSE);

        det = this.guardarHistoricoTranitesDetalle(det);

        return det;
    }

    /**
     * @param detalle
     * @param ht
     * @param predio
     * @param formato
     * @return
     */
    public String createInforme(String detalle, HistoricoTramites ht, CatPredio predio, FormatoReporte formato) {
        try {
            Map<String, Object> pm = new HashMap<>();
            if (ht != null) {
                if (ht.getTipoTramite().getDescripcionTramite() != null) {
                    pm.put("codigo", ht.getTipoTramite().getDescripcionTramite().toUpperCase());
                } else {
                    pm.put("codigo", ht.getTipoTramite().getDescripcion().toUpperCase());
                }
                if (formato == null) {
                    formato = this.manager.findObjectByParameter(FormatoReporte.class, pm);
                }
                if (formato != null) {
                    String tramiteQuipux = ht.getCarpetaRep();
                    String propietario = "";
                    String cedula = "";
                    String claveCat = "";
                    String ubicacion = "";
                    String parroquia = "";
                    String canton = "";
                    if (predio != null) {
                        claveCat = predio.getClaveCat();
                        ubicacion = Utils.isEmpty(predio.getCalle()) + " y " + Utils.isEmpty(predio.getCalleS());
                        CatParroquia cpq = predio.getCatParroquia();
                        canton = cpq.getIdCanton().getNombre();
                        parroquia = cpq == null ? "" : cpq.getDescripcion();
                        ubicacion.concat(", ").concat(parroquia);
                        CatPredioPropietario get = Utils.get(predio.getCatPredioPropietarioCollection(), 0);
                        propietario = get.getExtras().getNombresCompletos()
                                + (get.getExtras().getOtros() != null ? " " + get.getExtras().getOtros() : "");
                        cedula = get.getCiuCedRuc();
                    }
                    detalle = formato.getFormato();
                    if (detalle.contains(":predioPropietario")) {
                        detalle = detalle.replace(":predioPropietario", propietario);
                    }
                    if (detalle.contains(":propietarioPredio")) {
                        detalle = detalle.replace(":propietarioPredio", propietario);
                    }
                    if (detalle.contains(":numTramite")) {
                        detalle = detalle.replace(":numTramite", tramiteQuipux);
                    }
                    if (detalle.contains(":solicitante")) {
                        detalle = detalle.replace(":solicitante", propietario);
                    }
                    if (detalle.contains(":cedula")) {
                        detalle = detalle.replace(":cedula", cedula);
                    }
                    if (detalle.contains(":claveCat")) {
                        detalle = detalle.replace(":claveCat", claveCat);
                    }
                    if (detalle.contains(":calveCat")) {
                        detalle = detalle.replace(":calveCat", claveCat);
                    }
                    if (detalle.contains(":bienio1")) {
                        detalle = detalle.replace(":bienio1", "");
                    }
                    if (detalle.contains(":bienio2")) {
                        detalle = detalle.replace(":bienio2", "");
                    }
                    if (detalle.contains(":anioValorizacion")) {
                        detalle = detalle.replace(":anioValorizacion", "");
                    }
                    if (detalle.contains(":ubicacion")) {
                        detalle = detalle.replace(":ubicacion", ubicacion);
                    }
                    if (detalle.contains(":canton")) {
                        detalle = detalle.replace(":canton", canton);
                    }
                    return detalle;
                } else {
                    JsfUtil.addErrorMessage("Error!", "No se encontro el formato para generar el reporte.");
                }
            }
        } catch (Exception e) {
            Logger.getLogger(BpmManageBeanBaseRoot.class.getName()).log(Level.SEVERE, "Llenar datos del reporte", e);
        }
        return null;
    }

    /**
     * @param prediosTemp
     * @param detalle
     * @param formato
     * @param ss
     */
    public void generarInforme(List<CatPredio> prediosTemp, String detalle, FormatoReporte formato, ServletSession ss) {
        if (Utils.isEmpty(prediosTemp)) {
            JsfUtil.addErrorMessage("Error!", "No se encontron predio para generar el reporte.");
            return;
        }
        if (formato == null) {
            return;
        }
        // Inicio de parametros de informe
        System.out.println("Empezando a generar reporte en Word. (generarInforme())");
        ss.instanciarParametros();
        ss.setTieneDatasource(false);
        ss.setNombreSubCarpeta("catastro/informesProcesos");
        ss.setNombreReporte(formato.getReporte());
        ss.agregarParametro("DETALLE", detalle);
        ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
        ss.agregarParametro("NOMBRE_CERTIFICADO", formato.getCodigo());
        List<CatPredio> dataSource = new ArrayList<>();
        dataSource.addAll(prediosTemp);
        ss.setDataSource(dataSource);
        // Fin de parametro de informe
        JsfUtil.redirectNewTab(SisVars.urlbase + "DocumentoWord"); // Generador de Reporte
    }

    /**
     * @param idTramite
     * @return
     */
    public HistoricoTramites getHistoricoTramiteById(Long idTramite) {
        if (esTramiteInterno()) {
            bpmTramite = (HistoricoTramites) manager.find(Querys.getHistoricoTramiteById, new String[]{"id"},
                    new Object[]{idTramite});
            return bpmTramite;
        } else {
            bpmTramite = tareaSeleccionada.getTramite();
            return tareaSeleccionada.getTramite();
        }
    }

    /**
     * Con los parametros recibidos crea una un nuevo objecto de Observaciones y
     * los envia a persitir.
     *
     * @param ht                HistoricoTramites
     * @param nameUser          Nombre del Usuario Creador.
     * @param observaciones     Observaciones realizadas.
     * @param taskDefinitionKey Nombre de la Tarea.
     * @return entity Observaciones.
     */
    public Observaciones guardarObservaciones(HistoricoTramites ht, String nameUser, String observaciones, String taskDefinitionKey) {
        try {
            Observaciones observ = new Observaciones();
            observ.setEstado(true);
            observ.setFecCre(new Date());
            observ.setTarea(taskDefinitionKey);
            observ.setIdTramite(ht);
            observ.setUserCre(nameUser);
            observ.setObservacion(observaciones);
            return (Observaciones) manager.persist(observ);
        } catch (Exception e) {
            Logger.getLogger(BpmManageBeanBaseRoot.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @param solicitudServicio
     * @return
     */
    public GeTipoTramite getGeTipoTramiteByActivitiKey(String solicitudServicio) {
        Map<String, Object> paramt = new HashMap<>();
        paramt.put("activitykey", solicitudServicio);
        return manager.findObjectByParameter(GeTipoTramite.class, paramt);
    }

    /**
     * @param ht
     */
    public void actualizarHistoricoTramites(HistoricoTramites ht) {
        manager.update(ht);
    }

    public void calcularFondoRelativo(CatPredioS4 caracteristicas, CatPredio predio) {
        if ((predio.getTipoPredio().equalsIgnoreCase("U") || predio.getTipoPredio().contains("U"))
                && !predio.getPropiedadHorizontal()) {
            if (caracteristicas == null) {
                return;
            }
            if (caracteristicas.getFrente1() == null) {
                JsfUtil.addInformationMessage("Debe ingresar el frente.", "");
                return;
            }
            if (predio.getAreaSolar() == null) {
                return;
            }
            try {
                caracteristicas.setFondo1(predio.getAreaSolar().divide(caracteristicas.getFrente1(), RoundingMode.HALF_UP));
            } catch (Exception e) {
                System.out.println("Calcular fondo Relativo " + e.getMessage());
            }
        }
    }

    public void setTareaSeleccionada(TareasActivas tareaSeleccionada) {
        this.tareaSeleccionada = tareaSeleccionada;
    }

}
