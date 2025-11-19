/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import jakarta.persistence.NamedQueries;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author AngelNavarro
 */



public class CatBloqueObraEspecial implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
    
    
    private Long id;
    
    
    private String modificado;
    
    
    private String estado = "A";
    
    private String usuario;
    
    
    private Date fecha;

    
    
    private CtlgItem tipo;
    
    
    private CtlgItem orden;
    
    private BigDecimal cantidad;
    
    private BigDecimal valorUnitario;
    
    
    private CtlgItem conservacion;
    
    
    private CtlgItem edad;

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
    public String getModificado() {
        return modificado;
    }

    /**
     *
     * @param modificado
     */
    public void setModificado(String modificado) {
        this.modificado = modificado;
    }

    /**
     *
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     *
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     *
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     *
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     *
     * @return
     */
    public CtlgItem getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(CtlgItem tipo) {
        this.tipo = tipo;
    }

    /**
     *
     * @return
     */
    public CtlgItem getOrden() {
        return orden;
    }

    /**
     *
     * @param orden
     */
    public void setOrden(CtlgItem orden) {
        this.orden = orden;
    }

    /**
     *
     * @return
     */
    public BigDecimal getCantidad() {
        return cantidad;
    }

    /**
     *
     * @param cantidad
     */
    public void setCantidad(BigDecimal cantidad) {
        this.cantidad = cantidad;
    }

    /**
     *
     * @return
     */
    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    /**
     *
     * @param valorUnitario
     */
    public void setValorUnitario(BigDecimal valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    /**
     *
     * @return
     */
    public CtlgItem getConservacion() {
        return conservacion;
    }

    /**
     *
     * @param conservacion
     */
    public void setConservacion(CtlgItem conservacion) {
        this.conservacion = conservacion;
    }

    /**
     *
     * @return
     */
    public CtlgItem getEdad() {
        return edad;
    }

    /**
     *
     * @param edad
     */
    public void setEdad(CtlgItem edad) {
        this.edad = edad;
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
        if (!(object instanceof CatBloqueObraEspecial)) {
            return false;
        }
        CatBloqueObraEspecial other = (CatBloqueObraEspecial) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatBloqueObraEspecial[ id=" + id + " ]";
    }

}
