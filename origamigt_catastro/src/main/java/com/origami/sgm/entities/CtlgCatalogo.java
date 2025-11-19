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
import java.util.Collection;

/**
 * @author AngelNavarro
 */



public class CtlgCatalogo implements Serializable {

    private static final long serialVersionUID = 1L;

    


    @Expose
    private Long id;

    
    

    @Expose
    private String nombre;
    

    @Expose
    private String observacion;
    
    private Collection<CtlgItem> ctlgItemCollection;

    /**
     *
     */
    public CtlgCatalogo() {
    }

    /**
     * @param id
     */
    public CtlgCatalogo(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     */
    public CtlgCatalogo(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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


    public Collection<CtlgItem> getCtlgItemCollection() {
        return ctlgItemCollection;
    }

    /**
     * @param ctlgItemCollection
     */
    public void setCtlgItemCollection(Collection<CtlgItem> ctlgItemCollection) {
        this.ctlgItemCollection = ctlgItemCollection;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtlgCatalogo)) {
            return false;
        }
        CtlgCatalogo other = (CtlgCatalogo) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CtlgCatalogo[ id=" + id + " ]";
    }

}
