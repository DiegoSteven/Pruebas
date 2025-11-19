/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.ibarra.catastro.config.CatPredioDeserializer;
import org.ibarra.catastro.entities.CatPredioS4Extras;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_predio_s4", schema = EsquemaConfig.APP1, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"predio"})})

@org.hibernate.annotations.DynamicUpdate

public class CatPredioS4 implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @Column(name = "frente1", precision = 10, scale = 2)
    @Expose
    @ReportField(description = "Frente")
    private BigDecimal frente1;
    @Column(name = "frente2", precision = 10, scale = 2)
    @Expose
    private BigDecimal frente2;
    @Column(name = "frente3", precision = 10, scale = 2)
    @Expose
    private BigDecimal frente3;
    @Column(name = "frente4", precision = 10, scale = 2)
    @Expose
    private BigDecimal frente4;
    @Column(name = "superficie")
    @Expose
    private BigDecimal superfice;
    @Column(name = "frente_total", precision = 10, scale = 2)
    @Expose
    private BigDecimal frenteTotal;
    @ReportField(description = "Fondo Relativo")
    @Column(name = "fondo1", precision = 10, scale = 5)
    @Expose
    private BigDecimal fondo1;
    @Column(name = "fondo2", precision = 10, scale = 2)
    @Expose
    private BigDecimal fondo2;
    @Column(name = "area_calculada", precision = 15, scale = 2)
    @Expose
    private BigDecimal areaCalculada;
    @Column(name = "num_hombres")
    @Expose
    private Short numHombres;
    @Column(name = "num_mujeres")
    @Expose
    private Short numMujeres;
    @Column(name = "num_adultos")
    @Expose
    private Short numAdultos;
    @Column(name = "num_ninos")
    @Expose
    private Short numNinos;
    @Column(name = "area_grafica_lote", precision = 10, scale = 6)
    @Expose
    @ReportField(description = "Área Gráfica")
    private BigDecimal areaGraficaLote;
    @JoinColumn(name = "topografia", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem topografia;
    @JoinColumn(name = "tipo_suelo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem tipoSuelo;
    @JoinColumn(name = "loc_manzana", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Localizacion en Mz", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem locManzana;
    @JoinColumn(name = "cobertura_predominante", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Cobertura predominante", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem coberturaPredominante;
    @JoinColumn(name = "ecosistema_relevante", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Ecosistema Relevante", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem ecosistemaRelevante;
    @JoinColumn(name = "estado_solar", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Ocupacion", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem estadoSolar;
    @JoinColumn(name = "cerramiento_ctlg", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem cerramientoCtlg;
    @JoinColumn(name = "tipo_obra_mejora", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem tipoObraMejora;
    @JoinColumn(name = "material_mejora", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem materialMejora;
    @JoinColumn(name = "estado_mejora", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem estadoMejora;
    @Column(name = "area_mejora", precision = 10, scale = 6)
    @Expose
    private BigDecimal areaMejora;
    @JoinColumn(name = "predio", referencedColumnName = "id", nullable = false)
    @OneToOne
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;

    @JoinColumn(name = "riesgo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Tipo de Riesgos", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem riesgo;
    @JoinColumn(name = "erosion", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Erosión", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem erosion;
    @JoinColumn(name = "drenaje", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Drenaje", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem drenaje;

    @Column(name = "tiene_hipoteca")
    @Expose
    private Boolean tieneHipoteca;
    @Column(name = "inst_financiera_hip")
    @Expose
    private String instFinancieraHip;
    @Column(name = "lote_en_conflicto")
    @Expose
    private Boolean loteEnConflicto;
    @Column(name = "opbserv_lote_en_conflicto")
    @Expose
    private String opbservLoteEnConflicto;
    @Column(name = "tiene_permiso_const")
    @Expose
    private Boolean tienePermisoConst;
    @Column(name = "tiene_adosamiento")
    @Expose
    private Boolean tieneAdosamiento;
    @Column(name = "tiene_retiros")
    @Expose
    private Boolean tieneRetiros;
    @JoinColumn(name = "afectacion_lote", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    private CtlgItem afectacionLote;
    @Embedded
    @Expose
    private CatPredioS4Extras extras;

    /**
     *
     */
    public CatPredioS4() {
    }

    /**
     * @param id
     */
    public CatPredioS4(Long id) {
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
    public BigDecimal getFrente1() {
        return frente1;
    }

    /**
     * @param frente1
     */
    public void setFrente1(BigDecimal frente1) {
        this.frente1 = frente1;
    }

    /**
     * @return
     */
    public BigDecimal getFrente2() {
        return frente2;
    }

    /**
     * @param frente2
     */
    public void setFrente2(BigDecimal frente2) {
        this.frente2 = frente2;
    }

    /**
     * @return
     */
    public BigDecimal getFrente3() {
        return frente3;
    }

    /**
     * @param frente3
     */
    public void setFrente3(BigDecimal frente3) {
        this.frente3 = frente3;
    }

    /**
     * @return
     */
    public BigDecimal getFrente4() {
        return frente4;
    }

    /**
     * @param frente4
     */
    public void setFrente4(BigDecimal frente4) {
        this.frente4 = frente4;
    }

    /**
     * Porcentaje de excedente o diferencia de actualizacion de areas y linderos
     *
     * @return
     */
    public BigDecimal getFrenteTotal() {
        return frenteTotal;
    }

    /**
     * Porcentaje de excedente o diferencia de actualizacion de areas y linderos
     *
     * @param frenteTotal
     */
    public void setFrenteTotal(BigDecimal frenteTotal) {
        this.frenteTotal = frenteTotal;
    }

    /**
     * @return
     */
    public BigDecimal getFondo1() {
        return fondo1;
    }

    /**
     * @param fondo1
     */
    public void setFondo1(BigDecimal fondo1) {
        this.fondo1 = fondo1;
    }

    /**
     * @return
     */
    public BigDecimal getFondo2() {
        return fondo2;
    }

    /**
     * @param fondo2
     */
    public void setFondo2(BigDecimal fondo2) {
        this.fondo2 = fondo2;
    }

    /**
     * Almacena el area de las desmenbraciones para el proceso de actualizacion
     * de areas y linderos
     *
     * @return Area de desmenbracion
     */
    public BigDecimal getAreaCalculada() {
        return areaCalculada;
    }

    /**
     * Almacena el area de las desmenbraciones para el proceso de actualizacion
     *
     * @param areaCalculada Area de desmenbracion
     */
    public void setAreaCalculada(BigDecimal areaCalculada) {
        this.areaCalculada = areaCalculada;
    }

    /**
     * @return
     */
    public Short getNumHombres() {
        return numHombres;
    }

    /**
     * @param numHombres
     */
    public void setNumHombres(Short numHombres) {
        this.numHombres = numHombres;
    }

    /**
     * @return
     */
    public Short getNumMujeres() {
        return numMujeres;
    }

    /**
     * @param numMujeres
     */
    public void setNumMujeres(Short numMujeres) {
        this.numMujeres = numMujeres;
    }

    /**
     * @return
     */
    public Short getNumAdultos() {
        return numAdultos;
    }

    /**
     * @param numAdultos
     */
    public void setNumAdultos(Short numAdultos) {
        this.numAdultos = numAdultos;
    }

    /**
     * @return
     */
    public Short getNumNinos() {
        return numNinos;
    }

    /**
     * @param numNinos
     */
    public void setNumNinos(Short numNinos) {
        this.numNinos = numNinos;
    }

    /**
     * @return
     */
    public CtlgItem getTopografia() {
        return topografia;
    }

    /**
     *
     * @return
     */


//    public Collection<CtlgItem> getAccesibilidadList() {
//        return accesibilidadList;
//    }

    /**
     *
     * @param accesibilidadList
     */
//    public void setAccesibilidadList(Collection<CtlgItem> accesibilidadList) {
//        this.accesibilidadList = accesibilidadList;
//    }

    /**
     * @param topografia
     */
    public void setTopografia(CtlgItem topografia) {
        this.topografia = topografia;
    }

    /**
     * @return
     */
    public CtlgItem getTipoSuelo() {
        return tipoSuelo;
    }

    /**
     * @param tipoSuelo
     */
    public void setTipoSuelo(CtlgItem tipoSuelo) {
        this.tipoSuelo = tipoSuelo;
    }

    /**
     * @return
     */
    public CtlgItem getLocManzana() {
        return locManzana;
    }

    /**
     * @param locManzana
     */
    public void setLocManzana(CtlgItem locManzana) {
        this.locManzana = locManzana;
    }

    /**
     * @return
     */
    public CtlgItem getCerramientoCtlg() {
        return cerramientoCtlg;
    }

    /**
     * @param cerramientoCtlg
     */
    public void setCerramientoCtlg(CtlgItem cerramientoCtlg) {
        this.cerramientoCtlg = cerramientoCtlg;
    }

    /**
     * @return
     */
    public CtlgItem getEstadoSolar() {
        return estadoSolar;
    }

    /**
     * @param estadoSolar
     */
    public void setEstadoSolar(CtlgItem estadoSolar) {
        this.estadoSolar = estadoSolar;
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
    public CtlgItem getCoberturaPredominante() {
        return coberturaPredominante;
    }

    /**
     * @param coberturaPredominante
     */
    public void setCoberturaPredominante(CtlgItem coberturaPredominante) {
        this.coberturaPredominante = coberturaPredominante;
    }

    /**
     * @return
     */
    public CtlgItem getEcosistemaRelevante() {
        return ecosistemaRelevante;
    }

    /**
     * @param ecosistemaRelevante
     */
    public void setEcosistemaRelevante(CtlgItem ecosistemaRelevante) {
        this.ecosistemaRelevante = ecosistemaRelevante;
    }

    /**
     * @return
     */
    public CtlgItem getRiesgo() {
        return riesgo;
    }

    /**
     * @param riesgo
     */
    public void setRiesgo(CtlgItem riesgo) {
        this.riesgo = riesgo;
    }

    /**
     * @return
     */
    public CtlgItem getErosion() {
        return erosion;
    }

    /**
     * @param erosion
     */
    public void setErosion(CtlgItem erosion) {
        this.erosion = erosion;
    }

    /**
     * @return
     */
    public CtlgItem getDrenaje() {
        return drenaje;
    }

    /**
     * @param drenaje
     */
    public void setDrenaje(CtlgItem drenaje) {
        this.drenaje = drenaje;
    }

    /**
     * @return
     */
    public BigDecimal getAreaGraficaLote() {
        return areaGraficaLote;
    }

    /**
     * @param areaGraficaLote
     */
    public void setAreaGraficaLote(BigDecimal areaGraficaLote) {
        this.areaGraficaLote = areaGraficaLote;
    }

    /**
     * @return
     */
    public CtlgItem getTipoObraMejora() {
        return tipoObraMejora;
    }

    /**
     * @param tipoObraMejora
     */
    public void setTipoObraMejora(CtlgItem tipoObraMejora) {
        this.tipoObraMejora = tipoObraMejora;
    }

    /**
     * @return
     */
    public CtlgItem getMaterialMejora() {
        return materialMejora;
    }

    /**
     * @param materialMejora
     */
    public void setMaterialMejora(CtlgItem materialMejora) {
        this.materialMejora = materialMejora;
    }

    /**
     * @return
     */
    public CtlgItem getEstadoMejora() {
        return estadoMejora;
    }

    /**
     * @param estadoMejora
     */
    public void setEstadoMejora(CtlgItem estadoMejora) {
        this.estadoMejora = estadoMejora;
    }

    /**
     * Se almacena el area escritura ingresada en el proceso de actualizacion de
     * areas y linderos
     *
     * @return Area de escritura
     */
    public BigDecimal getAreaMejora() {
        return areaMejora;
    }

    /**
     * Se almacena el area escritura ingresada en el proceso de actualizacion de
     * predio
     *
     * @param areaMejora Area de escritura para el proceso de actualizacion de
     *                   areas y linderos
     */
    public void setAreaMejora(BigDecimal areaMejora) {
        this.areaMejora = areaMejora;
    }

    /**
     * @return
     */
    public Boolean getTieneHipoteca() {
        return tieneHipoteca;
    }

    /**
     * @param tieneHipoteca
     */
    public void setTieneHipoteca(Boolean tieneHipoteca) {
        this.tieneHipoteca = tieneHipoteca;
    }

    /**
     * @return
     */
    public String getInstFinancieraHip() {
        return instFinancieraHip;
    }

    /**
     * @param instFinancieraHip
     */
    public void setInstFinancieraHip(String instFinancieraHip) {
        this.instFinancieraHip = instFinancieraHip;
    }

    /**
     * @return
     */
    public Boolean getLoteEnConflicto() {
        return loteEnConflicto;
    }

    /**
     * @param loteEnConflicto
     */
    public void setLoteEnConflicto(Boolean loteEnConflicto) {
        this.loteEnConflicto = loteEnConflicto;
    }

    /**
     * @return
     */
    public String getOpbservLoteEnConflicto() {
        return opbservLoteEnConflicto;
    }

    /**
     * @param opbservLoteEnConflicto
     */
    public void setOpbservLoteEnConflicto(String opbservLoteEnConflicto) {
        this.opbservLoteEnConflicto = opbservLoteEnConflicto;
    }

    /**
     * @return
     */
    public Boolean getTienePermisoConst() {
        return tienePermisoConst;
    }

    /**
     * @param tienePermisoConst
     */
    public void setTienePermisoConst(Boolean tienePermisoConst) {
        this.tienePermisoConst = tienePermisoConst;
    }

    /**
     * @return
     */
    public Boolean getTieneAdosamiento() {
        return tieneAdosamiento;
    }

    /**
     * @param tieneAdosamiento
     */
    public void setTieneAdosamiento(Boolean tieneAdosamiento) {
        this.tieneAdosamiento = tieneAdosamiento;
    }

    /**
     * @return
     */
    public Boolean getTieneRetiros() {
        return tieneRetiros;
    }

    /**
     * @param tieneRetiros
     */
    public void setTieneRetiros(Boolean tieneRetiros) {
        this.tieneRetiros = tieneRetiros;
    }

    /**
     * @return
     */
    public CtlgItem getAfectacionLote() {
        return afectacionLote;
    }

    /**
     * @param afectacionLote
     */
    public void setAfectacionLote(CtlgItem afectacionLote) {
        this.afectacionLote = afectacionLote;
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
        if (!(object instanceof CatPredioS4 other)) {
            return false;
        }
        return (this.id != null || other.id == null) && (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "CatPredioS4[ id=" + id + " ]";
    }

    /**
     * Almacena el excendete o la difenrencia
     *
     * @return Excendete o la difenrencia
     */
    public BigDecimal getSuperfice() {
        return superfice;
    }

    /**
     * Almacena el excendete o la difenrencia
     *
     * @param superfice Excendete o la difenrencia
     */
    public void setSuperfice(BigDecimal superfice) {
        this.superfice = superfice;
    }

    /**
     * @return
     */
    public CatPredioS4Extras getExtras() {
        if (extras == null) {
            extras = new CatPredioS4Extras();
        }

        return extras;
    }

    /**
     * @param extras
     */
    public void setExtras(CatPredioS4Extras extras) {
        this.extras = extras;
    }

}
