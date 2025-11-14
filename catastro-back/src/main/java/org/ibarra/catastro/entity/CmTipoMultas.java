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
import java.util.Date;

/**
 * @author Angel Navarro
 * @date 05/09/2016
 */
@Entity
@Table(name = "cm_tipo_multas", schema = EsquemaConfig.FINANCIERO)


public class CmTipoMultas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "descripcion", length = 4000)
    private String descripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor", precision = 19, scale = 2)
    private BigDecimal valor;
    @Column(name = "usuario_ingreso", length = 25)
    private String usuarioIngreso;
    @Column(name = "fecha_ingreso")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaIngreso;

    @JoinColumn(name = "clase_multa", referencedColumnName = "id")
    @ManyToOne
    private CmClaseMultas claseMulta;
    @Column(name = "es_porcentaje")
    private Boolean esPorcentaje;

    /**
     *
     */
    public CmTipoMultas() {
    }

    /**
     * @param id
     */
    public CmTipoMultas(Long id) {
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
    public String getUsuarioIngreso() {
        return usuarioIngreso;
    }

    /**
     * @param usuarioIngreso
     */
    public void setUsuarioIngreso(String usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
    }

    /**
     * @return
     */
    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    /**
     * @param fechaIngreso
     */
    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * @return
     */
    public CmClaseMultas getClaseMulta() {
        return claseMulta;
    }

    /**
     * @param claseMulta
     */
    public void setClaseMulta(CmClaseMultas claseMulta) {
        this.claseMulta = claseMulta;
    }

    /**
     * @return
     */
    public Boolean getEsPorcentaje() {
        return esPorcentaje;
    }

    /**
     * @param esPorcentaje
     */
    public void setEsPorcentaje(Boolean esPorcentaje) {
        this.esPorcentaje = esPorcentaje;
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
        if (!(object instanceof CmTipoMultas)) {
            return false;
        }
        CmTipoMultas other = (CmTipoMultas) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CmTipoMultas[ id=" + id + " ]";
    }

}
