/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Angel Navarro
 */

public class CatPredioEdificacionExtras implements Serializable {

    
    @Expose
    private BigDecimal alicuotaConst;
    
    @Expose
    private BigDecimal areaDeclaconst;
    
    @Expose
    private BigDecimal areaAumentoconst;
    
    @Expose
    private BigDecimal areaTotalconst;
    
    @Expose
    private BigDecimal alicuotaTerreno;
    
    @Expose
    private BigDecimal areaTotalalic;
    
    @Expose
    private BigDecimal valorM2;
    
    @Expose
    
    private Date fecha = new Date();
    @ReportField(description = "Avaluo")
    
    @Expose
    private BigDecimal avaluo;

    /**
     *
     * @return
     */
    public BigDecimal getAlicuotaConst() {
        return alicuotaConst;
    }

    /**
     *
     * @param alicuotaConst
     */
    public void setAlicuotaConst(BigDecimal alicuotaConst) {
        this.alicuotaConst = alicuotaConst;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaDeclaconst() {
        return areaDeclaconst;
    }

    /**
     *
     * @param areaDeclaconst
     */
    public void setAreaDeclaconst(BigDecimal areaDeclaconst) {
        this.areaDeclaconst = areaDeclaconst;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaAumentoconst() {
        return areaAumentoconst;
    }

    /**
     *
     * @param areaAumentoconst
     */
    public void setAreaAumentoconst(BigDecimal areaAumentoconst) {
        this.areaAumentoconst = areaAumentoconst;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaTotalconst() {
        return areaTotalconst;
    }

    /**
     *
     * @param areaTotalconst
     */
    public void setAreaTotalconst(BigDecimal areaTotalconst) {
        this.areaTotalconst = areaTotalconst;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAlicuotaTerreno() {
        return alicuotaTerreno;
    }

    /**
     *
     * @param alicuotaTerreno
     */
    public void setAlicuotaTerreno(BigDecimal alicuotaTerreno) {
        this.alicuotaTerreno = alicuotaTerreno;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaTotalalic() {
        return areaTotalalic;
    }

    /**
     *
     * @param areaTotalalic
     */
    public void setAreaTotalalic(BigDecimal areaTotalalic) {
        this.areaTotalalic = areaTotalalic;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorM2() {
        return valorM2;
    }

    /**
     *
     * @param valorM2
     */
    public void setValorM2(BigDecimal valorM2) {
        this.valorM2 = valorM2;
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
    public BigDecimal getAvaluo() {
        return avaluo;
    }

    /**
     *
     * @param avaluo
     */
    public void setAvaluo(BigDecimal avaluo) {
        this.avaluo = avaluo;
    }

}
