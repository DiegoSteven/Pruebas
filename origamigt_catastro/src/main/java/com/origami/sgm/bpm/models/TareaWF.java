/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.models;

import com.origami.sgm.entities.HistoricoTramites;
import java.io.Serializable;
import java.math.BigInteger;
import org.activiti.engine.task.Task;

/**
 * Modelo de datos para el flujo de tareas de activiti cuando el usuario abre la
 * bandeja de tareas.
 *
 * @author User
 */
public class TareaWF implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    protected Long idTramite;

    /**
     *
     */
    protected BigInteger numTramiteXdep;

    /**
     *
     */
    protected Task tarea;

    /**
     *
     */
    protected Boolean descripcionTareaMayor50char = false;

    /**
     *
     */
    protected HistoricoTramites tramite;

    /**
     *
     */
    protected Long tramiteRp;

    /**
     *
     */
    protected boolean seleccionada = false;

    /**
     *
     */
    public TareaWF() {
    }

    /**
     *
     * @return
     */
    public Long getIdTramite() {
        return idTramite;
    }

    /**
     *
     * @param idTramite
     */
    public void setIdTramite(Long idTramite) {
        this.idTramite = idTramite;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumTramiteXdep() {
        return numTramiteXdep;
    }

    /**
     *
     * @param numTramiteXdep
     */
    public void setNumTramiteXdep(BigInteger numTramiteXdep) {
        this.numTramiteXdep = numTramiteXdep;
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
    public Boolean getDescripcionTareaMayor50char() {
        return descripcionTareaMayor50char;
    }

    /**
     *
     * @param descripcionTareaMayor50char
     */
    public void setDescripcionTareaMayor50char(Boolean descripcionTareaMayor50char) {
        this.descripcionTareaMayor50char = descripcionTareaMayor50char;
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
    public Long getTramiteRp() {
        return tramiteRp;
    }

    /**
     *
     * @param tramiteRp
     */
    public void setTramiteRp(Long tramiteRp) {
        this.tramiteRp = tramiteRp;
    }

    /**
     *
     * @return
     */
    public boolean isSeleccionada() {
        return seleccionada;
    }

    /**
     *
     * @param seleccionada
     */
    public void setSeleccionada(boolean seleccionada) {
        this.seleccionada = seleccionada;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + (this.idTramite != null ? this.idTramite.hashCode() : 0);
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
        final TareaWF other = (TareaWF) obj;
        if ((this.idTramite == null) ? (other.idTramite != null) : !this.idTramite.equals(other.idTramite)) {
            return false;
        }
        return true;
    }

}
