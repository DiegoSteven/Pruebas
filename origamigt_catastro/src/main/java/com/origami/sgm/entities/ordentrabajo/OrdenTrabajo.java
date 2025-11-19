/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.ordentrabajo;

import com.google.gson.annotations.Expose;
import com.origami.sgm.database.SchemasConfig;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatCiudadela;
import com.origami.sgm.entities.CatParroquia;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */



public class OrdenTrabajo implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    @Expose
    private Long id;
    
    
    
    @Expose
    private Long numOrden;
    
    
    @Expose
    private Date fecIni;
    
    
    @Expose
    private Date fecFin;
    
    @Expose
    private String sector;
    
    @Expose
    private String zona;
    
    @Expose
    private String mz;
    
    private String cdla;
    
    @Expose
    private String solar;
    
    private String mzdiv;
    
    
    @Expose
    private String estadoOt;
    
    @Expose
    private String observaciones;
    
    
    @Expose
    private String usrCre;
    
    
    @Expose
    private Date fecCre;
    
    
    private String usrAct;
    
    
    @Expose
    private Date fecAct;
    
    @Expose
    private Boolean estado;
    
    
    @Expose
    private AclUser responsable;
    
    
    @Expose
    private AclUser responsableAux;
    
    
    @Expose
    private AclUser supervisor;
    
    
    private CatCiudadela urbanizacion;
    
    
    @Expose
    private CatParroquia parroquia;
    
    @Expose
    private Collection<OrdenDet> ordenDetCollection;
    
    @Expose
    private String numTramite;
    
    @Expose
    private String observacion;
    
    @Expose
    private String actividades;
    
    
    @Expose
    private Date horaSalida;
    
    
    @Expose
    private Date horaRegreso;
    
    
    @Expose
    private Date fechaAutorizacion;
    /**
     *
     */
    public OrdenTrabajo() {
    }

    /**
     *
     * @param id
     */
    public OrdenTrabajo(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param numOrden
     */
    public OrdenTrabajo(Long id, Long numOrden) {
        this.id = id;
        this.numOrden = numOrden;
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
    public Long getNumOrden() {
        return numOrden;
    }

    /**
     *
     * @param numOrden
     */
    public void setNumOrden(Long numOrden) {
        this.numOrden = numOrden;
    }

    /**
     *
     * @return
     */
    public Date getFecIni() {
        return fecIni;
    }

    /**
     *
     * @param fecIni
     */
    public void setFecIni(Date fecIni) {
        this.fecIni = fecIni;
    }

    /**
     *
     * @return
     */
    public Date getFecFin() {
        return fecFin;
    }

    /**
     *
     * @param fecFin
     */
    public void setFecFin(Date fecFin) {
        this.fecFin = fecFin;
    }

    /**
     *
     * @return
     */
    public String getSector() {
        return sector;
    }

    /**
     *
     * @param sector
     */
    public void setSector(String sector) {
        this.sector = sector;
    }

    /**
     *
     * @return
     */
    public String getZona() {
        return zona;
    }

    /**
     *
     * @param zona
     */
    public void setZona(String zona) {
        this.zona = zona;
    }

    /**
     *
     * @return
     */
    public String getMz() {
        return mz;
    }

    /**
     *
     * @param mz
     */
    public void setMz(String mz) {
        this.mz = mz;
    }

    /**
     *
     * @return
     */
    public String getCdla() {
        return cdla;
    }

    /**
     *
     * @param cdla
     */
    public void setCdla(String cdla) {
        this.cdla = cdla;
    }

    /**
     *
     * @return
     */
    public String getSolar() {
        return solar;
    }

    /**
     *
     * @return
     */
    public String getMzdiv() {
        return mzdiv;
    }

    /**
     *
     * @param mzdiv
     */
    public void setMzdiv(String mzdiv) {
        this.mzdiv = mzdiv;
    }

    /**
     *
     * @return
     */
    public CatParroquia getParroquia() {
        return parroquia;
    }

    /**
     *
     * @param parroquia
     */
    public void setParroquia(CatParroquia parroquia) {
        this.parroquia = parroquia;
    }

    /**
     *
     * @param solar
     */
    public void setSolar(String solar) {
        this.solar = solar;
    }

    /**
     *
     * @return
     */
    public String getEstadoOt() {
        return estadoOt;
    }

    /**
     *
     * @param estadoOt
     */
    public void setEstadoOt(String estadoOt) {
        this.estadoOt = estadoOt;
    }

    /**
     *
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     *
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     *
     * @return
     */
    public String getUsrCre() {
        return usrCre;
    }

    /**
     *
     * @param usrCre
     */
    public void setUsrCre(String usrCre) {
        this.usrCre = usrCre;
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
    public String getUsrAct() {
        return usrAct;
    }

    /**
     *
     * @param usrAct
     */
    public void setUsrAct(String usrAct) {
        this.usrAct = usrAct;
    }

    /**
     *
     * @return
     */
    public Date getFecAct() {
        return fecAct;
    }

    /**
     *
     * @param fecAct
     */
    public void setFecAct(Date fecAct) {
        this.fecAct = fecAct;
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
    public AclUser getSupervisor() {
        return supervisor;
    }

    /**
     *
     * @param supervisor
     */
    public void setSupervisor(AclUser supervisor) {
        this.supervisor = supervisor;
    }

    /**
     *
     * @return
     */
    public CatCiudadela getUrbanizacion() {
        return urbanizacion;
    }

    /**
     *
     * @param urbanizacion
     */
    public void setUrbanizacion(CatCiudadela urbanizacion) {
        this.urbanizacion = urbanizacion;
    }

    /**
     *
     * @return
     */
    
    public Collection<OrdenDet> getOrdenDetCollection() {
        return ordenDetCollection;
    }

    /**
     *
     * @param ordenDetCollection
     */
    public void setOrdenDetCollection(Collection<OrdenDet> ordenDetCollection) {
        this.ordenDetCollection = ordenDetCollection;
    }

    public AclUser getResponsableAux() {
        return responsableAux;
    }

    public void setResponsableAux(AclUser responsableAux) {
        this.responsableAux = responsableAux;
    }

    public String getNumTramite() {
        return numTramite;
    }

    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getActividades() {
        return actividades;
    }

    public void setActividades(String actividades) {
        this.actividades = actividades;
    }

    public Date getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(Date horaSalida) {
        this.horaSalida = horaSalida;
    }

    public Date getHoraRegreso() {
        return horaRegreso;
    }

    public void setHoraRegreso(Date horaRegreso) {
        this.horaRegreso = horaRegreso;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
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
        if (!(object instanceof OrdenTrabajo)) {
            return false;
        }
        OrdenTrabajo other = (OrdenTrabajo) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.origami.censocat.entity.flow.OrdenTrabajo[ id=" + id + " ]";
    }

}
