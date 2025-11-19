/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Angel Navarro
 * @date 26/07/2016
 */



public class ParteRecaudaciones implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    
    private Long id;
    
    
    private String codigo;
    
    
    private String descripcion;
    
    
    private String ctaTransaccion;
    
    
    private int orden;
    
    private Integer padre;
    
    private Integer tipo;
    
    private Boolean anioAnterior;

    
    private BigDecimal valor = BigDecimal.ZERO;

    /**
     *
     */
    public ParteRecaudaciones() {
    }

    /**
     *
     * @param id
     */
    public ParteRecaudaciones(Long id) {
        this.id = id;
    }

    /**
     *
     * @param id
     * @param orden
     */
    public ParteRecaudaciones(Long id, int orden) {
        this.id = id;
        this.orden = orden;
    }

    /**
     *
     * @return
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     *
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     *
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     *
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     *
     * @return
     */
    public String getCtaTransaccion() {
        return ctaTransaccion;
    }

    /**
     *
     * @param ctaTransaccion
     */
    public void setCtaTransaccion(String ctaTransaccion) {
        this.ctaTransaccion = ctaTransaccion;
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
    public int getOrden() {
        return orden;
    }

    /**
     *
     * @param orden
     */
    public void setOrden(int orden) {
        this.orden = orden;
    }

    /**
     *
     * @return
     */
    public Integer getPadre() {
        return padre;
    }

    /**
     *
     * @param padre
     */
    public void setPadre(Integer padre) {
        this.padre = padre;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     *
     * @param valor
     */
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    /**
     *
     * @return
     */
    public Integer getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }

    /**
     *
     * @return
     */
    public Boolean getAnioAnterior() {
        return anioAnterior;
    }

    /**
     *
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
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
//        if (!(object instanceof ParteRecaudaciones)) {
//            return false;
//        }
//        ParteRecaudaciones other = (ParteRecaudaciones) object;
//        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
//            return false;
//        }
//        return true;
        if ((object instanceof ParteRecaudaciones)) {
            ParteRecaudaciones other = (ParteRecaudaciones) object;
            if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
                return false;
            }
        } else if ((object instanceof com.origami.sgm.entities.models.ParteRecaudaciones)) {
            com.origami.sgm.entities.models.ParteRecaudaciones other = (com.origami.sgm.entities.models.ParteRecaudaciones) object;
            if ((this.id == null && other.getId() != null) || (this.id != null && !(this.id == other.getId().longValue()))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ParteRecaudaciones[ id=" + id + " ]";
    }

}
