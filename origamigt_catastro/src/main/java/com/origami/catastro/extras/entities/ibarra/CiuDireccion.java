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



public class CiuDireccion implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Integer diSecuencia;
//    
    
    private String diCiudad;
    
    
    private String diCallePrincipal;
    
    
    private String diNumero;
    
    
    private String diCalleSecundaria;
    
    
    private String diTipo;
    
    
    private String diReferencia;
    
    private Integer diProvincia;
    
    private Integer diParroquia;
    
    
    private String diDescripcion;
    
    
    private CiuCiudadano diCiudadano;

    /**
     *
     */
    public CiuDireccion() {
    }

    /**
     *
     * @param diSecuencia
     */
    public CiuDireccion(Integer diSecuencia) {
        this.diSecuencia = diSecuencia;
    }

    /**
     *
     * @return
     */
    public Integer getDiSecuencia() {
        return diSecuencia;
    }

    /**
     *
     * @param diSecuencia
     */
    public void setDiSecuencia(Integer diSecuencia) {
        this.diSecuencia = diSecuencia;
    }

    /**
     *
     * @return
     */
    public String getDiCiudad() {
        return diCiudad;
    }

    /**
     *
     * @param diCiudad
     */
    public void setDiCiudad(String diCiudad) {
        this.diCiudad = diCiudad;
    }

    /**
     *
     * @return
     */
    public String getDiCallePrincipal() {
        return diCallePrincipal;
    }

    /**
     *
     * @param diCallePrincipal
     */
    public void setDiCallePrincipal(String diCallePrincipal) {
        this.diCallePrincipal = diCallePrincipal;
    }

    /**
     *
     * @return
     */
    public String getDiNumero() {
        return diNumero;
    }

    /**
     *
     * @param diNumero
     */
    public void setDiNumero(String diNumero) {
        this.diNumero = diNumero;
    }

    /**
     *
     * @return
     */
    public String getDiCalleSecundaria() {
        return diCalleSecundaria;
    }

    /**
     *
     * @param diCalleSecundaria
     */
    public void setDiCalleSecundaria(String diCalleSecundaria) {
        this.diCalleSecundaria = diCalleSecundaria;
    }

    /**
     *
     * @return
     */
    public String getDiTipo() {
        return diTipo;
    }

    /**
     *
     * @param diTipo
     */
    public void setDiTipo(String diTipo) {
        this.diTipo = diTipo;
    }

    /**
     *
     * @return
     */
    public String getDiReferencia() {
        return diReferencia;
    }

    /**
     *
     * @param diReferencia
     */
    public void setDiReferencia(String diReferencia) {
        this.diReferencia = diReferencia;
    }

    /**
     *
     * @return
     */
    public Integer getDiProvincia() {
        return diProvincia;
    }

    /**
     *
     * @param diProvincia
     */
    public void setDiProvincia(Integer diProvincia) {
        this.diProvincia = diProvincia;
    }

    /**
     *
     * @return
     */
    public Integer getDiParroquia() {
        return diParroquia;
    }

    /**
     *
     * @param diParroquia
     */
    public void setDiParroquia(Integer diParroquia) {
        this.diParroquia = diParroquia;
    }

    /**
     *
     * @return
     */
    public String getDiDescripcion() {
        return diDescripcion;
    }

    /**
     *
     * @param diDescripcion
     */
    public void setDiDescripcion(String diDescripcion) {
        this.diDescripcion = diDescripcion;
    }

    /**
     *
     * @return
     */
    public CiuCiudadano getDiCiudadano() {
        return diCiudadano;
    }

    /**
     *
     * @param diCiudadano
     */
    public void setDiCiudadano(CiuCiudadano diCiudadano) {
        this.diCiudadano = diCiudadano;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (diSecuencia != null ? diSecuencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CiuDireccion)) {
            return false;
        }
        CiuDireccion other = (CiuDireccion) object;
        if ((this.diSecuencia == null && other.diSecuencia != null) || (this.diSecuencia != null && !this.diSecuencia.equals(other.diSecuencia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CiuDireccion[ diSecuencia=" + diSecuencia + " ]";
    }

}
