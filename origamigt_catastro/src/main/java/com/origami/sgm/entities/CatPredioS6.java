/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;

/**
 * @author AngelNavarro
 */



public class CatPredioS6 implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;
    

    @Expose
    private Long id;
    @Expose
    private Boolean tieneAlcantarillado;
    @Expose
    private Boolean alcantarilladoPluvial;

    @Expose
    private Boolean tieneElectricidad = Boolean.FALSE;

    @Expose
    private Boolean coberturaCelular;

    @Expose
    private String telfFijo;

    @Expose
    private Boolean tieneCunetas;

    @Expose
    private String notaria;

    
    private Date fechaEscritura;

    
    private Date fechaInscripcion;

    @Expose
    private BigInteger numRegistro;

    private Integer numRepertorio;

    @Expose
    private Integer folioDesde;

    @Expose
    private Integer folioHasta;

    @Expose
    private BigDecimal areaSolar;

    @Expose
    private BigDecimal areaCons;

    @Expose
    private BigDecimal alicuota;

    private String lindLevNorte;

    private BigDecimal lindLevNorteCon;

    @Expose
    private String lindLevSur;

    @Expose
    private BigDecimal lindLevSurCon;

    @Expose
    private String lindLevEste;

    @Expose
    private BigDecimal lindLevEsteCon;

    private String lindLevOeste;

    @Expose
    private BigDecimal lindLevOesteCon;

    @Expose
    private String lindEscNorte;

    @Expose
    private BigDecimal lindEscNorteCon;

    @Expose
    private String lindEscSur;

    @Expose
    private BigDecimal lindEscSurCon;

    @Expose
    private String lindEscEste;

    @Expose
    private BigDecimal lindEscEsteCon;

    @Expose
    private String lindEscOeste;

    @Expose
    private BigDecimal lindEscOesteCon;

    private String folioDesdeCad;

    private String folioHastaCad;
    
    
    @Expose
    @ReportField(description = "Agua Recibe", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem abastAguaRecibe;
    
    
    @Expose
    @ReportField(description = "Eliminacion de basura", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem recolBasura;
    
    
    @Expose
    @ReportField(description = "Energia Elecrtica Proviene", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem abasteElectrico;
    
    
    private CatPredio predio;
    
    
    private CatCanton canton;

    @Expose
    private String medidorAgua;

    @Expose
    private String medidorElectrico;
    @Expose
    private Collection<CtlgItem> usosList;
    @Expose
    private Collection<CtlgItem> ctlgItemCollection;
    @Expose
    private Collection<CtlgItem> ctlgItemCollectionInstalacionEspecial;

    
    @Expose
    
    @ReportField(description = "Disponibilidad de Riego", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem disponiblidadRiego;
    
    @Expose
    
    @ReportField(description = "Método de Riego", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem metodoRiego;
    
    @Expose
    
    @ReportField(description = "Cercanía Poblados", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem cercaniaPoblado;
    
    
    @Expose
    @ReportField(description = "Alcantarillado Sanitario", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem evacAguasServ;
    
    
    @Expose
    @ReportField(description = "Agua Potable", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem abastAgua;

    @Expose
    @ReportField(description = "Medidor de Agua Potable")
    private Boolean tieneAguaPotable = Boolean.FALSE;

    @Expose
    @ReportField(description = "No. Medidor agua")
    private Short numMedidoresAgua;
    
    @Expose
    
    @ReportField(description = "Energia Electrica", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem abastEnergia;

    @Expose
    @ReportField(description = "Medidor energia")
    private Boolean medidorEe;

    @Expose
    @ReportField(description = "No. Medidor")
    private Short numMedElect;

    @Expose
    @ReportField(description = "Transporte Público")
    private Boolean tpublico;

    @Expose
    @ReportField(description = "Recolección Basura")
    private Boolean recoleccionbasura = Boolean.FALSE;

    @Expose
    @ReportField(description = "Aseo calles")
    private Boolean aseoCalles;

    @Expose
    @ReportField(description = "Red Telefónica")
    private Boolean tieneTelfFijo;

    @Expose
    @ReportField(description = "Telefonía Satelital")
    private Boolean telefoniasatelital;

    @Expose
    @ReportField(description = "Tv. Pagada")
    private Boolean tvPag;

    @Expose
    @ReportField(description = "Internet")
    private Boolean tieneInternet;

    @Expose
    @ReportField(description = "Alarmas Comunitarias")
    private Boolean alarmas_comunitarias;

    @Expose
    @ReportField(description = "Aceras")
    private Boolean tieneAceras;

    @Expose
    @ReportField(description = "Bordillos")
    private Boolean tieneBordillo;

    @Expose
    @ReportField(description = "Alumbrado Público")
    private Boolean alumbrado;

    /**
     * @return
     */
    public Collection<CtlgItem> getUsosList() {
        return usosList;
    }

    /**
     * @param usosList
     */
    public void setUsosList(Collection<CtlgItem> usosList) {
        this.usosList = usosList;
    }

    /**
     * @return
     */
    public CtlgItem getDisponiblidadRiego() {
        return disponiblidadRiego;
    }

    /**
     * @param disponiblidadRiego
     */
    public void setDisponiblidadRiego(CtlgItem disponiblidadRiego) {
        this.disponiblidadRiego = disponiblidadRiego;
    }

    /**
     * @return
     */
    public CtlgItem getMetodoRiego() {
        return metodoRiego;
    }

    /**
     * @param metodoRiego
     */
    public void setMetodoRiego(CtlgItem metodoRiego) {
        this.metodoRiego = metodoRiego;
    }

    /**
     * @return
     */
    public CtlgItem getCercaniaPoblado() {
        return cercaniaPoblado;
    }

    /**
     * @param cercaniaPoblado
     */
    public void setCercaniaPoblado(CtlgItem cercaniaPoblado) {
        this.cercaniaPoblado = cercaniaPoblado;
    }

    /**
     * @return
     */
    public CtlgItem getAbastEnergia() {
        return abastEnergia;
    }

    /**
     * @param abastEnergia
     */
    public void setAbastEnergia(CtlgItem abastEnergia) {
        this.abastEnergia = abastEnergia;
    }

//    public Boolean getMedidorAguaBol() {
//        return medidorAguaBol;
//    }
//
//    public void setMedidorAguaBol(Boolean medidorAguaBol) {
//        this.medidorAguaBol = medidorAguaBol;
//    }

    /**
     *
     */
    public CatPredioS6() {
    }

    /**
     * @param id
     */
    public CatPredioS6(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param tieneAceras
     * @param tieneBordillo
     * @param tieneCunetas
     */
    public CatPredioS6(Long id, Boolean tieneAceras, Boolean tieneBordillo, Boolean tieneCunetas) {
        this.id = id;
        this.tieneAceras = tieneAceras;
        this.tieneBordillo = tieneBordillo;
        this.tieneCunetas = tieneCunetas;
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
    public Boolean getTieneAguaPotable() {
        return tieneAguaPotable;
    }

    /**
     * @param tieneAguaPotable
     */
    public void setTieneAguaPotable(Boolean tieneAguaPotable) {
        this.tieneAguaPotable = tieneAguaPotable;
    }

    /**
     * @return
     */
    public Short getNumMedidoresAgua() {
        return numMedidoresAgua;
    }

    /**
     * @param numMedidoresAgua
     */
    public void setNumMedidoresAgua(Short numMedidoresAgua) {
        this.numMedidoresAgua = numMedidoresAgua;
    }

    /**
     * @return
     */
    public Boolean getTieneAlcantarillado() {
        return tieneAlcantarillado;
    }

    /**
     * @param tieneAlcantarillado
     */
    public void setTieneAlcantarillado(Boolean tieneAlcantarillado) {
        this.tieneAlcantarillado = tieneAlcantarillado;
    }

    /**
     * @return
     */
    public Boolean getAlcantarilladoPluvial() {
        return alcantarilladoPluvial;
    }

    /**
     * @param alcantarilladoPluvial
     */
    public void setAlcantarilladoPluvial(Boolean alcantarilladoPluvial) {
        this.alcantarilladoPluvial = alcantarilladoPluvial;
    }

    /**
     * @return
     */
    public Boolean getTieneElectricidad() {
        return tieneElectricidad;
    }

    /**
     * @param tieneElectricidad
     */
    public void setTieneElectricidad(Boolean tieneElectricidad) {
        this.tieneElectricidad = tieneElectricidad;
    }

    /**
     * @return
     */
    public Short getNumMedElect() {
        return numMedElect;
    }

    /**
     * @param numMedElect
     */
    public void setNumMedElect(Short numMedElect) {
        this.numMedElect = numMedElect;
    }

    /**
     * @return
     */
    public Boolean getTieneInternet() {
        return tieneInternet;
    }

    /**
     * @param tieneInternet
     */
    public void setTieneInternet(Boolean tieneInternet) {
        this.tieneInternet = tieneInternet;
    }

    /**
     * @return
     */
    public Boolean getTieneTelfFijo() {
        return tieneTelfFijo;
    }

    /**
     * @param tieneTelfFijo
     */
    public void setTieneTelfFijo(Boolean tieneTelfFijo) {
        this.tieneTelfFijo = tieneTelfFijo;
    }

    /**
     * @return
     */
    public String getTelfFijo() {
        return telfFijo;
    }

    /**
     * @param telfFijo
     */
    public void setTelfFijo(String telfFijo) {
        this.telfFijo = telfFijo;
    }

    /**
     * @return
     */
    public Boolean getTieneAceras() {
        return tieneAceras;
    }

    /**
     * @param tieneAceras
     */
    public void setTieneAceras(Boolean tieneAceras) {
        this.tieneAceras = tieneAceras;
    }

    /**
     * @return
     */
    public Boolean getAlumbrado() {
        return alumbrado;
    }

    /**
     * @param alumbrado
     */
    public void setAlumbrado(Boolean alumbrado) {
        this.alumbrado = alumbrado;
    }

    /**
     * @return
     */
    public Boolean getAseoCalles() {
        return aseoCalles;
    }

    /**
     * @param aseoCalles
     */
    public void setAseoCalles(Boolean aseoCalles) {
        this.aseoCalles = aseoCalles;
    }

    /**
     * @return
     */
    public Boolean getTvPag() {
        return tvPag;
    }

    /**
     * @param tvPag
     */
    public void setTvPag(Boolean tvPag) {
        this.tvPag = tvPag;
    }

    /**
     * @return
     */
    public Boolean getMedidorEe() {
        return medidorEe;
    }

    /**
     * @param medidorEe
     */
    public void setMedidorEe(Boolean medidorEe) {
        this.medidorEe = medidorEe;
    }

    /**
     * @return
     */
    public Boolean getTpublico() {
        return tpublico;
    }

    /**
     * @param tpublico
     */
    public void setTpublico(Boolean tpublico) {
        this.tpublico = tpublico;
    }

    /**
     * @return
     */
    public Boolean getTieneBordillo() {
        return tieneBordillo;
    }

    /**
     * @param tieneBordillo
     */
    public void setTieneBordillo(Boolean tieneBordillo) {
        this.tieneBordillo = tieneBordillo;
    }

    /**
     * @return
     */
    public Boolean getTieneCunetas() {
        return tieneCunetas;
    }

    /**
     * @param tieneCunetas
     */
    public void setTieneCunetas(Boolean tieneCunetas) {
        this.tieneCunetas = tieneCunetas;
    }

    /**
     * @return
     */
    public Boolean getRecoleccionbasura() {
        return recoleccionbasura;
    }

    /**
     * @param recoleccionbasura
     */
    public void setRecoleccionbasura(Boolean recoleccionbasura) {
        this.recoleccionbasura = recoleccionbasura;
    }

    /**
     * @return
     */
    public Boolean getTelefoniasatelital() {
        return telefoniasatelital;
    }

    /**
     * @param telefoniasatelital
     */
    public void setTelefoniasatelital(Boolean telefoniasatelital) {
        this.telefoniasatelital = telefoniasatelital;
    }

    /**
     * @return
     */
    public Boolean getAlarmas_comunitarias() {
        return alarmas_comunitarias;
    }

    /**
     * @param alarmas_comunitarias
     */
    public void setAlarmas_comunitarias(Boolean alarmas_comunitarias) {
        this.alarmas_comunitarias = alarmas_comunitarias;
    }

    /**
     * @return
     */
    public String getNotaria() {
        return notaria;
    }

    /**
     * @param notaria
     */
    public void setNotaria(String notaria) {
        this.notaria = notaria;
    }

    /**
     * @return
     */
    public Date getFechaEscritura() {
        return fechaEscritura;
    }

    /**
     * @param fechaEscritura
     */
    public void setFechaEscritura(Date fechaEscritura) {
        this.fechaEscritura = fechaEscritura;
    }

    /**
     * @return
     */
    public Date getFechaInscripcion() {
        return fechaInscripcion;
    }

    /**
     * @param fechaInscripcion
     */
    public void setFechaInscripcion(Date fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    /**
     * @return
     */
    public BigInteger getNumRegistro() {
        return numRegistro;
    }

    /**
     * @param numRegistro
     */
    public void setNumRegistro(BigInteger numRegistro) {
        this.numRegistro = numRegistro;
    }

    /**
     * @return
     */
    public Integer getNumRepertorio() {
        return numRepertorio;
    }

    /**
     * @param numRepertorio
     */
    public void setNumRepertorio(Integer numRepertorio) {
        this.numRepertorio = numRepertorio;
    }

    /**
     * @return
     */
    public Integer getFolioDesde() {
        return folioDesde;
    }

    /**
     * @param folioDesde
     */
    public void setFolioDesde(Integer folioDesde) {
        this.folioDesde = folioDesde;
    }

    /**
     * @return
     */
    public Integer getFolioHasta() {
        return folioHasta;
    }

    /**
     * @param folioHasta
     */
    public void setFolioHasta(Integer folioHasta) {
        this.folioHasta = folioHasta;
    }

    /**
     * @return
     */
    public BigDecimal getAreaSolar() {
        return areaSolar;
    }

    /**
     * @param areaSolar
     */
    public void setAreaSolar(BigDecimal areaSolar) {
        this.areaSolar = areaSolar;
    }

    /**
     * @return
     */
    public BigDecimal getAreaCons() {
        return areaCons;
    }

    /**
     * @param areaCons
     */
    public void setAreaCons(BigDecimal areaCons) {
        this.areaCons = areaCons;
    }

    /**
     * @return
     */
    public BigDecimal getAlicuota() {
        return alicuota;
    }

    /**
     * @param alicuota
     */
    public void setAlicuota(BigDecimal alicuota) {
        this.alicuota = alicuota;
    }

    /**
     * @return
     */
    public String getLindLevNorte() {
        return lindLevNorte;
    }

    /**
     * @param lindLevNorte
     */
    public void setLindLevNorte(String lindLevNorte) {
        this.lindLevNorte = lindLevNorte;
    }

    /**
     * @return
     */
    public BigDecimal getLindLevNorteCon() {
        return lindLevNorteCon;
    }

    /**
     * @param lindLevNorteCon
     */
    public void setLindLevNorteCon(BigDecimal lindLevNorteCon) {
        this.lindLevNorteCon = lindLevNorteCon;
    }

    /**
     * @return
     */
    public String getLindLevSur() {
        return lindLevSur;
    }

    /**
     * @param lindLevSur
     */
    public void setLindLevSur(String lindLevSur) {
        this.lindLevSur = lindLevSur;
    }

    /**
     * @return
     */
    public BigDecimal getLindLevSurCon() {
        return lindLevSurCon;
    }

    /**
     * @param lindLevSurCon
     */
    public void setLindLevSurCon(BigDecimal lindLevSurCon) {
        this.lindLevSurCon = lindLevSurCon;
    }

    /**
     * @return
     */
    public String getLindLevEste() {
        return lindLevEste;
    }

    /**
     * @param lindLevEste
     */
    public void setLindLevEste(String lindLevEste) {
        this.lindLevEste = lindLevEste;
    }

    /**
     * @return
     */
    public BigDecimal getLindLevEsteCon() {
        return lindLevEsteCon;
    }

    /**
     * @param lindLevEsteCon
     */
    public void setLindLevEsteCon(BigDecimal lindLevEsteCon) {
        this.lindLevEsteCon = lindLevEsteCon;
    }

    /**
     * @return
     */
    public String getLindLevOeste() {
        return lindLevOeste;
    }

    /**
     * @param lindLevOeste
     */
    public void setLindLevOeste(String lindLevOeste) {
        this.lindLevOeste = lindLevOeste;
    }

    /**
     * @return
     */
    public BigDecimal getLindLevOesteCon() {
        return lindLevOesteCon;
    }

    /**
     * @param lindLevOesteCon
     */
    public void setLindLevOesteCon(BigDecimal lindLevOesteCon) {
        this.lindLevOesteCon = lindLevOesteCon;
    }

    /**
     * @return
     */
    public String getLindEscNorte() {
        return lindEscNorte;
    }

    /**
     * @param lindEscNorte
     */
    public void setLindEscNorte(String lindEscNorte) {
        this.lindEscNorte = lindEscNorte;
    }

    /**
     * @return
     */
    public BigDecimal getLindEscNorteCon() {
        return lindEscNorteCon;
    }

    /**
     * @param lindEscNorteCon
     */
    public void setLindEscNorteCon(BigDecimal lindEscNorteCon) {
        this.lindEscNorteCon = lindEscNorteCon;
    }

    /**
     * @return
     */
    public String getLindEscSur() {
        return lindEscSur;
    }

    /**
     * @param lindEscSur
     */
    public void setLindEscSur(String lindEscSur) {
        this.lindEscSur = lindEscSur;
    }

    /**
     * @return
     */
    public BigDecimal getLindEscSurCon() {
        return lindEscSurCon;
    }

    /**
     * @param lindEscSurCon
     */
    public void setLindEscSurCon(BigDecimal lindEscSurCon) {
        this.lindEscSurCon = lindEscSurCon;
    }

    /**
     * @return
     */
    public String getLindEscEste() {
        return lindEscEste;
    }

    /**
     * @param lindEscEste
     */
    public void setLindEscEste(String lindEscEste) {
        this.lindEscEste = lindEscEste;
    }

    /**
     * @return
     */
    public BigDecimal getLindEscEsteCon() {
        return lindEscEsteCon;
    }

    /**
     * @param lindEscEsteCon
     */
    public void setLindEscEsteCon(BigDecimal lindEscEsteCon) {
        this.lindEscEsteCon = lindEscEsteCon;
    }

    /**
     * @return
     */
    public String getLindEscOeste() {
        return lindEscOeste;
    }

    /**
     * @param lindEscOeste
     */
    public void setLindEscOeste(String lindEscOeste) {
        this.lindEscOeste = lindEscOeste;
    }

    /**
     * @return
     */
    public BigDecimal getLindEscOesteCon() {
        return lindEscOesteCon;
    }

    /**
     * @param lindEscOesteCon
     */
    public void setLindEscOesteCon(BigDecimal lindEscOesteCon) {
        this.lindEscOesteCon = lindEscOesteCon;
    }

    /**
     * @return
     */
    public String getFolioDesdeCad() {
        return folioDesdeCad;
    }

    /**
     * @param folioDesdeCad
     */
    public void setFolioDesdeCad(String folioDesdeCad) {
        this.folioDesdeCad = folioDesdeCad;
    }

    /**
     * @return
     */
    public String getFolioHastaCad() {
        return folioHastaCad;
    }

    /**
     * @param folioHastaCad
     */
    public void setFolioHastaCad(String folioHastaCad) {
        this.folioHastaCad = folioHastaCad;
    }

    /**
     * @return
     */
    public CtlgItem getAbastAgua() {
        return abastAgua;
    }

    /**
     * @param abastAgua
     */
    public void setAbastAgua(CtlgItem abastAgua) {
        this.abastAgua = abastAgua;
    }

    /**
     * @return
     */
    public CtlgItem getEvacAguasServ() {
        return evacAguasServ;
    }

    /**
     * @param evacAguasServ
     */
    public void setEvacAguasServ(CtlgItem evacAguasServ) {
        this.evacAguasServ = evacAguasServ;
    }

    /**
     * @return
     */
    public CtlgItem getAbasteElectrico() {
        return abasteElectrico;
    }

    /**
     * @param abasteElectrico
     */
    public void setAbasteElectrico(CtlgItem abasteElectrico) {
        this.abasteElectrico = abasteElectrico;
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
    public CatCanton getCanton() {
        return canton;
    }

    /**
     * @param canton
     */
    public void setCanton(CatCanton canton) {
        this.canton = canton;
    }

    /**
     * @return
     */
    public String getMedidorAgua() {
        return medidorAgua;
    }

    /**
     * @param medidorAgua
     */
    public void setMedidorAgua(String medidorAgua) {
        this.medidorAgua = medidorAgua;
    }

    /**
     * @return
     */
    public String getMedidorElectrico() {
        return medidorElectrico;
    }

    /**
     * @param medidorElectrico
     */
    public void setMedidorElectrico(String medidorElectrico) {
        this.medidorElectrico = medidorElectrico;
    }

    /**
     * @return
     */
    public CtlgItem getAbastAguaRecibe() {
        return abastAguaRecibe;
    }

    /**
     * @param abastAguaRecibe
     */
    public void setAbastAguaRecibe(CtlgItem abastAguaRecibe) {
        this.abastAguaRecibe = abastAguaRecibe;
    }

    /**
     * @return
     */
    public CtlgItem getRecolBasura() {
        return recolBasura;
    }

    /**
     * @param recolBasura
     */
    public void setRecolBasura(CtlgItem recolBasura) {
        this.recolBasura = recolBasura;
    }

    /**
     * @return
     */
    public Boolean getCoberturaCelular() {
        return coberturaCelular;
    }

    /**
     * @param coberturaCelular
     */
    public void setCoberturaCelular(Boolean coberturaCelular) {
        this.coberturaCelular = coberturaCelular;
    }

    /**
     * @return
     */
    public Collection<CtlgItem> getCtlgItemCollection() {
        return ctlgItemCollection;
    }

    /**
     * @param ctlgItemCollection
     */
    public void setCtlgItemCollection(Collection<CtlgItem> ctlgItemCollection) {
        this.ctlgItemCollection = ctlgItemCollection;
    }

    /**
     * @return
     */
    public Collection<CtlgItem> getCtlgItemCollectionInstalacionEspecial() {
        return ctlgItemCollectionInstalacionEspecial;
    }

    /**
     * @param ctlgItemCollectionInstalacionEspecial
     */
    public void setCtlgItemCollectionInstalacionEspecial(Collection<CtlgItem> ctlgItemCollectionInstalacionEspecial) {
        this.ctlgItemCollectionInstalacionEspecial = ctlgItemCollectionInstalacionEspecial;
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
        if (!(object instanceof CatPredioS6)) {
            return false;
        }
        CatPredioS6 other = (CatPredioS6) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatPredioS6[ id=" + id + " ]";
    }

}
