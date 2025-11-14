/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * @author Joao Sanga
 */
@Entity
@Table(name = "cat_categorias_predio", schema = EsquemaConfig.APP1)
public class CatCategoriasPredio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "es_automatico")
    private Boolean esAutomatico;
    @Column(name = "titulos")
    private Integer titulos;
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Column(name = "fecha_ingreso")
    private Date fechaIngreso;
    @Column(name = "estado")
    private Boolean estado;
    @Column(name = "codigo")
    private String codigo;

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
    public Boolean getEsAutomatico() {
        return esAutomatico;
    }

    /**
     * @param esAutomatico
     */
    public void setEsAutomatico(Boolean esAutomatico) {
        this.esAutomatico = esAutomatico;
    }

    /**
     * @return
     */
    public Integer getTitulos() {
        return titulos;
    }

    /**
     * @param titulos
     */
    public void setTitulos(Integer titulos) {
        this.titulos = titulos;
    }

    /**
     * @return
     */
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    /**
     * @param nombreUsuario
     */
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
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
        int hash = 3;
        hash = 67 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final CatCategoriasPredio other = (CatCategoriasPredio) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatCategoriasPredio{" + "id=" + id + '}';
    }

}
