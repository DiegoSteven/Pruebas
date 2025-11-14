/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.models.bpm;


import com.modulo.catastro.utils.SisVars;

/**
 * @author Administrator
 */
public class TipoTramiteRequisito {

    private Long id;
    private String descripcion;
    private String formatoArchivo;
    private Boolean requerido;
    private TipoTramite tipoTramite;
    private TipoTramiteRequisito padre;
    private String estado;

    public TipoTramiteRequisito() {
        estado = SisVars.estadoActivo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFormatoArchivo() {
        return formatoArchivo;
    }

    public void setFormatoArchivo(String formatoArchivo) {
        this.formatoArchivo = formatoArchivo;
    }

    public Boolean getRequerido() {
        return requerido;
    }

    public void setRequerido(Boolean requerido) {
        this.requerido = requerido;
    }

    public TipoTramite getTipoTramite() {
        return tipoTramite;
    }

    public void setTipoTramite(TipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
    }

    public TipoTramiteRequisito getPadre() {
        return padre;
    }

    public void setPadre(TipoTramiteRequisito padre) {
        this.padre = padre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "TipoTramiteRequisito{" + "id=" + id + ", descripcion=" + descripcion + ", formatoArchivo=" + formatoArchivo + ", requerido=" + requerido + ", tipoTramite=" + tipoTramite + ", padre=" + padre + ", estado=" + estado + '}';
    }

}
