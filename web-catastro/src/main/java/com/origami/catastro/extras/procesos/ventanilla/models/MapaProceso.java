package com.origami.catastro.extras.procesos.ventanilla.models;

import com.modulo.catastro.utils.Utils;

import java.util.*;

public class MapaProceso {
    private Long id;
    private Integer orden;
    private String descripcion;
    private String estado;
    private Date fecha;
    private String abreviatura;
    private UnidadAdministrativa unidadAdministrativa;
    private MapaProcesoNivel nivel;
    private MapaProcesoTipo tipo;
    private List<MapaProcesoDetalle> detalles;

    private Boolean editable;
    private List<String> interacionMatriz;
    private Map<Integer, MapaProceso> map;

    public MapaProceso() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getOrden() {
        return orden;
    }

    public void setOrden(Integer orden) {
        this.orden = orden;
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

    public UnidadAdministrativa getUnidadAdministrativa() {
        return unidadAdministrativa;
    }

    public void setUnidadAdministrativa(UnidadAdministrativa unidadAdministrativa) {
        this.unidadAdministrativa = unidadAdministrativa;
    }

    public MapaProcesoTipo getTipo() {
        return tipo;
    }

    public void setTipo(MapaProcesoTipo tipo) {
        this.tipo = tipo;
    }

    public List<MapaProcesoDetalle> getDetalles() {
        if (Utils.isEmpty(detalles)) {
            detalles = new ArrayList<>();
        }
        return detalles;
    }

    public void setDetalles(List<MapaProcesoDetalle> detalles) {
        this.detalles = detalles;
    }

    public MapaProcesoNivel getNivel() {
        return nivel;
    }

    public void setNivel(MapaProcesoNivel nivel) {
        this.nivel = nivel;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public List<String> getInteracionMatriz() {
        return interacionMatriz;
    }

    public void setInteracionMatriz(List<String> interacionMatriz) {
        this.interacionMatriz = interacionMatriz;
    }

    public Map<Integer, MapaProceso> getMap() {
        return map;
    }

    public void setMap(Map<Integer, MapaProceso> map) {
        this.map = map;
    }

    public Boolean getEditable() {
        return editable;
    }

    public void setEditable(Boolean editable) {
        this.editable = editable;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + Objects.hashCode(this.id);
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
        final MapaProceso other = (MapaProceso) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "MapaProceso{" + "id=" + id + ", orden=" + orden + ", descripcion=" + descripcion + ", estado=" + estado + ", fecha=" + fecha + ", abreviatura=" + abreviatura + ", unidadAdministrativa=" + unidadAdministrativa + ", nivel=" + nivel + ", tipo=" + tipo + ", detalles=" + detalles + ", editable=" + editable + ", interacionMatriz=" + interacionMatriz + ", map=" + map + '}';
    }
}
