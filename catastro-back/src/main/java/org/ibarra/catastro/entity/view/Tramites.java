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
import java.math.BigInteger;
import java.util.Date;

/**
 * @author gutya
 */
@Entity
@Table(name = "tramites", schema = EsquemaConfig.FLOW)
public class Tramites implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id")
    private Long id;
    @Column(name = "num_tramite")
    private Long numTramite;
    @JoinColumn(name = "id_tramite", referencedColumnName = "id_tramite")
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    private HistoricoTramites tramite;
    @JoinColumn(name = "id_tipo_tramite", referencedColumnName = "id")
    @ManyToOne(fetch = jakarta.persistence.FetchType.LAZY)
    private GeTipoTramite idTipoTramite;
    @Column(name = "proc_inst_id")
    private String procInstId;
    @Column(name = "proc_def_id")
    private String procDefId;
    @Column(name = "start_time")
    @Temporal(TemporalType.TIMESTAMP)
    private Date startTime;
    @Column(name = "end_time")
    @Temporal(TemporalType.TIMESTAMP)
    private Date endTime;
    @Column(name = "delete_reason")
    private String deleteReason;
    @Column(name = "duration")
    private BigInteger duration;
    @Column(name = "call_proc_inst_id")
    private String callProcInstId;
    @Column(name = "participants")
    private String participants;
    @Column(name = "periodo")
    private Short periodo;
    @Column(name = "usercre")
    private String usercre;

    /**
     *
     */
    public Tramites() {
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numTramite != null ? numTramite.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Tramites other)) {
            return false;
        }
        return !((this.numTramite == null && other.numTramite != null) || (this.numTramite != null && !this.numTramite.equals(other.numTramite)));
    }

    @Override
    public String toString() {
        return "Tramites{" + "numTramite=" + numTramite + ", procInstId=" + procInstId + ", procDefId=" + procDefId + ", deleteReason=" + deleteReason + ", duration=" + duration + ", callProcInstId=" + callProcInstId + '}';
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
        return this.idTipoTramite;
    }

    public void setIdTipoTramite(GeTipoTramite idTipoTramite) {
        this.idTipoTramite = idTipoTramite;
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
    public String getProcDefId() {
        return procDefId;
    }

    /**
     * @param procDefId
     */
    public void setProcDefId(String procDefId) {
        this.procDefId = procDefId;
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
     * @param EndTime
     */
    public void setEndTime(Date EndTime) {
        this.endTime = EndTime;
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

    /**
     * @return
     */
    public BigInteger getDuration() {
        return duration;
    }

    /**
     * @param duration
     */
    public void setDuration(BigInteger duration) {
        this.duration = duration;
    }

    /**
     * @return
     */
    public String getCallProcInstId() {
        return callProcInstId;
    }

    /**
     * @param callProcInstId
     */
    public void setCallProcInstId(String callProcInstId) {
        this.callProcInstId = callProcInstId;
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
    public String getParticipants() {
        return participants;
    }

    /**
     * @param participants
     */
    public void setParticipants(String participants) {
        this.participants = participants;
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

    /**
     * @return
     */
    public String getUsercre() {
        return usercre;
    }

    /**
     * @param usercre
     */
    public void setUsercre(String usercre) {
        this.usercre = usercre;
    }

}
