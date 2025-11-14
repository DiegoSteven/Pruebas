/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author Angel Navarro
 * @date 26/07/2016
 */
@Entity
@Table(name = "parte_recaudaciones", schema = EsquemaConfig.TEMPORAL)

public class ParteRecaudaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "codigo", length = 50)
    private String codigo;
    @Column(name = "descripcion", length = 4000)
    private String descripcion;
    @Column(name = "cta_transaccion", length = 4000)
    private String ctaTransaccion;
    @Column(name = "orden", nullable = false)
    private int orden;
    @Column(name = "padre")
    private Integer padre;
    @Column(name = "tipo")
    private Integer tipo;
    @Column(name = "anio_anterior")
    private Boolean anioAnterior;

    @Transient
    private BigDecimal valor = BigDecimal.ZERO;

    /**
     *
     */
    public ParteRecaudaciones() {
    }

    /**
     * @param id
     */
    public ParteRecaudaciones(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param orden
     */
    public ParteRecaudaciones(Long id, int orden) {
        this.id = id;
        this.orden = orden;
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
    public String getCtaTransaccion() {
        return ctaTransaccion;
    }

    /**
     * @param ctaTransaccion
     */
    public void setCtaTransaccion(String ctaTransaccion) {
        this.ctaTransaccion = ctaTransaccion;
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
    public int getOrden() {
        return orden;
    }

    /**
     * @param orden
     */
    public void setOrden(int orden) {
        this.orden = orden;
    }

    /**
     * @return
     */
    public Integer getPadre() {
        return padre;
    }

    /**
     * @param padre
     */
    public void setPadre(Integer padre) {
        this.padre = padre;
    }

    /**
     * @return
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     * @param valor
     */
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    /**
     * @return
     */
    public Integer getTipo() {
        return tipo;
    }

    /**
     * @param tipo
     */
    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    /**
     * @return
     */
    public Boolean getAnioAnterior() {
        return anioAnterior;
    }

    /**
     * @param anioAnterior
     */
    public void setAnioAnterior(Boolean anioAnterior) {
        this.anioAnterior = anioAnterior;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }


    @Override
    public String toString() {
        return "ParteRecaudaciones[ id=" + id + " ]";
    }

}
