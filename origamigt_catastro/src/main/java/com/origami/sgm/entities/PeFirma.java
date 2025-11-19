/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;

/**
 *
 * @author AngelNavarro
 */



public class PeFirma implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private String cargo;
    
    
    private String departamento;
    
    
    private String nomCompleto;
    
    
    private String estado;
    
    private AclUser aclUser;
    
    
    private ReProcesos proceso;

    /**
     *
     */
    public PeFirma() {
    }

    /**
     *
     * @param id
     */
    public PeFirma(Long id) {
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
    public String getCargo() {
        return cargo;
    }

    /**
     *
     * @param cargo
     */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /**
     *
     * @return
     */
    public String getDepartamento() {
        return departamento;
    }

    /**
     *
     * @param departamento
     */
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    /**
     *
     * @return
     */
    public String getNomCompleto() {
        return nomCompleto;
    }

    /**
     *
     * @param nomCompleto
     */
    public void setNomCompleto(String nomCompleto) {
        this.nomCompleto = nomCompleto;
    }

    /**
     *
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public AclUser getAclUser() {
        return aclUser;
    }

    /**
     *
     * @param aclUser
     */
    public void setAclUser(AclUser aclUser) {
        this.aclUser = aclUser;
    }

    public ReProcesos getProceso() {
        return proceso;
    }

    public void setProceso(ReProcesos proceso) {
        this.proceso = proceso;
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
        if (!(object instanceof PeFirma)) {
            return false;
        }
        PeFirma other = (PeFirma) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "PeFirma[ id=" + id + " ]";
    }
}
