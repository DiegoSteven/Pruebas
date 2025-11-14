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
import java.util.List;

/**
 * @author Anyelo
 */
@Entity
@Table(name = "historico_tramite_det", schema = EsquemaConfig.FLOW)

public class HistoricoTramiteDet implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id")
    private Long id;
    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredio predio;
    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;
    @Column(name = "estado")
    private Boolean estado = Boolean.FALSE;
    @JoinColumn(name = "tramite", referencedColumnName = "id_tramite")
    @ManyToOne(fetch = FetchType.LAZY)
    private HistoricoTramites tramite;
    @Column(name = "avaluo_solar", precision = 19, scale = 4)
    private BigDecimal avaluoSolar;
    @Column(name = "avaluo_construccion", precision = 19, scale = 4)
    private BigDecimal avaluoConstruccion;
    @Column(name = "avaluo_edificacion", precision = 19, scale = 4)
    private BigDecimal avaluoEdificacion;
    @Column(name = "descripcion", length = 1000)
    private String descripcion;
    @Column(name = "total", precision = 19, scale = 2)
    private BigDecimal total;
    @Column(name = "area_edificacion", precision = 18, scale = 4)
    private BigDecimal areaEdificacion;
    @Column(name = "base_calculo", precision = 8, scale = 3)
    private BigDecimal baseCalculo;
    @Column(name = "num_tasa")
    private BigInteger numTasa = BigInteger.ZERO;
    @Column(name = "num_pisos_sobre_bord")
    private BigInteger numPisosSobreBord;
    @Column(name = "num_pisos_bajo_bord")
    private BigInteger numPisosBajoBord;
    @Column(name = "pres_obra", precision = 14, scale = 4)
    private BigDecimal presObra;
    @Column(name = "num_planos")
    private BigInteger numPlanos;
    @Column(name = "area_exedente", precision = 10, scale = 4)
    private BigDecimal areaExedente;
    @Column(name = "avaluo_propiedad", precision = 19, scale = 4)
    private BigDecimal avaluoPropiedad;
    @Column(name = "responsable", length = 200)
    private String responsable;
    @Column(name = "carta_adosamiento", nullable = false)
    private boolean cartaAdosamiento;
    @Column(name = "valor_x_metro", precision = 18, scale = 4)
    private BigDecimal valorXMetro;
    @Column(name = "depreciacion", precision = 18, scale = 4)
    private BigDecimal depreciacion;
    @Column(name = "to_json", columnDefinition = EsquemaConfig.LONG_TEXT_TYPE)
    private String json;
    @Transient
    private List<Observaciones> observaciones;

    /**
     *
     */
    public HistoricoTramiteDet() {
        this.estado = Boolean.FALSE;
    }

    /**
     * @param id
     */
    public HistoricoTramiteDet(Long id) {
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
    public Date getFecCre() {
        return fecCre;
    }

    /**
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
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
    public HistoricoTramites getTramite() {
        return tramite;
    }

    /**
     * @param tramite
     */
    public void setTramite(HistoricoTramites tramite) {
        this.tramite = tramite;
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
    public BigDecimal getAvaluoEdificacion() {
        return avaluoEdificacion;
    }

    /**
     * @param avaluoEdificacion
     */
    public void setAvaluoEdificacion(BigDecimal avaluoEdificacion) {
        this.avaluoEdificacion = avaluoEdificacion;
    }

    /**
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * @return
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * @param total
     */
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    /**
     * @return
     */
    public BigDecimal getBaseCalculo() {
        return baseCalculo;
    }

    /**
     * @param baseCalculo
     */
    public void setBaseCalculo(BigDecimal baseCalculo) {
        this.baseCalculo = baseCalculo;
    }

    /**
     * PRESICION DE 12,4
     *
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
    public String getResponsable() {
        return responsable;
    }

    /**
     * @param responsable
     */
    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    /**
     * @return
     */
    public boolean isCartaAdosamiento() {
        return cartaAdosamiento;
    }

    /**
     * @param cartaAdosamiento
     */
    public void setCartaAdosamiento(boolean cartaAdosamiento) {
        this.cartaAdosamiento = cartaAdosamiento;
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
        if (!(object instanceof HistoricoTramiteDet)) {
            return false;
        }
        HistoricoTramiteDet other = (HistoricoTramiteDet) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "HistoricoTramiteDet[ id=" + id + " ]";
    }

    /**
     * @return
     */
    public BigInteger getNumTasa() {
        if (numTasa == null) {
            numTasa = BigInteger.ZERO;
        }
        return numTasa;
    }

    /**
     * @param numTasa
     */
    public void setNumTasa(BigInteger numTasa) {
        this.numTasa = numTasa;
    }

    /**
     * @return
     */
    public BigInteger getNumPisosSobreBord() {
        return numPisosSobreBord;
    }

    /**
     * @param numPisosSobreBord
     */
    public void setNumPisosSobreBord(BigInteger numPisosSobreBord) {
        this.numPisosSobreBord = numPisosSobreBord;
    }

    /**
     * @return
     */
    public BigInteger getNumPisosBajoBord() {
        return numPisosBajoBord;
    }

    /**
     * @param numPisosBajoBord
     */
    public void setNumPisosBajoBord(BigInteger numPisosBajoBord) {
        this.numPisosBajoBord = numPisosBajoBord;
    }

    /**
     * @return
     */
    public BigDecimal getPresObra() {
        return presObra;
    }

    /**
     * @param presObra
     */
    public void setPresObra(BigDecimal presObra) {
        this.presObra = presObra;
    }

    /**
     * @return
     */
    public BigInteger getNumPlanos() {
        return numPlanos;
    }

    /**
     * @param numPlanos
     */
    public void setNumPlanos(BigInteger numPlanos) {
        this.numPlanos = numPlanos;
    }

    /**
     * @return
     */
    public BigDecimal getAreaExedente() {
        return areaExedente;
    }

    /**
     * @param areaExedente
     */
    public void setAreaExedente(BigDecimal areaExedente) {
        this.areaExedente = areaExedente;
    }

    /**
     * @return
     */
    public BigDecimal getValorXMetro() {
        return valorXMetro;
    }

    /**
     * @param valorXMetro
     */
    public void setValorXMetro(BigDecimal valorXMetro) {
        this.valorXMetro = valorXMetro;
    }

    /**
     * @return
     */
    public BigDecimal getDepreciacion() {
        return depreciacion;
    }

    /**
     * @param depreciacion
     */
    public void setDepreciacion(BigDecimal depreciacion) {
        this.depreciacion = depreciacion;
    }

    /**
     * @return
     */
    public CatPredio getPredioRustico() {
        return predio;
    }

    /**
     * @param predioRustico
     */
    public void setPredioRustico(CatPredio predioRustico) {
        this.predio = predioRustico;
    }

    /**
     * @return
     */
    public String getJson() {
        return json;
    }

    /**
     * @param json
     */
    public void setJson(String json) {
        this.json = json;
    }

    /**
     * @return
     */
    public List<Observaciones> getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(List<Observaciones> observaciones) {
        this.observaciones = observaciones;
    }

}
