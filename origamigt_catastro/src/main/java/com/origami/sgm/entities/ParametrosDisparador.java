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



public class ParametrosDisparador implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    
    
    private String interfaz;
    
    
    
    
    private String varInterfaz;
    
    
    
    
    private String varResp;
    
    private Boolean estado;
    
    
    private Date fecCre;

    
    
    private GeTipoTramite tipoTramite;

    
    
    private AclUser responsable;
    
    private Boolean incial;

    /**
     *
     */
    public ParametrosDisparador() {
    }

    /**
     *
     * @param id
     */
    public ParametrosDisparador(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param interfaz
     * @param varInterfaz
     * @param varResp
     */
    public ParametrosDisparador(Long id, String interfaz, String varInterfaz, String varResp) {
        this.id = id;
        this.interfaz = interfaz;
        this.varInterfaz = varInterfaz;
        this.varResp = varResp;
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
    public String getInterfaz() {
        return interfaz;
    }

    /**
     *
     * @param interfaz
     */
    public void setInterfaz(String interfaz) {
        this.interfaz = interfaz;
    }

    /**
     *
     * @return
     */
    public String getVarInterfaz() {
        return varInterfaz;
    }

    /**
     *
     * @param varInterfaz
     */
    public void setVarInterfaz(String varInterfaz) {
        this.varInterfaz = varInterfaz;
    }

    /**
     *
     * @return
     */
    public String getVarResp() {
        return varResp;
    }

    /**
     *
     * @param varResp
     */
    public void setVarResp(String varResp) {
        this.varResp = varResp;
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
    public Date getFecCre() {
        return fecCre;
    }

    /**
     *
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    /**
     *
     * @return
     */
    public GeTipoTramite getTipoTramite() {
        return tipoTramite;
    }

    /**
     *
     * @param tipoTramite
     */
    public void setTipoTramite(GeTipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
    }

    /**
     *
     * @return
     */
    public AclUser getResponsable() {
        return responsable;
    }

    /**
     *
     * @param responsable
     */
    public void setResponsable(AclUser responsable) {
        this.responsable = responsable;
    }

    /**
     *
     * @return
     */
    public Boolean getIncial() {
        return incial;
    }

    /**
     *
     * @param incial
     */
    public void setIncial(Boolean incial) {
        this.incial = incial;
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
        if (!(object instanceof ParametrosDisparador)) {
            return false;
        }
        ParametrosDisparador other = (ParametrosDisparador) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "ParametrosDisparador[ id=" + id + " ]";
    }

}
