/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;


import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.Objects;

/**
 * @author Origami13
 */
@Entity
@Table(name = "restricion_predio", schema = EsquemaConfig.CATASTRO)
public class RestricionPredio implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "predio")
    private BigInteger predio;
    @Column(name = "valor")
    private Integer valor;
    @Column(name = "porcentaje_paga")
    private BigDecimal porcentajePaga;
    @Column(name = "porcentaje_nopaga")
    private BigDecimal porcentajeNopaga;
    @Column(name = "exonerado")
    private Integer exonerado;
    @Column(name = "comentario")
    private String comentario;
    @Column(name = "numero_tramite")
    private String numeroTramite;
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.DATE)
    private Date fechaInicio;
    @Column(name = "fecha_final")
    @Temporal(TemporalType.DATE)
    private Date fechaFinal;
    @Column(name = "usuario_ingreso")
    private String usuarioIngreso;
    @Column(name = "fecha_ingreso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaIngreso;
    @JoinColumn(name = "codigo_restriccion", referencedColumnName = "codigo_restriccion", nullable = false, insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Restricciones restricciones;
    @Column(name = "cod_catastral_predio", nullable = false)
    private String codCatastralPredio;
    @Column(name = "codigo_restriccion", nullable = false)
    private int codigoRestriccion;
    @Column(name = "estado")
    private String estado;
    @Column(name = "fecha_inac")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInac;
    @Column(name = "usuario_inac", length = 30)
    private String usuarioInac;

    /**
     *
     */
    public RestricionPredio() {
    }

    public RestricionPredio(String codCatastralPredio, int codigoRestriccion) {
        this.codCatastralPredio = codCatastralPredio;
        this.codigoRestriccion = codigoRestriccion;
    }

    /**
     * @return
     */
    public BigInteger getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(BigInteger predio) {
        this.predio = predio;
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
    public Integer getValor() {
        return valor;
    }

    /**
     * @param valor
     */
    public void setValor(Integer valor) {
        this.valor = valor;
    }

    /**
     * @return
     */
    public BigDecimal getPorcentajePaga() {
        return porcentajePaga;
    }

    /**
     * @param porcentajePaga
     */
    public void setPorcentajePaga(BigDecimal porcentajePaga) {
        this.porcentajePaga = porcentajePaga;
    }

    /**
     * @return
     */
    public BigDecimal getPorcentajeNopaga() {
        return porcentajeNopaga;
    }

    /**
     * @param porcentajeNopaga
     */
    public void setPorcentajeNopaga(BigDecimal porcentajeNopaga) {
        this.porcentajeNopaga = porcentajeNopaga;
    }

    /**
     * @return
     */
    public Integer getExonerado() {
        return exonerado;
    }

    /**
     * @param exonerado
     */
    public void setExonerado(Integer exonerado) {
        this.exonerado = exonerado;
    }

    /**
     * @return
     */
    public String getComentario() {
        return comentario;
    }

    /**
     * @param comentario
     */
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    /**
     * @return
     */
    public String getNumeroTramite() {
        return numeroTramite;
    }

    /**
     * @param numeroTramite
     */
    public void setNumeroTramite(String numeroTramite) {
        this.numeroTramite = numeroTramite;
    }

    /**
     * @return
     */
    public Date getFechaInicio() {
        return fechaInicio;
    }

    /**
     * @param fechaInicio
     */
    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     * @return
     */
    public Date getFechaFinal() {
        return fechaFinal;
    }

    /**
     * @param fechaFinal
     */
    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    /**
     * @return
     */
    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    /**
     * @param usuarioIngreso
     */
    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    /**
     * @return
     */
    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * @param fechaIngreso
     */
    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * @return
     */
    public Restricciones getRestricciones() {
        return restricciones;
    }

    /**
     * @param restricciones
     */
    public void setRestricciones(Restricciones restricciones) {
        this.restricciones = restricciones;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 19 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final RestricionPredio other = (RestricionPredio) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "RestricionPredio[ restricionPredioPK=" + codCatastralPredio + " ]";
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
    public int getCodigoRestriccion() {
        return codigoRestriccion;
    }

    /**
     * @param codigoRestriccion
     */
    public void setCodigoRestriccion(int codigoRestriccion) {
        this.codigoRestriccion = codigoRestriccion;
    }

    public Date getFechaInac() {
        return fechaInac;
    }

    public void setFechaInac(Date fechaInac) {
        this.fechaInac = fechaInac;
    }

    public String getUsuarioInac() {
        return usuarioInac;
    }

    public void setUsuarioInac(String usuarioInac) {
        this.usuarioInac = usuarioInac;
    }
}
