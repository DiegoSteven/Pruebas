/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.geotx.model;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author origamiec
 */
public class CtObrasInternasModel implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long gid;
    private String clavaCat;
    private Integer cantidad;
    private BigDecimal area;
    private String codigoObra;
    private String nombre;
    private Long edad;
    private Long tipoObra;
    private Long estadoConservacion;
    private String geom;
    private String tipo;

    public CtObrasInternasModel() {
    }

    public CtObrasInternasModel(Long gid) {
        this.gid = gid;
    }

    public Long getGid() {
        return gid;
    }

    public void setGid(Long gid) {
        this.gid = gid;
    }

    public String getClavaCat() {
        return clavaCat;
    }

    public void setClavaCat(String clavaCat) {
        this.clavaCat = clavaCat;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public String getCodigoObra() {
        return codigoObra;
    }

    public void setCodigoObra(String codigoObra) {
        this.codigoObra = codigoObra;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getEdad() {
        return edad;
    }

    public void setEdad(Long edad) {
        this.edad = edad;
    }

    public Long getTipoObra() {
        return tipoObra;
    }

    public void setTipoObra(Long tipoObra) {
        this.tipoObra = tipoObra;
    }

    public Long getEstadoConservacion() {
        return estadoConservacion;
    }

    public void setEstadoConservacion(Long estadoConservacion) {
        this.estadoConservacion = estadoConservacion;
    }

    public String getGeom() {
        return geom;
    }

    public void setGeom(String geom) {
        this.geom = geom;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (gid != null ? gid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CtObrasInternasModel)) {
            return false;
        }
        CtObrasInternasModel other = (CtObrasInternasModel) object;
        if ((this.gid == null && other.gid != null) || (this.gid != null && !this.gid.equals(other.gid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "CtObrasInternasModel{" + "gid=" + gid + ", clavaCat=" + clavaCat + ", cantidad=" + cantidad + ", area="
                + area + ", codigoObra=" + codigoObra + ", nombre=" + nombre + ", edad=" + edad + ", estadoConservacion="
                + estadoConservacion + ", geom=" + geom + '}';
    }

}
