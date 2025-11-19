/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.catastro.extras.entities.ibarra.FinanPrestamo;
import com.origami.catastro.extras.entities.ibarra.FinanSaldoPrestamo;
import com.origami.catastro.utils.IbarraSchemas;
import com.origami.enums.FieldType;
import com.origami.sgm.entities.models.TasaAmortizacion;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Angel Navarro
 */


@SqlResultSetMapping(name = "SpTasaAmortizacion",
        classes = @ConstructorResult(targetClass = TasaAmortizacion.class,
                columns = {
                    @ColumnResult(name = "num", type = Integer.class),
                    @ColumnResult(name = "fecha", type = Date.class),
                    @ColumnResult(name = "amort_capital_variable", type = BigDecimal.class),
                    @ColumnResult(name = "interes_saldo", type = BigDecimal.class),
                    @ColumnResult(name = "capital_pagado_variable", type = BigDecimal.class)
                })
)

public class FinanPrestamoPredio implements Serializable {

    private static final long serialVersionUID = 1L;

    
    
    
    
    
    @Expose
    @ReportField(description = "Código de prestamo")
    private Long codigoPrestamo;
    
    @Expose
    private String codCatastralPredio;
    
    private BigDecimal montoPrestamo;
    @ReportField(description = "Plazo del prestamo")
    
    
    @Expose
    private String plazoPrestamo;
    
    @Expose
    
    @ReportField(description = "Fecha de prestamo")
    private Date fechaConsecionPrestamo;
    
    @Expose
    @ReportField(description = "Porcentaje de prestamo")
    private Integer porcentajeExonPrestamo;
    @ReportField(description = "Número de trámite")
    
    
    @Expose
    private String numeroTramite;
    
    @Expose
    @ReportField(description = "Valor del prestamo")
    private Integer estadoPrestamo;
    
    @Expose
    @ReportField(description = "Estado del prestamo")
    private String comentarioEstadoPrestamo;
    
    
    @Expose
    private Date fechaIngreso;
    
    @Expose
    private BigDecimal montoInicialPrestamo;
    
    @Expose
    @ReportField(description = "Tasa del trámite")
    private BigDecimal tasaInteresPrestamo;
    
    @Expose
    private BigDecimal saldo2013;

    
    private BigDecimal montoPrecancelacion;
    
    
    @Expose
    private String plazoPrecancelacion;
    
    @Expose
    
    @ReportField(description = "Fecha de actualizacion de saldo")
    private Date fechaActSaldo;
    
    private String estadoActSaldo;
    
    private String usuarioIngreso;
    
    private String usuarioActSaldo;

    
    
    private CatPredio predio;
    
    
    @Expose
    @ReportField(description = "Institucion Prestamo", type = FieldType.COLLECTION_ONE_TO_ONE)
    private FinanPrestamo codFinanPrestamo;
    //
    
    //
    @Expose
    //private CtlgItem modalidadPrestamo;
    @ReportField(description = "Modalidad Prestamo")
    private String modalidadPrestamo;

    
    private List<FinanSaldoPrestamo> finanSaldoPrestamos;

    public FinanPrestamoPredio() {
    }

    public BigDecimal getMontoPrestamo() {
        return montoPrestamo;
    }

    public void setMontoPrestamo(BigDecimal montoPrestamo) {
        this.montoPrestamo = montoPrestamo;
    }

    public String getPlazoPrestamo() {
        return plazoPrestamo;
    }

    public void setPlazoPrestamo(String plazoPrestamo) {
        this.plazoPrestamo = plazoPrestamo;
    }

    public Date getFechaConsecionPrestamo() {
        return fechaConsecionPrestamo;
    }

    public void setFechaConsecionPrestamo(Date fechaConsecionPrestamo) {
        this.fechaConsecionPrestamo = fechaConsecionPrestamo;
    }

    public Integer getPorcentajeExonPrestamo() {
        return porcentajeExonPrestamo;
    }

    public void setPorcentajeExonPrestamo(Integer porcentajeExonPrestamo) {
        this.porcentajeExonPrestamo = porcentajeExonPrestamo;
    }

    public String getNumeroTramite() {
        return numeroTramite;
    }

