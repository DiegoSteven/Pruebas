/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;

/**
 * @author Anyelo
 */
@Entity
@Table(name = "tipo_departamento", schema = EsquemaConfig.FLOW)

public class TipoDepartamento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(name = "nom_departamento", length = 100)
    private String nomDepartamento;
    @Column(name = "rol_id", nullable = false)
    private long rolId;
    @Column(name = "estado", nullable = false, length = 1)
    private String estado;
    @Column(name = "nom_director", length = 50)
    private String nomDirector;

    /**
     *
     */
    public TipoDepartamento() {
    }

    /**
     * @param id
     */
    public TipoDepartamento(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param rolId
     * @param estado
     */
    public TipoDepartamento(Long id, long rolId, String estado) {
        this.id = id;
        this.rolId = rolId;
        this.estado = estado;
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
    public String getNomDepartamento() {
        return nomDepartamento;
    }

    /**
     * @param nomDepartamento
     */
    public void setNomDepartamento(String nomDepartamento) {
        this.nomDepartamento = nomDepartamento;
    }

    /**
     * @return
     */
    public long getRolId() {
        return rolId;
    }

    /**
     * @param rolId
     */
    public void setRolId(long rolId) {
        this.rolId = rolId;
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * @return
     */
    public String getNomDirector() {
        return nomDirector;
    }

    /**
     * @param nomDirector
     */
    public void setNomDirector(String nomDirector) {
        this.nomDirector = nomDirector;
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
        if (!(object instanceof TipoDepartamento)) {
            return false;
        }
        TipoDepartamento other = (TipoDepartamento) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TipoDepartamento[ id=" + id + " ]";
    }

}
