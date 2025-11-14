/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.models.menu;

import java.io.Serializable;
import java.util.Collection;

/**
 * @author Anyelo
 */
public class MenuTipoAcceso implements Serializable {

    private Integer id;
    private String identificador;
    private String descripcion;
    private Collection<Menu> menuCollection;

    public MenuTipoAcceso() {
    }

    public MenuTipoAcceso(Integer id) {
        this.id = id;
    }

    public MenuTipoAcceso(Integer id, String identificador) {
        this.id = id;
        this.identificador = identificador;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public Collection<Menu> getPubGuiMenuCollection() {
        return menuCollection;
    }

    public void setPubGuiMenuCollection(Collection<Menu> menuCollection) {
        this.menuCollection = menuCollection;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MenuTipoAcceso)) {
            return false;
        }
        MenuTipoAcceso other = (MenuTipoAcceso) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "MenuTipoAcceso[ id=" + id + " ]";
    }

}
