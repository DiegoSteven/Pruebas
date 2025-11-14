/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "proceso_reporte", schema = EsquemaConfig.APP1)

public class ProcesoReporte implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "num_liq_tram_tasas", length = 20)
    private String numLiqTramTasas;
    @Column(name = "num_tramite", length = 50)
    private String numTramite;
    @Column(name = "num_piso_sobre_nivel_bord")
    private BigInteger numPisoSobreNivelBord;
    @Column(name = "num_piso_bajo_nivel_bord")
    private BigInteger numPisoBajoNivelBord;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "area_construccion", precision = 12, scale = 4)
    private BigDecimal areaConstruccion;
    @Column(name = "area_solar", precision = 12, scale = 4)
    private BigDecimal areaSolar;
    @Column(name = "avaluo_construccion", precision = 12, scale = 4)
    private BigDecimal avaluoConstruccion;
    @Column(name = "avaluo_solar", precision = 12, scale = 4)
    private BigDecimal avaluoSolar;
    @Column(name = "avaluo_propiedad", precision = 12, scale = 4)
    private BigDecimal avaluoPropiedad;
    @Column(name = "base_calcu1", precision = 8, scale = 3)
    private BigDecimal baseCalcu1;
    @Column(name = "base_calcu2", precision = 8, scale = 2)
    private BigDecimal baseCalcu2;
    @Column(name = "fecha_impresion")
    @Temporal(TemporalType.DATE)
    private Date fechaImpresion;
    @Column(name = "total_pagar", precision = 14, scale = 2)
    private BigDecimal totalPagar;
    @Column(name = "area_edificacion", precision = 12, scale = 4)
    private BigDecimal areaEdificacion;
    @Column(name = "descripcion_edificacion", length = 2147483647, columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String descripcionEdificacion;
    @Column(name = "responsable_realizado_por", length = 100)
    private String responsableRealizadoPor;
    @Column(name = "calle", length = 50)
    private String calle;
    @Column(name = "num_predio")
    private BigInteger numPredio;
    @Column(name = "anio_tramite")
    private BigInteger anioTramite;
    @Column(name = "processid", length = 50)
    private String processid;
    @Column(name = "num_reporte")
    private BigInteger numReporte;
    @Column(name = "num_planos_ingresados")
    private BigInteger numPlanosIngresados;
    @Column(name = "metros_lineales_lineaf", precision = 14, scale = 2)
    private BigDecimal metrosLinealesLineaf;
    @Column(name = "presupuesto_obra", precision = 14, scale = 2)
    private BigDecimal presupuestoObra;
    @Column(name = "fiscalizacion", precision = 12, scale = 2)
    private BigDecimal fiscalizacion;
    @Column(name = "valor_uno", precision = 12, scale = 2)
    private BigDecimal valorUno;
    @Column(name = "por_estudio_proyecto", precision = 12, scale = 2)
    private BigDecimal porEstudioProyecto;
    @Column(name = "area_excedente", precision = 12, scale = 2)
    private BigDecimal areaExcedente;
    @JoinColumn(name = "firma", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private PeFirma firma;
    @JoinColumn(name = "tipo_tramite", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private GeTipoTramite tipoTramite;
    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredio predio;
    @JoinColumn(name = "nom_solicitante", referencedColumnName = "id", nullable = false)
    @ManyToOne
    private CatEnte nomSolicitante;
    @JoinColumn(name = "usuario_creador", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private AclUser usuarioCreador;

    /**
     *
     */
    public ProcesoReporte() {
    }

    /**
     * @param id
     */
    public ProcesoReporte(Long id) {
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
    public String getNumLiqTramTasas() {
        return numLiqTramTasas;
    }

    /**
     * @param numLiqTramTasas
     */
    public void setNumLiqTramTasas(String numLiqTramTasas) {
        this.numLiqTramTasas = numLiqTramTasas;
    }

    /**
     * @return
     */
    public String getNumTramite() {
        return numTramite;
    }

    /**
     * @param numTramite
     */
    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    /**
     * @return
     */
    public BigInteger getNumPisoSobreNivelBord() {
        return numPisoSobreNivelBord;
    }

    /**
     * @param numPisoSobreNivelBord
     */
    public void setNumPisoSobreNivelBord(BigInteger numPisoSobreNivelBord) {
        this.numPisoSobreNivelBord = numPisoSobreNivelBord;
    }

    /**
     * @return
     */
    public BigInteger getNumPisoBajoNivelBord() {
        return numPisoBajoNivelBord;
    }

    /**
     * @param numPisoBajoNivelBord
     */
    public void setNumPisoBajoNivelBord(BigInteger numPisoBajoNivelBord) {
        this.numPisoBajoNivelBord = numPisoBajoNivelBord;
    }

    /**
     * @return
     */
    public BigDecimal getAreaConstruccion() {
        return areaConstruccion;
    }

    /**
     * @param areaConstruccion
     */
    public void setAreaConstruccion(BigDecimal areaConstruccion) {
        this.areaConstruccion = areaConstruccion;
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
    public BigDecimal getAvaluoConstruccion() {
        return avaluoConstruccion;
    }

    /**
     * @param avaluoConstruccion
     */
    public void setAvaluoConstruccion(BigDecimal avaluoConstruccion) {
        this.avaluoConstruccion = avaluoConstruccion;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoSolar() {
        return avaluoSolar;
    }

    /**
     * @param avaluoSolar
     */
    public void setAvaluoSolar(BigDecimal avaluoSolar) {
        this.avaluoSolar = avaluoSolar;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluoPropiedad() {
        return avaluoPropiedad;
    }

    /**
     * @param avaluoPropiedad
     */
    public void setAvaluoPropiedad(BigDecimal avaluoPropiedad) {
        this.avaluoPropiedad = avaluoPropiedad;
    }

    /**
     * @return
     */
    public BigDecimal getBaseCalcu1() {
        return baseCalcu1;
    }

    /**
     * @param baseCalcu1
     */
    public void setBaseCalcu1(BigDecimal baseCalcu1) {
        this.baseCalcu1 = baseCalcu1;
    }

    /**
     * @return
     */
    public BigDecimal getBaseCalcu2() {
        return baseCalcu2;
    }

    /**
     * @param baseCalcu2
     */
    public void setBaseCalcu2(BigDecimal baseCalcu2) {
        this.baseCalcu2 = baseCalcu2;
    }

    /**
     * @return
     */
    public Date getFechaImpresion() {
        return fechaImpresion;
    }

    /**
     * @param fechaImpresion
     */
    public void setFechaImpresion(Date fechaImpresion) {
        this.fechaImpresion = fechaImpresion;
    }

    /**
     * @return
     */
    public BigDecimal getTotalPagar() {
        return totalPagar;
    }

    /**
     * @param totalPagar
     */
    public void setTotalPagar(BigDecimal totalPagar) {
        this.totalPagar = totalPagar;
    }

    /**
     * @return
     */
    public BigDecimal getAreaEdificacion() {
        return areaEdificacion;
    }

    /**
     * @param areaEdificacion
     */
    public void setAreaEdificacion(BigDecimal areaEdificacion) {
        this.areaEdificacion = areaEdificacion;
    }

    /**
     * @return
     */
    public String getDescripcionEdificacion() {
        return descripcionEdificacion;
    }

    /**
     * @param descripcionEdificacion
     */
    public void setDescripcionEdificacion(String descripcionEdificacion) {
        this.descripcionEdificacion = descripcionEdificacion;
    }

    /**
     * @return
     */
    public String getResponsableRealizadoPor() {
        return responsableRealizadoPor;
    }

    /**
     * @param responsableRealizadoPor
     */
    public void setResponsableRealizadoPor(String responsableRealizadoPor) {
        this.responsableRealizadoPor = responsableRealizadoPor;
    }

    /**
     * @return
     */
    public String getCalle() {
        return calle;
    }

    /**
     * @param calle
     */
    public void setCalle(String calle) {
        this.calle = calle;
    }

    /**
     * @return
     */
    public BigInteger getNumPredio() {
        return numPredio;
    }

    /**
     * @param numPredio
     */
    public void setNumPredio(BigInteger numPredio) {
        this.numPredio = numPredio;
    }

    /**
     * @return
     */
    public BigInteger getAnioTramite() {
        return anioTramite;
    }

    /**
     * @param anioTramite
     */
    public void setAnioTramite(BigInteger anioTramite) {
        this.anioTramite = anioTramite;
    }

    /**
     * @return
     */
    public String getProcessid() {
        return processid;
    }

    /**
     * @param processid
     */
    public void setProcessid(String processid) {
        this.processid = processid;
    }

    /**
     * @return
     */
    public BigInteger getNumReporte() {
        return numReporte;
    }

    /**
     * @param numReporte
     */
    public void setNumReporte(BigInteger numReporte) {
        this.numReporte = numReporte;
    }

    /**
     * @return
     */
    public BigInteger getNumPlanosIngresados() {
        return numPlanosIngresados;
    }

    /**
     * @param numPlanosIngresados
     */
    public void setNumPlanosIngresados(BigInteger numPlanosIngresados) {
        this.numPlanosIngresados = numPlanosIngresados;
    }

    /**
     * @return
     */
    public BigDecimal getMetrosLinealesLineaf() {
        return metrosLinealesLineaf;
    }

    /**
     * @param metrosLinealesLineaf
     */
    public void setMetrosLinealesLineaf(BigDecimal metrosLinealesLineaf) {
        this.metrosLinealesLineaf = metrosLinealesLineaf;
    }

    /**
     * @return
     */
    public BigDecimal getPresupuestoObra() {
        return presupuestoObra;
    }

    /**
     * @param presupuestoObra
     */
    public void setPresupuestoObra(BigDecimal presupuestoObra) {
        this.presupuestoObra = presupuestoObra;
    }

    /**
     * @return
     */
    public BigDecimal getFiscalizacion() {
        return fiscalizacion;
    }

    /**
     * @param fiscalizacion
     */
    public void setFiscalizacion(BigDecimal fiscalizacion) {
        this.fiscalizacion = fiscalizacion;
    }

    /**
     * @return
     */
    public BigDecimal getValorUno() {
        return valorUno;
    }

    /**
     * @param valorUno
     */
    public void setValorUno(BigDecimal valorUno) {
        this.valorUno = valorUno;
    }

    /**
     * @return
     */
    public BigDecimal getPorEstudioProyecto() {
        return porEstudioProyecto;
    }

    /**
     * @param porEstudioProyecto
     */
    public void setPorEstudioProyecto(BigDecimal porEstudioProyecto) {
        this.porEstudioProyecto = porEstudioProyecto;
    }

    /**
     * @return
     */
    public BigDecimal getAreaExcedente() {
        return areaExcedente;
    }

    /**
     * @param areaExcedente
     */
    public void setAreaExcedente(BigDecimal areaExcedente) {
        this.areaExcedente = areaExcedente;
    }

    /**
     * @return
     */
    public PeFirma getFirma() {
        return firma;
    }

    /**
     * @param firma
     */
    public void setFirma(PeFirma firma) {
        this.firma = firma;
    }

    /**
     * @return
     */
    public GeTipoTramite getTipoTramite() {
        return tipoTramite;
    }

    /**
     * @param tipoTramite
     */
    public void setTipoTramite(GeTipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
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
    public CatEnte getNomSolicitante() {
        return nomSolicitante;
    }

    /**
     * @param nomSolicitante
     */
    public void setNomSolicitante(CatEnte nomSolicitante) {
        this.nomSolicitante = nomSolicitante;
    }

    /**
     * @return
     */
    public AclUser getUsuarioCreador() {
        return usuarioCreador;
    }

    /**
     * @param usuarioCreador
     */
    public void setUsuarioCreador(AclUser usuarioCreador) {
        this.usuarioCreador = usuarioCreador;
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
        if (!(object instanceof ProcesoReporte)) {
            return false;
        }
        ProcesoReporte other = (ProcesoReporte) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ProcesoReporte[ id=" + id + " ]";
    }

}
