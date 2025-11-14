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
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_categorias_construccion_valores", schema = EsquemaConfig.APP1)
public class CatCategoriasConstruccionValores implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "anio_desde")
    private Integer anioDesde;
    @Column(name = "anio_hasta")
    private Integer anioHasta;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_mt2", precision = 15, scale = 2)
    private BigDecimal valorMt2;
    @JoinColumn(name = "categoria", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatCategoriasConstruccion categoria;

    /**
     *
     */
    public CatCategoriasConstruccionValores() {
    }

    /**
     * @param id
     */
    public CatCategoriasConstruccionValores(Long id) {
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
    public Integer getAnioDesde() {
        return anioDesde;
    }

    /**
     * @param anioDesde
     */
    public void setAnioDesde(Integer anioDesde) {
        this.anioDesde = anioDesde;
    }

    /**
     * @return
     */
    public Integer getAnioHasta() {
        return anioHasta;
    }

    /**
     * @param anioHasta
     */
    public void setAnioHasta(Integer anioHasta) {
        this.anioHasta = anioHasta;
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
    public CatCategoriasConstruccion getCategoria() {
        return categoria;
    }

    /**
     * @param categoria
     */
    public void setCategoria(CatCategoriasConstruccion categoria) {
        this.categoria = categoria;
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
        if (!(object instanceof CatCategoriasConstruccionValores)) {
            return false;
        }
        CatCategoriasConstruccionValores other = (CatCategoriasConstruccionValores) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "CatCategoriasConstruccionValores[ id=" + id + " ]";
    }

}
