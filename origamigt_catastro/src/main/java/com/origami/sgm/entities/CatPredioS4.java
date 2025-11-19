/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.catastro.extras.entities.CatPredioS4Extras;
import com.origami.enums.FieldType;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author AngelNavarro
 */



public class CatPredioS4 implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;
    
    
    
    

    @Expose
    private Long id;

    @Expose
    @ReportField(description = "Frente")
    private BigDecimal frente1;

    @Expose
    private BigDecimal frente2;

    @Expose
    private BigDecimal frente3;

    @Expose
    private BigDecimal frente4;

    @Expose
    private BigDecimal superfice;

    @Expose
    private BigDecimal frenteTotal;
    @ReportField(description = "Fondo Relativo")

    @Expose
    private BigDecimal fondo1;

    @Expose
    private BigDecimal fondo2;

    @Expose
    private BigDecimal areaCalculada;

    @Expose
    private Short numHombres;

    @Expose
    private Short numMujeres;

    @Expose
    private Short numAdultos;

    @Expose
    private Short numNinos;

    @Expose
    @ReportField(description = "Área Gráfica")
    private BigDecimal areaGraficaLote;
    
    
    @Expose
    private CtlgItem topografia;
    
    
    @Expose
    private CtlgItem tipoSuelo;
    
    
    @Expose
    @ReportField(description = "Localizacion en Mz", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem locManzana;
    
    
    @Expose
    @ReportField(description = "Cobertura predominante", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem coberturaPredominante;
    
    
    @Expose
    @ReportField(description = "Ecosistema Relevante", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem ecosistemaRelevante;
    
    
    @Expose
    @ReportField(description = "Ocupacion", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem estadoSolar;
    
    
    @Expose
    private CtlgItem cerramientoCtlg;
    
    
    @Expose
    private CtlgItem tipoObraMejora;
    
    
    @Expose
    private CtlgItem materialMejora;
    
    
    @Expose
    private CtlgItem estadoMejora;

    @Expose
    private BigDecimal areaMejora;
    
    
    private CatPredio predio;

    
    
    @Expose
    @ReportField(description = "Tipo de Riesgos", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem riesgo;
    
    
    @Expose
    @ReportField(description = "Erosión", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem erosion;
    
    
    @Expose
    @ReportField(description = "Drenaje", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem drenaje;


    @Expose
    private Boolean tieneHipoteca;

    @Expose
    private String instFinancieraHip;

    @Expose
    private Boolean loteEnConflicto;

    @Expose
    private String opbservLoteEnConflicto;

    @Expose
    private Boolean tienePermisoConst;

    @Expose
    private Boolean tieneAdosamiento;

    @Expose
    private Boolean tieneRetiros;
    
    
    @Expose
    private CtlgItem afectacionLote;
    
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
        if (!(object instanceof CatPredioS4)) {
            return false;
        }
        CatPredioS4 other = (CatPredioS4) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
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
