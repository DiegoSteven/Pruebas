/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import java.io.Serializable;
import java.util.Collection;

/**
 * @author AngelNavarro
 */



public class AclRol implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Long id;
    
    private String nombre;
    
    private Boolean isDirector = Boolean.FALSE;
    
    private Boolean esSubDirector = Boolean.FALSE;
    
    private Boolean estado = Boolean.TRUE;
    
    
    private GeDepartamento departamento;
    
    
    private Collection<AclUser> aclUserCollection;
    
    private String opcionesFicha;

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
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public Boolean getIsDirector() {
        return isDirector;
    }

    /**
     * @param isDirector
     */
    public void setIsDirector(Boolean isDirector) {
        this.isDirector = isDirector;
    }

    /**
     * @return
     */
    public Boolean getEsSubDirector() {
        return esSubDirector;
    }

    /**
     * @param esSubDirector
     */
    public void setEsSubDirector(Boolean esSubDirector) {
        this.esSubDirector = esSubDirector;
    }

    /**
     * @return
     */
    public Collection<AclUser> getAclUserCollection() {
        return aclUserCollection;
    }

    /**
     * @param aclUserCollection
     */
    public void setAclUserCollection(Collection<AclUser> aclUserCollection) {
        this.aclUserCollection = aclUserCollection;
    }

    /**
     * @return
     */
    public GeDepartamento getDepartamento() {
        return departamento;
    }

    /**
     * @param departamento
     */
    public void setDepartamento(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    /**
     * @return
     */
    public GeDepartamento getUnidadAdministrativa() {
        return departamento;
    }

    /**
     * @param departamento
     */
    public void setUnidadAdministrativa(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    /**
     *
     */
    public AclRol() {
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AclRol)) {
            return false;
        }
        AclRol other = (AclRol) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "AclRol[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public String getOpcionesFicha() {
        return opcionesFicha;
    }

    /**
     * @param opcionesFicha
     */
    public void setOpcionesFicha(String opcionesFicha) {
        this.opcionesFicha = opcionesFicha;
    }
}
