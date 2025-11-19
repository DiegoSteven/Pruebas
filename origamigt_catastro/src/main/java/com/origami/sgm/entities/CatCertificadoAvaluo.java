/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.origami.sgm.entities.models.ModelUsuarios;
import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.SqlResultSetMapping;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author AngelNavarro
 */



@SqlResultSetMapping(name = "CertificadosVendidoUsuario",
        classes = @ConstructorResult(targetClass = ModelUsuarios.class,
                columns = {
                        //                    @ColumnResult(name = "usuarioL", type = AclUser.class),
                        //                    @ColumnResult(name = "departamentoL", type = GeDepartamento.class),
                        @ColumnResult(name = "usuarioReporte", type = String.class),
                        @ColumnResult(name = "total", type = BigDecimal.class),
                        @ColumnResult(name = "cantidad", type = Integer.class)
                })
)
public class CatCertificadoAvaluo implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private long secuencia;
    
    private BigInteger numCert;
    
    private BigInteger codComprobante;
    
    
    private Date fecha;
    
    private BigInteger identPredial;
    
    private String detalle;
    
    private String codigoActual;
    
    private String codigoAnterior;
    
    private String alicuota;
    
    private BigInteger registroCatastral;
    
    private BigDecimal areaSolar;
    
    private BigDecimal areaConstruccion;
    
    private BigDecimal avalSolar;
    
    private BigDecimal avalConstruccion;
    
    private BigDecimal avalPropiedad;
    
    private BigDecimal avalCatastral;
    
    private BigInteger poligono;
    
    private String dirCat;
    
    private String usuario;
    
    private String firmaDir;
    
    private String codigo;
    
    
    private Date fecAct;
    
    private Boolean estado;
    
    private String identificacion;
    
    
    private CatPredio predio;
    
    
    private FormatoReporte formato;
    
    
    private CatEnte solicitante;
    
    private BigDecimal valorM2;

    /**
     *
     */
    public CatCertificadoAvaluo() {
    }

    /**
     * @param id
     */
    public CatCertificadoAvaluo(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param secuencia
     */
    public CatCertificadoAvaluo(Long id, long secuencia) {
        this.id = id;
        this.secuencia = secuencia;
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
    public long getSecuencia() {
        return secuencia;
    }

    /**
     * @param secuencia
     */
    public void setSecuencia(long secuencia) {
        this.secuencia = secuencia;
    }

    /**
     * @return
     */
    public BigInteger getNumCert() {
        return numCert;
    }

    /**
     * @param numCert
     */
    public void setNumCert(BigInteger numCert) {
        this.numCert = numCert;
    }

    /**
     * @return
     */
    public BigInteger getCodComprobante() {
        return codComprobante;
    }

    /**
     * @param codComprobante
     */
    public void setCodComprobante(BigInteger codComprobante) {
        this.codComprobante = codComprobante;
    }

    /**
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * @return
     */
    public BigInteger getIdentPredial() {
        return identPredial;
    }

    /**
     * @param identPredial
     */
    public void setIdentPredial(BigInteger identPredial) {
        this.identPredial = identPredial;
    }

    /**
     * @return
     */
    public String getDetalle() {
        return detalle;
    }

    /**
     * @param detalle
     */
    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    /**
     * @return
     */
    public String getCodigoActual() {
        return codigoActual;
    }

    /**
     * @param codigoActual
     */
    public void setCodigoActual(String codigoActual) {
        this.codigoActual = codigoActual;
    }

    /**
     * @return
     */
    public String getCodigoAnterior() {
        return codigoAnterior;
    }

    /**
     * @param codigoAnterior
     */
    public void setCodigoAnterior(String codigoAnterior) {
        this.codigoAnterior = codigoAnterior;
    }

    /**
     * @return
     */
    public String getAlicuota() {
        return alicuota;
    }

    /**
     * @param alicuota
     */
    public void setAlicuota(String alicuota) {
        this.alicuota = alicuota;
    }

    /**
     * @return
     */
    public BigInteger getRegistroCatastral() {
        return registroCatastral;
    }

    /**
     * @param registroCatastral
     */
    public void setRegistroCatastral(BigInteger registroCatastral) {
        this.registroCatastral = registroCatastral;
    }

    /**
     * @return
     */
    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    /**
     * @param areaSolar
     */
    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
    }

    /**
     * @return
     */
    public BigDecimal getAvalSolar() {
        return avalSolar;
    }

    /**
     * @param avalSolar
     */
    public void setAvalSolar(BigDecimal avalSolar) {
        this.avalSolar = avalSolar;
    }

    /**
     * @return
     */
    public BigDecimal getAvalConstruccion() {
        return avalConstruccion;
    }

    /**
     * @param avalConstruccion
     */
    public void setAvalConstruccion(BigDecimal avalConstruccion) {
        this.avalConstruccion = avalConstruccion;
    }

    /**
     * @return
     */
    public BigDecimal getAvalPropiedad() {
        return avalPropiedad;
    }

    /**
     * @param avalPropiedad
     */
    public void setAvalPropiedad(BigDecimal avalPropiedad) {
        this.avalPropiedad = avalPropiedad;
    }

    /**
     * @return
     */
    public BigDecimal getAvalCatastral() {
        return avalCatastral;
    }

    /**
     * @param avalCatastral
     */
    public void setAvalCatastral(BigDecimal avalCatastral) {
        this.avalCatastral = avalCatastral;
    }

    /**
     * @return
     */
    public BigInteger getPoligono() {
        return poligono;
    }

    /**
     * @param poligono
     */
    public void setPoligono(BigInteger poligono) {
        this.poligono = poligono;
    }

    /**
     * @return
     */
    public String getDirCat() {
        return dirCat;
    }

    /**
     * @param dirCat
     */
    public void setDirCat(String dirCat) {
        this.dirCat = dirCat;
    }

    /**
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public String getFirmaDir() {
        return firmaDir;
    }

    /**
     * @param firmaDir
     */
    public void setFirmaDir(String firmaDir) {
        this.firmaDir = firmaDir;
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
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     * @param identificacion
     */
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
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
    public FormatoReporte getFormato() {
        return formato;
    }

    /**
     * @param formato
     */
    public void setFormato(FormatoReporte formato) {
        this.formato = formato;
    }

    /**
     * @return
     */
    public CatEnte getSolicitante() {
        return solicitante;
    }

    /**
     * @param solicitante
     */
    public void setSolicitante(CatEnte solicitante) {
        this.solicitante = solicitante;
    }

    /**
     * @return
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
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
        if (!(object instanceof CatCertificadoAvaluo)) {
            return false;
        }
        CatCertificadoAvaluo other = (CatCertificadoAvaluo) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    /**
     * @return
     */
    public BigDecimal getAreaConstruccion() {
        return areaConstruccion;
    }

    /**
     * @param areaConstruccion
     */
    public void setAreaConstruccion(BigDecimal areaConstruccion) {
        this.areaConstruccion = areaConstruccion;
    }

    /**
     * @return
     */
    public BigDecimal getValorM2() {
        return valorM2;
    }

    /**
     * @param valorM2
     */
    public void setValorM2(BigDecimal valorM2) {
        this.valorM2 = valorM2;
    }

    @Override
    public String toString() {
        return "CatCertificadoAvaluo[ id=" + id + " ]";
    }

}
