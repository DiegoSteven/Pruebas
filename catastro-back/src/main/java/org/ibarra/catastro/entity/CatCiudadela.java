/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import com.origami.annotations.Report;
import com.origami.annotations.ReportField;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author AngelNavarro
 */
@Report(description = "Espacio urbano / rural", isCatatalog = true, showTree = false)
@Entity
@Table(name = "cat_ciudadela", schema = EsquemaConfig.APP1)

public class CatCiudadela implements Serializable {


    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @JoinColumn(name = "ubicacion", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatUbicacion ubicacion;
    @Column(name = "fondo_tipo", precision = 15, scale = 2)
    private BigDecimal fondoTipo;
    @Column(name = "frente_tipo", precision = 15, scale = 2)
    private BigDecimal frenteTipo;
    @Column(name = "codigo")
    private Short codigo;
    @ReportField(description = "Nombre")
    @Column(name = "nombre", length = 80)
    @Expose
    private String nombre;
    @Column(name = "estado")
    private Boolean estado = true;
    @JoinColumn(name = "cod_tipo_conjunto", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatTipoConjunto codTipoConjunto;
    @JoinColumn(name = "cod_parroquia", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatParroquia codParroquia;

    /**
     *
     */
    public CatCiudadela() {
    }

    /**
     * @param id
     */
    public CatCiudadela(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     */
    public CatCiudadela(Long id, String nombre) {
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
    public Short getCodigo() {
        return codigo;
    }

    /**
     * @param codigo
     */
    public void setCodigo(Short codigo) {
        this.codigo = codigo;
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
    public CatTipoConjunto getCodTipoConjunto() {
        return codTipoConjunto;
    }

    /**
     * @param codTipoConjunto
     */
    public void setCodTipoConjunto(CatTipoConjunto codTipoConjunto) {
        this.codTipoConjunto = codTipoConjunto;
    }

    /**
     * @return
     */
    public CatParroquia getCodParroquia() {
        return codParroquia;
    }

    /**
     * @param codParroquia
     */
    public void setCodParroquia(CatParroquia codParroquia) {
        this.codParroquia = codParroquia;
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
        if (!(object instanceof CatCiudadela)) {
            return false;
        }
        CatCiudadela other = (CatCiudadela) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "" + id + " ";
    }

    /**
     * @return
     */
    public BigDecimal getFondoTipo() {
        return fondoTipo;
    }

    /**
     * @param fondoTipo
     */
    public void setFondoTipo(BigDecimal fondoTipo) {
        this.fondoTipo = fondoTipo;
    }

    /**
     * @return
     */
    public BigDecimal getFrenteTipo() {
        return frenteTipo;
    }

    /**
     * @param frenteTipo
     */
    public void setFrenteTipo(BigDecimal frenteTipo) {
        this.frenteTipo = frenteTipo;
    }

    /**
     * @return
     */
    public CatUbicacion getUbicacion() {
        return ubicacion;
    }

    /**
     * @param ubicacion
     */
    public void setUbicacion(CatUbicacion ubicacion) {
        this.ubicacion = ubicacion;
    }

}
