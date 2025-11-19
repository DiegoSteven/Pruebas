package com.origami.sgm.entities.view;

import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.models.EstadoTarea;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Tarea implements Serializable {

    private String taskId;
    private String taskDefinitionKey;
    private String taskName;
    private String assignee;

    private int priority;
    private String processInstanceID;
    private String formKey;
    private Date fechaInicio;
    private Date fechaFin;

    private Map<String, Object> parametros;

    //campos para completar tarea
    private String observacion;
    private String observacionUsuario;
    private String detalle;
    private EstadoTarea estado;
    private Boolean notificacionAsignacion;
    private Integer version;
    private Integer latestVersion;
    private String tipo;
    private HistoricoTramites tramite;

    private SolicitudServicio solicitudServicio;

    public Tarea() {
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskDefinitionKey() {
        return taskDefinitionKey;
    }

    public void setTaskDefinitionKey(String taskDefinitionKey) {
        this.taskDefinitionKey = taskDefinitionKey;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getProcessInstanceID() {
        return processInstanceID;
    }

    public void setProcessInstanceID(String processInstanceID) {
        this.processInstanceID = processInstanceID;
    }

    public String getFormKey() {
        return formKey;
    }

    public void setFormKey(String formKey) {
        this.formKey = formKey;
    }

    public Map<String, Object> getParametros() {
        return parametros;
    }

    public void setParametros(Map<String, Object> parametros) {
        this.parametros = parametros;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getObservacionUsuario() {
        return observacionUsuario;
    }

    public void setObservacionUsuario(String observacionUsuario) {

        this.observacionUsuario = observacionUsuario;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea estado) {
        this.estado = estado;
    }

    public Boolean getNotificacionAsignacion() {
        return notificacionAsignacion;
    }

    public void setNotificacionAsignacion(Boolean notificacionAsignacion) {
        this.notificacionAsignacion = notificacionAsignacion;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public Integer getLatestVersion() {
        return latestVersion;
    }

    public void setLatestVersion(Integer latestVersion) {
        this.latestVersion = latestVersion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public HistoricoTramites getTramite() {
        return tramite;
    }

    public void setTramite(HistoricoTramites tramite) {
        this.tramite = tramite;
    }

    public SolicitudServicio getSolicitudServicio() {
        return solicitudServicio;
    }

    public void setSolicitudServicio(SolicitudServicio solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
    }

    @Override
    public String toString() {
        return "Tarea{" +
                "taskId='" + taskId + '\'' +
                ", taskDefinitionKey='" + taskDefinitionKey + '\'' +
                ", taskName='" + taskName + '\'' +
                ", assignee='" + assignee + '\'' +
                ", priority=" + priority +
                ", processInstanceID='" + processInstanceID + '\'' +
                ", formKey='" + formKey + '\'' +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", parametros=" + parametros +
                ", observacion='" + observacion + '\'' +
                ", observacionUsuario='" + observacionUsuario + '\'' +
                ", detalle='" + detalle + '\'' +
                ", estado=" + estado +
                ", notificacionAsignacion=" + notificacionAsignacion +
                ", version=" + version +
                ", latestVersion=" + latestVersion +
                ", tipo='" + tipo + '\'' +
                ", tramite=" + tramite +
                ", solicitudServicio=" + solicitudServicio +
                '}';
    }
}
