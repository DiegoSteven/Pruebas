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



public class ReProcesos implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Long id;
    
    
    
    
    private String tipo;
    
    
    private String valor;

    /**
     *
     */
    public ReProcesos() {
    }

    /**
     *
     * @param id
     */
    public ReProcesos(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param tipo
     */
    public ReProcesos(Long id, String tipo) {
        this.id = id;
        this.tipo = tipo;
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
    public String getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     *
     * @return
     */
    public String getValor() {
        return valor;
    }

    /**
     *
     * @param valor
     */
    public void setValor(String valor) {
        this.valor = valor;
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
        if (!(object instanceof ReProcesos)) {
            return false;
        }
        ReProcesos other = (ReProcesos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ReProcesos[ id=" + id + " ]";
    }

}
