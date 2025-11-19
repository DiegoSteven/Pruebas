/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.catastro.extras.entities.CatEscrituraExtras;
import com.origami.enums.FieldType;
import com.origami.sgm.annotations.GreaterThan;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Report(description = "Escrituras")



public class CatEscritura implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    @Expose
    private Long idEscritura;
    
    @Expose
    private BigInteger secuencia;
    
    @Expose
    private BigInteger numFicha;
    
    @Expose
    @ReportField(description = "No. Notaria")
    private String notaria;
    
    
    @Expose
    @ReportField(description = "Fecha Escritura (Fecha Protocolizacion)")
    private Date fecEscritura;
    /*
    
    @Expose
    @ReportField(description = "No. Actualizacion")
    private BigInteger numeroActualizacion;*/
    
    @Expose
    @ReportField(description = "No. Registro (No. Partida)")
    private BigInteger numRegistro;
    
    @Expose
    @ReportField(description = "No. Repertorio")
    private Integer numRepertorio;
    
    
    @Expose
    @ReportField(description = "Folio Desde")
    private String folioDesde;
    
    
    @Expose
    @ReportField(description = "Folio Hasta")
    private String folioHasta;
    
    @Expose
    @ReportField(description = "Area Terreno")
    private BigDecimal areaSolar;

    
    @Expose
    private BigDecimal areaConstruccion;
    
    @Expose
    private BigDecimal alicuota;

    
    
    @Expose
    @ReportField(description = "Fecha Inscripcion")
    private Date fecInscripcion;

    
    
    @Expose
    @ReportField(description = "Estado", filter = "A")
    private String estado;

    
    
    private String numTramite;

    
    @Expose
    private Long anio;
    
    
    private String taskId;

    
    
    @Expose
    private CatTiposDominio traslDom;

    //campos Rpi
    
    @Expose
    @ReportField(description = "No. Repertorio Rpi")
    private Integer numRepertorioRpi;

    
    
    private String usuarioRpi;

    
    
    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredio predio;

    
    
    @Expose
    @ReportField(description = "Cantón", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatCanton canton;

    
    @Expose
    private CatEscrituraExtras extras;

    
    @Expose
    private BigInteger unidadArea;

    
    @Expose
    
    @ReportField(description = "Protocolización Celebrado Ante", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tipoProtocolizacion;

    
    @Expose
    @ReportField(description = "Precio de Compra")
    private BigDecimal precioCompra;

    
    @Expose
    
    private CatPredioPropietario propietario;

    
    
    @Expose
    private Date fecCre;

    
    @Expose
    private Integer tipoPh;

    
    @Expose
    
    private String resolucion;

    
    @Expose
    
    private Date fechaResolucion;

    
    @Expose
    private Integer cantBloques;

    @GreaterThan
    
    @Expose
    private Integer cantAlicuotas;

    public CatEscritura() {

    }

    public CatEscritura(Long idEscritura) {
        this.idEscritura = idEscritura;
    }

    public Long getIdEscritura() {
        return idEscritura;
    }

    public void setIdEscritura(Long idEscritura) {
        this.idEscritura = idEscritura;
    }

    public BigInteger getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(BigInteger secuencia) {
        this.secuencia = secuencia;
    }

    public BigInteger getNumFicha() {
        return numFicha;
    }

    public void setNumFicha(BigInteger numFicha) {
        this.numFicha = numFicha;
    }

    public String getNotaria() {
        return notaria;
    }

    public void setNotaria(String notaria) {
        this.notaria = notaria;
    }

    public Date getFecEscritura() {
        return fecEscritura;
    }

    public void setFecEscritura(Date fecEscritura) {
        this.fecEscritura = fecEscritura;
    }

    /*
    public BigInteger getNumeroActualizacion() {
        return numeroActualizacion;
    }

    public void setNumeroActualizacion(BigInteger numeroActualizacion) {
        this.numeroActualizacion = numeroActualizacion;
    }*/

    public BigInteger getNumRegistro() {
        return numRegistro;
    }

    public void setNumRegistro(BigInteger numRegistro) {
        this.numRegistro = numRegistro;
    }

    public Integer getNumRepertorio() {
        return numRepertorio;
    }

    public void setNumRepertorio(Integer numRepertorio) {
        this.numRepertorio = numRepertorio;
    }

    public String getFolioDesde() {
        return folioDesde;
    }

    public void setFolioDesde(String folioDesde) {
        this.folioDesde = folioDesde;
    }

    public String getFolioHasta() {
        return folioHasta;
    }

    public void setFolioHasta(String folioHasta) {
        this.folioHasta = folioHasta;
    }

    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
    }

    public BigDecimal getAreaConstruccion() {
        return areaConstruccion;
    }

    public void setAreaConstruccion(BigDecimal areaConstruccion) {
        this.areaConstruccion = areaConstruccion;
    }

    public BigDecimal getAlicuota() {
        return alicuota;
    }

    public void setAlicuota(BigDecimal alicuota) {
        this.alicuota = alicuota;
    }

    public Date getFecInscripcion() {
        return fecInscripcion;
    }

    public void setFecInscripcion(Date fecInscripcion) {
        this.fecInscripcion = fecInscripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNumTramite() {
        return numTramite;
    }

    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    public Long getAnio() {
        return anio;
    }

    public void setAnio(Long anio) {
        this.anio = anio;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public CatTiposDominio getTraslDom() {
        return traslDom;
    }

    public void setTraslDom(CatTiposDominio traslDom) {
        this.traslDom = traslDom;
    }

    public Integer getNumRepertorioRpi() {
        return numRepertorioRpi;
    }

    public void setNumRepertorioRpi(Integer numRepertorioRpi) {
        this.numRepertorioRpi = numRepertorioRpi;
    }

    public String getUsuarioRpi() {
        return usuarioRpi;
    }

    public void setUsuarioRpi(String usuarioRpi) {
        this.usuarioRpi = usuarioRpi;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public CatCanton getCanton() {
        return canton;
    }

    public void setCanton(CatCanton canton) {
        this.canton = canton;
    }

    public CtlgItem getTipoProtocolizacion() {
        return tipoProtocolizacion;
    }

    public void setTipoProtocolizacion(CtlgItem tipoProtocolizacion) {
        this.tipoProtocolizacion = tipoProtocolizacion;
    }

    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public CatPredioPropietario getPropietario() {
        return propietario;
    }

    public void setPropietario(CatPredioPropietario propietario) {
        this.propietario = propietario;
    }

    public BigInteger getUnidadArea() {
        return unidadArea;
    }

    public void setUnidadArea(BigInteger unidadArea) {
        this.unidadArea = unidadArea;
    }

    public Date getFecCre() {
        return fecCre;
    }

    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    public Integer getTipoPh() {
        return tipoPh;
    }

    public void setTipoPh(Integer tipoPh) {
        this.tipoPh = tipoPh;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public Date getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(Date fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public Integer getCantBloques() {
        return cantBloques;
    }

    public void setCantBloques(Integer cantBloques) {
        this.cantBloques = cantBloques;
    }

    public Integer getCantAlicuotas() {
        return cantAlicuotas;
    }

    public void setCantAlicuotas(Integer cantAlicuotas) {
        this.cantAlicuotas = cantAlicuotas;
    }

    public CatEscrituraExtras getExtras() {
        if (extras == null) {
            extras = new CatEscrituraExtras();
        }

        return extras;
    }

    public void setExtras(CatEscrituraExtras extras) {
        this.extras = extras;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEscritura != null ? idEscritura.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CatEscritura)) {
            return false;
        }
        CatEscritura other = (CatEscritura) object;
        if ((this.idEscritura == null && other.idEscritura != null) || (this.idEscritura != null && !this.idEscritura.equals(other.idEscritura))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatEscritura[ idEscritura=" + idEscritura + " ]";
    }

}
