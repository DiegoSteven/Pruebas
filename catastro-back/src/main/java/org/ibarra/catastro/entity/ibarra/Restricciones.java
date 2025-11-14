/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.ibarra;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * @author Origami13
 */
@Entity
@Table(name = "restricciones", schema = EsquemaConfig.CATASTRO)

public class Restricciones implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "codigo_restriccion", nullable = false)
    private Integer codigoRestriccion;
    @Column(name = "descripcion_restriccion")
    private String descripcionRestriccion;
    @Column(name = "estado_restricion")
    private String estadoRestricion;
    @Column(name = "exo_ipu")
    private BigInteger exoIpu;
    @Column(name = "exo_bomberos")
    private BigInteger exoBomberos;
    @Column(name = "exo_seguridad")
    private BigInteger exoSeguridad;
    @Column(name = "exo_comentario")
    private String exoComentario;

    /**
     *
     */
    public Restricciones() {
    }

    /**
     * @param codigoRestriccion
     */
    public Restricciones(Integer codigoRestriccion) {
        this.codigoRestriccion = codigoRestriccion;
    }

    /**
     * @return
     */
    public Integer getCodigoRestriccion() {
        return codigoRestriccion;
    }

    /**
     * @param codigoRestriccion
     */
    public void setCodigoRestriccion(Integer codigoRestriccion) {
        this.codigoRestriccion = codigoRestriccion;
    }

    /**
     * @return
     */
    public String getDescripcionRestriccion() {
        return descripcionRestriccion;
    }

    /**
     * @param descripcionRestriccion
     */
    public void setDescripcionRestriccion(String descripcionRestriccion) {
        this.descripcionRestriccion = descripcionRestriccion;
    }

    /**
     * @return
     */
    public String getEstadoRestricion() {
        return estadoRestricion;
    }

    /**
     * @param estadoRestricion
     */
    public void setEstadoRestricion(String estadoRestricion) {
        this.estadoRestricion = estadoRestricion;
    }

    /**
     * @return
     */
    public BigInteger getExoIpu() {
        return exoIpu;
    }

    /**
     * @param exoIpu
     */
    public void setExoIpu(BigInteger exoIpu) {
        this.exoIpu = exoIpu;
    }

    /**
     * @return
     */
    public BigInteger getExoBomberos() {
        return exoBomberos;
    }

    /**
     * @param exoBomberos
     */
    public void setExoBomberos(BigInteger exoBomberos) {
        this.exoBomberos = exoBomberos;
    }

    /**
     * @return
     */
    public BigInteger getExoSeguridad() {
        return exoSeguridad;
    }

    /**
     * @param exoSeguridad
     */
    public void setExoSeguridad(BigInteger exoSeguridad) {
        this.exoSeguridad = exoSeguridad;
    }

    /**
     * @return
     */
    public String getExoComentario() {
        return exoComentario;
    }

    /**
     * @param exoComentario
     */
    public void setExoComentario(String exoComentario) {
        this.exoComentario = exoComentario;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigoRestriccion != null ? codigoRestriccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Restricciones other)) {
            return false;
        }
        return (this.codigoRestriccion != null || other.codigoRestriccion == null) && (this.codigoRestriccion == null || this.codigoRestriccion.equals(other.codigoRestriccion));
    }

    @Override
    public String toString() {
        return "Restricciones[ codigoRestriccion=" + codigoRestriccion + " ]";
    }

}
