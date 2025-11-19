/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Modelo de datos para guardar los datos de la tabla 'predios_tx'.
 *
 * @author Fernando
 */
public class PolygonData implements Serializable {

    private static final long serialVersionUID = 1L;
    private Integer gid;
    private String codigo;
    private String tipo;
    private Short numeracion;
    private BigDecimal area;
    private Boolean habilitado;
    private Integer manzana;

    private List<BloquePredio> bloques;

    /**
     *
     */
    public PolygonData() {
    }

    /**
     *
     * @param gid
     * @param codigo
     * @param numeracion
     * @param area
     */
    public PolygonData(Integer gid, String codigo, Short numeracion, BigDecimal area) {
        this.gid = gid;
        this.codigo = codigo;
        this.numeracion = numeracion;
        this.area = area;
    }

    /**
     *
     * @param gid
     * @param codigo
     * @param numeracion
     * @param area
     * @param habilitado
     */
    public PolygonData(Integer gid, String codigo, Short numeracion, BigDecimal area, Boolean habilitado) {
        this.gid = gid;
        this.codigo = codigo;
        this.numeracion = numeracion;
        this.area = area;
        this.habilitado = habilitado;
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
    public Short getNumeracion() {
        return numeracion;
    }

    /**
     *
     * @param numeracion
     */
    public void setNumeracion(Short numeracion) {
        this.numeracion = numeracion;
    }

    /**
     *
     * @return
     */
    public BigDecimal getArea() {
        return area;
    }

    /**
     *
     * @param area
     */
    public void setArea(BigDecimal area) {
        this.area = area;
    }

    /**
     *
     * @return
     */
    public Boolean getHabilitado() {
        return habilitado;
    }

    /**
     *
     * @param habilitado
     */
    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((gid == null) ? 0 : gid.hashCode());
        return result;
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
        PolygonData other = (PolygonData) obj;
        if (gid == null) {
            if (other.gid != null) {
                return false;
            }
        } else if (!gid.equals(other.gid)) {
            return false;
        }
        return true;
    }

    /**
     *
     * @return
     */
    public List<BloquePredio> getBloques() {
        return bloques;
    }

    /**
     *
     * @param bloques
     */
    public void setBloques(List<BloquePredio> bloques) {
        this.bloques = bloques;
    }

    /**
     *
     * @return
     */
    public Integer getManzana() {
        return manzana;
    }

    /**
     *
     * @param manzana
     */
    public void setManzana(Integer manzana) {
        this.manzana = manzana;
    }

    /**
     *
     * @return
     */
    public String getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

}
