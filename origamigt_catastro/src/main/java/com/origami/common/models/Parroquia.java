/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.models;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author ANGEL NAVARRO
 */
public class Parroquia implements Serializable {

    private String nombre;
    private String codigo;
    private Long idparroquia;
    private Double longitud;
    private Double latitud;

    /**
     *
     */
    public Parroquia() {
    }

    /**
     *
     * @return
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     *
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     *
     * @return
     */
    public Long getIdparroquia() {
        return idparroquia;
    }

    /**
     *
     * @param idparroquia
     */
    public void setIdparroquia(Long idparroquia) {
        this.idparroquia = idparroquia;
    }

    /**
     *
     * @return
     */
    public Double getLongitud() {
        return longitud;
    }

    /**
     *
     * @param longitud
     */
    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }

    /**
     *
     * @return
     */
    public Double getLatitud() {
        return latitud;
    }

    /**
     *
     * @param latitud
     */
    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    @Override
    public String toString() {
        return "Parroquia{" + "nombre=" + nombre + ", codigo=" + codigo + ", idparroquia=" + idparroquia + ", longitud=" + longitud + ", latitud=" + latitud + '}';
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 29 * hash + Objects.hashCode(this.idparroquia);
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
        final Parroquia other = (Parroquia) obj;
        if (!Objects.equals(this.idparroquia, other.idparroquia)) {
            return false;
        }
        return true;
    }

}
