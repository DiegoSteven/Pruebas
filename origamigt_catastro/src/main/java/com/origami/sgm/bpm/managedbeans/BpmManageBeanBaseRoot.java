/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans;

import com.origami.censocat.restful.JsonUtils;
import com.origami.common.models.commons.RespuestaWs;
import com.origami.common.service.interfaces.BpmBaseEngine;
import com.origami.common.service.interfaces.RestService;
import com.origami.common.util.Archivo;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.MimeTypes;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.bpm.models.DetalleProceso;
import com.origami.sgm.bpm.models.ResTareasUsuarios;
import com.origami.sgm.bpm.models.TareaWF;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.historic.Predio;
import com.origami.sgm.entities.view.GuardarModel;
import com.origami.sgm.entities.view.Tarea;
import com.origami.sgm.entities.view.TareasActivas;
import com.origami.sgm.services.interfaces.SeqGenMan;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.procesos.ventanilla.services.BpmnService;
import com.origami.entitymanager.Entitymanager;
import org.activiti.engine.history.HistoricIdentityLink;
import org.activiti.engine.history.HistoricProcessInstance;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.history.HistoricVariableInstance;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.Task;
import org.primefaces.event.FileUploadEvent;

import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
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
    /**
     *
     */
    @jakarta.inject.Inject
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
    @jakarta.inject.Inject
    protected Entitymanager manager;
    @jakarta.inject.Inject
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
    private List<GeRequisitosTramite> requisitos;
    private String taskId;
    private HistoricoTramites bpmTramite;
    private String nuevoCorreo;
    private String correosAdjuntos;
    private static final long serialVersionUID = 5L;
    private String keyJs = null;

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
     * @param persona
     * @return
     */
    public String getCorreosByCatEnte(CatEnte persona) {
        String s = "";
        int n = 1;
        if (persona == null) {
            return null;
        }
        if ((persona.getEnteCorreoCollection() == null) || persona.getEnteCorreoCollection().isEmpty()) {
            return null;
        }
        for (EnteCorreo ec : persona.getEnteCorreoCollection()) {
            if (persona.getEnteCorreoCollection().size() > n) {
                if (ec.getEmail() != "") {
                    s = s + ec.getEmail() + ",";
                }
            } else {
                if (ec.getEmail() != "") {
                    s = s + ec.getEmail();
                }
            }
            n++;
        }
        if (s.equals("")) {
            return null;
        }

        return s;
    }

    /**
     * @param n
     * @return
     */
    public String generadorCeroALaIzquierda(Long n) {
        int cont = 0;
        Long num = n;
        String salida = "";
        while (num > 0) {
            num = num / 10;
            cont++;
        }
        for (int i = 0; i < (6 - cont); i++) {
            salida = salida + "0";
        }
        salida = salida + n;
        return salida;
    }

    // public List<DetalleProceso> getInstanciaProcesos(String key) {

    /**
     * @return
     */
    public List<DetalleProceso> getInstanciaProcesos() {
        List<DetalleProceso> ldet = new ArrayList<>();
        DetalleProceso det;
        HistoricoTramites ht;
        List<HistoricProcessInstance> h = this.engine.getProcessInstanceHistoric();
        try {
            for (HistoricProcessInstance hpi : h) {
                ProcessDefinition p = this.engine.getProcessDataByDefID(hpi.getProcessDefinitionId());
                ProcessInstance pi = this.engine.getProcessInstanceById(hpi.getId());
                det = new DetalleProceso();
                ht = (HistoricoTramites) this.manager.findNoProxy(Querys.getHistoricProceduresByProcId,
                        new String[]{"idprocess"}, new Object[]{hpi.getId()});
                if (ht == null) {
                    ht = (HistoricoTramites) this.manager.findNoProxy(Querys.getHistoricProceduresByProcIdTemp,
                            new String[]{"idprocess"}, new Object[]{hpi.getId()});
                }
                if (ht != null) {
                    if (p.getName() != null) {
                        det.setNombreProceso(p.getName() + " (" + ht.getId() + ")");
                    } else {
                        det.setNombreProceso(p.getKey() + " (" + ht.getId() + ")");
                    }
                    if (pi != null) {
                        det.setInstancia(pi.getId());
                    }
                    if (ht.getId() != null) {
                        det.setIdProceso(ht.getId().toString());
                    }
                    det.setFechaInicio(hpi.getStartTime());
                    det.setFechaFin(hpi.getEndTime());
                    det.setTasks(this.engine.getTaskByProcessInstanceId(hpi.getId()));
                    ldet.add(det);
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return ldet;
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
     * @param usuario
     * @param keyTask
     * @return
     */
    public List<TareaWF> getListaTareasPersonales(String usuario, String keyTask) {
        ArrayList<Task> tareasAct = (ArrayList<Task>) this.engine.getUsertasksList(usuario, keyTask);
        ArrayList<Task> temp = (ArrayList<Task>) this.engine.getCandidateUsertasksList(usuario);
        for (Task t : temp) {
            tareasAct.add(t);
        }
        List<TareaWF> tareasWF = new ArrayList<>();
        HistoricProcessInstance p;
        HistoricoTramites historicoTramites1;
        try {
            if (tareasAct.size() > 0) {
                for (Task task : tareasAct) {
                    p = this.engine.getHistoricProcessInstanceByInstanceID(task.getProcessInstanceId());
                    if ((p != null) && (p.getSuperProcessInstanceId() != null)) {
                        historicoTramites1 = (HistoricoTramites) this.manager.find(Querys.getHistoricProceduresByProcId,
                                new String[]{"idprocess"}, new Object[]{p.getSuperProcessInstanceId()});
                        if (historicoTramites1 == null) {
                            historicoTramites1 = (HistoricoTramites) this.manager.find(
                                    Querys.getHistoricProceduresByProcIdTemp, new String[]{"idprocess"},
                                    new Object[]{p.getSuperProcessInstanceId()});
                            if (historicoTramites1 != null) {
                                historicoTramites1.setIdProceso(p.getId());
                                historicoTramites1.setCarpetaRep(historicoTramites1.getId() + "-" + p.getId());
                                this.manager.persist(historicoTramites1);
                            }
                        }
                    } else {
                        historicoTramites1 = (HistoricoTramites) this.manager.find(Querys.getHistoricProceduresByProcId,
                                new String[]{"idprocess"}, new Object[]{task.getProcessInstanceId()});

                        if (historicoTramites1 == null) {
                            historicoTramites1 = (HistoricoTramites) this.manager.find(
                                    Querys.getHistoricProceduresByProcIdTemp, new String[]{"idprocess"},
                                    new Object[]{task.getProcessInstanceId()});

                        }
                    }
                    if (historicoTramites1 != null) {
                        TareaWF tareawf = new TareaWF();
                        tareawf.setTarea(task);
                        if (task.getDescription() != null) {
                            if (task.getDescription().length() > 50) {
                                tareawf.setDescripcionTareaMayor50char(true);
                            } else {
                                tareawf.setDescripcionTareaMayor50char(false);
                            }
                        }
                        if (historicoTramites1.getMz() == null) {
                            historicoTramites1.setMz("0");
                        }
                        if (historicoTramites1.getSolar() == null) {
                            historicoTramites1.setSolar("0");
                        }
                        /*
                         * if (historicoTramites1.getFecha() != null) { Calendar calendar =
                         * Calendar.getInstance(); calendar.setTime(historicoTramites1.getFecha());
                         * Integer dia, mes, anio; dia = calendar.get(Calendar.DAY_OF_MONTH); mes =
                         * calendar.get(Calendar.MONTH) + 1; anio = calendar.get(Calendar.YEAR);
                         * historicoTramites1.setFechaCorrecta(dia.toString() + "/" + mes.toString() +
                         * "/" + anio.toString()); }
                         */
                        tareawf.setTramite(historicoTramites1);
                        // tareawf.setTramiteRp(Long.parseLong(serv.find(Querys.getProcedureNumberById,
                        // new String[]{"tramite"}, new
                        // Object[]{historicoTramites1.getId()}).toString()));
                        tareasWF.add(tareawf);
                    }
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return tareasWF;
    }

    /**
     * @param usuario
     * @return
     */
    public List<Task> obtenerTareasUsuarios(String usuario) {
        try {
            return this.engine.getUsertasksList(usuario, null);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    /**
     * @return
     */
    public List<HistoricTaskInstance> obtenerTareasUsuariosCompletadas() {
        return this.engine.getProcessEngine().getHistoryService().createHistoricTaskInstanceQuery().finished().list();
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
     * @param id
     * @return
     */
    public Task obtenerTarea(String id) {
        return this.engine.getTaskDataByTaskID(id);
    }


    /**
     * Lista los Archivo que a tenido el flujo, cuando este esta finalizado.
     *
     * @param id_proceso
     * @return
     */
    public List<Archivo> documentosAdjuntadosTramitesFinalizados(String id_proceso) {
        List<Archivo> archi = new ArrayList<>();
        List<HistoricVariableInstance> variableInstanceQuerys = this.engine.getProcessEngine().getHistoryService()
                .createHistoricVariableInstanceQuery().processInstanceId(id_proceso).variableName("listaArchivosFinal")
                .list();
        for (HistoricVariableInstance acc : variableInstanceQuerys) {
            archi = (List<Archivo>) acc.getValue();
        }
        return archi;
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
                    MimeTypes.getExtension(event.getFile().getFileName()));
            this.files.add(documento);

        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param event
     */
    public void handleFileUploadCarta(FileUploadEvent event) {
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
            if (this.bpmTramite != null) {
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
                    MimeTypes.getExtension(event.getFile().getFileName()));
            this.cartaAdosamiento.add(documento);
            JsfUtil.addInformationMessage("Se Agrego Correctamente la carta de adosamiento.", "");

        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void agregarCartaAdosamieto() {
        if (Utils.isNotEmpty(this.cartaAdosamiento)) {
            this.files.addAll(this.cartaAdosamiento);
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
        if (esTramiteInterno()) {
            return this.engine.getvariable(taskid, varName);
        } else {
            return bpmnService.getVariable(tareaSeleccionada, varName);
        }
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
     * @param usuario
     * @param mail
     * @return
     */
    public ResTareasUsuarios getResumenTareasUsuarios(String usuario, String mail) {
        ResTareasUsuarios res = new ResTareasUsuarios();
        try {
            res.setUser(usuario);
            res.setMailUser(mail);
            res.setCompletedTasks(this.getEndedUsertasksList(usuario).size());
            res.setCurrentTasks(this.obtenerTareasUsuarios(usuario).size());
            res.setTasks(this.getListaTareasPersonales(usuario, null));
        } catch (Exception ex) {
            res = null;
            LOG.log(Level.SEVERE, null, ex);
        }
        return res;
    }

    /**
     * @param usuario
     * @param mail
     * @return
     */
    public ResTareasUsuarios getResumenTareasUsuariosNew(String usuario, String mail) {
        ResTareasUsuarios res = new ResTareasUsuarios();
        try {
            res.setUser(usuario);
            res.setMailUser(mail);
            res.setCompletedTasks(this.getEndedUsertasksList(usuario).size());
            res.setCurrentTasks(this.obtenerTareasUsuarios(usuario).size());
        } catch (Exception ex) {
            res = null;
            LOG.log(Level.SEVERE, null, ex);
        }
        return res;
    }

    /**
     * @param processInstanceId
     * @return
     */
    public List<HistoricTaskInstance> getTaskByProcessInstanceIdMain(String processInstanceId) {
        return this.engine.getTaskByProcessInstanceIdMain(processInstanceId);
    }

    /**
     * @param taskId
     * @param varName
     * @return
     */
    public Object getvariableByExecutionId(String taskId, String varName) {
        return this.engine.getvariableByExecutionId(taskId, varName);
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
     * @param type
     */
    public void showDocuments(String url, String type) {
        if ((url != null) && (url.trim().length() > 0)) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "showDocuments?idDoc=" + url + "&type=" + type);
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
     * @param taskid
     * @param instanceId
     * @param varName
     * @return
     */
    public Object getExecutionVariable(String taskid, String instanceId, String varName) {
        return this.engine.getvariableByExecutionId(taskid, instanceId, varName);
    }

    /**
     * @return
     */
    public HistoricoTramites getBpmTramite() {
        return this.bpmTramite;
    }

    /**
     * @param bpmTramite
     */
    public void setBpmTramite(HistoricoTramites bpmTramite) {
        this.bpmTramite = bpmTramite;
    }

    /**
     * @return
     */
    public ArrayList<Archivo> getCartaAdosamiento() {
        return this.cartaAdosamiento;
    }

    /**
     * @param cartaAdosamiento
     */
    public void setCartaAdosamiento(ArrayList<Archivo> cartaAdosamiento) {
        this.cartaAdosamiento = cartaAdosamiento;
    }


    /**
     * @return
     */
    public String getNuevoCorreo() {
        return this.nuevoCorreo;
    }

    /**
     * @param nuevoCorreo
     */
    public void setNuevoCorreo(String nuevoCorreo) {
        this.nuevoCorreo = nuevoCorreo;
    }

    /**
     * @return
     */
    public String getCorreosAdjuntos() {
        return this.correosAdjuntos;
    }

    /**
     * @param correosAdjuntos
     */
    public void setCorreosAdjuntos(String correosAdjuntos) {
        this.correosAdjuntos = correosAdjuntos;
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
                    com.origami.common.util.JsfUtil.addErrorMessage("Error!", "No se encontro el formato para generar el reporte.");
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
            com.origami.common.util.JsfUtil.addErrorMessage("Error!", "No se encontron predio para generar el reporte.");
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

    public HistoricoTramites historicoTramitesBpmn(Long idTramite) {
        if (idTramite == null) {
            return null;
        }
        return bpmnService.findHistoricoTramite(idTramite);
    }

    public TareasActivas getTareaSeleccionadaWs() {
        return tareaSeleccionada;
    }

    public void setTareaSeleccionada(TareasActivas tareaSeleccionada) {
        this.tareaSeleccionada = tareaSeleccionada;
    }

}
