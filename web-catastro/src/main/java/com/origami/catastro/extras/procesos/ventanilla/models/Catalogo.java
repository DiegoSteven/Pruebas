/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.models;


import com.modulo.catastro.utils.SisVars;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;

/**
 * @author origa
 */
public class Catalogo implements Serializable {

    private Long id;
    private String codigo;
    private String nombre;
    private String descripcion;
    private String estado;
    private Collection<CatalogoItem> ctlgItemCollection;

    public Catalogo() {
    }

    public Catalogo(Long id) {
        this.id = id;
    }

    public Catalogo(String codigo) {
        this.codigo = codigo;
        this.estado = SisVars.estadoActivo;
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

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public Collection<CatalogoItem> getCtlgItemCollection() {
        return ctlgItemCollection;
    }

    public void setCtlgItemCollection(Collection<CatalogoItem> ctlgItemCollection) {
        this.ctlgItemCollection = ctlgItemCollection;
    }

    @Override
    public String toString() {
        return "Catalogo{" + "id=" + id + ", codigo=" + codigo + ", nombre=" + nombre + ", descripcion=" + descripcion + ", estado=" + estado + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + Objects.hashCode(this.id);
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
        final Catalogo other = (Catalogo) obj;
        return Objects.equals(this.id, other.id);
    }

}
