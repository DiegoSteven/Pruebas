/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity;

import com.google.gson.annotations.Expose;
import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;

/**
 * @author AngelNavarro
 */
@Entity
@Table(name = "cat_tipos_dominio", schema = EsquemaConfig.APP1)

public class CatTiposDominio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EsquemaConfig.APPUNISEQ_ORM)
    @SequenceGenerator(name = EsquemaConfig.APPUNISEQ_ORM, sequenceName = EsquemaConfig.APP1 + "." + EsquemaConfig.APPUNISEQ_DB, allocationSize = 1)
    @Column(name = "id", nullable = false)
    @Expose
    private Long id;
    @Column(name = "nombre", nullable = false, length = 80)
    @Expose
    private String nombre;
    @Column(name = "fecha_ingreso")
    @Temporal(TemporalType.DATE)
    private Date fechaIngreso;
    @Column(name = "usuario_ingreso")
    private Long usuarioIngreso;

    /**
     *
     */
    public CatTiposDominio() {
    }

    /**
     * @param id
     */
    public CatTiposDominio(Long id) {
        this.id = id;
    }

    /**
     * @param id
     * @param nombre
     */
    public CatTiposDominio(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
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
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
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
    public Long getUsuarioIngreso() {
        return usuarioIngreso;
    }

    /**
     * @param usuarioIngreso
     */
    public void setUsuarioIngreso(Long usuarioIngreso) {
        this.usuarioIngreso = usuarioIngreso;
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
        if (!(object instanceof CatTiposDominio)) {
            return false;
        }
        CatTiposDominio other = (CatTiposDominio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CatTiposDominio[ id=" + id + " ]";
    }

}
