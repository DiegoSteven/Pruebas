/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.origami.sgm.database.SchemasConfig;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 *
 * @author Joao Sanga
 */


public class CertificadoExoneracionLocalActivos implements Serializable {

    private static final long serialVersionUID = 1L;

    
    
    
    
    
    private Long id;
    
    
    private CatEnte razonSocial;
    
    
    private AclUser userCreador;
    
    
    private AclUser userModificacion;
    
    private Date fechaCreacion;
    
    private Date fechaModificacion;
    
    private Boolean estado;
    
    private Integer anio;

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
    public CatEnte getRazonSocial() {
        return razonSocial;
    }

    /**
     *
     * @param razonSocial
     */
    public void setRazonSocial(CatEnte razonSocial) {
        this.razonSocial = razonSocial;
    }

    /**
     *
     * @return
     */
    public AclUser getUserCreador() {
        return userCreador;
    }

    /**
     *
     * @param userCreador
     */
    public void setUserCreador(AclUser userCreador) {
        this.userCreador = userCreador;
    }

    /**
     *
     * @return
     */
    public AclUser getUserModificacion() {
        return userModificacion;
    }

    /**
     *
     * @param userModificacion
     */
    public void setUserModificacion(AclUser userModificacion) {
        this.userModificacion = userModificacion;
    }

    /**
     *
     * @return
     */
    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    /**
     *
     * @param fechaCreacion
     */
    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    /**
     *
     * @return
     */
    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    /**
     *
     * @param fechaModificacion
     */
    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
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

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 41 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final CertificadoExoneracionLocalActivos other = (CertificadoExoneracionLocalActivos) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CertificadoExoneracionLocalActivos{" + "id=" + id + '}';
    }

}
