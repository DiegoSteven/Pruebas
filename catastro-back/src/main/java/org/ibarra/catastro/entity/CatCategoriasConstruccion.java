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
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_categorias_construccion", schema = EsquemaConfig.APP1)
public class CatCategoriasConstruccion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @Column(name = "codigo_categoria")
    @Expose
    private Integer codigoCategoria;
    @Column(name = "descripcion", length = 100)
    @Expose
    private String descripcion;
    @Column(name = "valor_mt2", precision = 15, scale = 2)
    @Expose
    private BigDecimal valorMt2;
    @Column(name = "fecha_ingreso")
    @Temporal(TemporalType.DATE)
    private Date fechaIngreso;
    @Column(name = "vidautil")
    @Expose
    private Integer vidautil;
    @JoinColumn(name = "usuario", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private AclUser usuario;

    /**
     *
     */
    public CatCategoriasConstruccion() {
    }

    /**
     * @param id
     */
    public CatCategoriasConstruccion(Long id) {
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
    public Integer getCodigoCategoria() {
        return codigoCategoria;
    }

    /**
     * @param codigoCategoria
     */
    public void setCodigoCategoria(Integer codigoCategoria) {
        this.codigoCategoria = codigoCategoria;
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
    public BigDecimal getValorMt2() {
        return valorMt2;
    }

    /**
     * @param valorMt2
     */
    public void setValorMt2(BigDecimal valorMt2) {
        this.valorMt2 = valorMt2;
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
    public Integer getVidautil() {
        return vidautil;
    }

    /**
     * @param vidautil
     */
    public void setVidautil(Integer vidautil) {
        this.vidautil = vidautil;
    }

    /**
     * @return
     */
    public AclUser getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(AclUser usuario) {
        this.usuario = usuario;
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
        if (!(object instanceof CatCategoriasConstruccion)) {
            return false;
        }
        CatCategoriasConstruccion other = (CatCategoriasConstruccion) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "" + id + "";
    }

}
