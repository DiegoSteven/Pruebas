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

/**
 * @author OrigamiV2
 */
@Entity
@Table(name = "cat_predio_fusion_division", schema = EsquemaConfig.APP1)

public class CatPredioFusionDivision implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "estado")
    private Boolean estado;

    @JoinColumn(name = "predio_raiz", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private CatPredio predioRaiz;
    @JoinColumn(name = "predio_resultante", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private CatPredio predioResultante;

    @JoinColumn(name = "tipo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem tipo;

    /**
     *
     */
    public CatPredioFusionDivision() {
    }

    /**
     * @param id
     */
    public CatPredioFusionDivision(Long id) {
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
    public CatPredio getPredioRaiz() {
        return predioRaiz;
    }

    /**
     * @param predioRaiz
     */
    public void setPredioRaiz(CatPredio predioRaiz) {
        this.predioRaiz = predioRaiz;
    }

    /**
     * @return
     */
    public CatPredio getPredioResultante() {
        return predioResultante;
    }

    /**
     * @param predioResultante
     */
    public void setPredioResultante(CatPredio predioResultante) {
        this.predioResultante = predioResultante;
    }

    /**
     * @return
     */
    public CtlgItem getTipo() {
        return tipo;
    }

    /**
     * @param tipo
     */
    public void setTipo(CtlgItem tipo) {
        this.tipo = tipo;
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
        if (!(object instanceof CatPredioFusionDivision)) {
            return false;
        }
        CatPredioFusionDivision other = (CatPredioFusionDivision) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatPredioFusionDivision[ id=" + id + " ]";
    }

}
