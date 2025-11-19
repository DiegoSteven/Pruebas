/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities.ibarra;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Angel Navarro
 */


public class PredioAnio implements Serializable {

    private static final long serialVersionUID = 1L;





    private Long id;

    private Long idPredio;

    private String codCatastralPredio;

    private String codAnteriorPredio;

    private String callePredio;

    private String numeroPredio;

    private String barrioPredio;

    private String propAnteriorPredio;

    private BigDecimal areaTotalPredio;

    private String dominioPredio;

    private BigDecimal frentePrincPredio;

    private BigDecimal fondoRelatPredio;

    private BigDecimal valorTerrenoPredio;

    private BigDecimal valorEdificPredio;

    private BigDecimal valorElementoValorizable;

    private BigDecimal valorComercialPredio;

    private BigDecimal baseImponiblePredio;

    private String tipoPredio;

    private BigDecimal propiedHorPredio;

    private Integer prePh;

    private String codDivPol;

    private BigDecimal areaConstPredio;

    private Integer numeroBloquesPredio;

    private String cedIdentProp;

    private String otrosProp;

    private String apellidosCiudadano;

    private String nombresCiudadano;

    private Integer terEdadProp;

    private Integer codFinanPrestamo;

    private BigDecimal montoPrestamo;

    private String plazoPrestamo;

    
    private Date fechaConsecionPrestamo;

    private Integer porcentajeExonPrestamo;

    private String numNotariaActual;

    private String fechaInscripcionActual;

    private String lugarInscripcionActual;

    private String registroPropActual;

    private String fechaRegistroActual;

    private Integer escrituraActual;

    private String nombreNotario;

    private String anio;

    private String condicionPropietario;
    
    private Integer anioInt;

    /**
     *
     */
    public PredioAnio() {
    }

