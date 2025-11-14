/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ibarra.catastro.entity.models;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author ORIGAMI
 */
public class TipoTarifaArriendo implements Serializable {

    private String ac_codigo = "";
    private String ac_descripcion_corta = "";
    private String ac_descripcion = "";

    public TipoTarifaArriendo() {
    }

    public String getAc_codigo() {
        return ac_codigo;
    }

    public void setAc_codigo(String ac_codigo) {
        this.ac_codigo = ac_codigo;
    }

    public String getAc_descripcion_corta() {
        return ac_descripcion_corta;
    }

    public void setAc_descripcion_corta(String ac_descripcion_corta) {
        this.ac_descripcion_corta = ac_descripcion_corta;
    }

    public String getAc_descripcion() {
        return ac_descripcion;
    }

    public void setAc_descripcion(String ac_descripcion) {
        this.ac_descripcion = ac_descripcion;
    }

    @Override
    public String toString() {
        return "tipoTarifaArriendo{" + "ac_codigo=" + ac_codigo + ", ac_descripcion_corta=" + ac_descripcion_corta + ", ac_descripcion=" + ac_descripcion + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + Objects.hashCode(this.ac_codigo);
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
        final TipoTarifaArriendo other = (TipoTarifaArriendo) obj;
        return Objects.equals(this.ac_codigo, other.ac_codigo);
    }

}