    public void setNumeroTramite(String numeroTramite) {
        this.numeroTramite = numeroTramite;
    }

    public Integer getEstadoPrestamo() {
        return estadoPrestamo;
    }

    public void setEstadoPrestamo(Integer estadoPrestamo) {
        this.estadoPrestamo = estadoPrestamo;
    }

    public String getComentarioEstadoPrestamo() {
        return comentarioEstadoPrestamo;
    }

    public void setComentarioEstadoPrestamo(String comentarioEstadoPrestamo) {
        this.comentarioEstadoPrestamo = comentarioEstadoPrestamo;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public Long getCodigoPrestamo() {
        return codigoPrestamo;
    }

    public void setCodigoPrestamo(Long codigoPrestamo) {
        this.codigoPrestamo = codigoPrestamo;
    }

    public BigDecimal getMontoInicialPrestamo() {
        return montoInicialPrestamo;
    }

    public void setMontoInicialPrestamo(BigDecimal montoInicialPrestamo) {
        this.montoInicialPrestamo = montoInicialPrestamo;
    }

    public BigDecimal getTasaInteresPrestamo() {
        return tasaInteresPrestamo;
    }

    public void setTasaInteresPrestamo(BigDecimal tasaInteresPrestamo) {
        this.tasaInteresPrestamo = tasaInteresPrestamo;
    }

    public BigDecimal getSaldo2013() {
        return saldo2013;
    }

    public void setSaldo2013(BigDecimal saldo2013) {
        this.saldo2013 = saldo2013;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public FinanPrestamo getCodFinanPrestamo() {
        return codFinanPrestamo;
    }

    public void setCodFinanPrestamo(FinanPrestamo codFinanPrestamo) {
        this.codFinanPrestamo = codFinanPrestamo;
    }

    public String getModalidadPrestamo() {
        return modalidadPrestamo;
    }

    public void setModalidadPrestamo(String modalidadPrestamo) {
        this.modalidadPrestamo = modalidadPrestamo;
    }

    public BigDecimal getMontoPrecancelacion() {
        return montoPrecancelacion;
    }

    public void setMontoPrecancelacion(BigDecimal montoPrecancelacion) {
        this.montoPrecancelacion = montoPrecancelacion;
    }

    public String getPlazoPrecancelacion() {
        return plazoPrecancelacion;
    }

    public void setPlazoPrecancelacion(String plazoPrecancelacion) {
        this.plazoPrecancelacion = plazoPrecancelacion;
    }

    public Date getFechaActSaldo() {
        return fechaActSaldo;
    }

    public void setFechaActSaldo(Date fechaActSaldo) {
        this.fechaActSaldo = fechaActSaldo;
    }

    public String getEstadoActSaldo() {
        return estadoActSaldo;
    }

    public void setEstadoActSaldo(String estadoActSaldo) {
        this.estadoActSaldo = estadoActSaldo;
    }

    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    public String getUsuarioActSaldo() {
        return usuarioActSaldo;
    }

    public void setUsuarioActSaldo(String usuarioActSaldo) {
        this.usuarioActSaldo = usuarioActSaldo;
    }

    public List<FinanSaldoPrestamo> getFinanSaldoPrestamos() {
        return finanSaldoPrestamos;
    }

    public void setFinanSaldoPrestamos(List<FinanSaldoPrestamo> finanSaldoPrestamos) {
        this.finanSaldoPrestamos = finanSaldoPrestamos;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigoPrestamo != null ? codigoPrestamo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FinanPrestamoPredio)) {
            return false;
        }
        FinanPrestamoPredio other = (FinanPrestamoPredio) object;
        if ((this.codigoPrestamo == null && other.codigoPrestamo != null) || (this.codigoPrestamo != null && !this.codigoPrestamo.equals(other.codigoPrestamo))) {
            return false;
        }
        return true;
    }

    public String getCodCatastralPredio() {
        return codCatastralPredio;
    }

    public void setCodCatastralPredio(String codCatastralPredio) {
        this.codCatastralPredio = codCatastralPredio;
    }

    @Override
    public String toString() {
        return "FinanPrestamoPredio[ codigoPrestamo=" + codigoPrestamo + " ]";
    }

}
