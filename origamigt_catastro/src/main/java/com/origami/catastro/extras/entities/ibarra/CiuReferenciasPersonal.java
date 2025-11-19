/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities.ibarra;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Origami13
 */



public class CiuReferenciasPersonal implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */

    protected CiuReferenciasPersonalPK ciuReferenciasPersonalPK;

    
    

    private String rpNombre;

    

    private Integer rpRelacion;
    

    private String rpTelefono;
    

    private String rpDireccion;
    

    private String rpUsuario;

    
    private Date rpFecha;
    

    private String rpEstado;

    
    

    private String rpDocumento;
    

    private String rpMovil;
    
    
    private CiuCiudadano ciuCiudadano;

    /**
     *
     */
    public CiuReferenciasPersonal() {
    }

    /**
     *
     * @param ciuReferenciasPersonalPK
     */
    public CiuReferenciasPersonal(CiuReferenciasPersonalPK ciuReferenciasPersonalPK) {
        this.ciuReferenciasPersonalPK = ciuReferenciasPersonalPK;
    }

    /**
     *
     * @param ciuReferenciasPersonalPK
     * @param rpNombre
     * @param rpRelacion
     * @param rpDocumento
     */
    public CiuReferenciasPersonal(CiuReferenciasPersonalPK ciuReferenciasPersonalPK, String rpNombre, Integer rpRelacion, String rpDocumento) {
        this.ciuReferenciasPersonalPK = ciuReferenciasPersonalPK;
        this.rpNombre = rpNombre;
        this.rpRelacion = rpRelacion;
        this.rpDocumento = rpDocumento;
    }

    /**
     *
     * @param rpCiudadano
     * @param rpCedRuc
     */
    public CiuReferenciasPersonal(String rpCiudadano, String rpCedRuc) {
        this.ciuReferenciasPersonalPK = new CiuReferenciasPersonalPK(rpCiudadano, rpCedRuc);
    }

    /**
     *
     * @return
     */
    public CiuReferenciasPersonalPK getCiuReferenciasPersonalPK() {
        return ciuReferenciasPersonalPK;
    }

    /**
     *
     * @param ciuReferenciasPersonalPK
     */
    public void setCiuReferenciasPersonalPK(CiuReferenciasPersonalPK ciuReferenciasPersonalPK) {
        this.ciuReferenciasPersonalPK = ciuReferenciasPersonalPK;
    }

    /**
     *
     * @return
     */
    public String getRpNombre() {
        return rpNombre;
    }

    /**
     *
     * @param rpNombre
     */
    public void setRpNombre(String rpNombre) {
        this.rpNombre = rpNombre;
    }

    /**
     *
     * @return
     */
    public Integer getRpRelacion() {
        return rpRelacion;
    }

    /**
     *
     * @param rpRelacion
     */
    public void setRpRelacion(Integer rpRelacion) {
        this.rpRelacion = rpRelacion;
    }

    /**
     *
     * @return
     */
    public String getRpTelefono() {
        return rpTelefono;
    }

    /**
     *
     * @param rpTelefono
     */
    public void setRpTelefono(String rpTelefono) {
        this.rpTelefono = rpTelefono;
    }

    /**
     *
     * @return
     */
    public String getRpDireccion() {
        return rpDireccion;
    }

    /**
     *
     * @param rpDireccion
     */
    public void setRpDireccion(String rpDireccion) {
        this.rpDireccion = rpDireccion;
    }

    /**
     *
     * @return
     */
    public String getRpUsuario() {
        return rpUsuario;
    }

    /**
     *
     * @param rpUsuario
     */
    public void setRpUsuario(String rpUsuario) {
        this.rpUsuario = rpUsuario;
    }

    /**
     *
     * @return
     */
    public Date getRpFecha() {
        return rpFecha;
    }

    /**
     *
     * @param rpFecha
     */
    public void setRpFecha(Date rpFecha) {
        this.rpFecha = rpFecha;
    }

    /**
     *
     * @return
     */
    public String getRpEstado() {
        return rpEstado;
    }

    /**
     *
     * @param rpEstado
     */
    public void setRpEstado(String rpEstado) {
        this.rpEstado = rpEstado;
    }

    /**
     *
     * @return
     */
    public String getRpDocumento() {
        return rpDocumento;
    }

    /**
     *
     * @param rpDocumento
     */
    public void setRpDocumento(String rpDocumento) {
        this.rpDocumento = rpDocumento;
    }

    /**
     *
     * @return
     */
    public String getRpMovil() {
        return rpMovil;
    }

    /**
     *
     * @param rpMovil
     */
    public void setRpMovil(String rpMovil) {
        this.rpMovil = rpMovil;
    }

    /**
     *
     * @return
     */
    public CiuCiudadano getCiuCiudadano() {
        return ciuCiudadano;
    }

    /**
     *
     * @param ciuCiudadano
     */
    public void setCiuCiudadano(CiuCiudadano ciuCiudadano) {
        this.ciuCiudadano = ciuCiudadano;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (ciuReferenciasPersonalPK != null ? ciuReferenciasPersonalPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CiuReferenciasPersonal)) {
            return false;
        }
        CiuReferenciasPersonal other = (CiuReferenciasPersonal) object;
        if ((this.ciuReferenciasPersonalPK == null && other.ciuReferenciasPersonalPK != null) || (this.ciuReferenciasPersonalPK != null && !this.ciuReferenciasPersonalPK.equals(other.ciuReferenciasPersonalPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CiuReferenciasPersonal[ ciuReferenciasPersonalPK=" + ciuReferenciasPersonalPK + " ]";
    }

}
