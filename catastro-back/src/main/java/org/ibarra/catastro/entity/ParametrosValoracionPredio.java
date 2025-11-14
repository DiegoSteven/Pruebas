/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "parametros_valoracion_predio", schema = EsquemaConfig.APP1, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"prefijo"})})

public class ParametrosValoracionPredio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "prefijo", length = 10)
    private String prefijo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "max_area_solar", precision = 10, scale = 2)
    private BigDecimal maxAreaSolar;
    @Column(name = "min_area_const", precision = 10, scale = 2)
    private BigDecimal minAreaConst;
    @Column(name = "coef_geo_max", precision = 10, scale = 2)
    private BigDecimal coefGeoMax;
    @Column(name = "coef_geo_min", precision = 10, scale = 2)
    private BigDecimal coefGeoMin;
    @Column(name = "fact_area_min", precision = 10, scale = 2)
    private BigDecimal factAreaMin;
    @Column(name = "fact_area_max", precision = 10, scale = 2)
    private BigDecimal factAreaMax;
    @Column(name = "fact_frente_min", precision = 10, scale = 2)
    private BigDecimal factFrenteMin;
    @Column(name = "fact_frente_max", precision = 10, scale = 2)
    private BigDecimal factFrenteMax;
    @Column(name = "frente_tipo_div_min", precision = 10, scale = 2)
    private BigDecimal frenteTipoDivMin;
    @Column(name = "frente_tipo_div_max", precision = 10, scale = 2)
    private BigDecimal frenteTipoDivMax;
    @Column(name = "fact_prof_min", precision = 10, scale = 2)
    private BigDecimal factProfMin;
    @Column(name = "fact_prof_max", precision = 10, scale = 2)
    private BigDecimal factProfMax;
    @Column(name = "fact_total_min", precision = 10, scale = 2)
    private BigDecimal factTotalMin;
    @Column(name = "fact_total_max", precision = 10, scale = 2)
    private BigDecimal factTotalMax;
    @Column(name = "max_val_area_cub", precision = 10, scale = 2)
    private BigDecimal maxValAreaCub;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "fec_act")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecAct;
    @Column(name = "usr_cre", length = 50)
    private String usrCre;
    @Column(name = "usr_act", length = 50)
    private String usrAct;
    @Column(name = "estado")
    private Boolean estado;

    /**
     *
     */
    public ParametrosValoracionPredio() {
    }

    /**
     * @param id
     */
    public ParametrosValoracionPredio(Long id) {
        this.id = id;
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
    public String getPrefijo() {
        return prefijo;
    }

    /**
     * @param prefijo
     */
    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

    /**
     * @return
     */
    public BigDecimal getMaxAreaSolar() {
        return maxAreaSolar;
    }

    /**
     * @param maxAreaSolar
     */
    public void setMaxAreaSolar(BigDecimal maxAreaSolar) {
        this.maxAreaSolar = maxAreaSolar;
    }

    /**
     * @return
     */
    public BigDecimal getMinAreaConst() {
        return minAreaConst;
    }

    /**
     * @param minAreaConst
     */
    public void setMinAreaConst(BigDecimal minAreaConst) {
        this.minAreaConst = minAreaConst;
    }

    /**
     * @return
     */
    public BigDecimal getCoefGeoMax() {
        return coefGeoMax;
    }

    /**
     * @param coefGeoMax
     */
    public void setCoefGeoMax(BigDecimal coefGeoMax) {
        this.coefGeoMax = coefGeoMax;
    }

    /**
     * @return
     */
    public BigDecimal getCoefGeoMin() {
        return coefGeoMin;
    }

    /**
     * @param coefGeoMin
     */
    public void setCoefGeoMin(BigDecimal coefGeoMin) {
        this.coefGeoMin = coefGeoMin;
    }

    /**
     * @return
     */
    public BigDecimal getFactAreaMin() {
        return factAreaMin;
    }

    /**
     * @param factAreaMin
     */
    public void setFactAreaMin(BigDecimal factAreaMin) {
        this.factAreaMin = factAreaMin;
    }

    /**
     * @return
     */
    public BigDecimal getFactAreaMax() {
        return factAreaMax;
    }

    /**
     * @param factAreaMax
     */
    public void setFactAreaMax(BigDecimal factAreaMax) {
        this.factAreaMax = factAreaMax;
    }

    /**
     * @return
     */
    public BigDecimal getFactFrenteMin() {
        return factFrenteMin;
    }

    /**
     * @param factFrenteMin
     */
    public void setFactFrenteMin(BigDecimal factFrenteMin) {
        this.factFrenteMin = factFrenteMin;
    }

    /**
     * @return
     */
    public BigDecimal getFactFrenteMax() {
        return factFrenteMax;
    }

    /**
     * @param factFrenteMax
     */
    public void setFactFrenteMax(BigDecimal factFrenteMax) {
        this.factFrenteMax = factFrenteMax;
    }

    /**
     * @return
     */
    public BigDecimal getFrenteTipoDivMin() {
        return frenteTipoDivMin;
    }

    /**
     * @param frenteTipoDivMin
     */
    public void setFrenteTipoDivMin(BigDecimal frenteTipoDivMin) {
        this.frenteTipoDivMin = frenteTipoDivMin;
    }

    /**
     * @return
     */
    public BigDecimal getFrenteTipoDivMax() {
        return frenteTipoDivMax;
    }

    /**
     * @param frenteTipoDivMax
     */
    public void setFrenteTipoDivMax(BigDecimal frenteTipoDivMax) {
        this.frenteTipoDivMax = frenteTipoDivMax;
    }

    /**
     * @return
     */
    public BigDecimal getFactProfMin() {
        return factProfMin;
    }

    /**
     * @param factProfMin
     */
    public void setFactProfMin(BigDecimal factProfMin) {
        this.factProfMin = factProfMin;
    }

    /**
     * @return
     */
    public BigDecimal getFactProfMax() {
        return factProfMax;
    }

    /**
     * @param factProfMax
     */
    public void setFactProfMax(BigDecimal factProfMax) {
        this.factProfMax = factProfMax;
    }

    /**
     * @return
     */
    public BigDecimal getFactTotalMin() {
        return factTotalMin;
    }

    /**
     * @param factTotalMin
     */
    public void setFactTotalMin(BigDecimal factTotalMin) {
        this.factTotalMin = factTotalMin;
    }

    /**
     * @return
     */
    public BigDecimal getFactTotalMax() {
        return factTotalMax;
    }

    /**
     * @param factTotalMax
     */
    public void setFactTotalMax(BigDecimal factTotalMax) {
        this.factTotalMax = factTotalMax;
    }

    /**
     * @return
     */
    public BigDecimal getMaxValAreaCub() {
        return maxValAreaCub;
    }

    /**
     * @param maxValAreaCub
     */
    public void setMaxValAreaCub(BigDecimal maxValAreaCub) {
        this.maxValAreaCub = maxValAreaCub;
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
        if (!(object instanceof ParametrosValoracionPredio)) {
            return false;
        }
        ParametrosValoracionPredio other = (ParametrosValoracionPredio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ParametrosValoracionPredio[ id=" + id + " ]";
    }

}
