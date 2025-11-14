/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos.ventanilla.models;


import com.modulo.catastro.utils.SisVars;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * @author Administrator
 */
public class Clasificadores implements Serializable {

    private Long id;
    private String codigo;
    private String descripcion;
    private String estado;
    private String nombre;
    private String usuarioCreacion;
    private String usuarioModificacion;
    private Date fechaCreacion;
    private Date fechaModificacion;
    private CatalogoItem tipo;
    private Integer periodoDesde;
    private Integer periodoHasta;

    public Clasificadores() {
        estado = SisVars.estadoActivo;
    }

    public Clasificadores(Long id) {
        this.id = id;
    }

    public Clasificadores(Long id, Integer periodoDesde) {
        this.id = id;
        this.periodoDesde = periodoDesde;
        this.estado = SisVars.estadoActivo;
    }

    public Clasificadores(CatalogoItem tipo) {
        estado = SisVars.estadoActivo;
        this.tipo = tipo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public String getUsuarioModificacion() {
        return usuarioModificacion;
    }

    public void setUsuarioModificacion(String usuarioModificacion) {
        this.usuarioModificacion = usuarioModificacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(Date fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public CatalogoItem getTipo() {
        return tipo;
    }

    public void setTipo(CatalogoItem tipo) {
        this.tipo = tipo;
    }

    public Integer getPeriodoDesde() {
        return periodoDesde;
    }

    public void setPeriodoDesde(Integer periodoDesde) {
        this.periodoDesde = periodoDesde;
    }

    public Integer getPeriodoHasta() {
        return periodoHasta;
    }

    public void setPeriodoHasta(Integer periodoHasta) {
        this.periodoHasta = periodoHasta;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 53 * hash + Objects.hashCode(this.id);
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
        final Clasificadores other = (Clasificadores) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Clasificadores{" + "id=" + id + ", codigo=" + codigo + ", descripcion=" + descripcion + ", estado=" + estado + ", nombre=" + nombre + ", usuarioCreacion=" + usuarioCreacion + ", usuarioModificacion=" + usuarioModificacion + ", fechaCreacion=" + fechaCreacion + ", fechaModificacion=" + fechaModificacion + ", tipo=" + tipo + '}';
    }

}
