/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;
import org.primefaces.barcelona.domain.Document;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Anyelo
 */



public class PubGuiMenuRol implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    
    private Long rol;
    
    private Boolean esDirector;
    
    
    private PubGuiMenu menu;
    @jakarta.persistence.Transient
    private java.util.List<String> permisosSeleccionados;
    @jakarta.persistence.Transient
    private String opciones;
    @jakarta.persistence.Transient
    private java.util.List<org.primefaces.barcelona.domain.Document> permisos;

    /**
     *
     */
    public PubGuiMenuRol() {
    }

    /**
     *
     * @param id
     */
    public PubGuiMenuRol(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param rol
     */
    public PubGuiMenuRol(Long id, Long rol) {
        this.id = id;
        this.rol = rol;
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
    public Long getRol() {
        return rol;
    }

    /**
     *
     * @param rol
     */
    public void setRol(Long rol) {
        this.rol = rol;
    }

    /**
     *
     * @return
     */
    public Boolean getEsDirector() {
        return esDirector;
    }

    /**
     *
     * @param esDirector
     */
    public void setEsDirector(Boolean esDirector) {
        this.esDirector = esDirector;
    }

    /**
     *
     * @return
     */
    public PubGuiMenu getMenu() {
        return menu;
    }

    /**
     *
     * @param menu
     */
    public void setMenu(PubGuiMenu menu) {
        this.menu = menu;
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
        if (!(object instanceof PubGuiMenuRol)) {
            return false;
        }
        PubGuiMenuRol other = (PubGuiMenuRol) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "PubGuiMenuRol[ id=" + id + " ]";
    }

    /**
     *
     * @return
     */
    public List<String> getPermisosSeleccionados() {
        return permisosSeleccionados;
    }

    /**
     *
     * @param permisosSeleccionados
     */
    public void setPermisosSeleccionados(List<String> permisosSeleccionados) {
        this.permisosSeleccionados = permisosSeleccionados;
    }

    /**
     *
     * @return
     */
    public String getOpciones() {
        return opciones;
    }

    /**
     *
     * @param opciones
     */
    public void setOpciones(String opciones) {
        this.opciones = opciones;
    }

    /**
     *
     * @return
     */
    public List<Document> getPermisos() {
        return permisos;
    }

    /**
     *
     * @param permisos
     */
    public void setPermisos(List<Document> permisos) {
        this.permisos = permisos;
    }

    /**
     *
     * @param rol
     */
    public void setRol(AclRol rol) {
        this.rol = rol.getId();
    }

}
