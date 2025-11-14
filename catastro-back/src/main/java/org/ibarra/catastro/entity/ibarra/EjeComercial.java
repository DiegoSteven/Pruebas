/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;

import jakarta.persistence.*;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author Angel Navarro
 * @date Jan 26, 2018
 */
@Entity
@Table(name = "eje_comercial", schema = "valoracion")
public class EjeComercial implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(length = 5)
    private String codigo;
    private BigDecimal valor;
    @Column(length = 100)
    private String descripcion;
    @Column(nullable = false)
    private Integer estado = 1;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;
    @Column(name = "observaciones")
    private String observaciones;

    /**
     *
     */
    public EjeComercial() {
    }

    /**
     * @param id
     */
    public EjeComercial(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param estado
     */
    public EjeComercial(Long id, Integer estado) {
        this.id = id;
        this.estado = estado;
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
    public Integer getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Integer estado) {
        this.estado = estado;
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
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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
        if (!(object instanceof EjeComercial other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "EjeComercial[ id=" + id + " ]";
    }

}
