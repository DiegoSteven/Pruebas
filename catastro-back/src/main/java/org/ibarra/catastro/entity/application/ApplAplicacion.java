/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.application;

import jakarta.persistence.*;
import org.ibarra.catastro.util.EsquemaConfig;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * @author Fernando
 */
@Entity
@Table(name = "aplicacion", schema = EsquemaConfig.APPLICATION)
public class ApplAplicacion implements Serializable {

    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre", length = 200, nullable = false)
    private String nombre;

    @Column(name = "descripcion", length = 1000)
    private String descripcion;

    @Column(name = "n_version", length = 20)
    private String nVersion;

    @Column(name = "fec_despliegue")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fec_despliegue;

    @Column(name = "propietario", length = 100)
    private String propietario;

    @Column(name = "estado")
    private Integer estado;

    @Column(name = "fec_cre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecCre;

    /**
     *
     */
    public ApplAplicacion() {
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 47 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ApplAplicacion other = (ApplAplicacion) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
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
    public String getnVersion() {
        return nVersion;
    }

    /**
     * @param nVersion
     */
    public void setnVersion(String nVersion) {
        this.nVersion = nVersion;
    }

    /**
     * @return
     */
    public Date getFec_despliegue() {
        return fec_despliegue;
    }

    /**
     * @param fec_despliegue
     */
    public void setFec_despliegue(Date fec_despliegue) {
        this.fec_despliegue = fec_despliegue;
    }

    /**
     * @return
     */
    public String getPropietario() {
        return propietario;
    }

    /**
     * @param propietario
     */
    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    /**
     * @return
     */
    public Integer getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(Integer estado) {
        this.estado = estado;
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

}
