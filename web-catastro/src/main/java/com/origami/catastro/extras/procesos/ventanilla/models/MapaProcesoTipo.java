package com.origami.catastro.extras.procesos.ventanilla.models;

import java.util.List;

public class MapaProcesoTipo {
    private Long id;
    private String tipo;
    private String descripcion;
    private String estado;
    private Integer orden;
    private List<OrganigramaMapaProceso> procesos;

    public MapaProcesoTipo() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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

    public List<OrganigramaMapaProceso> getProcesos() {
        return procesos;
    }

    public void setProcesos(List<OrganigramaMapaProceso> procesos) {
        this.procesos = procesos;
    }

    public Integer getOrden() {
        return orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
    }

}
