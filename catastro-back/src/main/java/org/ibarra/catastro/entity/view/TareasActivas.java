/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.view;

import jakarta.persistence.*;
import org.ibarra.catastro.entity.GeTipoTramite;
import org.ibarra.catastro.entity.HistoricoTramites;
import org.ibarra.catastro.util.EsquemaConfig;
import org.ibarra.catastro.util.Utils;

import java.io.Serializable;
import java.util.Date;

/**
 * @author gutya
 */
@Entity
@Table(name = "tareas_activas", schema = EsquemaConfig.FLOW)
public class TareasActivas implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id")
    private Long id;
    @Column(name = "num_tramite")
    private Long numTramite;
    @Column(name = "nombre_propietario")
    private String nombrePropietario;
    @JoinColumn(name = "id_tramite", referencedColumnName = "id_tramite")
    @ManyToOne(fetch = FetchType.LAZY)
    private HistoricoTramites tramite;
    @JoinColumn(name = "id_tipo_tramite", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GeTipoTramite idTipoTramite;
    @Column(name = "task_id")
    private String taskId;
    @Column(name = "proc_inst_id")
    private String procInstId;
    @Column(name = "task_def_key")
    private String taskDefKey;
    @Column(name = "name_")
    private String name;
    @Column(name = "assignee")
    private String assignee;
    @Column(name = "create_time")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createTime;
    @Column(name = "form_key")
    private String formKey;
    @Column(name = "priority")
    private Integer priority;
    @Column(name = "candidate")
    private String candidate;
    @Column(name = "rev_")
    private Integer rev;
    @Column(name = "periodo")
    private Short periodo;
    @Column(name = "id_tramite", insertable = false, updatable = false)
    private Long idTramite;
    @Column(name = "id_tipo_tramite", insertable = false, updatable = false)
    private Long tipoTramiteId;
    @Transient
    private Long predio;
    @Transient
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
        if (!(object instanceof TareasActivas other)) {
            return false;
        }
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
                ", predio=" + predio +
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

    public Long getPredio() {
        return predio;
    }

    public void setPredio(Long predio) {
        this.predio = predio;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
}
