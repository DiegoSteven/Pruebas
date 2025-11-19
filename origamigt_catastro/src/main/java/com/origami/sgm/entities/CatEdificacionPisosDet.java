/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Ing. Carlos Loor
 */
@Report(description = "Niveles del bloque")



public class CatEdificacionPisosDet implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    @Expose
    
    private Long id;
    
    
    
    @Expose
    private int piso;
    @ReportField(description = "Area")
    
    @Expose
    private BigDecimal area = BigDecimal.ZERO;
    
    @Expose
    private Integer anio;
    
    @Expose
    private Boolean estructura;
    
    @Expose
    private Boolean acabados;
    
    
    @Expose
    @ReportField(description = "Fecha de Creacion")
    private Date fecCre;
    
    @Expose
    @ReportField(description = "Estado", filter = "A")
    private String estado;
    
    
    @ReportField(description = "Edificacion", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredioEdificacion edificacion;
    @ReportField(description = "Nivel", type = FieldType.COLLECTION_ONE_TO_ONE)
    
    
    @Expose
    private CtlgItem nivel;
    
    private Boolean existeDbGrafica = Boolean.TRUE;

    /**
     *
     */
    public CatEdificacionPisosDet() {
    }

    /**
     * @param id
     */
    public CatEdificacionPisosDet(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param piso
     */
    public CatEdificacionPisosDet(Long id, int piso) {
        this.id = id;
        this.piso = piso;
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
    public int getPiso() {
        return piso;
    }

    /**
     * @param piso
     */
    public void setPiso(int piso) {
        this.piso = piso;
    }

    /**
     * @return
     */
    public BigDecimal getArea() {
        return area;
    }

    /**
     * @param area
     */
    public void setArea(BigDecimal area) {
        this.area = area;
    }

    /**
     * @return
     */
    public Integer getAnio() {
        return anio;
    }

    /**
     * @param anio
     */
    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    /**
     * @return
     */
    public Boolean getEstructura() {
        return estructura;
    }

    /**
     * @param estructura
     */
    public void setEstructura(Boolean estructura) {
        this.estructura = estructura;
    }

    /**
     * @return
     */
    public Boolean getAcabados() {
        return acabados;
    }

    /**
     * @param acabados
     */
    public void setAcabados(Boolean acabados) {
        this.acabados = acabados;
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
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public CatPredioEdificacion getEdificacion() {
        return edificacion;
    }

    /**
     * @param edificacion
     */
    public void setEdificacion(CatPredioEdificacion edificacion) {
        this.edificacion = edificacion;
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
        if (!(object instanceof CatEdificacionPisosDet)) {
            return false;
        }
        CatEdificacionPisosDet other = (CatEdificacionPisosDet) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatEdificacionPisosDet[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public CtlgItem getNivel() {
        return nivel;
    }

    /**
     * @param nivel
     */
    public void setNivel(CtlgItem nivel) {
        this.nivel = nivel;
    }

    /**
     * @return
     */
    public Boolean getExisteDbGrafica() {
        return existeDbGrafica;
    }

    /**
     * @param existeDbGrafica
     */
    public void setExisteDbGrafica(Boolean existeDbGrafica) {
        this.existeDbGrafica = existeDbGrafica;
    }

}
