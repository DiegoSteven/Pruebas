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
import java.math.BigDecimal;
import java.util.Collection;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_edf_categ_prop", schema = EsquemaConfig.APP1)

public class CatEdfCategProp implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @Column(name = "nombre", nullable = false, length = 60)
    @Expose
    @ReportField(description = "Nombre categoria")
    private String nombre;
    @Column(name = "is_porcentual", nullable = false)
    private boolean isPorcentual;
    @Column(name = "gui_orden", nullable = false)
    @Expose
    private short guiOrden;
    @Column(name = "peso", precision = 15, scale = 6)
    private BigDecimal peso;
    @Column(name = "tipo_estruc")
    @Expose
    private String tipoEstruc;

    @Transient
    private Collection<CatEdfProp> catEdfPropCollection1;

    /**
     *
     */
    public CatEdfCategProp() {
    }

    /**
     * @param id
     */
    public CatEdfCategProp(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     * @param isPorcentual
     * @param guiOrden
     */
    public CatEdfCategProp(Long id, String nombre, boolean isPorcentual, short guiOrden) {
        this.id = id;
        this.nombre = nombre;
        this.isPorcentual = isPorcentual;
        this.guiOrden = guiOrden;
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
    public boolean getIsPorcentual() {
        return isPorcentual;
    }

    /**
     * @param isPorcentual
     */
    public void setIsPorcentual(boolean isPorcentual) {
        this.isPorcentual = isPorcentual;
    }

    /**
     * @return
     */
    public short getGuiOrden() {
        return guiOrden;
    }

    /**
     * @param guiOrden
     */
    public void setGuiOrden(short guiOrden) {
        this.guiOrden = guiOrden;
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
    public String getTipoEstruc() {
        return tipoEstruc;
    }

    /**
     * @param tipoEstruc
     */
    public void setTipoEstruc(String tipoEstruc) {
        this.tipoEstruc = tipoEstruc;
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
        if (!(object instanceof CatEdfCategProp other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "CatEdfCategProp[ id=" + id + " ]";
    }


    /**
     * @return
     */
    public Collection<CatEdfProp> getCatEdfPropCollection1() {
        return catEdfPropCollection1;
    }

    /**
     * @param catEdfPropCollection1
     */
    public void setCatEdfPropCollection1(Collection<CatEdfProp> catEdfPropCollection1) {
        this.catEdfPropCollection1 = catEdfPropCollection1;
    }

}
