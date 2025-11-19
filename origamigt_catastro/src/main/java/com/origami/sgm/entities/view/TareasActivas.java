/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.view;

import com.origami.common.models.PubPersona;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.sgm.entities.HistoricoTramites;
import jakarta.persistence.Transient;
import org.activiti.engine.impl.persistence.entity.TaskEntityImpl;
import org.activiti.engine.task.Task;

import java.io.Serializable;
import java.util.Date;

/**
 * @author gutya
 */


public class TareasActivas implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;



    private Long id;

    private Long numTramite;

    private String nombrePropietario;
    
    
    private HistoricoTramites tramite;
    
    
    private GeTipoTramite idTipoTramite;

    private String taskId;

    private String procInstId;

    private String taskDefKey;

    private String name;

    private String assignee;

    
    private Date createTime;

    private String formKey;

    private Integer priority;

    private String candidate;

    private Integer rev;

    private Short periodo;

    private Long idTramite;

    private Long tipoTramiteId;
    
    private PubPersona persona;
    
    private Long predio;
    
    private Task task;
    
    private SolicitudServicio solicitudServicio;
    
    private String observacion;


    /**
     *
     */
    public TareasActivas() {
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TareasActivas)) {
            return false;
        }
        TareasActivas other = (TareasActivas) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "TareasActivas{" +
                "id=" + id +
                ", numTramite=" + numTramite +
                ", nombrePropietario='" + nombrePropietario + '\'' +
                ", taskId='" + taskId + '\'' +
                ", procInstId='" + procInstId + '\'' +
                ", taskDefKey='" + taskDefKey + '\'' +
                ", name='" + name + '\'' +
                ", assignee='" + assignee + '\'' +
                ", createTime=" + createTime +
                ", formKey='" + formKey + '\'' +
                ", priority=" + priority +
                ", candidate='" + candidate + '\'' +
                ", rev=" + rev +
                ", periodo=" + periodo +
                ", idTramite=" + idTramite +
                ", tipoTramiteId=" + tipoTramiteId +
                ", persona=" + persona +
                ", predio=" + predio +
                ", task=" + task +
                ", solicitudServicio=" + solicitudServicio +
                '}';
    }

    /**
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public Long getNumTramite() {
        return numTramite;
    }

    /**
     * @param numTramite
     */
    public void setNumTramite(Long numTramite) {
        this.numTramite = numTramite;
    }

    /**
     * @return
     */
    public String getNombrePropietario() {
        return nombrePropietario;
    }

    /**
     * @param nombrePropietario
     */
    public void setNombrePropietario(String nombrePropietario) {
        this.nombrePropietario = nombrePropietario;
    }

    /**
     * @return
     */
    public HistoricoTramites getTramite() {
        return tramite;
    }

    /**
     * @param tramite
     */
    public void setTramite(HistoricoTramites tramite) {
        this.tramite = tramite;
    }

    /**
     * @return
     */
    public GeTipoTramite getIdTipoTramite() {
        return idTipoTramite;
    }

    /**
     * @param idTipoTramite
     */
    public void setIdTipoTramite(GeTipoTramite idTipoTramite) {
        this.idTipoTramite = idTipoTramite;
    }

    /**
     * @return
     */
    public String getTaskId() {
        return taskId;
    }

    /**
     * @param taskId
     */
    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    /**
     * @return
     */
    public String getProcInstId() {
        return procInstId;
    }

    /**
     * @param procInstId
     */
    public void setProcInstId(String procInstId) {
        this.procInstId = procInstId;
    }

    /**
     * @return
     */
    public String getTaskDefKey() {
        return taskDefKey;
    }

    /**
     * @param taskDefKey
     */
    public void setTaskDefKey(String taskDefKey) {
        this.taskDefKey = taskDefKey;
    }

    /**
     * @return
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return
     */
    public String getAssignee() {
        return assignee;
    }

    /**
     * @param assignee
     */
    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    /**
     * @return
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * @param createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * @return
     */
    public String getFormKey() {
        return formKey;
    }

    /**
     * @param formKey
     */
    public void setFormKey(String formKey) {
        this.formKey = formKey;
    }

    /**
     * @return
     */
    public Integer getPriority() {
        return priority;
    }

    /**
     * @param priority
     */
    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    /**
     * @return
     */
    public String getCandidate() {
        return candidate;
    }

    /**
     * @param candidate
     */
    public void setCandidate(String candidate) {
        this.candidate = candidate;
    }

    /**
     * @return
     */
    public Integer getRev() {
        return rev;
    }

    /**
     * @param rev
     */
    public void setRev(Integer rev) {
        this.rev = rev;
    }

    /**
     * @return
     */
    public String getNumTramiteCom() {
        return Utils.completarCadenaConCeros(numTramite + "", 5);
    }

    /**
     * @return
     */
    public Short getPeriodo() {
        return periodo;
    }

    /**
     * @param periodo
     */
    public void setPeriodo(Short periodo) {
        this.periodo = periodo;
    }

    public Long getIdTramite() {
        return idTramite;
    }

    public void setIdTramite(Long idTramite) {
        this.idTramite = idTramite;
    }

    public Long getTipoTramiteId() {
        return tipoTramiteId;
    }

    public void setTipoTramiteId(Long tipoTramiteId) {
        this.tipoTramiteId = tipoTramiteId;
    }

    public PubPersona getPersona() {
        return persona;
    }

    public void setPersona(PubPersona persona) {
        this.persona = persona;
    }

    public Long getPredio() {
        return predio;
    }

    public void setPredio(Long predio) {
        this.predio = predio;
    }

    public Task getTask() {
        if (task == null) {
            TaskEntityImpl taskEntity = new TaskEntityImpl();
            taskEntity.setAssignee(assignee);
            taskEntity.setCreateTime(createTime);
            taskEntity.setFormKey(formKey);
            taskEntity.setName(name);
            taskEntity.setLocalizedName(name);
            taskEntity.setPriority(priority);
            taskEntity.setProcessInstanceId(procInstId);
            taskEntity.setTaskDefinitionKey(taskDefKey);
            taskEntity.setId(this.taskId);
            task = taskEntity;
        }
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public SolicitudServicio getSolicitudServicio() {
        if (solicitudServicio != null) {
            if (solicitudServicio.getId() == null) {
                return null;
            }
        }
        return solicitudServicio;
    }

    public void setSolicitudServicio(SolicitudServicio solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
