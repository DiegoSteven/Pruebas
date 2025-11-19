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
 * @author AngelNavarro
 */
@Report(description = "Clasificación del suelo rural")



public class CatPredioClasificRural implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    @Expose
    private Long id;
    
    
    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredio predio;
    
    
    @Expose
    @ReportField(description = "Sector Homogéneo", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem sectorHomogeneo;
    
    
    @Expose
    @ReportField(description = "Calidad del Suelo", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem calidadSuelo;
    
    
    @Expose
    @ReportField(description = "Uso del Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem usoPredio;
    
    @Expose
    @ReportField(description = "Superficie")
    private BigDecimal superficie;
    
    @Expose
    @ReportField(description = "Valor del Terreno")
    private BigDecimal valorTerreno;
    
    @Expose
    @ReportField(description = "Valor Unitario por Hectarea")
    private BigDecimal valorUnitarioHectareaTerreno;

    
    @Expose
    @ReportField(description = "Observaciones Eliminacion")
    private String observaciones;
    
    
    @Expose
    private String modificado;
    
    
    @Expose
    @ReportField(description = "Estado", filter = "A")
    private String estado = "A";
    
    @Expose
    @ReportField(description = "Usuario Ingreso")
    private String usuario;
    
    
    private Date fecha;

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
    public String getModificado() {
        return modificado;
    }

    /**
     * @param modificado
     */
    public void setModificado(String modificado) {
        this.modificado = modificado;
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
    public String getUsuario() {
        return usuario;
    }

    /**
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public BigDecimal getSuperficie() {
        return superficie;
    }

    /**
     * @param superficie
     */
    public void setSuperficie(BigDecimal superficie) {
        this.superficie = superficie;
    }

    /**
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     * @return
     */
    public CtlgItem getSectorHomogeneo() {
        return sectorHomogeneo;
    }

    /**
     * @param sectorHomogeneo
     */
    public void setSectorHomogeneo(CtlgItem sectorHomogeneo) {
        this.sectorHomogeneo = sectorHomogeneo;
    }

    /**
     * @return
     */
    public CtlgItem getCalidadSuelo() {
        return calidadSuelo;
    }

    /**
     * @param calidadSuelo
     */
    public void setCalidadSuelo(CtlgItem calidadSuelo) {
        this.calidadSuelo = calidadSuelo;
    }

    /**
     * @return
     */
    public CtlgItem getUsoPredio() {
        return usoPredio;
    }

    /**
     * @param usoPredio
     */
    public void setUsoPredio(CtlgItem usoPredio) {
        this.usoPredio = usoPredio;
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
        if (!(object instanceof CatPredioClasificRural)) {
            return false;
        }
        CatPredioClasificRural other = (CatPredioClasificRural) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatPredioClasificRural[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public BigDecimal getValorTerreno() {
        return valorTerreno;
    }

    /**
     * @param valorTerreno
     */
    public void setValorTerreno(BigDecimal valorTerreno) {
        this.valorTerreno = valorTerreno;
    }

    /**
     * @return
     */
    public BigDecimal getValorUnitarioHectareaTerreno() {
        return valorUnitarioHectareaTerreno;
    }

    /**
     * @param valorUnitarioHectareaTerreno
     */
    public void setValorUnitarioHectareaTerreno(BigDecimal valorUnitarioHectareaTerreno) {
        this.valorUnitarioHectareaTerreno = valorUnitarioHectareaTerreno;
    }

}
