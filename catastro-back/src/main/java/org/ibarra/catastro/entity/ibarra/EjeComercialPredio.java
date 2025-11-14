/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;

import jakarta.persistence.*;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author Angel Navarro
 * @date Jan 18, 2018
 */
@Entity
@Table(name = "eje_comercial_predio", schema = "valoracion")
public class EjeComercialPredio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(name = "cod_catastral_predio")
    private String codCatastralPredio;
    @Column(name = "codigo_eje_comercial", length = 18)
    private String codigoEjeComercial;
    @Column(name = "afectacion_predio")
    private BigDecimal afectacionPredio;
    private Integer estado;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;
    @Column(name = "observaciones")
    private String observaciones;

    /**
     *
     */
    public EjeComercialPredio() {
    }

    /**
     * @param id
     */
    public EjeComercialPredio(Long id) {
        this.id = id;
    }

    /**
     * @return
     */
    public String getCodCatastralPredio() {
        return codCatastralPredio;
    }

    /**
     * @param codCatastralPredio
     */
    public void setCodCatastralPredio(String codCatastralPredio) {
        this.codCatastralPredio = codCatastralPredio;
    }

    /**
     * @return
     */
    public String getCodigoEjeComercial() {
        return codigoEjeComercial;
    }

    /**
     * @param codigoEjeComercial
     */
    public void setCodigoEjeComercial(String codigoEjeComercial) {
        this.codigoEjeComercial = codigoEjeComercial;
    }

    /**
     * @return
     */
    public BigDecimal getAfectacionPredio() {
        return afectacionPredio;
    }

    /**
     * @param afectacionPredio
     */
    public void setAfectacionPredio(BigDecimal afectacionPredio) {
        this.afectacionPredio = afectacionPredio;
    }

    /**
     * @return
     */
    public Integer getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Integer estado) {
        this.estado = estado;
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
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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
        if (!(object instanceof EjeComercialPredio other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "EjeComercialPredio[ id=" + id + " ]";
    }

}
