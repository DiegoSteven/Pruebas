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
import org.ibarra.catastro.entities.CatPredioropietariosExtras;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author AngelNavarro
 */
@Report(description = "Propietarios Predio")
@Entity
@Table(name = "cat_predio_propietario", schema = EsquemaConfig.APP1)
public class CatPredioPropietario implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @ReportField(description = "Es Residente")
    @Column(name = "es_residente")
    private Boolean esResidente;
    @Column(name = "correo")
    private String correo;
    @Column(name = "celular")
    private String celular;
    @Column(name = "modificado", length = 20)
    @ReportField(description = "Usuario Modificacion")
    private String modificado;
    @Column(name = "estado", length = 1)
    @ReportField(description = "Estado", filter = "A")
    private String estado = "A";
    @Column(name = "usuario", length = 100)
    private String usuario;

    @ReportField(description = "Fecha")
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @ReportField(description = "Tipo Propietario", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "tipo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose(serialize = true, deserialize = true)
    private CtlgItem tipo;

    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JoinColumn(name = "predio", referencedColumnName = "id", nullable = false)
    @ManyToOne
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;

    @JoinColumn(name = "ente", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose(serialize = true, deserialize = true)
    private CatEnte ente;
    @ReportField(description = "Porcentaje Posesion")
    @Column(name = "porcentaje_posecion")
    @Expose
    private BigDecimal porcentajePosecion = BigDecimal.ZERO;
    @Column(name = "observacion_coop")
    @Expose
    private String observacionCoop;
    @ReportField(description = "Copropietario")
    @Column(name = "copropietario")
    @Expose
    private Boolean copropietario = false;
    @Embedded
    @Expose
    private CatPredioropietariosExtras extras;
    @Column(name = "observaciones", columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    @Expose
    private String observaciones;
    @ReportField(description = "Numero de Documento")
    @Column(name = "ciu_ced_ruc", columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    @Expose
    private String ciuCedRuc;
    @Expose
    @Transient
    private List<CatEscrituraPropietario> catEscrituraPropietarioList;

    @Column(name = "esta_vendiendo")
    private Boolean estaVendiendo = Boolean.FALSE;

    @Transient
    private BigDecimal porcentajeAvalDivision;

    @Transient
    private BigDecimal totalPorcentajeAvalDivision;
    @Transient
    private BigDecimal porcentajeTemp = BigDecimal.ZERO;
    @Transient
    private CatPredioPropietario propeitarioAcciones;

    /**
     * @return
     */
    public BigDecimal getPorcentajePosecion() {
        return porcentajePosecion;
    }

    /**
     * @param porcentajePosecion
     */
    public void setPorcentajePosecion(BigDecimal porcentajePosecion) {
        this.porcentajePosecion = porcentajePosecion;
    }

    /**
     * @return
     */
    public Boolean getCopropietario() {
        return copropietario;
    }

    /**
     * @param copropietario
     */
    public void setCopropietario(Boolean copropietario) {
        this.copropietario = copropietario;
    }

    /**
     *
     */
    public CatPredioPropietario() {
    }

    /**
     * @param id
     */
    public CatPredioPropietario(Long id) {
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
    public Boolean getEsResidente() {
        return esResidente;
    }

    /**
     * @param esResidente
     */
    public void setEsResidente(Boolean esResidente) {
        this.esResidente = esResidente;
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
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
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
    public CatEnte getEnte() {
        return ente;
    }

    /**
     * @param ente
     */
    public void setEnte(CatEnte ente) {
        this.ente = ente;
    }

//    /**
//     *
//     * @return
//     */
//    public List<CatEscritura> getPropietarioCollection() {
//        return propietarioCollection;
//    }
//
//    /**
//     *
//     * @param propietarioCollection
//     */
//    public void setPropietarioCollection(List<CatEscritura> propietarioCollection) {
//        this.propietarioCollection = propietarioCollection;
//    }

    /**
     * @return
     */
    public String getObservacionCoop() {
        return observacionCoop;
    }

    /**
     * @param observacionCoop
     */
    public void setObservacionCoop(String observacionCoop) {
        this.observacionCoop = observacionCoop;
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
     * @return
     */
    public String getCiuCedRuc() {
        return ciuCedRuc;
    }

    /**
     * @param ciuCedRuc
     */
    public void setCiuCedRuc(String ciuCedRuc) {
        this.ciuCedRuc = ciuCedRuc;
    }

    /**
     * @return
     */
    public List<CatEscrituraPropietario> getCatEscrituraPropietarioList() {
        return catEscrituraPropietarioList;
    }

    public void setCatEscrituraPropietarioList(List<CatEscrituraPropietario> catEscrituraPropietarioList) {
        this.catEscrituraPropietarioList = catEscrituraPropietarioList;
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
        if (!(object instanceof CatPredioPropietario other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    /**
     * @return
     */
    public CatPredioropietariosExtras getExtras() {
        if (extras == null) {
            extras = new CatPredioropietariosExtras();
        }
        return extras;
    }

    /**
     * @param extras
     */
    public void setExtras(CatPredioropietariosExtras extras) {
        this.extras = extras;
    }

    /**
     * @return
     */
    public BigDecimal getPorcentajeAvalDivision() {
        return porcentajeAvalDivision;
    }

    /**
     * @param porcentajeAvalDivision
     */
    public void setPorcentajeAvalDivision(BigDecimal porcentajeAvalDivision) {
        this.porcentajeAvalDivision = porcentajeAvalDivision;
    }

    /**
     * @return
     */
    public BigDecimal getTotalPorcentajeAvalDivision() {
        return totalPorcentajeAvalDivision;
    }

    /**
     * @param totalPorcentajeAvalDivision
     */
    public void setTotalPorcentajeAvalDivision(BigDecimal totalPorcentajeAvalDivision) {
        this.totalPorcentajeAvalDivision = totalPorcentajeAvalDivision;
    }

    public Boolean getEstaVendiendo() {
        return estaVendiendo;
    }

    public void setEstaVendiendo(Boolean estaVendiendo) {
        this.estaVendiendo = estaVendiendo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public BigDecimal getPorcentajeTemp() {
        return porcentajeTemp;
    }

    public void setPorcentajeTemp(BigDecimal porcentajeTemp) {
        this.porcentajeTemp = porcentajeTemp;
    }

    public CatPredioPropietario getPropeitarioAcciones() {
        return propeitarioAcciones;
    }

    public void setPropeitarioAcciones(CatPredioPropietario propeitarioAcciones) {
        this.propeitarioAcciones = propeitarioAcciones;
    }

    @Override
    public String toString() {
        return "CatPredioPropietario{" +
                "id=" + id +
                ", esResidente=" + esResidente +
                ", correo='" + correo + '\'' +
                ", celular='" + celular + '\'' +
                ", modificado='" + modificado + '\'' +
                ", estado='" + estado + '\'' +
                ", usuario='" + usuario + '\'' +
                ", fecha=" + fecha +
                ", tipo=" + tipo +
                ", porcentajePosecion=" + porcentajePosecion +
                ", observacionCoop='" + observacionCoop + '\'' +
                ", copropietario=" + copropietario +
                ", observaciones='" + observaciones + '\'' +
                ", ciuCedRuc='" + ciuCedRuc + '\'' +
                ", estaVendiendo=" + estaVendiendo +
                ", porcentajeAvalDivision=" + porcentajeAvalDivision +
                ", totalPorcentajeAvalDivision=" + totalPorcentajeAvalDivision +
                '}';
    }
}
