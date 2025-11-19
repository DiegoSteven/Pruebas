/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.restful.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;

/**
 * Modelo de datos para consultar datos de los locales comerciales y ademes
 * envia la lista de las liquidaciones pendiente de cada local, no Utilidada
 * para la version de ibarra
 *
 * @author Angel Navarro
 */
public class RenLocalComercialModel implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String nombreLocal;
    private BigInteger numPredio;
    private String numLocal;
    private BigDecimal area;
    private Boolean turismo;
    private Boolean contabilidad = false;
    private Collection<DatosRenLiquidacion> renLiquidacionCollection;
    private String tipoLocal;
    private String categoria;
    private String ubicacion;
    private String actividad;
    private String razonSocial;
    private Date inicioActividad;
    private Boolean matriz;

    /**
     *
     */
    public RenLocalComercialModel() {
    }

    /**
     *
     * @param id
     */
    public RenLocalComercialModel(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param nombreLocal
     * @param numPredio
     * @param numLocal
     * @param area
     * @param turismo
     * @param renLiquidacionCollection
     * @param tipoLocal
     * @param categoria
     * @param ubicacion
     * @param actividad
     * @param razonSocial
     * @param inicioActividad
     * @param matriz
     */
    public RenLocalComercialModel(Long id, String nombreLocal, BigInteger numPredio, String numLocal, BigDecimal area, Boolean turismo, Collection<DatosRenLiquidacion> renLiquidacionCollection, String tipoLocal, String categoria, String ubicacion, String actividad, String razonSocial, Date inicioActividad, Boolean matriz) {
        this.id = id;
        this.nombreLocal = nombreLocal;
        this.numPredio = numPredio;
        this.numLocal = numLocal;
        this.area = area;
        this.turismo = turismo;
        this.renLiquidacionCollection = renLiquidacionCollection;
        this.tipoLocal = tipoLocal;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.actividad = actividad;
        this.razonSocial = razonSocial;
        this.inicioActividad = inicioActividad;
        this.matriz = matriz;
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
    public String getNombreLocal() {
        return nombreLocal;
    }

    /**
     *
     * @param nombreLocal
     */
    public void setNombreLocal(String nombreLocal) {
        this.nombreLocal = nombreLocal;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumPredio() {
        return numPredio;
    }

    /**
     *
     * @param numPredio
     */
    public void setNumPredio(BigInteger numPredio) {
        this.numPredio = numPredio;
    }

    /**
     *
     * @return
     */
    public String getNumLocal() {
        return numLocal;
    }

    /**
     *
     * @param numLocal
     */
    public void setNumLocal(String numLocal) {
        this.numLocal = numLocal;
    }

    /**
     *
     * @return
     */
    public BigDecimal getArea() {
        return area;
    }

    /**
     *
     * @param area
     */
    public void setArea(BigDecimal area) {
        this.area = area;
    }

    /**
     *
     * @return
     */
    public Boolean getTurismo() {
        return turismo;
    }

    /**
     *
     * @param turismo
     */
    public void setTurismo(Boolean turismo) {
        this.turismo = turismo;
    }

    /**
     *
     * @return
     */
    public Boolean getContabilidad() {
        return contabilidad;
    }

    /**
     *
     * @param contabilidad
     */
    public void setContabilidad(Boolean contabilidad) {
        this.contabilidad = contabilidad;
    }

    /**
     *
     * @return
     */
    public Collection<DatosRenLiquidacion> getRenLiquidacionCollection() {
        return renLiquidacionCollection;
    }

    /**
     *
     * @param renLiquidacionCollection
     */
    public void setRenLiquidacionCollection(Collection<DatosRenLiquidacion> renLiquidacionCollection) {
        this.renLiquidacionCollection = renLiquidacionCollection;
    }

    /**
     *
     * @return
     */
    public String getTipoLocal() {
        return tipoLocal;
    }

    /**
     *
     * @param tipoLocal
     */
    public void setTipoLocal(String tipoLocal) {
        this.tipoLocal = tipoLocal;
    }

    /**
     *
     * @return
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     *
     * @param categoria
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     *
     * @return
     */
    public String getUbicacion() {
        return ubicacion;
    }

    /**
     *
     * @param ubicacion
     */
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    /**
     *
     * @return
     */
    public String getRazonSocial() {
        return razonSocial;
    }

    /**
     *
     * @param razonSocial
     */
    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    /**
     *
     * @return
     */
    public Date getInicioActividad() {
        return inicioActividad;
    }

    /**
     *
     * @param inicioActividad
     */
    public void setInicioActividad(Date inicioActividad) {
        this.inicioActividad = inicioActividad;
    }

    /**
     *
     * @return
     */
    public Boolean getMatriz() {
        return matriz;
    }

    /**
     *
     * @param matriz
     */
    public void setMatriz(Boolean matriz) {
        this.matriz = matriz;
    }

    /**
     *
     * @return
     */
    public String getActividad() {
        return actividad;
    }

    /**
     *
     * @param actividad
     */
    public void setActividad(String actividad) {
        this.actividad = actividad;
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
        if (!(object instanceof RenLocalComercialModel)) {
            return false;
        }
        RenLocalComercialModel other = (RenLocalComercialModel) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.origami.sgm.restful.models[ id=" + id + " ]";
    }

}
