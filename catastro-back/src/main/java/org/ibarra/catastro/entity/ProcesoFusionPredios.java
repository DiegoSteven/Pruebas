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

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "proceso_fusion_predios", schema = EsquemaConfig.APP1)

public class ProcesoFusionPredios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "avaluo_solar", precision = 12, scale = 4)
    private BigDecimal avaluoSolar;
    @Column(name = "avaluo_construccion", precision = 12, scale = 4)
    private BigDecimal avaluoConstruccion;
    @Column(name = "avaluo_edificacion", precision = 12, scale = 4)
    private BigDecimal avaluoEdificacion;
    @JoinColumn(name = "reporte_proceso", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private HistoricoTramiteDet htd;
    @JoinColumn(name = "predio", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private CatPredio predio;
    @JoinColumn(name = "tramite", referencedColumnName = "id_tramite", nullable = false)
    @ManyToOne
    private HistoricoTramites tramite;

    /**
     *
     */
    public ProcesoFusionPredios() {
    }

    /**
     * @param id
     */
    public ProcesoFusionPredios(Long id) {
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
    public HistoricoTramiteDet getHtd() {
        return htd;
    }

    /**
     * @param htd
     */
    public void setHtd(HistoricoTramiteDet htd) {
        this.htd = htd;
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
    public HistoricoTramites getTramite() {
        return tramite;
    }

    /**
     * @param tramite
     */
    public void setTramite(HistoricoTramites tramite) {
        this.tramite = tramite;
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
        if (!(object instanceof ProcesoFusionPredios)) {
            return false;
        }
        ProcesoFusionPredios other = (ProcesoFusionPredios) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ProcesoFusionPredios[ id=" + id + " ]";
    }

}
