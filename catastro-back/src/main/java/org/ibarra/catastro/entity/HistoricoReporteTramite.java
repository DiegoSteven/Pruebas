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
 * @author AngelNavarro
 */
@Entity
@Table(name = "historico_reporte_tramite", schema = EsquemaConfig.APP1)

public class HistoricoReporteTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @JoinColumn(name = "tramite", referencedColumnName = "id_tramite")
    @ManyToOne(fetch = FetchType.LAZY)
    private HistoricoTramites tramite;
    @Column(name = "secuencia")
    private BigInteger secuencia;
    @Column(name = "nombre_tarea", length = 100)
    private String nombreTarea;
    @Column(name = "url", length = 1000)
    private String url;
    @Column(name = "proceso", length = 50)
    private String proceso;
    @Column(name = "cod_validacion", length = 50)
    private String codValidacion;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "nombre_reporte", length = 100)
    private String nombreReporte;

    /**
     *
     */
    public HistoricoReporteTramite() {
    }

    /**
     * @param id
     */
    public HistoricoReporteTramite(Long id) {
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
    public BigInteger getSecuencia() {
        return secuencia;
    }

    /**
     * @param secuencia
     */
    public void setSecuencia(BigInteger secuencia) {
        this.secuencia = secuencia;
    }

    /**
     * @return
     */
    public String getNombreTarea() {
        return nombreTarea;
    }

    /**
     * @param nombreTarea
     */
    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    /**
     * @return
     */
    public String getUrl() {
        return url;
    }

    /**
     * @param url
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     * @return
     */
    public String getProceso() {
        return proceso;
    }

    /**
     * @param proceso
     */
    public void setProceso(String proceso) {
        this.proceso = proceso;
    }

    /**
     * @return
     */
    public String getCodValidacion() {
        return codValidacion;
    }

    /**
     * @param codValidacion
     */
    public void setCodValidacion(String codValidacion) {
        this.codValidacion = codValidacion;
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
    public String getNombreReporte() {
        return nombreReporte;
    }

    /**
     * @param nombreReporte
     */
    public void setNombreReporte(String nombreReporte) {
        this.nombreReporte = nombreReporte;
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
        if (!(object instanceof HistoricoReporteTramite)) {
            return false;
        }
        HistoricoReporteTramite other = (HistoricoReporteTramite) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "" + id + "";
    }

}