    /**
     * @param id
     */
    public PredioAnio(Long id) {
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
    public String getCodAnteriorPredio() {
        return codAnteriorPredio;
    }

    /**
     * @param codAnteriorPredio
     */
    public void setCodAnteriorPredio(String codAnteriorPredio) {
        this.codAnteriorPredio = codAnteriorPredio;
    }

    /**
     * @return
     */
    public String getCallePredio() {
        return callePredio;
    }

    /**
     * @param callePredio
     */
    public void setCallePredio(String callePredio) {
        this.callePredio = callePredio;
    }

    /**
     * @return
     */
    public String getNumeroPredio() {
        return numeroPredio;
    }

    /**
     * @param numeroPredio
     */
    public void setNumeroPredio(String numeroPredio) {
        this.numeroPredio = numeroPredio;
    }

    /**
     * @return
     */
    public String getBarrioPredio() {
        return barrioPredio;
    }

    /**
     * @param barrioPredio
     */
    public void setBarrioPredio(String barrioPredio) {
        this.barrioPredio = barrioPredio;
    }

    /**
     * @return
     */
    public String getPropAnteriorPredio() {
        return propAnteriorPredio;
    }

    /**
     * @param propAnteriorPredio
     */
    public void setPropAnteriorPredio(String propAnteriorPredio) {
        this.propAnteriorPredio = propAnteriorPredio;
    }

    /**
     * @return
     */
    public BigDecimal getAreaTotalPredio() {
        return areaTotalPredio;
    }

    /**
     * @param areaTotalPredio
     */
    public void setAreaTotalPredio(BigDecimal areaTotalPredio) {
        this.areaTotalPredio = areaTotalPredio;
    }

    /**
     * @return
     */
    public String getDominioPredio() {
        return dominioPredio;
    }

    /**
     * @param dominioPredio
     */
    public void setDominioPredio(String dominioPredio) {
        this.dominioPredio = dominioPredio;
    }

    /**
     * @return
     */
    public BigDecimal getFrentePrincPredio() {
        return frentePrincPredio;
    }

    /**
     * @param frentePrincPredio
     */
    public void setFrentePrincPredio(BigDecimal frentePrincPredio) {
        this.frentePrincPredio = frentePrincPredio;
    }

    /**
     * @return
     */
    public BigDecimal getFondoRelatPredio() {
        return fondoRelatPredio;
    }

    /**
     * @param fondoRelatPredio
     */
    public void setFondoRelatPredio(BigDecimal fondoRelatPredio) {
        this.fondoRelatPredio = fondoRelatPredio;
    }

    /**
     * @return
     */
    public BigDecimal getValorTerrenoPredio() {
        return valorTerrenoPredio;
    }

    /**
     * @param valorTerrenoPredio
     */
    public void setValorTerrenoPredio(BigDecimal valorTerrenoPredio) {
        this.valorTerrenoPredio = valorTerrenoPredio;
    }

    /**
     * @return
     */
    public BigDecimal getValorEdificPredio() {
        return valorEdificPredio;
    }

    /**
     * @param valorEdificPredio
     */
    public void setValorEdificPredio(BigDecimal valorEdificPredio) {
        this.valorEdificPredio = valorEdificPredio;
    }

    /**
     * @return
     */
    public BigDecimal getValorElementoValorizable() {
        return valorElementoValorizable;
    }

    /**
     * @param valorElementoValorizable
     */
    public void setValorElementoValorizable(BigDecimal valorElementoValorizable) {
        this.valorElementoValorizable = valorElementoValorizable;
    }

    /**
     * @return
     */
    public BigDecimal getValorComercialPredio() {
        return valorComercialPredio;
    }

    /**
     * @param valorComercialPredio
     */
    public void setValorComercialPredio(BigDecimal valorComercialPredio) {
        this.valorComercialPredio = valorComercialPredio;
    }

    /**
     * @return
     */
    public BigDecimal getBaseImponiblePredio() {
        return baseImponiblePredio;
    }

    /**
     * @param baseImponiblePredio
     */
    public void setBaseImponiblePredio(BigDecimal baseImponiblePredio) {
        this.baseImponiblePredio = baseImponiblePredio;
    }

    /**
     * @return
     */
    public String getTipoPredio() {
        return tipoPredio;
    }

    /**
     * @param tipoPredio
     */
    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    /**
     * @return
     */
    public BigDecimal getPropiedHorPredio() {
        return propiedHorPredio;
    }

    /**
     * @param propiedHorPredio
     */
    public void setPropiedHorPredio(BigDecimal propiedHorPredio) {
        this.propiedHorPredio = propiedHorPredio;
    }

    /**
     * @return
     */
    public Integer getPrePh() {
        return prePh;
    }

    /**
     * @param prePh
     */
    public void setPrePh(Integer prePh) {
        this.prePh = prePh;
    }

    /**
     * @return
     */
    public String getCodDivPol() {
        return codDivPol;
    }

    /**
     * @param codDivPol
     */
    public void setCodDivPol(String codDivPol) {
        this.codDivPol = codDivPol;
    }

    /**
     * @return
     */
    public BigDecimal getAreaConstPredio() {
        return areaConstPredio;
    }

    /**
     * @param areaConstPredio
     */
    public void setAreaConstPredio(BigDecimal areaConstPredio) {
        this.areaConstPredio = areaConstPredio;
    }

    /**
     * @return
     */
    public Integer getNumeroBloquesPredio() {
        return numeroBloquesPredio;
    }

    /**
     * @param numeroBloquesPredio
     */
    public void setNumeroBloquesPredio(Integer numeroBloquesPredio) {
        this.numeroBloquesPredio = numeroBloquesPredio;
    }

    /**
     * @return
     */
    public String getCedIdentProp() {
        return cedIdentProp;
    }

    /**
     * @param cedIdentProp
     */
    public void setCedIdentProp(String cedIdentProp) {
        this.cedIdentProp = cedIdentProp;
    }

    /**
     * @return
     */
    public String getOtrosProp() {
        return otrosProp;
    }

    /**
     * @param otrosProp
     */
    public void setOtrosProp(String otrosProp) {
        this.otrosProp = otrosProp;
    }

    /**
     * @return
     */
    public String getApellidosCiudadano() {
        return apellidosCiudadano;
    }

    /**
     * @param apellidosCiudadano
     */
    public void setApellidosCiudadano(String apellidosCiudadano) {
        this.apellidosCiudadano = apellidosCiudadano;
    }

    /**
     * @return
     */
    public String getNombresCiudadano() {
        return nombresCiudadano;
    }

    /**
     * @param nombresCiudadano
     */
    public void setNombresCiudadano(String nombresCiudadano) {
        this.nombresCiudadano = nombresCiudadano;
    }

    /**
     * @return
     */
    public Integer getTerEdadProp() {
        return terEdadProp;
    }

    /**
     * @param terEdadProp
     */
    public void setTerEdadProp(Integer terEdadProp) {
        this.terEdadProp = terEdadProp;
    }

    /**
     * @return
     */
    public Integer getCodFinanPrestamo() {
        return codFinanPrestamo;
    }

    /**
     * @param codFinanPrestamo
     */
    public void setCodFinanPrestamo(Integer codFinanPrestamo) {
        this.codFinanPrestamo = codFinanPrestamo;
    }

    /**
     * @return
     */
    public BigDecimal getMontoPrestamo() {
        return montoPrestamo;
    }

    /**
     * @param montoPrestamo
     */
    public void setMontoPrestamo(BigDecimal montoPrestamo) {
        this.montoPrestamo = montoPrestamo;
    }

    /**
     * @return
     */
    public String getPlazoPrestamo() {
        return plazoPrestamo;
    }

    /**
     * @param plazoPrestamo
     */
    public void setPlazoPrestamo(String plazoPrestamo) {
        this.plazoPrestamo = plazoPrestamo;
    }

    /**
     * @return
     */
    public Date getFechaConsecionPrestamo() {
        return fechaConsecionPrestamo;
    }

    /**
     * @param fechaConsecionPrestamo
     */
    public void setFechaConsecionPrestamo(Date fechaConsecionPrestamo) {
        this.fechaConsecionPrestamo = fechaConsecionPrestamo;
    }

    /**
     * @return
     */
    public Integer getPorcentajeExonPrestamo() {
        return porcentajeExonPrestamo;
    }

    /**
     * @param porcentajeExonPrestamo
     */
    public void setPorcentajeExonPrestamo(Integer porcentajeExonPrestamo) {
        this.porcentajeExonPrestamo = porcentajeExonPrestamo;
    }

    /**
     * @return
     */
    public String getNumNotariaActual() {
        return numNotariaActual;
    }

    /**
     * @param numNotariaActual
     */
    public void setNumNotariaActual(String numNotariaActual) {
        this.numNotariaActual = numNotariaActual;
    }

    /**
     * @return
     */
    public String getFechaInscripcionActual() {
        return fechaInscripcionActual;
    }

    /**
     * @param fechaInscripcionActual
     */
    public void setFechaInscripcionActual(String fechaInscripcionActual) {
        this.fechaInscripcionActual = fechaInscripcionActual;
    }

    /**
     * @return
     */
    public String getLugarInscripcionActual() {
        return lugarInscripcionActual;
    }

    /**
     * @param lugarInscripcionActual
     */
    public void setLugarInscripcionActual(String lugarInscripcionActual) {
        this.lugarInscripcionActual = lugarInscripcionActual;
    }

    /**
     * @return
     */
    public String getRegistroPropActual() {
        return registroPropActual;
    }

    /**
     * @param registroPropActual
     */
    public void setRegistroPropActual(String registroPropActual) {
        this.registroPropActual = registroPropActual;
    }

    /**
     * @return
     */
    public String getFechaRegistroActual() {
        return fechaRegistroActual;
    }

    /**
     * @param fechaRegistroActual
     */
    public void setFechaRegistroActual(String fechaRegistroActual) {
        this.fechaRegistroActual = fechaRegistroActual;
    }

    /**
     * @return
     */
    public Integer getEscrituraActual() {
        return escrituraActual;
    }

    /**
     * @param escrituraActual
     */
    public void setEscrituraActual(Integer escrituraActual) {
        this.escrituraActual = escrituraActual;
    }

    /**
     * @return
     */
    public String getNombreNotario() {
        return nombreNotario;
    }

    /**
     * @param nombreNotario
     */
    public void setNombreNotario(String nombreNotario) {
        this.nombreNotario = nombreNotario;
    }

    /**
     * @return
     */
    public String getAnio() {
        return anio;
    }

    /**
     * @param anio
     */
    public void setAnio(String anio) {
        this.anio = anio;
    }

    /**
     * @return
     */
    public String getCondicionPropietario() {
        return condicionPropietario;
    }

    /**
     * @param condicionPropietario
     */
    public void setCondicionPropietario(String condicionPropietario) {
        this.condicionPropietario = condicionPropietario;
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

    public Long getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }


    public String getNombreCompleto() {
        return apellidosCiudadano + " " + nombresCiudadano;
    }

    public Integer getAnioInt() {
        return anioInt;
    }

    public void setAnioInt(Integer anioInt) {
        this.anioInt = anioInt;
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
        if (!(object instanceof PredioAnio)) {
            return false;
        }
        PredioAnio other = (PredioAnio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "PredioAnio[ id=" + id + " ]";
    }

}
