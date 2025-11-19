/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.view;

import com.origami.common.util.Utils;
import com.origami.sgm.database.SchemasConfig;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.sgm.entities.HistoricoTramites;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author gutya
 */


public class Tramites implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    
    
    
    private Long id;
    
    private Long numTramite;
    
    
    private HistoricoTramites tramite;
    
    
    private GeTipoTramite idTipoTramite;
    
    private String procInstId;
    
    private String procDefId;
    
    
    private Date startTime;
    
    
    private Date endTime;
    
    private String deleteReason;
    
    private BigInteger duration;
    
    private String callProcInstId;
    
    private String participants;
    
    private Short periodo;
    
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
        if (!(object instanceof Tramites)) {
            return false;
        }
        Tramites other = (Tramites) object;
        return !((this.numTramite == null && other.numTramite != null) || (this.numTramite != null && !this.numTramite.equals(other.numTramite)));
    }

    @Override
    public String toString() {
        return "Tramites{" + "numTramite=" + numTramite + ", procInstId=" + procInstId + ", procDefId=" + procDefId + ", deleteReason=" + deleteReason + ", duration=" + duration + ", callProcInstId=" + callProcInstId + '}';
    }

    /**
     *
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public Long getNumTramite() {
        return numTramite;
    }

    /**
     *
     * @param numTramite
     */
    public void setNumTramite(Long numTramite) {
        this.numTramite = numTramite;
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
    public GeTipoTramite getIdTipoTramite() {
        return this.idTipoTramite;
    }

    public void setIdTipoTramite(GeTipoTramite idTipoTramite) {
        this.idTipoTramite = idTipoTramite;
    }

    /**
     *
     * @return
     */
    public String getProcInstId() {
        return procInstId;
    }

    /**
     *
     * @param procInstId
     */
    public void setProcInstId(String procInstId) {
        this.procInstId = procInstId;
    }

    /**
     *
     * @return
     */
    public String getProcDefId() {
        return procDefId;
    }

    /**
     *
     * @param procDefId
     */
    public void setProcDefId(String procDefId) {
        this.procDefId = procDefId;
    }

    /**
     *
     * @return
     */
    public Date getStartTime() {
        return startTime;
    }

    /**
     *
     * @param startTime
     */
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    /**
     *
     * @return
     */
    public Date getEndTime() {
        return endTime;
    }

    /**
     *
     * @param EndTime
     */
    public void setEndTime(Date EndTime) {
        this.endTime = EndTime;
    }

    /**
     *
     * @return
     */
    public String getDeleteReason() {
        return deleteReason;
    }

    /**
     *
     * @param deleteReason
     */
    public void setDeleteReason(String deleteReason) {
        this.deleteReason = deleteReason;
    }

    /**
     *
     * @return
     */
    public BigInteger getDuration() {
        return duration;
    }

    /**
     *
     * @param duration
     */
    public void setDuration(BigInteger duration) {
        this.duration = duration;
    }

    /**
     *
     * @return
     */
    public String getCallProcInstId() {
        return callProcInstId;
    }

    /**
     *
     * @param callProcInstId
     */
    public void setCallProcInstId(String callProcInstId) {
        this.callProcInstId = callProcInstId;
    }

    /**
     *
     * @return
     */
    public String getNumTramiteCom() {
        return Utils.completarCadenaConCeros(numTramite + "", 5);
    }

    /**
     *
     * @return
     */
    public String getParticipants() {
        return participants;
    }

    /**
     *
     * @param participants
     */
    public void setParticipants(String participants) {
        this.participants = participants;
    }

    /**
     *
     * @return
     */
    public Short getPeriodo() {
        return periodo;
    }

    /**
     *
     * @param periodo
     */
    public void setPeriodo(Short periodo) {
        this.periodo = periodo;
    }

    /**
     *
     * @return
     */
    public String getUsercre() {
        return usercre;
    }

    /**
     *
     * @param usercre
     */
    public void setUsercre(String usercre) {
        this.usercre = usercre;
    }

}
