/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities.ibarra;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.Objects;

/**
 *
 * @author Origami13
 */


public class RestricionPredio implements Serializable {

    private static final long serialVersionUID = 1L;





    private Long id;

    private BigInteger predio;

    private Integer valor;

    private BigDecimal porcentajePaga;

    private BigDecimal porcentajeNopaga;

    private Integer exonerado;

    private String comentario;

    private String numeroTramite;

    
    private Date fechaInicio;

    
    private Date fechaFinal;

    private String usuarioIngreso;

    
    private Date fechaIngreso;
    
    
    private Restricciones restricciones;

    private String codCatastralPredio;


    private int codigoRestriccion;

    private String estado;

    
    private Date fechaInac;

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
     *
     * @return
     */
    public BigInteger getPredio() {
        return predio;
    }

    /**
     *
     * @param predio
     */
    public void setPredio(BigInteger predio) {
        this.predio = predio;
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
    public Integer getValor() {
        return valor;
    }

    /**
     *
     * @param valor
     */
    public void setValor(Integer valor) {
        this.valor = valor;
    }

    /**
     *
     * @return
     */
    public BigDecimal getPorcentajePaga() {
        return porcentajePaga;
    }

    /**
     *
     * @param porcentajePaga
     */
    public void setPorcentajePaga(BigDecimal porcentajePaga) {
        this.porcentajePaga = porcentajePaga;
    }

    /**
     *
     * @return
     */
    public BigDecimal getPorcentajeNopaga() {
        return porcentajeNopaga;
    }

    /**
     *
     * @param porcentajeNopaga
     */
    public void setPorcentajeNopaga(BigDecimal porcentajeNopaga) {
        this.porcentajeNopaga = porcentajeNopaga;
    }

    /**
     *
     * @return
     */
    public Integer getExonerado() {
        return exonerado;
    }

    /**
     *
     * @param exonerado
     */
    public void setExonerado(Integer exonerado) {
        this.exonerado = exonerado;
    }

    /**
     *
     * @return
     */
    public String getComentario() {
        return comentario;
    }

    /**
     *
     * @param comentario
     */
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    /**
     *
     * @return
     */
    public String getNumeroTramite() {
        return numeroTramite;
    }

    /**
     *
     * @param numeroTramite
     */
    public void setNumeroTramite(String numeroTramite) {
        this.numeroTramite = numeroTramite;
    }

    /**
     *
     * @return
     */
    public Date getFechaInicio() {
        return fechaInicio;
    }

    /**
     *
     * @param fechaInicio
     */
    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     *
     * @return
     */
    public Date getFechaFinal() {
        return fechaFinal;
    }

    /**
     *
     * @param fechaFinal
     */
    public void setFechaFinal(Date fechaFinal) {
        this.fechaFinal = fechaFinal;
    }

    /**
     *
     * @return
     */
    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    /**
     *
     * @param usuarioIngreso
     */
    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    /**
     *
     * @return
     */
    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     *
     * @param fechaIngreso
     */
    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     *
     * @return
     */
    public Restricciones getRestricciones() {
        return restricciones;
    }

    /**
     *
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
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "RestricionPredio[ restricionPredioPK=" + codCatastralPredio + " ]";
    }

    /**
     *
     * @return
     */
    public String getCodCatastralPredio() {
        return codCatastralPredio;
    }

    /**
     *
     * @param codCatastralPredio
     */
    public void setCodCatastralPredio(String codCatastralPredio) {
        this.codCatastralPredio = codCatastralPredio;
    }

    /**
     *
     * @return
     */
    public int getCodigoRestriccion() {
        return codigoRestriccion;
    }

    /**
     *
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
