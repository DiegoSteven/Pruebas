/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author supergold
 */



public class SecuenciaTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    
    private Integer anio;
    
    
    
    private GeTipoTramite tramiteDepartamento;
    
    
    
    private Long secuencia;
    
    
    
    
    private Date fechaActualizacion;
    
    private String tipo;

    /**
     *
     */
    public SecuenciaTramite() {
    }

    /**
     *
     * @param id
     */
    public SecuenciaTramite(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param anio
     * @param secuencia
     * @param fechaActualizacion
     */
    public SecuenciaTramite(Long id, Integer anio, Long secuencia, Date fechaActualizacion) {
        this.id = id;
        this.anio = anio;
        this.secuencia = secuencia;
        this.fechaActualizacion = fechaActualizacion;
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
    public Integer getAnio() {
        return anio;
    }

    /**
     *
     * @param anio
     */
    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    /**
     *
     * @return
     */
    public GeTipoTramite getTramiteDepartamento() {
        return tramiteDepartamento;
    }

    /**
     *
     * @param tramiteDepartamento
     */
    public void setTramiteDepartamento(GeTipoTramite tramiteDepartamento) {
        this.tramiteDepartamento = tramiteDepartamento;
    }

    /**
     *
     * @return
     */
    public Long getSecuencia() {
        return secuencia;
    }

    /**
     *
     * @param secuencia
     */
    public void setSecuencia(Long secuencia) {
        this.secuencia = secuencia;
    }

    /**
     *
     * @return
     */
    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    /**
     *
     * @param fechaActualizacion
     */
    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
        if (!(object instanceof SecuenciaTramite)) {
            return false;
        }
        SecuenciaTramite other = (SecuenciaTramite) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SecuenciaTramite[ id=" + id + " ]";
    }

}
