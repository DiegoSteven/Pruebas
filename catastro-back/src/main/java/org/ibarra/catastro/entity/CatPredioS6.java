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
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_predio_s6", schema = EsquemaConfig.APP1, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"predio"})})

@org.hibernate.annotations.DynamicUpdate

public class CatPredioS6 implements Serializable {

    private static final long serialVersionUID = 8799656478674716638L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @Column(name = "tiene_alcantarillado")
    @Expose
    private Boolean tieneAlcantarillado;
    @Column(name = "alcantarillado_pluvial")
    @Expose
    private Boolean alcantarilladoPluvial;
    @Column(name = "tiene_electricidad")
    @Expose
    private Boolean tieneElectricidad = Boolean.FALSE;
    @Column(name = "cobertura_celular")
    @Expose
    private Boolean coberturaCelular;
    @Column(name = "telf_fijo", length = 255)
    @Expose
    private String telfFijo;
    @Column(name = "tiene_cunetas")
    @Expose
    private Boolean tieneCunetas;
    @Column(name = "notaria")
    @Expose
    private String notaria;
    @Column(name = "fecha_escritura")
    @Temporal(TemporalType.DATE)
    private Date fechaEscritura;
    @Column(name = "fecha_inscripcion")
    @Temporal(TemporalType.DATE)
    private Date fechaInscripcion;
    @Column(name = "num_registro", columnDefinition = "bigint")
    @Expose
    private BigInteger numRegistro;
    @Column(name = "num_repertorio")
    private Integer numRepertorio;
    @Column(name = "folio_desde")
    @Expose
    private Integer folioDesde;
    @Column(name = "folio_hasta")
    @Expose
    private Integer folioHasta;
    @Column(name = "area_solar", precision = 14, scale = 4)
    @Expose
    private BigDecimal areaSolar;
    @Column(name = "area_cons", precision = 14, scale = 4)
    @Expose
    private BigDecimal areaCons;
    @Column(name = "alicuota", precision = 12, scale = 3)
    @Expose
    private BigDecimal alicuota;
    @Column(name = "lind_lev_norte")
    private String lindLevNorte;
    @Column(name = "lind_lev_norte_con")
    private BigDecimal lindLevNorteCon;
    @Column(name = "lind_lev_sur")
    @Expose
    private String lindLevSur;
    @Column(name = "lind_lev_sur_con")
    @Expose
    private BigDecimal lindLevSurCon;
    @Column(name = "lind_lev_este")
    @Expose
    private String lindLevEste;
    @Column(name = "lind_lev_este_con")
    @Expose
    private BigDecimal lindLevEsteCon;
    @Column(name = "lind_lev_oeste")
    private String lindLevOeste;
    @Column(name = "lind_lev_oeste_con")
    @Expose
    private BigDecimal lindLevOesteCon;
    @Column(name = "lind_esc_norte")
    @Expose
    private String lindEscNorte;
    @Column(name = "lind_esc_norte_con")
    @Expose
    private BigDecimal lindEscNorteCon;
    @Column(name = "lind_esc_sur")
    @Expose
    private String lindEscSur;
    @Column(name = "lind_esc_sur_con")
    @Expose
    private BigDecimal lindEscSurCon;
    @Column(name = "lind_esc_este")
    @Expose
    private String lindEscEste;
    @Column(name = "lind_esc_este_con")
    @Expose
    private BigDecimal lindEscEsteCon;
    @Column(name = "lind_esc_oeste")
    @Expose
    private String lindEscOeste;
    @Column(name = "lind_esc_oeste_con")
    @Expose
    private BigDecimal lindEscOesteCon;
    @Column(name = "folio_desde_cad", length = 40)
    private String folioDesdeCad;
    @Column(name = "folio_hasta_cad", length = 40)
    private String folioHastaCad;
    @JoinColumn(name = "abas_agua_recibe", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Agua Recibe", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem abastAguaRecibe;
    @JoinColumn(name = "recol_basura", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Eliminacion de basura", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem recolBasura;
    @JoinColumn(name = "abaste_electrico", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Energia Elecrtica Proviene", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem abasteElectrico;
    @JoinColumn(name = "predio", referencedColumnName = "id", nullable = false)
    @OneToOne
    @JsonSerialize(using = CatPredioDeserializer.class)
    private CatPredio predio;
    @JoinColumn(name = "canton", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatCanton canton;
    @Column(name = "medidor_agua")
    @Expose
    private String medidorAgua;
    @Column(name = "medidor_electrico")
    @Expose
    private String medidorElectrico;
    @JoinTable(schema = EsquemaConfig.APP1, name = "cat_predio_s6_has_usos", joinColumns = {
            @JoinColumn(name = "predio_s6", referencedColumnName = "id", nullable = false)}, inverseJoinColumns = {
            @JoinColumn(name = "uso", referencedColumnName = "id", nullable = false)})
    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @Expose
    private Collection<CtlgItem> usosList;
    @JoinTable(name = "cat_predio_s6_has_vias", joinColumns = {
            @JoinColumn(name = "predio_s6", updatable = true, referencedColumnName = "id", nullable = false)}, inverseJoinColumns = {
            @JoinColumn(name = "ctlg_item", updatable = true, referencedColumnName = "id", nullable = false)}, schema = EsquemaConfig.APP1)
    @ManyToMany(fetch = FetchType.LAZY)
    @Expose
    private Collection<CtlgItem> ctlgItemCollection;
    @JoinTable(name = "cat_predio_s6_has_instalacion_especial", joinColumns = {
            @JoinColumn(name = "predio_s6", updatable = true, referencedColumnName = "id", nullable = false)}, inverseJoinColumns = {
            @JoinColumn(name = "ctlg_item", updatable = true, referencedColumnName = "id", nullable = false)}, schema = EsquemaConfig.APP1)
    @ManyToMany(fetch = FetchType.LAZY)
    @Expose
    private Collection<CtlgItem> ctlgItemCollectionInstalacionEspecial;

    @JoinColumn(name = "disponibilidad_riego", referencedColumnName = "id")
    @Expose
    @ManyToOne
    @ReportField(description = "Disponibilidad de Riego", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem disponiblidadRiego;
    @JoinColumn(name = "metodo_riego", referencedColumnName = "id")
    @Expose
    @ManyToOne
    @ReportField(description = "Método de Riego", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem metodoRiego;
    @JoinColumn(name = "cercania_poblado", referencedColumnName = "id")
    @Expose
    @ManyToOne
    @ReportField(description = "Cercanía Poblados", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem cercaniaPoblado;
    @JoinColumn(name = "evac_aguas_serv", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Alcantarillado Sanitario", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem evacAguasServ;
    @JoinColumn(name = "abast_agua_proviene", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Agua Potable", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem abastAgua;
    @Column(name = "tiene_agua_potable")
    @Expose
    @ReportField(description = "Medidor de Agua Potable")
    private Boolean tieneAguaPotable = Boolean.FALSE;
    @Column(name = "num_medidores_agua")
    @Expose
    @ReportField(description = "No. Medidor agua")
    private Short numMedidoresAgua;
    @JoinColumn(name = "abast_energia_proviene", referencedColumnName = "id")
    @Expose
    @ManyToOne
    @ReportField(description = "Energia Electrica", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem abastEnergia;
    @Column(name = "medidor_ee")
    @Expose
    @ReportField(description = "Medidor energia")
    private Boolean medidorEe;
    @Column(name = "num_med_elect")
    @Expose
    @ReportField(description = "No. Medidor")
    private Short numMedElect;
    @Column(name = "tpublico")
    @Expose
    @ReportField(description = "Transporte Público")
    private Boolean tpublico;
    @Column(name = "recoleccion_basura")
    @Expose
    @ReportField(description = "Recolección Basura")
    private Boolean recoleccionbasura = Boolean.FALSE;
    @Column(name = "aseo_calles")
    @Expose
    @ReportField(description = "Aseo calles")
    private Boolean aseoCalles;
    @Column(name = "tiene_telf_fijo")
    @Expose
    @ReportField(description = "Red Telefónica")
    private Boolean tieneTelfFijo;
    @Column(name = "telefonia_satelital")
    @Expose
    @ReportField(description = "Telefonía Satelital")
    private Boolean telefoniasatelital;
    @Column(name = "tv_pag")
    @Expose
    @ReportField(description = "Tv. Pagada")
    private Boolean tvPag;
    @Column(name = "tiene_internet")
    @Expose
    @ReportField(description = "Internet")
    private Boolean tieneInternet;
    @Column(name = "alarmas_comunitarias")
    @Expose
    @ReportField(description = "Alarmas Comunitarias")
    private Boolean alarmas_comunitarias;
    @Column(name = "tiene_aceras")
    @Expose
    @ReportField(description = "Aceras")
    private Boolean tieneAceras;
    @Column(name = "tiene_bordillo")
    @Expose
    @ReportField(description = "Bordillos")
    private Boolean tieneBordillo;
    @Column(name = "alumbrado")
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
