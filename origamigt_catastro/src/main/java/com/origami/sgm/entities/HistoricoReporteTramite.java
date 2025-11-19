/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */



public class HistoricoReporteTramite implements Serializable {

    private static final long serialVersionUID = 1L;


    


    private Long id;

    
    
    
    private HistoricoTramites tramite;

    private BigInteger secuencia;
    

    private String nombreTarea;
    

    private String url;
    

    private String proceso;
    

    private String codValidacion;

    
    private Date fecCre;

    private Boolean estado;
    

    private String nombreReporte;

    /**
     *
     */
    public HistoricoReporteTramite() {
    }

    /**
     *
     * @param id
     */
    public HistoricoReporteTramite(Long id) {
        this.id = id;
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
    public BigInteger getSecuencia() {
        return secuencia;
    }

    /**
     *
     * @param secuencia
     */
    public void setSecuencia(BigInteger secuencia) {
        this.secuencia = secuencia;
    }

    /**
     *
     * @return
     */
    public String getNombreTarea() {
        return nombreTarea;
    }

    /**
     *
     * @param nombreTarea
     */
    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    /**
     *
     * @return
     */
    public String getUrl() {
        return url;
    }

    /**
     *
     * @param url
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     *
     * @return
     */
    public String getProceso() {
        return proceso;
    }

    /**
     *
     * @param proceso
     */
    public void setProceso(String proceso) {
        this.proceso = proceso;
    }

    /**
     *
     * @return
     */
    public String getCodValidacion() {
        return codValidacion;
    }

    /**
     *
     * @param codValidacion
     */
    public void setCodValidacion(String codValidacion) {
        this.codValidacion = codValidacion;
    }

    /**
     *
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     *
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     *
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public String getNombreReporte() {
        return nombreReporte;
    }

    /**
     *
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
