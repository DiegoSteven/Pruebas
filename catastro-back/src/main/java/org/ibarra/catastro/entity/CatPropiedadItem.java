/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigInteger;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_propiedad_item", schema = EsquemaConfig.APP1, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"codename"})})

public class CatPropiedadItem implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @Column(name = "nombre", nullable = false, length = 100)
    @Expose
    @ReportField(description = "Tenencia")
    private String nombre;
    @Column(name = "codename", nullable = false, length = 20)
    private String codename;
    @Column(name = "orden", columnDefinition = "bigint")
    private BigInteger orden;

    /**
     *
     */
    public CatPropiedadItem() {
    }

    /**
     * @param id
     */
    public CatPropiedadItem(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     * @param codename
     */
    public CatPropiedadItem(Long id, String nombre, String codename) {
        this.id = id;
        this.nombre = nombre;
        this.codename = codename;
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
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return
     */
    public String getCodename() {
        return codename;
    }

    /**
     * @param codename
     */
    public void setCodename(String codename) {
        this.codename = codename;
    }

    /**
     * @return
     */
    public BigInteger getOrden() {
        return orden;
    }

    /**
     * @param orden
     */
    public void setOrden(BigInteger orden) {
        this.orden = orden;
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
        if (!(object instanceof CatPropiedadItem)) {
            return false;
        }
        CatPropiedadItem other = (CatPropiedadItem) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatPropiedadItem[ id=" + id + " ]";
    }

}
