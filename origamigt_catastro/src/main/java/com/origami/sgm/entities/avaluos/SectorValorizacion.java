/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.avaluos;

import com.google.gson.annotations.Expose;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author AngelNavarro
 */



public class SectorValorizacion implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;
    
    
    
    
    
    @Expose
    private Long id;
    
    @Expose
    private String uso;
    
    @Expose
    private Integer servicios;
    
    
    @Expose
    private String detalle;
    
    @Expose
    private BigDecimal valorM2;
    
    @Expose
    private BigDecimal facAct;
    
    
    private Date fecCre;
    
    
    private Date fecAct;
    
    
    private String usrCre;
    
    
    private String usrAct;
    
    private Boolean estado;
    
    @Expose
    private BigInteger sector;
    
    @Expose
    private Boolean cobroBomberos;

    /**
     *
     */
    public SectorValorizacion() {
    }

    /**
     * @param id
     */
    public SectorValorizacion(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param sector
     */
    public SectorValorizacion(Long id, BigInteger sector) {
        this.id = id;
        this.sector = sector;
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
    public String getDetalle() {
        return detalle;
    }

    /**
     * @param detalle
     */
    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    /**
     * @return
     */
    public BigDecimal getValorM2() {
        return valorM2;
    }

    /**
     * @param valorM2
     */
    public void setValorM2(BigDecimal valorM2) {
        this.valorM2 = valorM2;
    }

    /**
     * @return
     */
    public BigDecimal getFacAct() {
        return facAct;
    }

    /**
     * @param facAct
     */
    public void setFacAct(BigDecimal facAct) {
        this.facAct = facAct;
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
    public Date getFecAct() {
        return fecAct;
    }

    /**
     * @param fecAct
     */
    public void setFecAct(Date fecAct) {
        this.fecAct = fecAct;
    }

    /**
     * @return
     */
    public String getUsrCre() {
        return usrCre;
    }

    /**
     * @param usrCre
     */
    public void setUsrCre(String usrCre) {
        this.usrCre = usrCre;
    }

    /**
     * @return
     */
    public String getUsrAct() {
        return usrAct;
    }

    /**
     * @param usrAct
     */
    public void setUsrAct(String usrAct) {
        this.usrAct = usrAct;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SectorValorizacion)) {
            return false;
        }
        SectorValorizacion other = (SectorValorizacion) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "avaluos.SectorValorizacion[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public BigInteger getSector() {
        return sector;
    }

    /**
     * @param sector
     */
    public void setSector(BigInteger sector) {
        this.sector = sector;
    }

    /**
     * @return
     */
    public String getUso() {
        return uso;
    }

    /**
     * @param uso
     */
    public void setUso(String uso) {
        this.uso = uso;
    }

    /**
     * @return
     */
    public Integer getServicios() {
        return servicios;
    }

    /**
     * @param servicios
     */
    public void setServicios(Integer servicios) {
        this.servicios = servicios;
    }

    /**
     * @return
     */
    public Boolean getCobroBomberos() {
        return cobroBomberos;
    }

    /**
     * @param cobroBomberos
     */
    public void setCobroBomberos(Boolean cobroBomberos) {
        this.cobroBomberos = cobroBomberos;
    }

}
