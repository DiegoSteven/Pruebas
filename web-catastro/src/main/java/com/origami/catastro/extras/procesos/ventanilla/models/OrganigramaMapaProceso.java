package com.origami.catastro.extras.procesos.ventanilla.models;

import java.util.List;

public class OrganigramaMapaProceso {
    private Long id;
    private String estado;
    private String descripcion;
    private List<OrganigramaMapaProcesoDetalle> detalles;

    public OrganigramaMapaProceso() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<OrganigramaMapaProcesoDetalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<OrganigramaMapaProcesoDetalle> detalles) {
        this.detalles = detalles;
    }
}
