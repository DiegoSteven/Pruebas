/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */



public class ProcesoReporte implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private String numLiqTramTasas;
    
    
    private String numTramite;
    
    private BigInteger numPisoSobreNivelBord;
    
    private BigInteger numPisoBajoNivelBord;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    
    private BigDecimal areaConstruccion;
    
    private BigDecimal areaSolar;
    
    private BigDecimal avaluoConstruccion;
    
    private BigDecimal avaluoSolar;
    
    private BigDecimal avaluoPropiedad;
    
    private BigDecimal baseCalcu1;
    
    private BigDecimal baseCalcu2;
    
    
    private Date fechaImpresion;
    
    private BigDecimal totalPagar;
    
    private BigDecimal areaEdificacion;
    
    
    private String descripcionEdificacion;
    
    
    private String responsableRealizadoPor;
    
    
    private String calle;
    
    private BigInteger numPredio;
    
    private BigInteger anioTramite;
    
    
    private String processid;
    
    private BigInteger numReporte;
    
    private BigInteger numPlanosIngresados;
    
    private BigDecimal metrosLinealesLineaf;
    
    private BigDecimal presupuestoObra;
    
    private BigDecimal fiscalizacion;
    
    private BigDecimal valorUno;
    
    private BigDecimal porEstudioProyecto;
    
    private BigDecimal areaExcedente;
    
    
    private PeFirma firma;
    
    
    private GeTipoTramite tipoTramite;
    
    
    private CatPredio predio;
    
    
    private CatEnte nomSolicitante;
    
    
    private AclUser usuarioCreador;

    /**
     *
     */
    public ProcesoReporte() {
    }

    /**
     *
     * @param id
     */
    public ProcesoReporte(Long id) {
        this.id = id;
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
    public String getNumLiqTramTasas() {
        return numLiqTramTasas;
    }

    /**
     *
     * @param numLiqTramTasas
     */
    public void setNumLiqTramTasas(String numLiqTramTasas) {
        this.numLiqTramTasas = numLiqTramTasas;
    }

    /**
     *
     * @return
     */
    public String getNumTramite() {
        return numTramite;
    }

    /**
     *
     * @param numTramite
     */
    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumPisoSobreNivelBord() {
        return numPisoSobreNivelBord;
    }

    /**
     *
     * @param numPisoSobreNivelBord
     */
    public void setNumPisoSobreNivelBord(BigInteger numPisoSobreNivelBord) {
        this.numPisoSobreNivelBord = numPisoSobreNivelBord;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumPisoBajoNivelBord() {
        return numPisoBajoNivelBord;
    }

    /**
     *
     * @param numPisoBajoNivelBord
     */
    public void setNumPisoBajoNivelBord(BigInteger numPisoBajoNivelBord) {
        this.numPisoBajoNivelBord = numPisoBajoNivelBord;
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
    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    /**
     *
     * @param areaSolar
     */
    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoConstruccion() {
        return avaluoConstruccion;
    }

    /**
     *
     * @param avaluoConstruccion
     */
    public void setAvaluoConstruccion(BigDecimal avaluoConstruccion) {
        this.avaluoConstruccion = avaluoConstruccion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoSolar() {
        return avaluoSolar;
    }

    /**
     *
     * @param avaluoSolar
     */
    public void setAvaluoSolar(BigDecimal avaluoSolar) {
        this.avaluoSolar = avaluoSolar;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAvaluoPropiedad() {
        return avaluoPropiedad;
    }

    /**
     *
     * @param avaluoPropiedad
     */
    public void setAvaluoPropiedad(BigDecimal avaluoPropiedad) {
        this.avaluoPropiedad = avaluoPropiedad;
    }

    /**
     *
     * @return
     */
    public BigDecimal getBaseCalcu1() {
        return baseCalcu1;
    }

    /**
     *
     * @param baseCalcu1
     */
    public void setBaseCalcu1(BigDecimal baseCalcu1) {
        this.baseCalcu1 = baseCalcu1;
    }

    /**
     *
     * @return
     */
    public BigDecimal getBaseCalcu2() {
        return baseCalcu2;
    }

    /**
     *
     * @param baseCalcu2
     */
    public void setBaseCalcu2(BigDecimal baseCalcu2) {
        this.baseCalcu2 = baseCalcu2;
    }

    /**
     *
     * @return
     */
    public Date getFechaImpresion() {
        return fechaImpresion;
    }

    /**
     *
     * @param fechaImpresion
     */
    public void setFechaImpresion(Date fechaImpresion) {
        this.fechaImpresion = fechaImpresion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getTotalPagar() {
        return totalPagar;
    }

    /**
     *
     * @param totalPagar
     */
    public void setTotalPagar(BigDecimal totalPagar) {
        this.totalPagar = totalPagar;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaEdificacion() {
        return areaEdificacion;
    }

    /**
     *
     * @param areaEdificacion
     */
    public void setAreaEdificacion(BigDecimal areaEdificacion) {
        this.areaEdificacion = areaEdificacion;
    }

    /**
     *
     * @return
     */
    public String getDescripcionEdificacion() {
        return descripcionEdificacion;
    }

    /**
     *
     * @param descripcionEdificacion
     */
    public void setDescripcionEdificacion(String descripcionEdificacion) {
        this.descripcionEdificacion = descripcionEdificacion;
    }

    /**
     *
     * @return
     */
    public String getResponsableRealizadoPor() {
        return responsableRealizadoPor;
    }

    /**
     *
     * @param responsableRealizadoPor
     */
    public void setResponsableRealizadoPor(String responsableRealizadoPor) {
        this.responsableRealizadoPor = responsableRealizadoPor;
    }

    /**
     *
     * @return
     */
    public String getCalle() {
        return calle;
    }

    /**
     *
     * @param calle
     */
    public void setCalle(String calle) {
        this.calle = calle;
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
    public BigInteger getAnioTramite() {
        return anioTramite;
    }

    /**
     *
     * @param anioTramite
     */
    public void setAnioTramite(BigInteger anioTramite) {
        this.anioTramite = anioTramite;
    }

    /**
     *
     * @return
     */
    public String getProcessid() {
        return processid;
    }

    /**
     *
     * @param processid
     */
    public void setProcessid(String processid) {
        this.processid = processid;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumReporte() {
        return numReporte;
    }

    /**
     *
     * @param numReporte
     */
    public void setNumReporte(BigInteger numReporte) {
        this.numReporte = numReporte;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumPlanosIngresados() {
        return numPlanosIngresados;
    }

    /**
     *
     * @param numPlanosIngresados
     */
    public void setNumPlanosIngresados(BigInteger numPlanosIngresados) {
        this.numPlanosIngresados = numPlanosIngresados;
    }

    /**
     *
     * @return
     */
    public BigDecimal getMetrosLinealesLineaf() {
        return metrosLinealesLineaf;
    }

    /**
     *
     * @param metrosLinealesLineaf
     */
    public void setMetrosLinealesLineaf(BigDecimal metrosLinealesLineaf) {
        this.metrosLinealesLineaf = metrosLinealesLineaf;
    }

    /**
     *
     * @return
     */
    public BigDecimal getPresupuestoObra() {
        return presupuestoObra;
    }

    /**
     *
     * @param presupuestoObra
     */
    public void setPresupuestoObra(BigDecimal presupuestoObra) {
        this.presupuestoObra = presupuestoObra;
    }

    /**
     *
     * @return
     */
    public BigDecimal getFiscalizacion() {
        return fiscalizacion;
    }

    /**
     *
     * @param fiscalizacion
     */
    public void setFiscalizacion(BigDecimal fiscalizacion) {
        this.fiscalizacion = fiscalizacion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorUno() {
        return valorUno;
    }

    /**
     *
     * @param valorUno
     */
    public void setValorUno(BigDecimal valorUno) {
        this.valorUno = valorUno;
    }

    /**
     *
     * @return
     */
    public BigDecimal getPorEstudioProyecto() {
        return porEstudioProyecto;
    }

    /**
     *
     * @param porEstudioProyecto
     */
    public void setPorEstudioProyecto(BigDecimal porEstudioProyecto) {
        this.porEstudioProyecto = porEstudioProyecto;
    }

    /**
     *
     * @return
     */
    public BigDecimal getAreaExcedente() {
        return areaExcedente;
    }

    /**
     *
     * @param areaExcedente
     */
    public void setAreaExcedente(BigDecimal areaExcedente) {
        this.areaExcedente = areaExcedente;
    }

    /**
     *
     * @return
     */
    public PeFirma getFirma() {
        return firma;
    }

    /**
     *
     * @param firma
     */
    public void setFirma(PeFirma firma) {
        this.firma = firma;
    }

    /**
     *
     * @return
     */
    public GeTipoTramite getTipoTramite() {
        return tipoTramite;
    }

    /**
     *
     * @param tipoTramite
     */
    public void setTipoTramite(GeTipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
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

    /**
     *
     * @return
     */
    public CatEnte getNomSolicitante() {
        return nomSolicitante;
    }

    /**
     *
     * @param nomSolicitante
     */
    public void setNomSolicitante(CatEnte nomSolicitante) {
        this.nomSolicitante = nomSolicitante;
    }

    /**
     *
     * @return
     */
    public AclUser getUsuarioCreador() {
        return usuarioCreador;
    }

    /**
     *
     * @param usuarioCreador
     */
    public void setUsuarioCreador(AclUser usuarioCreador) {
        this.usuarioCreador = usuarioCreador;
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
        if (!(object instanceof ProcesoReporte)) {
            return false;
        }
        ProcesoReporte other = (ProcesoReporte) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ProcesoReporte[ id=" + id + " ]";
    }

}
