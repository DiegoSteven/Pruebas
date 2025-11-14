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

/**
 * En esta tabla se almacenan las observaciones de cada tarea en un proceso y se
 * las asocia con la tabla HistoricoTramites, reemplaza a la variable
 * listaObservaciones que antes se guardaba en el Activiti para el seguimiento
 * de las tareas por usuario
 *
 * @author Anyelo
 */
@Entity
@Table(name = "observaciones", schema = EsquemaConfig.FLOW)

public class Observaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "id_proceso", columnDefinition = "bigint")
    private BigInteger idProceso;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "user_cre")
    private String userCre;
    @Column(name = "tarea")
    private String tarea;
    @Column(name = "estado")
    private Boolean estado;
    @JoinColumn(name = "id_tramite", referencedColumnName = "id_tramite")
    @ManyToOne(fetch = FetchType.LAZY)
    private HistoricoTramites idTramite;
    @Transient
    private Long tramite;
    @Transient
    private Date fechaCreacion;
    @Transient
    private String usuarioCreacion;

    /**
     *
     */
    public Observaciones() {
    }

    /**
     * @param id
     */
    public Observaciones(Long id) {
        this.id = id;
    }

    public Observaciones(HistoricoTramites idTramite) {
        this.idTramite = idTramite;
    }

    /**
     * @param id
     * @param observacion
     * @param userCre
     */
    public Observaciones(Long id, String observacion, String userCre) {
        this.id = id;
        this.observacion = observacion;
        this.userCre = userCre;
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
    public BigInteger getIdProceso() {
        return idProceso;
    }

    /**
     * @param idProceso
     */
    public void setIdProceso(BigInteger idProceso) {
        this.idProceso = idProceso;
    }

    /**
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     * @return
     */
    public String getUserCre() {
        return userCre;
    }

    /**
     * @param userCre
     */
    public void setUserCre(String userCre) {
        this.userCre = userCre;
    }

    /**
     * @return
     */
    public String getTarea() {
        return tarea;
    }

    /**
     * @param tarea
     */
    public void setTarea(String tarea) {
        this.tarea = tarea;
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
    public HistoricoTramites getIdTramite() {
        return idTramite;
    }

    /**
     * @param idTramite
     */
    public void setIdTramite(HistoricoTramites idTramite) {
        this.idTramite = idTramite;
    }

    public Long getTramite() {
        return tramite;
    }

    public void setTramite(Long tramite) {
        this.tramite = tramite;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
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
        if (!(object instanceof Observaciones)) {
            return false;
        }
        Observaciones other = (Observaciones) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "Observaciones[ id=" + id + " ]";
    }

}
