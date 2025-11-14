/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;

/**
 * @author supergold
 */
@Entity
@Table(name = "secuencia_tramite", schema = EsquemaConfig.SECUENCIAS)

public class SecuenciaTramite implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "anio", nullable = false)
    private Integer anio;
    @JoinColumn(name = "tramite_departamento", referencedColumnName = "id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY)
    private GeTipoTramite tramiteDepartamento;
    @Column(name = "secuencia", nullable = false)
    private Long secuencia;
    @Column(name = "fecha_actualizacion", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    @Column(name = "tipo")
    private String tipo;

    /**
     *
     */
    public SecuenciaTramite() {
    }

    /**
     * @param id
     */
    public SecuenciaTramite(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param anio
     * @param secuencia
     * @param fechaActualizacion
     */
    public SecuenciaTramite(Long id, Integer anio, Long secuencia, Date fechaActualizacion) {
        this.id = id;
        this.anio = anio;
        this.secuencia = secuencia;
        this.fechaActualizacion = fechaActualizacion;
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
    public Integer getAnio() {
        return anio;
    }

    /**
     * @param anio
     */
    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    /**
     * @return
     */
    public GeTipoTramite getTramiteDepartamento() {
        return tramiteDepartamento;
    }

    /**
     * @param tramiteDepartamento
     */
    public void setTramiteDepartamento(GeTipoTramite tramiteDepartamento) {
        this.tramiteDepartamento = tramiteDepartamento;
    }

    /**
     * @return
     */
    public Long getSecuencia() {
        return secuencia;
    }

    /**
     * @param secuencia
     */
    public void setSecuencia(Long secuencia) {
        this.secuencia = secuencia;
    }

    /**
     * @return
     */
    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    /**
     * @param fechaActualizacion
     */
    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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
        if (!(object instanceof SecuenciaTramite)) {
            return false;
        }
        SecuenciaTramite other = (SecuenciaTramite) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "SecuenciaTramite[ id=" + id + " ]";
    }

}
