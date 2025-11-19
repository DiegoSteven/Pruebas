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
import org.hibernate.annotations.FilterDef;
import org.ibarra.catastro.config.CatPredioDeserializer;
import org.ibarra.catastro.entities.CatEscrituraExtras;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Report(description = "Escrituras")
@Entity
@Table(name = "cat_escritura", schema = EsquemaConfig.APP1)

@FilterDef(name = "activosString",
        defaultCondition = "estado = 'A'")

public class CatEscritura implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id_escritura", nullable = false)
    @Expose
    private Long idEscritura;
    @Column(name = "secuencia")
    @Expose
    private BigInteger secuencia;
    @Column(name = "num_ficha", columnDefinition = "bigint")
    @Expose
    private BigInteger numFicha;
    @Column(name = "notaria")
    @Expose
    @ReportField(description = "No. Notaria")
    private String notaria;
    @Column(name = "fec_escritura")
    @Temporal(TemporalType.DATE)
    @Expose
    @ReportField(description = "Fecha Escritura (Fecha Protocolizacion)")
    private Date fecEscritura;
    /*
    @Column(name = "numero_actualizacion", columnDefinition = "bigint")
    @Expose
    @ReportField(description = "No. Actualizacion")
    private BigInteger numeroActualizacion;*/
    @Column(name = "num_registro", columnDefinition = "bigint")
    @Expose
    @ReportField(description = "No. Registro (No. Partida)")
    private BigInteger numRegistro;
    @Column(name = "num_repertorio")
    @Expose
    @ReportField(description = "No. Repertorio")
    private Integer numRepertorio;
    @Column(name = "folio_desde", length = 20)
    @Expose
    @ReportField(description = "Folio Desde")
    private String folioDesde;
    @Column(name = "folio_hasta", length = 20)
    @Expose
    @ReportField(description = "Folio Hasta")
    private String folioHasta;
    @Column(name = "area_solar", precision = 14, scale = 5)
    @Expose
    @ReportField(description = "Area Terreno")
    private BigDecimal areaSolar;

    @Column(name = "area_construccion", precision = 14, scale = 4)
    @Expose
    private BigDecimal areaConstruccion;
    @Column(name = "alicuota", precision = 12, scale = 3)
    @Expose
    private BigDecimal alicuota;

    @Column(name = "fec_inscripcion")
    @Temporal(TemporalType.DATE)
    @Expose
    @ReportField(description = "Fecha Inscripcion")
    private Date fecInscripcion;

    @Column(name = "estado", length = 1)
    @Expose
    @ReportField(description = "Estado", filter = "A")
    private String estado;

    @Column(name = "num_tramite", length = 20)
    private String numTramite;

    @Column(name = "anio")
    @Expose
    private Long anio;
    @Column(name = "task_id", length = 255)
    private String taskId;

    @JoinColumn(name = "trasl_dom", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CatTiposDominio traslDom;

    //campos Rpi
    @Column(name = "num_repertorio_rpi")
    @Expose
    @ReportField(description = "No. Repertorio Rpi")
    private Integer numRepertorioRpi;

    @Column(name = "usuario_rpi", length = 50)
    private String usuarioRpi;

    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @ReportField(description = "Predio", type = FieldType.COLLECTION_ONE_TO_ONE)
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;

    @JoinColumn(name = "canton", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Cantón", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CatCanton canton;

    @Embedded
    @Expose
    private CatEscrituraExtras extras;

    @Column(name = "unidad_area", columnDefinition = "bigint")
    @Expose
    private BigInteger unidadArea;

    @JoinColumn(name = "tipo_protocolizacion", referencedColumnName = "id")
    @Expose
    @ManyToOne(fetch = FetchType.LAZY)
    @ReportField(description = "Protocolización Celebrado Ante", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem tipoProtocolizacion;

    @Column(name = "precio_compra")
    @Expose
    @ReportField(description = "Precio de Compra")
    private BigDecimal precioCompra;

    @JoinColumn(name = "propietario", referencedColumnName = "id")
    @Expose
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredioPropietario propietario;

    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    @Expose
    private Date fecCre;

    @Column(name = "tipo_ph")
    @Expose
    private Integer tipoPh;

    @Column(name = "resolucion")
    @Expose
    private String resolucion;

    @Column(name = "fecha_resolucion")
    @Expose
    @Temporal(TemporalType.DATE)
    private Date fechaResolucion;

    @Column(name = "cant_bloques")
    @Expose
    private Integer cantBloques;

    @Column(name = "cant_alicuotas")
    @Expose
    private Integer cantAlicuotas;

    public CatEscritura() {

    }

    public CatEscritura(Long idEscritura) {
        this.idEscritura = idEscritura;
    }

    public Long getIdEscritura() {
        return idEscritura;
    }

    public void setIdEscritura(Long idEscritura) {
        this.idEscritura = idEscritura;
    }

    public BigInteger getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(BigInteger secuencia) {
        this.secuencia = secuencia;
    }

    public BigInteger getNumFicha() {
        return numFicha;
    }

    public void setNumFicha(BigInteger numFicha) {
        this.numFicha = numFicha;
    }

    public String getNotaria() {
        return notaria;
    }

    public void setNotaria(String notaria) {
        this.notaria = notaria;
    }

    public Date getFecEscritura() {
        return fecEscritura;
    }

    public void setFecEscritura(Date fecEscritura) {
        this.fecEscritura = fecEscritura;
    }

    /*
    public BigInteger getNumeroActualizacion() {
        return numeroActualizacion;
    }

    public void setNumeroActualizacion(BigInteger numeroActualizacion) {
        this.numeroActualizacion = numeroActualizacion;
    }*/

    public BigInteger getNumRegistro() {
        return numRegistro;
    }

    public void setNumRegistro(BigInteger numRegistro) {
        this.numRegistro = numRegistro;
    }

    public Integer getNumRepertorio() {
        return numRepertorio;
    }

    public void setNumRepertorio(Integer numRepertorio) {
        this.numRepertorio = numRepertorio;
    }

    public String getFolioDesde() {
        return folioDesde;
    }

    public void setFolioDesde(String folioDesde) {
        this.folioDesde = folioDesde;
    }

    public String getFolioHasta() {
        return folioHasta;
    }

    public void setFolioHasta(String folioHasta) {
        this.folioHasta = folioHasta;
    }

    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
    }

    public BigDecimal getAreaConstruccion() {
        return areaConstruccion;
    }

    public void setAreaConstruccion(BigDecimal areaConstruccion) {
        this.areaConstruccion = areaConstruccion;
    }

    public BigDecimal getAlicuota() {
        return alicuota;
    }

    public void setAlicuota(BigDecimal alicuota) {
        this.alicuota = alicuota;
    }

    public Date getFecInscripcion() {
        return fecInscripcion;
    }

    public void setFecInscripcion(Date fecInscripcion) {
        this.fecInscripcion = fecInscripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNumTramite() {
        return numTramite;
    }

    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    public Long getAnio() {
        return anio;
    }

    public void setAnio(Long anio) {
        this.anio = anio;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public CatTiposDominio getTraslDom() {
        return traslDom;
    }

    public void setTraslDom(CatTiposDominio traslDom) {
        this.traslDom = traslDom;
    }

    public Integer getNumRepertorioRpi() {
        return numRepertorioRpi;
    }

    public void setNumRepertorioRpi(Integer numRepertorioRpi) {
        this.numRepertorioRpi = numRepertorioRpi;
    }

    public String getUsuarioRpi() {
        return usuarioRpi;
    }

    public void setUsuarioRpi(String usuarioRpi) {
        this.usuarioRpi = usuarioRpi;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public CatCanton getCanton() {
        return canton;
    }

    public void setCanton(CatCanton canton) {
        this.canton = canton;
    }

    public CtlgItem getTipoProtocolizacion() {
        return tipoProtocolizacion;
    }

    public void setTipoProtocolizacion(CtlgItem tipoProtocolizacion) {
        this.tipoProtocolizacion = tipoProtocolizacion;
    }

    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }

    public CatPredioPropietario getPropietario() {
        return propietario;
    }

    public void setPropietario(CatPredioPropietario propietario) {
        this.propietario = propietario;
    }

    public BigInteger getUnidadArea() {
        return unidadArea;
    }

    public void setUnidadArea(BigInteger unidadArea) {
        this.unidadArea = unidadArea;
    }

    public Date getFecCre() {
        return fecCre;
    }

    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

    public Integer getTipoPh() {
        return tipoPh;
    }

    public void setTipoPh(Integer tipoPh) {
        this.tipoPh = tipoPh;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public Date getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(Date fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public Integer getCantBloques() {
        return cantBloques;
    }

    public void setCantBloques(Integer cantBloques) {
        this.cantBloques = cantBloques;
    }

    public Integer getCantAlicuotas() {
        return cantAlicuotas;
    }

    public void setCantAlicuotas(Integer cantAlicuotas) {
        this.cantAlicuotas = cantAlicuotas;
    }

    public CatEscrituraExtras getExtras() {
        if (extras == null) {
            extras = new CatEscrituraExtras();
        }

        return extras;
    }

    public void setExtras(CatEscrituraExtras extras) {
        this.extras = extras;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEscritura != null ? idEscritura.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        //  : Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CatEscritura other)) {
            return false;
        }
        return (this.idEscritura != null || other.idEscritura == null) && (this.idEscritura == null || this.idEscritura.equals(other.idEscritura));
    }

    @Override
    public String toString() {
        return "CatEscritura[ idEscritura=" + idEscritura + " ]";
    }

}
