/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author origamiec
 */
public class PrediosTx implements Serializable {

    private Long gid;
    private BigInteger nroPredio;
    private String codigo;
    private String tipo;
    private String geom;
    private Boolean habilitado;
    private String claveAnte;
    private Short numeracion;
    private String fichaAlfanumerica;
    private Integer manzana;
    private Date fechaCreacion;
    private String usuario;
    private Date fecha;
    private String externalEdit;
    private Double preArea;
    private String observaciones;

    public PrediosTx() {
    }

    public PrediosTx(Long gid) {
        this.gid = gid;
    }

    public PrediosTx(Long gid, boolean habilitado) {
        this.gid = gid;
        this.habilitado = habilitado;
    }

    public Long getGid() {
        return gid;
    }

    public void setGid(Long gid) {
        this.gid = gid;
    }

    public BigInteger getNroPredio() {
        return nroPredio;
    }

    public void setNroPredio(BigInteger nroPredio) {
        this.nroPredio = nroPredio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getGeom() {
        return geom;
    }

    public void setGeom(String geom) {
        this.geom = geom;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    public String getClaveAnte() {
        return claveAnte;
    }

    public void setClaveAnte(String claveAnte) {
        this.claveAnte = claveAnte;
    }

    public Short getNumeracion() {
        return numeracion;
    }

    public void setNumeracion(Short numeracion) {
        this.numeracion = numeracion;
    }

    public String getFichaAlfanumerica() {
        return fichaAlfanumerica;
    }

    public void setFichaAlfanumerica(String fichaAlfanumerica) {
        this.fichaAlfanumerica = fichaAlfanumerica;
    }

    public Integer getManzana() {
        return manzana;
    }

    public void setManzana(Integer manzana) {
        this.manzana = manzana;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getExternalEdit() {
        return externalEdit;
    }

    public void setExternalEdit(String externalEdit) {
        this.externalEdit = externalEdit;
    }

    public Double getPreArea() {
        return preArea;
    }

    public void setPreArea(Double preArea) {
        this.preArea = preArea;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (gid != null ? gid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PrediosTx)) {
            return false;
        }
        PrediosTx other = (PrediosTx) object;
        if ((this.gid == null && other.gid != null) || (this.gid != null && !this.gid.equals(other.gid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "PrediosTx{" + "gid=" + gid + ", nroPredio=" + nroPredio + ", codigo=" + codigo + ", tipo=" + tipo + ", geom=" + geom + ", habilitado=" + habilitado + ", claveAnte=" + claveAnte + ", numeracion=" + numeracion + ", fichaAlfanumerica=" + fichaAlfanumerica + ", manzana=" + manzana + ", fechaCreacion=" + fechaCreacion + ", usuario=" + usuario + ", fecha=" + fecha + ", externalEdit=" + externalEdit + ", preArea=" + preArea + ", observaciones=" + observaciones + '}';
    }

    public BigDecimal getArea() {
        if(preArea != null){
            return new BigDecimal(preArea);
        }
        return BigDecimal.ZERO;
    }

}
