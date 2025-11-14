/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Angel Navarro
 */
@Embeddable
public class CatPredioEdificacionExtras implements Serializable {

    @Column(name = "alicuota_const", precision = 19, scale = 2)
    @Expose
    private BigDecimal alicuotaConst;
    @Column(name = "area_declaconst", precision = 19, scale = 2)
    @Expose
    private BigDecimal areaDeclaconst;
    @Column(name = "area_aumentoconst", precision = 19, scale = 2)
    @Expose
    private BigDecimal areaAumentoconst;
    @Column(name = "area_totalconst", precision = 19, scale = 2)
    @Expose
    private BigDecimal areaTotalconst;
    @Column(name = "alicuota_terreno", precision = 19, scale = 2)
    @Expose
    private BigDecimal alicuotaTerreno;
    @Column(name = "area_totalalic", precision = 19, scale = 2)
    @Expose
    private BigDecimal areaTotalalic;
    @Column(name = "valor_m2", precision = 19, scale = 2)
    @Expose
    private BigDecimal valorM2;
    @Column(name = "fecha")
    @Expose
    @Temporal(jakarta.persistence.TemporalType.TIMESTAMP)
    private Date fecha = new Date();
    @ReportField(description = "Avaluo")
    @Column(name = "avaluo", precision = 19, scale = 2)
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
