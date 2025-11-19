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
 * @author Origami Integrales
 */



public class DisparadorTramites implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    
    
    private String descripcion;
    
    
    
    
    private String archivoBpm;
    
    private Boolean estado;
    
    
    private Date fecCre;
    
    private String carpeta;

    /**
     *
     */
    public DisparadorTramites() {
    }

    /**
     * @param id
     */
    public DisparadorTramites(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param descripcion
     * @param archivoBpm
     */
    public DisparadorTramites(Long id, String descripcion, String archivoBpm) {
        this.id = id;
        this.descripcion = descripcion;
        this.archivoBpm = archivoBpm;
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
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return
     */
    public String getArchivoBpm() {
        return archivoBpm;
    }

    /**
     * @param archivoBpm
     */
    public void setArchivoBpm(String archivoBpm) {
        this.archivoBpm = archivoBpm;
    }

    /**
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     * @return
     */
    public String getCarpeta() {
        return carpeta;
    }

    /**
     * @param carpeta
     */
    public void setCarpeta(String carpeta) {
        this.carpeta = carpeta;
    }

    /**
     * @return
     */

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DisparadorTramites)) {
            return false;
        }
        DisparadorTramites other = (DisparadorTramites) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "DisparadorTramites[ id=" + id + " ]";
    }

}
