/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities.ibarra;

import com.origami.catastro.utils.IbarraSchemas;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 *
 * @author Origami13
 */



public class CiuTelefono implements Serializable {

    private static final long serialVersionUID = 1L;


    

    private Integer teSecuencial;
    

    private String teNumero;
    

    private String teTipo;

    private Character teEstado;
    

    private String teOperadora;
    
    
    private CiuCiudadano teCiudadano;

    /**
     *
     */
    public CiuTelefono() {
    }

    /**
     *
     * @param teSecuencial
     */
    public CiuTelefono(Integer teSecuencial) {
        this.teSecuencial = teSecuencial;
    }

    /**
     *
     * @return
     */
    public Integer getTeSecuencial() {
        return teSecuencial;
    }

    /**
     *
     * @param teSecuencial
     */
    public void setTeSecuencial(Integer teSecuencial) {
        this.teSecuencial = teSecuencial;
    }

    /**
     *
     * @return
     */
    public String getTeNumero() {
        return teNumero;
    }

    /**
     *
     * @param teNumero
     */
    public void setTeNumero(String teNumero) {
        this.teNumero = teNumero;
    }

    /**
     *
     * @return
     */
    public String getTeTipo() {
        return teTipo;
    }

    /**
     *
     * @param teTipo
     */
    public void setTeTipo(String teTipo) {
        this.teTipo = teTipo;
    }

    /**
     *
     * @return
     */
    public Character getTeEstado() {
        return teEstado;
    }

    /**
     *
     * @param teEstado
     */
    public void setTeEstado(Character teEstado) {
        this.teEstado = teEstado;
    }

    /**
     *
     * @return
     */
    public String getTeOperadora() {
        return teOperadora;
    }

    /**
     *
     * @param teOperadora
     */
    public void setTeOperadora(String teOperadora) {
        this.teOperadora = teOperadora;
    }

    /**
     *
     * @return
     */
    public CiuCiudadano getTeCiudadano() {
        return teCiudadano;
    }

    /**
     *
     * @param teCiudadano
     */
    public void setTeCiudadano(CiuCiudadano teCiudadano) {
        this.teCiudadano = teCiudadano;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (teSecuencial != null ? teSecuencial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CiuTelefono)) {
            return false;
        }
        CiuTelefono other = (CiuTelefono) object;
        if ((this.teSecuencial == null && other.teSecuencial != null) || (this.teSecuencial != null && !this.teSecuencial.equals(other.teSecuencial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CiuTelefono[ teSecuencial=" + teSecuencial + " ]";
    }

}
