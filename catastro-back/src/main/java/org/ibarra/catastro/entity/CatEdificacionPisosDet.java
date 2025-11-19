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
import org.ibarra.catastro.config.CatPredioEdificacionDeserializer;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author Ing. Carlos Loor
 */
@Report(description = "Niveles del bloque")
@Entity
@Table(name = "cat_edificacion_pisos_det", schema = EsquemaConfig.APP1)

public class CatEdificacionPisosDet implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Expose
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "piso", nullable = false)
    @Expose
    private int piso;
    @ReportField(description = "Area")
    @Column(name = "area", precision = 14, scale = 4)
    @Expose
    private BigDecimal area = BigDecimal.ZERO;
    @Column(name = "anio")
    @Expose
    private Integer anio;
    @Column(name = "estructura")
    @Expose
    private Boolean estructura;
    @Column(name = "acabados")
    @Expose
    private Boolean acabados;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    @Expose
    @ReportField(description = "Fecha de Creacion")
    private Date fecCre;
    @Column(name = "estado")
    @Expose
    @ReportField(description = "Estado", filter = "A")
    private String estado;
    @JoinColumn(name = "edificacion", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @ReportField(description = "Edificacion", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JsonSerialize(using = CatPredioEdificacionDeserializer.class)
    private CatPredioEdificacion edificacion;
    @ReportField(description = "Nivel", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "nivel", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem nivel;
    @Transient
    private Boolean existeDbGrafica = Boolean.TRUE;

    /**
     *
     */
    public CatEdificacionPisosDet() {
    }

    /**
     * @param id
     */
    public CatEdificacionPisosDet(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param piso
     */
    public CatEdificacionPisosDet(Long id, int piso) {
        this.id = id;
        this.piso = piso;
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
    public int getPiso() {
        return piso;
    }

    /**
     * @param piso
     */
    public void setPiso(int piso) {
        this.piso = piso;
    }

    /**
     * @return
     */
    public BigDecimal getArea() {
        return area;
    }

    /**
     * @param area
     */
    public void setArea(BigDecimal area) {
        this.area = area;
    }

    /**
     * @return
     */
    public Integer getAnio() {
        return anio;
    }

    /**
     * @param anio
     */
    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    /**
     * @return
     */
    public Boolean getEstructura() {
        return estructura;
    }

    /**
     * @param estructura
     */
    public void setEstructura(Boolean estructura) {
        this.estructura = estructura;
    }

    /**
     * @return
     */
    public Boolean getAcabados() {
        return acabados;
    }

    /**
     * @param acabados
     */
    public void setAcabados(Boolean acabados) {
        this.acabados = acabados;
    }

    /**
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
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
    public CatPredioEdificacion getEdificacion() {
        return edificacion;
    }

    /**
     * @param edificacion
     */
    public void setEdificacion(CatPredioEdificacion edificacion) {
        this.edificacion = edificacion;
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
        if (!(object instanceof CatEdificacionPisosDet)) {
            return false;
        }
        CatEdificacionPisosDet other = (CatEdificacionPisosDet) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatEdificacionPisosDet[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public CtlgItem getNivel() {
        return nivel;
    }

    /**
     * @param nivel
     */
    public void setNivel(CtlgItem nivel) {
        this.nivel = nivel;
    }

    /**
     * @return
     */
    public Boolean getExisteDbGrafica() {
        return existeDbGrafica;
    }

    /**
     * @param existeDbGrafica
     */
    public void setExisteDbGrafica(Boolean existeDbGrafica) {
        this.existeDbGrafica = existeDbGrafica;
    }

}
