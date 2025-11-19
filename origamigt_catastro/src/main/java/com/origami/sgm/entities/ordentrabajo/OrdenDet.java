/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.ordentrabajo;

import com.google.gson.annotations.Expose;
import com.origami.sgm.database.SchemasConfig;
import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.CatPredio;
import jakarta.persistence.SequenceGenerator;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */



public class OrdenDet implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    @Expose
    private Long id;
    
    
    @Expose
    private Date fecha;
    
    @Expose
    private String observaciones;
    
    
    @Expose
    private String estadoDet;
    
    
    @Expose
    private Date fecCre;
    
    
    private String usrAct;
    
    
    private Date fecAct;
    
    private Boolean estado;
    
    private Boolean nuevo;
    
    @Expose
    private long numPredio;
    
    
    @Expose
    private String datoRef;
    
    @Expose
    private String datoAct;
    
    private String datoFin;
    
    
    private CatPredio predio;
    
    
    private OrdenTrabajo orden;
    
    @Expose
    private String uuid;
    
    private Boolean problemas;
    
    private String tipoPredio;
    
    
    private CatEnte informante;

    /**
     *
     */
    public OrdenDet() {
    }

    /**
     *
     * @param id
     */
    public OrdenDet(Long id) {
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
    public CatPredio getPredio() {
        return predio;
    }

    /**
     *
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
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
    public String getEstadoDet() {
        return estadoDet;
    }

    /**
     *
     * @param estadoDet
     */
    public void setEstadoDet(String estadoDet) {
        this.estadoDet = estadoDet;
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
    public OrdenTrabajo getOrden() {
        return orden;
    }

    /**
     *
     * @param orden
     */
    public void setOrden(OrdenTrabajo orden) {
        this.orden = orden;
    }

    /**
     *
     * @return
     */
    public long getNumPredio() {
        return numPredio;
    }

    /**
     *
     * @param numPredio
     */
    public void setNumPredio(long numPredio) {
        this.numPredio = numPredio;
    }

    /**
     *
     * @return
     */
    public String getDatoRef() {
        return datoRef;
    }

    /**
     *
     * @param datoRef
     */
    public void setDatoRef(String datoRef) {
        this.datoRef = datoRef;
    }

    /**
     *
     * @return
     */
    public String getDatoAct() {
        return datoAct;
    }

    /**
     *
     * @param datoAct
     */
    public void setDatoAct(String datoAct) {
        this.datoAct = datoAct;
    }

    /**
     *
     * @return
     */
    public String getDatoFin() {
        return datoFin;
    }

    /**
     *
     * @param datoFin
     */
    public void setDatoFin(String datoFin) {
        this.datoFin = datoFin;
    }

    /**
     *
     * @return
     */
    public Boolean getNuevo() {
        return nuevo;
    }

    /**
     *
     * @param nuevo
     */
    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    /**
     *
     * @return
     */
    public String getUuid() {
        return uuid;
    }

    /**
     *
     * @param uuid
     */
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     *
     * @return
     */
    public Boolean getProblemas() {
        return problemas;
    }

    /**
     *
     * @param problemas
     */
    public void setProblemas(Boolean problemas) {
        this.problemas = problemas;
    }

    /**
     *
     * @return
     */
    public String getTipoPredio() {
        return tipoPredio;
    }

    /**
     *
     * @param tipoPredio
     */
    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    /**
     *
     * @return
     */
    public CatEnte getInformante() {
        return informante;
    }

    /**
     *
     * @param informante
     */
    public void setInformante(CatEnte informante) {
        this.informante = informante;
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
        if (!(object instanceof OrdenDet)) {
            return false;
        }
        OrdenDet other = (OrdenDet) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "" + id + "";
    }

}
