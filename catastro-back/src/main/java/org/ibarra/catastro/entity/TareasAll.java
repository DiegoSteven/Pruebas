/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.Objects;

/**
 * @author ANGEL NAVARRO
 */
@Entity
@Table(name = "tareas_all", schema = EsquemaConfig.APP1)

public class TareasAll implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "proc_inst_id_")
    private String procInstId;
    @Column(name = "id_")
    private String id;
    @Column(name = "id_tipo_tramite")
    private BigInteger idTipoTramite;
    private String descripcion;
    @Column(name = "numero_tramite")
    private String numeroTramite;
    @Column(name = "numero_segimiento")
    private BigInteger numeroSegimiento;
    @JoinColumn(name = "id_tramite", referencedColumnName = "id_tramite")
    @ManyToOne(fetch = FetchType.LAZY)
    private HistoricoTramites idTramite;
    @Column(length = 15)
    private String estado;
    @Column(name = "task_def_key_")
    private String taskDefKey;
    @Column(name = "name_")
    private String name;
    @Column(name = "assignee_")
    private String assignee;
    @Column(name = "start_time_")
    @Temporal(TemporalType.TIMESTAMP)
    private Date startTime;
    @Column(name = "end_time_")
    @Temporal(TemporalType.TIMESTAMP)
    private Date endTime;
    @Column(name = "form_key_")
    private String formKey;
    @Column(name = "delete_reason_")
    private String deleteReason;

    /**
     *
     */
    public TareasAll() {
    }

    /**
     * @return
     */
    public BigInteger getIdTipoTramite() {
        return idTipoTramite;
    }

    /**
     * @param idTipoTramite
     */
    public void setIdTipoTramite(BigInteger idTipoTramite) {
        this.idTipoTramite = idTipoTramite;
    }

    /**
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return
     */
    public String getNumeroTramite() {
        return numeroTramite;
    }

    /**
     * @param numeroTramite
     */
    public void setNumeroTramite(String numeroTramite) {
        this.numeroTramite = numeroTramite;
    }

    /**
     * @return
     */
    public BigInteger getNumeroSegimiento() {
        return numeroSegimiento;
    }

    /**
     * @param numeroSegimiento
     */
    public void setNumeroSegimiento(BigInteger numeroSegimiento) {
        this.numeroSegimiento = numeroSegimiento;
    }

    /**
     * @return
     */
    public HistoricoTramites getIdTramite() {
        return idTramite;
    }

    /**
     * @param idTramite
     */
    public void setIdTramite(HistoricoTramites idTramite) {
        this.idTramite = idTramite;
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public String getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(String id) {
        this.id = id;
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
    public Date getStartTime() {
        return startTime;
    }

    /**
     * @param startTime
     */
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    /**
     * @return
     */
    public Date getEndTime() {
        return endTime;
    }

    /**
     * @param endTime
     */
    public void setEndTime(Date endTime) {
        this.endTime = endTime;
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
    public String getDeleteReason() {
        return deleteReason;
    }

    /**
     * @param deleteReason
     */
    public void setDeleteReason(String deleteReason) {
        this.deleteReason = deleteReason;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TareasAll other = (TareasAll) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TareasAll{" + "id=" + id + ", idTipoTramite=" + idTipoTramite + ", descripcion=" + descripcion + ", numeroTramite=" + numeroTramite + ", numeroSegimiento=" + numeroSegimiento + ", idTramite=" + idTramite + ", estado=" + estado + ", procInstId=" + procInstId + ", taskDefKey=" + taskDefKey + ", name=" + name + ", assignee=" + assignee + ", startTime=" + startTime + ", endTime=" + endTime + ", formKey=" + formKey + '}';
    }

}
