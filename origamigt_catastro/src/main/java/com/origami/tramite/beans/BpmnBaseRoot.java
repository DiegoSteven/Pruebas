/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.tramite.beans;

import com.origami.app.config.CONFIG;
import com.origami.common.service.interfaces.BpmBaseEngine;
import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.Observaciones;
import com.origami.sgm.services.interfaces.SeqGenMan;
import com.origami.tramite.service.HistoricoTramiteService;
import com.origami.tramite.service.ObservacionesService;
import org.activiti.engine.ProcessEngine;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;

import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ANGEL NAVARRO
 */
public abstract class BpmnBaseRoot implements Serializable {

    /**
     *
     */
    public static final Logger LOG = Logger.getLogger(BpmnBaseRoot.class.getName());

    /**
     *
     */
    @Inject
    protected BpmBaseEngine engine;

    /**
     *
     */
    @Inject
    protected UserSession session;

    private String taskId;
    private Map<String, Object> paramts;

    /**
     *
     */
    protected HistoricoTramites tramite;

    /**
     *
     */
    protected Observaciones observacion;

    /**
     *
     */
    protected Task tarea;

    /**
     *
     */
    @Inject
    protected HistoricoTramiteService tramiteService;

    /**
     *
     */
    @Inject
    protected ObservacionesService obsService;
    @Inject
    private SeqGenMan secuencia;

    /**
     *
     * @return
     */
    public ProcessEngine getProcessEngine() {
        return engine.getProcessEngine();
    }

    /**
     *
     * @param id
     * @return
     */
    public Task getTarea(String id) {
        return engine.getTaskDataByTaskID(id);
    }

