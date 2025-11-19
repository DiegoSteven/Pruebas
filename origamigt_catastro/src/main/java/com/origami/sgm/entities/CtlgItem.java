/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author AngelNavarro
 */
@Report(description = "Catalogo", isCatatalog = true)



public class CtlgItem implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;


    
    
    
    
    @Expose
    private Long id;
    
    private BigInteger referencia;
    
    @Expose
    private BigInteger padre;
    @ReportField(description = "Descripcion")
    
    
    
    @Expose(serialize = true, deserialize = true)
    private String valor;
    
    
    
    
    @Expose
    private String codename;
    @ReportField(description = "Factor")
    
    private BigDecimal factor;
    
    private BigDecimal rangoDesde;
    
    private BigDecimal rangoHasta;
    @ReportField(description = "Orden")
    
    @Expose
    private Integer orden;
    
    @Expose
    private BigInteger hijo;
    
    private Boolean isDefault = false;
    
    
    private CtlgCatalogo catalogo;

    /**
     *
     */
    public CtlgItem() {
    }

    /**
     * @param id
     */
    public CtlgItem(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param valor
     * @param codename
     */
    public CtlgItem(Long id, String valor, String codename) {
        this.id = id;
        this.valor = valor;
        this.codename = codename;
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
    public String getValor() {
        return valor;
    }

    /**
     * @param valor
     */
    public void setValor(String valor) {
        this.valor = valor;
    }

    /**
     * @return
     */
    public String getCodename() {
        return codename;
    }

    /**
     * @param codename
     */
    public void setCodename(String codename) {
        this.codename = codename;
    }

    /**
     * @return
     */
    public CtlgCatalogo getCatalogo() {
        return catalogo;
    }

    /**
     * @param catalogo
     */
    public void setCatalogo(CtlgCatalogo catalogo) {
        this.catalogo = catalogo;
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
        if (!(object instanceof CtlgItem)) {
            return false;
        }
        CtlgItem other = (CtlgItem) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return orden != null ? orden.toString() : "";
    }

    /**
     * @return
     */
    public BigInteger getReferencia() {
        return referencia;
    }

    /**
     * @param referencia
     */
    public void setReferencia(BigInteger referencia) {
        this.referencia = referencia;
    }

    /**
     * @return
     */
    public BigInteger getPadre() {
        return padre;
    }

    /**
     * @param padre
     */
    public void setPadre(BigInteger padre) {
        this.padre = padre;
    }

    /**
     * @return
     */
    public BigDecimal getFactor() {
        return factor;
    }

    /**
     * @param factor
     */
    public void setFactor(BigDecimal factor) {
        this.factor = factor;
    }

    /**
     * @return
     */
    public Integer getOrden() {
        return orden;
    }

    /**
     * @param orden
     */
    public void setOrden(Integer orden) {
        this.orden = orden;
    }

    /**
     * @return
     */
    public BigDecimal getRangoDesde() {
        return rangoDesde;
    }

    /**
     * @param rangoDesde
     */
    public void setRangoDesde(BigDecimal rangoDesde) {
        this.rangoDesde = rangoDesde;
    }

    /**
     * @return
     */
    public BigDecimal getRangoHasta() {
        return rangoHasta;
    }

    /**
     * @param rangoHasta
     */
    public void setRangoHasta(BigDecimal rangoHasta) {
        this.rangoHasta = rangoHasta;
    }

    /**
     * @return
     */
    public BigInteger getHijo() {
        return hijo;
    }

    /**
     * @param hijo
     */
    public void setHijo(BigInteger hijo) {
        this.hijo = hijo;
    }

    /**
     * @return
     */
    public Boolean getIsDefault() {
        return isDefault;
    }

    /**
     * @param isDefault
     */
    public void setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }


}
