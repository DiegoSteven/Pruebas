/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 * @author AngelNavarro
 */



public class CatTenenciaItem implements Serializable {

    private static final long serialVersionUID = 1L;

    
    


    @Expose
    private Long id;

    
    

    @Expose
    private String nombre;

    
    

    private String codename;

    /**
     *
     */
    public CatTenenciaItem() {
    }

    /**
     * @param id
     */
    public CatTenenciaItem(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     * @param codename
     */
    public CatTenenciaItem(Long id, String nombre, String codename) {
        this.id = id;
        this.nombre = nombre;
        this.codename = codename;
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
    public String getCodename() {
        return codename;
    }

    /**
     * @param codename
     */
    public void setCodename(String codename) {
        this.codename = codename;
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
        if (!(object instanceof CatTenenciaItem)) {
            return false;
        }
        CatTenenciaItem other = (CatTenenciaItem) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatTenenciaItem[ id=" + id + " ]";
    }

}
