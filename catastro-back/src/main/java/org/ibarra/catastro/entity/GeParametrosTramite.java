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
@Table(name = "ge_parametros_tramite", schema = EsquemaConfig.APP1)

public class GeParametrosTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "parametro", length = 255)
    private String parametro;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor", precision = 12, scale = 2)
    private BigDecimal valor;
    @Column(name = "descripcion", length = 255)
    private String descripcion;
    @JoinColumn(name = "tramite_tipo", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    private GeTipoTramite tramiteTipo;

    /**
     *
     */
    public GeParametrosTramite() {
    }

    /**
     * @param id
     */
    public GeParametrosTramite(Long id) {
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
    public String getParametro() {
        return parametro;
    }

    /**
     * @param parametro
     */
    public void setParametro(String parametro) {
        this.parametro = parametro;
    }

    /**
     * @return
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     * @param valor
     */
    public void setValor(BigDecimal valor) {
        this.valor = valor;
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
    public GeTipoTramite getTramiteTipo() {
        return tramiteTipo;
    }

    /**
     * @param tramiteTipo
     */
    public void setTramiteTipo(GeTipoTramite tramiteTipo) {
        this.tramiteTipo = tramiteTipo;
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
        if (!(object instanceof GeParametrosTramite)) {
            return false;
        }
        GeParametrosTramite other = (GeParametrosTramite) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "GeParametrosTramite[ id=" + id + " ]";
    }

}
