/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author dfcalderio
 */


public class CatEscrituraPropietario implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    @Expose
    private Long id;
    
    
    @Expose
    private String cedula;
    
    @Expose
    private BigDecimal porcentajePosecion;
    @Expose
    
    private Boolean copropietario;
    
    
    @Expose
    private String usuario;
    @Expose
    
    
    private Date fecha;
    @Expose
    
    
    private CatEnte ente;
    @Expose
    
    
    private CatEscritura escritura;
//    @Expose
    
    
    private CatPredioPropietario propietario;
    
    
    private CtlgItem formaAdquisicion;

    @Expose
    
    private String Observaciones;

    /**
     *
     */
    public CatEscrituraPropietario() {
    }

    /**
     *
     * @param id
     */
    public CatEscrituraPropietario(Long id) {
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
    public String getCedula() {
        return cedula;
    }

    /**
     *
     * @param cedula
     */
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    /**
     *
     * @return
     */
    public BigDecimal getPorcentajePosecion() {
        return porcentajePosecion;
    }

    /**
     *
     * @param porcentajePosecion
     */
    public void setPorcentajePosecion(BigDecimal porcentajePosecion) {
        this.porcentajePosecion = porcentajePosecion;
    }

    /**
     *
     * @return
     */
    public Boolean getCopropietario() {
        return copropietario;
    }

    /**
     *
     * @param copropietario
     */
    public void setCopropietario(Boolean copropietario) {
        this.copropietario = copropietario;
    }

    /**
     *
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     *
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     *
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     *
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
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

    /**
     *
     * @return
     */
    public CatEscritura getEscritura() {
        return escritura;
    }

    /**
     *
     * @param escritura
     */
    public void setEscritura(CatEscritura escritura) {
        this.escritura = escritura;
    }

    /**
     *
     * @return
     */
    public CatPredioPropietario getPropietario() {
        return propietario;
    }

    /**
     *
     * @param propietario
     */
    public void setPropietario(CatPredioPropietario propietario) {
        this.propietario = propietario;
    }

    /**
     *
     * @return
     */
    public String getObservaciones() {
        return Observaciones;
    }

    /**
     *
     * @param Observaciones
     */
    public void setObservaciones(String Observaciones) {
        this.Observaciones = Observaciones;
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
        if (!(object instanceof CatEscrituraPropietario)) {
            return false;
        }
        CatEscrituraPropietario other = (CatEscrituraPropietario) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "" + id;
    }

    /**
     *
     * @return
     */
    public CtlgItem getFormaAdquisicion() {
        return formaAdquisicion;
    }

    /**
     *
     * @param formaAdquisicion
     */
    public void setFormaAdquisicion(CtlgItem formaAdquisicion) {
        this.formaAdquisicion = formaAdquisicion;
    }

}
