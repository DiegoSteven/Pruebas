/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * @author AngelNavarro
 */



public class GeDepartamento implements Serializable {

    private static final long serialVersionUID = 1L;



    


    private Long id;
    

    private String nombre;

    private Boolean direccion = true;

    

    private boolean estado;

    private BigInteger padre;

    /**
     *
     */
    public GeDepartamento() {
    }

    /**
     * @param id
     */
    public GeDepartamento(Long id) {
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
    public Boolean getDireccion() {
        return direccion;
    }

    /**
     * @param direccion
     */
    public void setDireccion(Boolean direccion) {
        this.direccion = direccion;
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
        if (!(object instanceof GeDepartamento)) {
            return false;
        }
        GeDepartamento other = (GeDepartamento) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return nombre;
    }

    /**
     * @return
     */
    public BigInteger getPadre() {
        return padre;
    }

    /**
     * @param padre
     */
    public void setPadre(BigInteger padre) {
        this.padre = padre;
    }

    /**
     * @return
     */
    public boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(boolean estado) {
        this.estado = estado;
    }

}
