/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Joao Sanga
 */
@Entity
@Table(name = "historico_archivo", schema = EsquemaConfig.APP1)

public class HistoricoArchivo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "process_instance", length = 100)
    private String processInstance;
    @Column(name = "task_id", length = 100)
    private String taskId;
    @Column(name = "carpeta_contenedora", length = 1000)
    private String carpetaContenedora;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "fecha_creacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCreacion;
    @Column(name = "id_archivo")
    private String idArchivo;
    @JoinColumn(name = "tramite", referencedColumnName = "id_tramite")
    @ManyToOne(fetch = FetchType.LAZY)
    private HistoricoTramites tramite;

    /**
     *
     */
    public HistoricoArchivo() {
    }

    /**
     * @param id
     */
    public HistoricoArchivo(Long id) {
        this.id = id;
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
    public String getProcessInstance() {
        return processInstance;
    }

    /**
     * @param processInstance
     */
    public void setProcessInstance(String processInstance) {
        this.processInstance = processInstance;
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
    public String getCarpetaContenedora() {
        return carpetaContenedora;
    }

    /**
     * @param carpetaContenedora
     */
    public void setCarpetaContenedora(String carpetaContenedora) {
        this.carpetaContenedora = carpetaContenedora;
    }

    /**
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     * @param fechaCreacion
     */
    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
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
    public String getIdArchivo() {
        return idArchivo;
    }

    /**
     * @param idArchivo
     */
    public void setIdArchivo(String idArchivo) {
        this.idArchivo = idArchivo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof HistoricoArchivo)) {
            return false;
        }
        HistoricoArchivo other = (HistoricoArchivo) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "HistoricoArchivo[ id=" + id + " ]";
    }

}
