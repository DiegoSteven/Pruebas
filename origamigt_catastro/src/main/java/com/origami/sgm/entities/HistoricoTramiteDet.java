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
import java.util.List;

/**
 * @author Anyelo
 */


public class HistoricoTramiteDet implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private CatPredio predio;
    
    
    private Date fecCre;
    
    private Boolean estado = Boolean.FALSE;
    
    
    private HistoricoTramites tramite;
    
    private BigDecimal avaluoSolar;
    
    private BigDecimal avaluoConstruccion;
    
    private BigDecimal avaluoEdificacion;
    
    private String descripcion;
    
    private BigDecimal total;
    
    private BigDecimal areaEdificacion;
    
    private BigDecimal baseCalculo;
    
    private BigInteger numTasa = BigInteger.ZERO;
    
    private BigInteger numPisosSobreBord;
    
    private BigInteger numPisosBajoBord;
    
    private BigDecimal presObra;
    
    private BigInteger numPlanos;
    
    private BigDecimal areaExedente;
    
    private BigDecimal avaluoPropiedad;
    
    private String responsable;
    
    private boolean cartaAdosamiento;
    
    private BigDecimal valorXMetro;
    
    private BigDecimal depreciacion;
    
    private String json;
    
    private List<Observaciones> observaciones;

    /**
     *
     */
    public HistoricoTramiteDet() {
        this.estado = Boolean.FALSE;
    }

    /**
     * @param id
     */
    public HistoricoTramiteDet(Long id) {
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
    public Boolean getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public HistoricoTramites getTramite() {
        return tramite;
    }

    /**
     * @param tramite
     */
    public void setTramite(HistoricoTramites tramite) {
        this.tramite = tramite;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoSolar() {
        return avaluoSolar;
    }

    /**
     * @param avaluoSolar
     */
    public void setAvaluoSolar(BigDecimal avaluoSolar) {
        this.avaluoSolar = avaluoSolar;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoConstruccion() {
        return avaluoConstruccion;
    }

    /**
     * @param avaluoConstruccion
     */
    public void setAvaluoConstruccion(BigDecimal avaluoConstruccion) {
        this.avaluoConstruccion = avaluoConstruccion;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoEdificacion() {
        return avaluoEdificacion;
    }

    /**
     * @param avaluoEdificacion
     */
    public void setAvaluoEdificacion(BigDecimal avaluoEdificacion) {
        this.avaluoEdificacion = avaluoEdificacion;
    }

    /**
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * @param total
     */
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    /**
     * @return
     */
    public BigDecimal getBaseCalculo() {
        return baseCalculo;
    }

    /**
     * @param baseCalculo
     */
    public void setBaseCalculo(BigDecimal baseCalculo) {
        this.baseCalculo = baseCalculo;
    }

    /**
     * PRESICION DE 12,4
     *
     * @return
     */
    public BigDecimal getAreaEdificacion() {
        return areaEdificacion;
    }

    /**
     * @param areaEdificacion
     */
    public void setAreaEdificacion(BigDecimal areaEdificacion) {
        this.areaEdificacion = areaEdificacion;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoPropiedad() {
        return avaluoPropiedad;
    }

    /**
     * @param avaluoPropiedad
     */
    public void setAvaluoPropiedad(BigDecimal avaluoPropiedad) {
        this.avaluoPropiedad = avaluoPropiedad;
    }

    /**
     * @return
     */
    public String getResponsable() {
        return responsable;
    }

    /**
     * @param responsable
     */
    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    /**
     * @return
     */
    public boolean isCartaAdosamiento() {
        return cartaAdosamiento;
    }

    /**
     * @param cartaAdosamiento
     */
    public void setCartaAdosamiento(boolean cartaAdosamiento) {
        this.cartaAdosamiento = cartaAdosamiento;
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
        if (!(object instanceof HistoricoTramiteDet)) {
            return false;
        }
        HistoricoTramiteDet other = (HistoricoTramiteDet) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "HistoricoTramiteDet[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public BigInteger getNumTasa() {
        if (numTasa == null) {
            numTasa = BigInteger.ZERO;
        }
        return numTasa;
    }

    /**
     * @param numTasa
     */
    public void setNumTasa(BigInteger numTasa) {
        this.numTasa = numTasa;
    }

    /**
     * @return
     */
    public BigInteger getNumPisosSobreBord() {
        return numPisosSobreBord;
    }

    /**
     * @param numPisosSobreBord
     */
    public void setNumPisosSobreBord(BigInteger numPisosSobreBord) {
        this.numPisosSobreBord = numPisosSobreBord;
    }

    /**
     * @return
     */
    public BigInteger getNumPisosBajoBord() {
        return numPisosBajoBord;
    }

    /**
     * @param numPisosBajoBord
     */
    public void setNumPisosBajoBord(BigInteger numPisosBajoBord) {
        this.numPisosBajoBord = numPisosBajoBord;
    }

    /**
     * @return
     */
    public BigDecimal getPresObra() {
        return presObra;
    }

    /**
     * @param presObra
     */
    public void setPresObra(BigDecimal presObra) {
        this.presObra = presObra;
    }

    /**
     * @return
     */
    public BigInteger getNumPlanos() {
        return numPlanos;
    }

    /**
     * @param numPlanos
     */
    public void setNumPlanos(BigInteger numPlanos) {
        this.numPlanos = numPlanos;
    }

    /**
     * @return
     */
    public BigDecimal getAreaExedente() {
        return areaExedente;
    }

    /**
     * @param areaExedente
     */
    public void setAreaExedente(BigDecimal areaExedente) {
        this.areaExedente = areaExedente;
    }

    /**
     * @return
     */
    public BigDecimal getValorXMetro() {
        return valorXMetro;
    }

    /**
     * @param valorXMetro
     */
    public void setValorXMetro(BigDecimal valorXMetro) {
        this.valorXMetro = valorXMetro;
    }

    /**
     * @return
     */
    public BigDecimal getDepreciacion() {
        return depreciacion;
    }

    /**
     * @param depreciacion
     */
    public void setDepreciacion(BigDecimal depreciacion) {
        this.depreciacion = depreciacion;
    }

    /**
     * @return
     */
    public CatPredio getPredioRustico() {
        return predio;
    }

    /**
     * @param predioRustico
     */
    public void setPredioRustico(CatPredio predioRustico) {
        this.predio = predioRustico;
    }

    /**
     * @return
     */
    public String getJson() {
        return json;
    }

    /**
     * @param json
     */
    public void setJson(String json) {
        this.json = json;
    }

    /**
     * @return
     */
    public List<Observaciones> getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(List<Observaciones> observaciones) {
        this.observaciones = observaciones;
    }

}
