/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * @author Angel Navarro
 */
@Entity
@Table(name = "ente_secuencia", schema = EsquemaConfig.SECUENCIAS)

public class EnteSecuencia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "anio", columnDefinition = "bigint")
    private BigInteger anio;
    @Column(name = "secuencia", columnDefinition = "bigint")
    private BigInteger secuencia;

    /**
     *
     */
    public EnteSecuencia() {
    }

    /**
     * @param id
     */
    public EnteSecuencia(Long id) {
        this.id = id;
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
    public BigInteger getAnio() {
        return anio;
    }

    /**
     * @param anio
     */
    public void setAnio(BigInteger anio) {
        this.anio = anio;
    }

    /**
     * @return
     */
    public BigInteger getSecuencia() {
        return secuencia;
    }

    /**
     * @param secuencia
     */
    public void setSecuencia(BigInteger secuencia) {
        this.secuencia = secuencia;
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
        if (!(object instanceof EnteSecuencia)) {
            return false;
        }
        EnteSecuencia other = (EnteSecuencia) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "EnteSecuencia[ id=" + id + " ]";
    }

}
