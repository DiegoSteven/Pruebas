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
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author OrigamiSolutions
 */
@Report(description = "Tipo de Obra o Inst. Especiales (Obras internas o complementarias)")
@Entity
@Table(name = "cat_predio_obra_interna", schema = EsquemaConfig.APP1)
public class CatPredioObraInterna implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;

    @Column(name = "modificado", length = 20)
    @Expose
    private String modificado;
    @Column(name = "estado", length = 1)
    @Expose
    @ReportField(description = "Estado", filter = "A")
    private String estado = "A";
    @Column(name = "usuario", length = 100)
    @ReportField(description = "Usuario Ingreso")
    private String usuario;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @JoinColumn(name = "predio", referencedColumnName = "id", nullable = false)
    @ManyToOne
    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;
    @Column(name = "avaluo", precision = 12, scale = 2)
    @Expose
    @ReportField(description = "Avaluo")
    private BigDecimal avaluo;
    @JoinColumn(name = "tipo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Tipo de Obra", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tipo;
    @JoinColumn(name = "material", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Material", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem material;
    @Column(name = "area", precision = 12, scale = 2)
    @Expose
    @ReportField(description = "Area(m2)")
    private BigDecimal area;
    @Column(name = "cantidad")
    @Expose
    @ReportField(description = "Cantidad(u)")
    private BigDecimal cantidad;
    @JoinColumn(name = "conservacion", referencedColumnName = "id", nullable = false)
    @ManyToOne
    @Expose
    @ReportField(description = "Estado de Conservación", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem conservacion;
    @JoinColumn(name = "edad", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Edad", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem edad;
    @Column(name = "observaciones", length = 5000)
    @Expose
    @ReportField(description = "Observaciones")
    private String observaciones;
    @Column(name = "altura")
    @Expose
    private BigDecimal altura;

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
    public String getModificado() {
        return modificado;
    }

    /**
     * @param modificado
     */
    public void setModificado(String modificado) {
        this.modificado = modificado;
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
    public String getUsuario() {
        return usuario;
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
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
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
    public CtlgItem getTipo() {
        return tipo;
    }

    /**
     * @param tipo
     */
    public void setTipo(CtlgItem tipo) {
        this.tipo = tipo;
    }

    /**
     * @return
     */
    public CtlgItem getMaterial() {
        return material;
    }

    /**
     * @param material
     */
    public void setMaterial(CtlgItem material) {
        this.material = material;
    }

    /**
     * @return
     */
    public BigDecimal getCantidad() {
        return cantidad;
    }

    /**
     * @param cantidad
     */
    public void setCantidad(BigDecimal cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * @return
     */
    public CtlgItem getConservacion() {
        return conservacion;
    }

    /**
     * @param conservacion
     */
    public void setConservacion(CtlgItem conservacion) {
        this.conservacion = conservacion;
    }

    /**
     * @return
     */
    public CtlgItem getEdad() {
        return edad;
    }

    /**
     * @param edad
     */
    public void setEdad(CtlgItem edad) {
        this.edad = edad;
    }

    /**
     * @return
     */
    public BigDecimal getAltura() {
        return altura;
    }

    /**
     * @param altura
     */
    public void setAltura(BigDecimal altura) {
        this.altura = altura;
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
        if (!(object instanceof CatPredioObraInterna)) {
            return false;
        }
        CatPredioObraInterna other = (CatPredioObraInterna) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatPredioObraInterna[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public BigDecimal getAvaluo() {
        return avaluo;
    }

    /**
     * @param avaluo
     */
    public void setAvaluo(BigDecimal avaluo) {
        this.avaluo = avaluo;
    }

}
