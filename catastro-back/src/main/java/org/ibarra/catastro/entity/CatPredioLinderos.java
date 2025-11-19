/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.ibarra.catastro.config.CatPredioDeserializer;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;

/**
 * @author Angel Navarro
 */
@Report(description = "Colindantes")
@Entity
@Table(name = "cat_predio_linderos", schema = EsquemaConfig.APP1)
@SequenceGenerator(name = "cat_predio_linderos_id_seq", sequenceName = EsquemaConfig.APP1 + ".cat_predio_linderos_id_seq", allocationSize = 1)

public class CatPredioLinderos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cat_predio_linderos_id_seq")
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @JoinColumn(name = "predio", nullable = false, referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;
    @JoinColumn(name = "orientacion")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Orientación", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem orientacion;
    @Column(name = "colindante")
    @Expose
    @ReportField(description = "Con")
    private String colindante;
    @Column(name = "estado", length = 1)
    @Expose
    private String estado;
    @JoinColumn(name = "predio_colindante", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @ReportField(description = "Con (Predio colindante)", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatPredio predioColindante;

    /**
     *
     */
    public CatPredioLinderos() {
    }

    /**
     * @param id
     */
    public CatPredioLinderos(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param predio
     */
    public CatPredioLinderos(Long id, CatPredio predio) {
        this.id = id;
        this.predio = predio;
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
    public String getColindante() {
        return colindante;
    }

    /**
     * @param colindante
     */
    public void setColindante(String colindante) {
        this.colindante = colindante;
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public CatPredio getPredioColindante() {
        return predioColindante;
    }

    /**
     * @param predioColindante
     */
    public void setPredioColindante(CatPredio predioColindante) {
        this.predioColindante = predioColindante;
    }

    /**
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     * @return
     */
    public CtlgItem getOrientacion() {
        return orientacion;
    }

    /**
     * @param orientacion
     */
    public void setOrientacion(CtlgItem orientacion) {
        this.orientacion = orientacion;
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
        if (!(object instanceof CatPredioLinderos other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "CatPredioLinderos[ id=" + id + " ]";
    }

}