    /**
     *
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
     * Debe setear el {@link BpmnBaseRoot#setTaskId(java.lang.String) } para
     * poder completar la tarea
     *
     * @param parameters Parametro a pasar al proceso
     */
    public void completeTask(HashMap<String, Object> parameters) {
        try {
            this.session.setVarTemp(null);
            engine.completeTask(taskId, parameters);
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     *
     * @param taskid
     * @param parameters
     */
    public void completeTask(String taskid, HashMap<String, Object> parameters) {
        try {
            this.session.setVarTemp(null);
            engine.completeTask(taskid, parameters);
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     *
     */
    public void continuar() {
        JsfUtil.redirect(CONFIG.URL_APP + "procesos/tareasPendientes");
    }

    /**
     *
     * @return
     * @throws Exception
     */
    public HistoricoTramites saveTramite() throws Exception {
        if (tramite == null) {
            throw new NullPointerException("Tramite es nullo, no se puede iniciar tramite.");
        }
        if (tramite.getId() == null) {
            tramite.setFechaIngreso(new Date());
            ProcessInstance p = null;
            try {
                p = engine.startProcessByDefinitionKey(tramite.getTipoTramite().getActivitykey(), (HashMap<String, Object>) paramts);
            } catch (Exception exception) {
                LOG.log(Level.SEVERE, tramite.getTipoTramite().getDescripcion(), exception);
                return null;
            }
            if (p != null) {
                tramite.setNumTramite(secuencia.getSecuencia("NUMERO_TRAMITE"));
                tramite.setIdProceso(p.getId());
                return tramiteService.create(tramite);
            } else {
                return null;
            }
        } else {
            if (observacion == null) {
                JsfUtil.addErrorMessage("Observacion", "debe ingresar las Observaciones");
                return null;
            }
            if (observacion.getObservacion() == null) {
                JsfUtil.addErrorMessage("Observación de trámite", "debe ingresar las Observaciones");
                return null;
            }
            tramiteService.edit(tramite);
            saveObs();
            return tramite;
        }
    }

    /**
     *
     * @param tramite
     * @return
     * @throws Exception
     */
    public HistoricoTramites saveTramite(HistoricoTramites tramite) throws Exception {
        if (tramite == null) {
            throw new NullPointerException("Tramite es nullo, no se puede iniciar tramite.");
        }
        if (tramite.getId() == null) {
            tramite.setFechaIngreso(new Date());
            ProcessInstance p = null;
            try {
                p = engine.startProcessByDefinitionKey(tramite.getTipoTramite().getActivitykey(), (HashMap<String, Object>) paramts);
            } catch (Exception exception) {
                LOG.log(Level.SEVERE, tramite.getTipoTramite().getDescripcion(), exception);
                return null;
            }
            if (p != null) {
                tramite.setNumTramite(secuencia.getSecuencia("NUMERO_TRAMITE"));
                tramite.setIdProceso(p.getId());
                return tramiteService.create(tramite);
            } else {
                return null;
            }
        } else {
            if (observacion == null) {
                JsfUtil.addErrorMessage("Observacion", "debe ingresar las Observaciones");
                return null;
            }
            if (observacion.getObservacion() == null) {
                JsfUtil.addErrorMessage("Observación de trámite", "debe ingresar las Observaciones");
                return null;
            }
            tramiteService.edit(tramite);
            saveObs();
            return tramite;
        }
    }

    //@Transactional(Transactional.TxType.REQUIRED)
//    @TransactionAttribute(TransactionAttributeType.REQUIRED)

    /**
     *
     */
    public void saveObs() {
        try {
            observacion = obsService.guardarObservaciones(tramite, observacion.getObservacion(), observacion.getTarea());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, taskId, e);
        }
    }

    /**
     *
     * @return
     */
    public BpmBaseEngine getEngine() {
        return engine;
    }

    /**
     *
     * @param engine
     */
    public void setEngine(BpmBaseEngine engine) {
        this.engine = engine;
    }

    /**
     *
     * @return
     */
    public UserSession getSession() {
        return session;
    }

    /**
     *
     * @param session
     */
    public void setSession(UserSession session) {
        this.session = session;
    }

    /**
     *
     * @return
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * Busca la tarea y el historico tramites asociado a ese proceso.
     *
     * @param taskId
     */
    public void setTaskId(String taskId) {
        this.taskId = taskId;
        try {
            tarea = this.getTarea(taskId);
            if (tarea != null) {
                ProcessInstance inst = this.engine.getProcessInstanceById(tarea.getProcessInstanceId());
                if (inst.getRootProcessInstanceId() != null) {
                    tramite = this.tramiteService.findByProcessId(inst.getRootProcessInstanceId());
                } else {
                    tramite = this.tramiteService.findByProcessId(tarea.getProcessInstanceId());
                }
                if (tramite != null) {
                    this.tramite.setNombreBeneficiario(tramiteService.findReferencia(this.tramite));
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, taskId, e);
        }
    }

    /**
     *
     * @return
     */
    public Map<String, Object> getParamts() {
        if (paramts == null) {
            paramts = new HashMap<>();
        }
        return paramts;
    }

    /**
     *
     * @param paramts
     */
    public void setParamts(Map<String, Object> paramts) {
        this.paramts = paramts;
    }

    /**
     *
     * @return
     */
    public HistoricoTramites getTramite() {
        return tramite;
    }

    /**
     *
     * @param tramite
     */
    public void setTramite(HistoricoTramites tramite) {
        this.tramite = tramite;
    }

    /**
     *
     * @return
     */
    public HistoricoTramiteService getTramiteService() {
        return tramiteService;
    }

    /**
     *
     * @param tramiteService
     */
    public void setTramiteService(HistoricoTramiteService tramiteService) {
        this.tramiteService = tramiteService;
    }

    /**
     *
     * @return
     */
    public Task getTarea() {
        return tarea;
    }

    /**
     *
     * @param tarea
     */
    public void setTarea(Task tarea) {
        this.tarea = tarea;
    }

    /**
     *
     * @return
     */
    public Observaciones getObservacion() {
        return observacion;
    }

    /**
     *
     * @param observacion
     */
    public void setObservacion(Observaciones observacion) {
        this.observacion = observacion;
    }

    /**
     *
     * @param varName
     * @return
     */
    public Object getVariable(String varName) {
        return getEngine().getVariableByProcessInstance(tarea.getProcessInstanceId(), varName);
    }

}
