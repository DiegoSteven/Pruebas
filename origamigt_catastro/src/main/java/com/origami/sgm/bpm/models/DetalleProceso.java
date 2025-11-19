/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.models;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import org.activiti.engine.history.HistoricTaskInstance;

/**
 *
 * @author Max
 */
public class DetalleProceso implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idProceso;
    private String numTramite;
    private String nombreProceso;
    private Date fechaInicio;
    private Date fechaFin;
    private String prioridad;
    private String estado;
    private List<HistoricTaskInstance> tasks;
    private String instancia;

    /**
     *
     */
    public DetalleProceso() {
    }

    /**
     *
     * @return
     */
    public String getIdProceso() {
        return idProceso;
    }

    /**
     *
     * @param idProceso
     */
    public void setIdProceso(String idProceso) {
        this.idProceso = idProceso;
    }

    /**
     *
     * @return
     */
    public String getPrioridad() {
        return prioridad;
    }

    /**
     *
     * @param prioridad
     */
    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    /**
     *
     * @return
     */
    public String getNombreProceso() {
        return nombreProceso;
    }

    /**
     *
     * @param nombreProceso
     */
    public void setNombreProceso(String nombreProceso) {
        this.nombreProceso = nombreProceso;
    }

    /**
     *
     * @return
     */
    public Date getFechaInicio() {
        return fechaInicio;
    }

    /**
     *
     * @param fechaInicio
     */
    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     *
     * @return
     */
    public Date getFechaFin() {
        return fechaFin;
    }

    /**
     *
     * @param fechaFin
     */
    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    /**
     *
     * @return
     */
    public List<HistoricTaskInstance> getTasks() {
        return tasks;
    }

    /**
     *
     * @param tasks
     */
    public void setTasks(List<HistoricTaskInstance> tasks) {
        this.tasks = tasks;
    }

    /**
     *
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public String getInstancia() {
        return instancia;
    }

    /**
     *
     * @param instancia
     */
    public void setInstancia(String instancia) {
        this.instancia = instancia;
    }

    /**
     *
     * @return
     */
    public String getNumTramite() {
        return numTramite;
    }

    /**
     *
     * @param numTramite
     */
    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + (this.idProceso != null ? this.idProceso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final DetalleProceso other = (DetalleProceso) obj;
        if ((this.idProceso == null) ? (other.idProceso != null) : !this.idProceso.equals(other.idProceso)) {
            return false;
        }
        return true;
    }

    /**
     *
     * @return
     */
    public HistoricTaskInstance getTaskInstance() {

        for (HistoricTaskInstance task : tasks) {
            if (task.getEndTime() == null) {
                return task;
            }
        }
        return null;
    }
}
