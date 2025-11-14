/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.ibarra.catastro.entity.CatPredio;
import org.ibarra.catastro.entity.models.TasaAmortizacion;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Angel Navarro
 */
@Entity
@Table(name = "finan_prestamo_predio", schema = EsquemaConfig.CATASTRO)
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
@SequenceGenerator(name = EsquemaConfig.CATASTRO + ".seq_finan_prestamo_predio_codigo", sequenceName = "catastro.seq_finan_prestamo_predio_codigo", allocationSize = 1)
public class FinanPrestamoPredio implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.CATASTRO + ".seq_finan_prestamo_predio_codigo")
    @SequenceGenerator(name = EsquemaConfig.CATASTRO + ".seq_finan_prestamo_predio_codigo", sequenceName = "catastro.seq_finan_prestamo_predio_codigo", allocationSize = 1)
    @Column(name = "codigo_prestamo", columnDefinition = "bigint")
    @Expose
    @ReportField(description = "Código de prestamo")
    private Long codigoPrestamo;
    @Column(name = "cod_catastral_predio")
    @Expose
    private String codCatastralPredio;
    @Column(name = "monto_prestamo")
    private BigDecimal montoPrestamo;
    @ReportField(description = "Plazo del prestamo")
    @Column(name = "plazo_prestamo")
    @Expose
    private String plazoPrestamo;
    @Column(name = "fecha_consecion_prestamo")
    @Expose
    @Temporal(TemporalType.DATE)
    @ReportField(description = "Fecha de prestamo")
    private Date fechaConsecionPrestamo;
    @Column(name = "porcentaje_exon_prestamo")
    @Expose
    @ReportField(description = "Porcentaje de prestamo")
    private Integer porcentajeExonPrestamo;
    @ReportField(description = "Número de trámite")
    @Column(name = "numero_tramite")
    @Expose
    private String numeroTramite;
    @Column(name = "estado_prestamo")
    @Expose
    @ReportField(description = "Valor del prestamo")
    private Integer estadoPrestamo;
    @Column(name = "comentario_estado_prestamo")
    @Expose
    @ReportField(description = "Estado del prestamo")
    private String comentarioEstadoPrestamo;
    @Column(name = "fecha_ingreso")
    @Temporal(TemporalType.TIMESTAMP)
    @Expose
    private Date fechaIngreso;
    @Column(name = "monto_inicial_prestamo")
    @Expose
    private BigDecimal montoInicialPrestamo;
    @Column(name = "tasa_interes_prestamo")
    @Expose
    @ReportField(description = "Tasa del trámite")
    private BigDecimal tasaInteresPrestamo;
    @Column(name = "saldo_2013")
    @Expose
    private BigDecimal saldo2013;

    @Column(name = "monto_precancelacion")
    private BigDecimal montoPrecancelacion;
    @Column(name = "plazo_precancelacion")
    @Expose
    private String plazoPrecancelacion;
    @Column(name = "fecha_act_saldo")
    @Expose
    @Temporal(TemporalType.DATE)
    @ReportField(description = "Fecha de actualizacion de saldo")
    private Date fechaActSaldo;
    @Column(name = "estado_act_saldo")
    private String estadoActSaldo;
    @Column(name = "usuario_ingreso")
    private String usuarioIngreso;
    @Column(name = "usuario_act_saldo")
    private String usuarioActSaldo;

    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredio predio;
    @JoinColumn(name = "cod_finan_prestamo", referencedColumnName = "cod_finan_prestamo")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Institucion Prestamo", type = FieldType.COLLECTION_ONE_TO_ONE)
    private FinanPrestamo codFinanPrestamo;

    @Column(name = "modalidad_prestamo")
    @Expose
    @ReportField(description = "Modalidad Prestamo")
    private String modalidadPrestamo;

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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigoPrestamo != null ? codigoPrestamo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FinanPrestamoPredio other)) {
            return false;
        }
        return (this.codigoPrestamo != null || other.codigoPrestamo == null) && (this.codigoPrestamo == null || this.codigoPrestamo.equals(other.codigoPrestamo));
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
