/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Origami Integrales
 */



public class CatUbicacion implements Serializable {

    private static final long serialVersionUID = 1L;


    


    private Long id;
    

    private String nombre;

    private Boolean estado;

    

    
    private Date fechaIngreso;

    
    private Date fechaModificacion;
    
    
    private AclUser usuarioModificacion;
    
    
    private AclUser usuarioIngreso;

    

    private Short parroquia;

    

    private Short zona;

    

    private Short sector;

    private Short solar;

    

    private Short mz;

    /**
     *
     */
    public CatUbicacion() {
    }

    /**
     *
     * @param id
     */
    public CatUbicacion(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param fechaIngreso
     */
    public CatUbicacion(Long id, Date fechaIngreso) {
        this.id = id;
        this.fechaIngreso = fechaIngreso;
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
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     *
     * @param fechaIngreso
     */
    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     *
     * @return
     */
    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    /**
     *
     * @param fechaModificacion
     */
    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    /**
     *
     * @return
     */
    public AclUser getUsuarioModificacion() {
        return usuarioModificacion;
    }

    /**
     *
     * @param usuarioModificacion
     */
    public void setUsuarioModificacion(AclUser usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    /**
     *
     * @return
     */
    public AclUser getUsuarioIngreso() {
        return usuarioIngreso;
    }

    /**
     *
     * @param usuarioIngreso
     */
    public void setUsuarioIngreso(AclUser usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    /**
     *
     * @return
     */
    public Short getParroquia() {
        return parroquia;
    }

    /**
     *
     * @param parroquia
     */
    public void setParroquia(Short parroquia) {
        this.parroquia = parroquia;
    }

    /**
     *
     * @return
     */
    public Short getZona() {
        return zona;
    }

    /**
     *
     * @param zona
     */
    public void setZona(Short zona) {
        this.zona = zona;
    }

    /**
     *
     * @return
     */
    public Short getSector() {
        return sector;
    }

    /**
     *
     * @param sector
     */
    public void setSector(Short sector) {
        this.sector = sector;
    }

    /**
     *
     * @return
     */
    public Short getSolar() {
        return solar;
    }

    /**
     *
     * @param solar
     */
    public void setSolar(Short solar) {
        this.solar = solar;
    }

    /**
     *
     * @return
     */
    public Short getMz() {
        return mz;
    }

    /**
     *
     * @param mz
     */
    public void setMz(Short mz) {
        this.mz = mz;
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
        if (!(object instanceof CatUbicacion)) {
            return false;
        }
        CatUbicacion other = (CatUbicacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatUbicacion[ id=" + id + " ]";
    }

}
