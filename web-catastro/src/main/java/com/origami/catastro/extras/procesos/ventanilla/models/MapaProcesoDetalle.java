package com.origami.catastro.extras.procesos.ventanilla.models;

import java.util.Objects;

public class MapaProcesoDetalle {
    private Long id;
    private String proceso;
    private String estado;
    private String mapaProcesoDescripcion;
    private UnidadAdministrativa unidadAdministrativa;
    private MapaProceso mapaProceso;

    public MapaProcesoDetalle() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProceso() {
        return proceso;
    }

    public void setProceso(String proceso) {
        this.proceso = proceso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMapaProcesoDescripcion() {
        return mapaProcesoDescripcion;
    }

    public void setMapaProcesoDescripcion(String mapaProcesoDescripcion) {
        this.mapaProcesoDescripcion = mapaProcesoDescripcion;
    }

    public MapaProceso getMapaProceso() {
        return mapaProceso;
    }

    public void setMapaProceso(MapaProceso mapaProceso) {
        this.mapaProceso = mapaProceso;
    }

    public UnidadAdministrativa getUnidadAdministrativa() {
        return unidadAdministrativa;
    }

    public void setUnidadAdministrativa(UnidadAdministrativa unidadAdministrativa) {
        this.unidadAdministrativa = unidadAdministrativa;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 59 * hash + Objects.hashCode(this.id);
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
        final MapaProcesoDetalle other = (MapaProcesoDetalle) obj;
        return Objects.equals(this.id, other.id);
    }

}
