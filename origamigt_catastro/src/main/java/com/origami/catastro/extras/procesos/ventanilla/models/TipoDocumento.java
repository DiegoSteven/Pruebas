package com.origami.catastro.extras.procesos.ventanilla.models;

import java.io.Serializable;
import java.util.Objects;

public class TipoDocumento implements Serializable {

    private Long id;
    private String nombre;
    private String abreviatura;
    private Boolean estado;
    private String prefijo;
    private String codigoTemporal;

    public TipoDocumento() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getPrefijo() {
        return prefijo;
    }

    public void setPrefijo(String prefijo) {
        this.prefijo = prefijo;
    }

    public String getCodigoTemporal() {
        return codigoTemporal;
    }

    public void setCodigoTemporal(String codigoTemporal) {
        this.codigoTemporal = codigoTemporal;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + Objects.hashCode(this.id);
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
        final TipoDocumento other = (TipoDocumento) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TipoDocumento{");
        sb.append("id=").append(id);
        sb.append(", nombre=").append(nombre);
        sb.append(", abreviatura=").append(abreviatura);
        sb.append(", estado=").append(estado);
        sb.append(", prefijo=").append(prefijo);
        sb.append(", codigoTemporal=").append(codigoTemporal);
        sb.append('}');
        return sb.toString();
    }
}
