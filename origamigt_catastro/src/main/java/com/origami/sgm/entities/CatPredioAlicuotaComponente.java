/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 *
 * @author dfcalderio
 */




public class CatPredioAlicuotaComponente implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    @Expose
    private Long id;

    
    
    @Expose
    private String nombre;

    
    
    @Expose
    private String numero;

    
    @Expose
    private BigDecimal areaConstruccion;

    
    @Expose
    private BigDecimal areaDeclarada;

    
    @Expose
    private BigDecimal alicuotaUtil;

    
    @Expose
    private BigDecimal alicuotaComunal;

    
    
    @Expose
    private String descripcionUbicacion;

    
    
    private CatPredio predio;

    /**
     *
     */
    public CatPredioAlicuotaComponente() {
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
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @return
     */
    public String getNumero() {
        return numero;
    }

    /**
     *
     * @param numero
     */
    public void setNumero(String numero) {
        this.numero = numero;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaConstruccion() {
        return areaConstruccion;
    }

    /**
     *
     * @param areaConstruccion
     */
    public void setAreaConstruccion(BigDecimal areaConstruccion) {
        this.areaConstruccion = areaConstruccion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaDeclarada() {
        return areaDeclarada;
    }

    /**
     *
     * @param areaDeclarada
     */
    public void setAreaDeclarada(BigDecimal areaDeclarada) {
        this.areaDeclarada = areaDeclarada;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAlicuotaUtil() {
        return alicuotaUtil;
    }

    /**
     *
     * @param alicuotaUtil
     */
    public void setAlicuotaUtil(BigDecimal alicuotaUtil) {
        this.alicuotaUtil = alicuotaUtil;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAlicuotaComunal() {
        return alicuotaComunal;
    }

    /**
     *
     * @param alicuotaComunal
     */
    public void setAlicuotaComunal(BigDecimal alicuotaComunal) {
        this.alicuotaComunal = alicuotaComunal;
    }

    /**
     *
     * @return
     */
    public String getDescripcionUbicacion() {
        return descripcionUbicacion;
    }

    /**
     *
     * @param descripcionUbicacion
     */
    public void setDescripcionUbicacion(String descripcionUbicacion) {
        this.descripcionUbicacion = descripcionUbicacion;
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

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof CatPredioAlicuotaComponente) {
            CatPredioAlicuotaComponente other = (CatPredioAlicuotaComponente) obj;
            return this.id.equals(other.getId());
        }
        return false;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + Objects.hashCode(this.id);
        return hash;
    }

}
