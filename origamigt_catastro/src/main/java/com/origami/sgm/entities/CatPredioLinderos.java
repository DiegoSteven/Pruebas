/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.catastro.extras.entities.CatPredioLinderosExtras;
import com.origami.enums.FieldType;

import java.io.Serializable;

/**
 * @author Angel Navarro
 */
@Report(description = "Colindantes")




public class CatPredioLinderos implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    @Expose
    private Long id;
    
    
    
    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredio predio;
    
    
    @Expose
    @ReportField(description = "Orientación", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem orientacion;
    
    
    @Expose
    @ReportField(description = "Con")
    private String colindante;
    
    
    @Expose
    private String estado;
    
    
    @ReportField(description = "Con (Predio colindante)", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredio predioColindante;

    /**
     *
     */
    
    @Expose
    protected CatPredioLinderosExtras predioLinderosExtras;

    /**
     *
     */
    public CatPredioLinderos() {
    }

    /**
     * @param id
     */
    public CatPredioLinderos(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param predio
     */
    public CatPredioLinderos(Long id, CatPredio predio) {
        this.id = id;
        this.predio = predio;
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
    public String getColindante() {
        return colindante;
    }

    /**
     * @param colindante
     */
    public void setColindante(String colindante) {
        this.colindante = colindante;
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
    public CatPredio getPredioColindante() {
        return predioColindante;
    }

    /**
     * @param predioColindante
     */
    public void setPredioColindante(CatPredio predioColindante) {
        this.predioColindante = predioColindante;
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
    public CtlgItem getOrientacion() {
        return orientacion;
    }

    /**
     * @param orientacion
     */
    public void setOrientacion(CtlgItem orientacion) {
        this.orientacion = orientacion;
    }

    /**
     * @return
     */
    public CatPredioLinderosExtras getPredioLinderosExtras() {
        if (predioLinderosExtras == null) {
            predioLinderosExtras = new CatPredioLinderosExtras();
        }
        return predioLinderosExtras;
    }

    /**
     * @param predioLinderosExtras
     */
    public void setPredioLinderosExtras(CatPredioLinderosExtras predioLinderosExtras) {
        this.predioLinderosExtras = predioLinderosExtras;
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
        if (!(object instanceof CatPredioLinderos)) {
            return false;
        }
        CatPredioLinderos other = (CatPredioLinderos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatPredioLinderos[ id=" + id + " ]";
    }

}
