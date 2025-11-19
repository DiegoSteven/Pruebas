/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.geo;

import java.util.Objects;

/**
 *
 * @author Angel Navarro
 */
public class CtEjesValor implements java.io.Serializable {

    private Integer gid;
    private String descripcion;
    private Double valor;
    private String codigo;
    private String estado;
    private Double buffer;

    /**
     *
     */
    public CtEjesValor() {

    }

    /**
     *
     * @param gid
     * @param descripcion
     * @param valor
     * @param codigo
     * @param estado
     * @param buffer
     */
    public CtEjesValor(Integer gid, String descripcion, Double valor, String codigo, String estado, Double buffer) {
        this.gid = gid;
        this.descripcion = descripcion;
        this.valor = valor;
        this.codigo = codigo;
        this.estado = estado;
        this.buffer = buffer;
    }

    /**
     *
     * @return
     */
    public Integer getGid() {
        return gid;
    }

    /**
     *
     * @param gid
     */
    public void setGid(Integer gid) {
        this.gid = gid;
    }

    /**
     *
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     *
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     *
     * @return
     */
    public Double getValor() {
        return valor;
    }

    /**
     *
     * @param valor
     */
    public void setValor(Double valor) {
        this.valor = valor;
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
    public String getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public Double getBuffer() {
        return buffer;
    }

    /**
     *
     * @param buffer
     */
    public void setBuffer(Double buffer) {
        this.buffer = buffer;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof CtEjesValor)) {
            return false;
        }

        return java.util.Objects.equals(this, obj);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 59 * hash + Objects.hashCode(this.gid);
        return hash;
    }

    @Override
    public String toString() {
        return descripcion;
    }

}
