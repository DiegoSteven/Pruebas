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
import org.hibernate.annotations.Where;
import org.ibarra.catastro.config.CatPredioEdificacionDeserializer;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Report(description = "Caracteristicas del bloque")
@Entity
@Table(name = "cat_predio_edificacion_prop", schema = EsquemaConfig.APP1)
public class CatPredioEdificacionProp implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @Column(name = "porcentaje", precision = 8, scale = 2)
    private BigDecimal porcentaje;
    @JoinColumn(name = "edificacion", referencedColumnName = "id", nullable = false)
    @ManyToOne
    @ReportField(description = "Edificacion", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JsonSerialize(using = CatPredioEdificacionDeserializer.class)
    private CatPredioEdificacion edificacion;
    @JoinColumn(name = "prop", referencedColumnName = "id", nullable = false)
    @ManyToOne
    @Expose
    @ReportField(description = "Propiedad", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatEdfProp prop;

    @Column(name = "estado", nullable = false)
    @Expose
    @Where(clause = "estado = " + EsquemaConfig.FILTER_ESTADO)
    @ReportField(description = "Estado", filter = "true")
    private Boolean estado;
    @ReportField(description = "Fecha Ingreso")
    @Column(name = "fecha", nullable = false)
    @Expose
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Column(name = "usuario", nullable = false)
    @Expose
    @ReportField(description = "Usuario Ingreso")
    private String usuario;

    @Transient
    @Expose
    private Long idCategoria;

    /**
     *
     */
    public CatPredioEdificacionProp() {
    }

    /**
     * @param id
     */
    public CatPredioEdificacionProp(Long id) {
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
    public BigDecimal getPorcentaje() {
        return porcentaje;
    }

    /**
     * @param porcentaje
     */
    public void setPorcentaje(BigDecimal porcentaje) {
        this.porcentaje = porcentaje;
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

    /**
     * @return
     */
    public CatEdfProp getProp() {
        return prop;
    }

    /**
     * @param prop
     */
    public void setProp(CatEdfProp prop) {
        this.prop = prop;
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
    public Date getFecha() {
        return fecha;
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
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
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
        if (!(object instanceof CatPredioEdificacionProp other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "CatPredioEdificacionProp[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public Long getIdCategoria() {
        return idCategoria;
    }

    /**
     * @param idCategoria
     */
    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

}
