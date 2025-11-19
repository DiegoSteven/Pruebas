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
 * @author Anyelo
 */


public class CatTransferenciaDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    private Boolean actual;
    
    private String observacion;
    // AQUI SE GUARDAN LOS PROPIETARIOS QUE SE VAN A ELIMINAR POR LA TRANSFERNCIA DE DOMINIO
    // LOS PROPIETARIOS NUEVOS SON LOS ACTUALES PARA CADA PREDIO
    
    
    private CatEnte ente;
    
    
    private CatTransferenciaDominio transferencia;

    /**
     *
     */
    public CatTransferenciaDetalle() {
    }

    /**
     *
     * @param id
     */
    public CatTransferenciaDetalle(Long id) {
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
    public Boolean getActual() {
        return actual;
    }

    /**
     *
     * @param actual
     */
    public void setActual(Boolean actual) {
        this.actual = actual;
    }

    /**
     *
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     *
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     *
     * @return
     */
    public CatTransferenciaDominio getTransferencia() {
        return transferencia;
    }

    /**
     *
     * @param transferencia
     */
    public void setTransferencia(CatTransferenciaDominio transferencia) {
        this.transferencia = transferencia;
    }

    /**
     *
     * @return
     */
    public CatEnte getEnte() {
        return ente;
    }

    /**
     *
     * @param ente
     */
    public void setEnte(CatEnte ente) {
        this.ente = ente;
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
        if (!(object instanceof CatTransferenciaDetalle)) {
            return false;
        }
        CatTransferenciaDetalle other = (CatTransferenciaDetalle) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "CatTransferenciaDetalle[ id=" + id + " ]";
    }

}
