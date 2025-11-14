/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_parroquia", schema = EsquemaConfig.APP1)


public class CatParroquia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @Column(name = "codigo_parroquia", columnDefinition = "bigint")
    private BigInteger codigoParroquia;
    @Column(name = "descripcion", length = 60)
    @Expose
    private String descripcion;
    @Column(name = "tipo", length = 3)
    private String tipo;
    @Column(name = "estado")
    private Boolean estado = true;
    @Column(name = "cod_nac")
    @Expose
    private Short codNac;
    @JoinColumn(name = "id_canton", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatCanton idCanton;

    /**
     *
     */
    public CatParroquia() {
    }

    /**
     * @param id
     */
    public CatParroquia(Long id) {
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
    public BigInteger getCodigoParroquia() {
        return codigoParroquia;
    }

    /**
     * @param codigoParroquia
     */
    public void setCodigoParroquia(BigInteger codigoParroquia) {
        this.codigoParroquia = codigoParroquia;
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
    public Short getCodNac() {
        return codNac;
    }

    /**
     * @param codNac
     */
    public void setCodNac(Short codNac) {
        this.codNac = codNac;
    }

    /**
     * @return
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * @param tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * @return
     */
    public CatCanton getIdCanton() {
        return idCanton;
    }

    /**
     * @param idCanton
     */
    public void setIdCanton(CatCanton idCanton) {
        this.idCanton = idCanton;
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
        if (!(object instanceof CatParroquia other)) {
            return false;
        }
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "CatParroquia[ id=" + id + " ]";
    }

}
