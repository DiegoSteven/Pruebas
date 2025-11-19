package org.ibarra.catastro.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.ibarra.catastro.config.CatPredioDeserializer;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_predio_cultivo", schema = EsquemaConfig.APP1)


public class CatPredioCultivo implements Serializable {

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
    @Expose
    @ReportField(description = "Usuario Ingreso")
    private String usuario;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @JoinColumn(name = "predio", referencedColumnName = "id", nullable = false)
    @ManyToOne
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;
    @JoinColumn(name = "tipo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Plantación", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tipo;

    @Column(name = "plantacion", length = 100)
    @Expose
    private String plantacion;
    @Column(name = "area")
    @Expose
    @ReportField(description = "Area")
    private BigDecimal area;
    @Column(name = "cantidad")
    @Expose
    @ReportField(description = "Cantidad")
    private Integer cantidad;
    @Column(name = "valor")
    @Expose
    private BigDecimal valor;
    @Column(name = "edad")
    @Expose
    @ReportField(description = "Edad")
    private Short edad;
    @JoinColumn(name = "conservacion", referencedColumnName = "id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Conservación", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem conservacion;
    @Column(name = "observaciones", length = 5000)
    @Expose
    @ReportField(description = "Observaciones")
    private String observaciones;

    /**
     *
     */
    public CatPredioCultivo() {
    }

    /**
     * @return
     */
    public Long getId() {
        return this.id;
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
        return this.modificado;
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
        return this.estado;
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
        return this.usuario;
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
    public String getObservaciones() {
        return this.observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * @return
     */
    public Date getFecha() {
        return this.fecha;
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
        return this.predio;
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
    public String getPlantacion() {
        return this.plantacion;
    }

    /**
     * @param plantacion
     */
    public void setPlantacion(String plantacion) {
        this.plantacion = plantacion;
    }

    /**
     * @return
     */
    public BigDecimal getArea() {
        return this.area;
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
    public Integer getCantidad() {
        return this.cantidad;
    }

    /**
     * @param cantidad
     */
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * @return
     */
    public BigDecimal getValor() {
        return this.valor;
    }

    /**
     * @param valor
     */
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    /**
     * @return
     */
    public Short getEdad() {
        return this.edad;
    }

    /**
     * @param edad
     */
    public void setEdad(Short edad) {
        this.edad = edad;
    }

    /**
     * @return
     */
    public CtlgItem getTipo() {
        return this.tipo;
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
    public CtlgItem getConservacion() {
        return this.conservacion;
    }

    /**
     * @param conservacion
     */
    public void setConservacion(CtlgItem conservacion) {
        this.conservacion = conservacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (this.id != null ? this.id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CatPredioCultivo)) {
            return false;
        }
        CatPredioCultivo other = (CatPredioCultivo) object;
        if (((this.id == null) && (other.id != null)) || ((this.id != null) && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatPredioCultivo[ id=" + this.id + " ]";
    }
}
