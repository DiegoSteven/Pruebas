/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author AngelNavarro
 */
public class ResultadoProceso implements Serializable {

    private String codigoerror;
    private String mensajeerror;
    private Integer id;
    private String op = "M";

    public ResultadoProceso() {
    }

    public ResultadoProceso(Integer id) {
        this.id = id;
    }

    public ResultadoProceso(String codigoerror, String mensajeerror) {
        this.codigoerror = codigoerror;
        this.mensajeerror = mensajeerror;
        id = Double.valueOf(Math.random() * 1000).intValue();
    }

    public ResultadoProceso(Integer id, String codigoerror, String mensajeerror) {
        this.codigoerror = codigoerror;
        this.mensajeerror = mensajeerror;
        this.id = id;
    }
    public ResultadoProceso(Integer id, String codigoerror, String mensajeerror, String op) {
        this.codigoerror = codigoerror;
        this.mensajeerror = mensajeerror;
        this.id = id;
        this.op = op;
    }

    public String getCodigoerror() {
        return codigoerror;
    }

    public void setCodigoerror(String codigoerror) {
        this.codigoerror = codigoerror;
    }

    public String getMensajeerror() {
        return mensajeerror;
    }

    public void setMensajeerror(String mensajeerror) {
        this.mensajeerror = mensajeerror;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOp() {
        return op;
    }

    public void setOp(String op) {
        this.op = op;
    }

    @Override
    public String toString() {
        return "ResultadoProceso{" + "codigoerror=" + codigoerror + ", mensajeerror=" + mensajeerror + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final ResultadoProceso other = (ResultadoProceso) obj;
        return Objects.equals(this.id, other.id);
    }

}
