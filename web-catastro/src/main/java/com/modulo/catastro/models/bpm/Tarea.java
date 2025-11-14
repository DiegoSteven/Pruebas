/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modulo.catastro.models.bpm;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author ORIGAMI
 */
public class Tarea {

    private String taskId;
    private String taskDefinitionKey;
    private String taskName;
    private String assignee;
    private Integer priority;
    private String processInstanceID;
    private String formKey;
    private Date fechaInicio;
    private Date fechaFin;

    private HistoricoTramite tramite;
    private List<HistoricoTramiteObservacion> observaciones;
    private Map<String, Object> parametros;

    //campos para completar tarea
    private String observacion;
    private String observacionUsuario;

    public Tarea() {

    }

    public Tarea(String taskId) {
        this.taskId = taskId;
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

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public String getProcessInstanceID() {
        return processInstanceID;
    }

    public void setProcessInstanceID(String processInstanceID) {
        this.processInstanceID = processInstanceID;
    }

    public HistoricoTramite getTramite() {
        return tramite;
    }

    public void setTramite(HistoricoTramite tramite) {
        this.tramite = tramite;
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

    public List<HistoricoTramiteObservacion> getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(List<HistoricoTramiteObservacion> observaciones) {
        this.observaciones = observaciones;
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

    @Override
    public String toString() {
        return "Tarea{" + "taskId=" + taskId + ", taskDefinitionKey=" + taskDefinitionKey + ", taskName=" + taskName + ", assignee=" + assignee + ", priority=" + priority + ", processInstanceID=" + processInstanceID + ", formKey=" + formKey + ", tramite=" + tramite + '}';
    }

}
