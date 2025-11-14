/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author AngelNavarro
 */
@Report(description = "Característica")
@Entity
@Table(name = "cat_edf_prop", schema = EsquemaConfig.APP1)
public class CatEdfProp implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @ReportField(description = "Nombre caracteristica")
    @Column(name = "nombre", nullable = false)
    @Expose
    private String nombre;
    @Column(name = "peso", precision = 15, scale = 5)
    @ReportField(description = "Factor caracteristica")
    private BigDecimal peso;
    @ReportField(description = "Orden caracteristica")
    @Column(name = "orden", columnDefinition = "bigint")
    @Expose
    private BigInteger orden;
    @Column(name = "tipo_estruc")
    @Expose
    private String tipoEstruc;
    @ReportField(description = "Categoria", type = FieldType.COLLECTION_ONE_TO_ONE)
    @Expose
    @JoinColumn(name = "categoria", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private CatEdfCategProp categoria;

    /**
     *
     */
    public CatEdfProp() {
    }

    /**
     * @param id
     */
    public CatEdfProp(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     */
    public CatEdfProp(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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
    public BigDecimal getPeso() {
        return peso;
    }

    /**
     * @param peso
     */
    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    /**
     * @return
     */
    public CatEdfCategProp getCategoria() {
        return categoria;
    }

    /**
     * @param categoria
     */
    public void setCategoria(CatEdfCategProp categoria) {
        this.categoria = categoria;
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
        if (!(object instanceof CatEdfProp other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "CatEdfProp[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public String getTipoEstruc() {
        return tipoEstruc;
    }

    /**
     * @param tipoEstruc
     */
    public void setTipoEstruc(String tipoEstruc) {
        this.tipoEstruc = tipoEstruc;
    }

}
