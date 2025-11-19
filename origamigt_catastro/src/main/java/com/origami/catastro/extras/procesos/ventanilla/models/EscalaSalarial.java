package com.origami.catastro.extras.procesos.ventanilla.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

public class EscalaSalarial implements Serializable {

    private Long id;
    private String grupoOrganizacional;
    private BigDecimal remuneracionDolares;
    private Long grado;
    private String estado;
    private Date fechaActualizacion;
    private Date desde;
    private Date hasta;

    public EscalaSalarial() {
    }

    public EscalaSalarial(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGrupoOrganizacional() {
        return grupoOrganizacional;
    }

    public void setGrupoOrganizacional(String grupoOrganizacional) {
        this.grupoOrganizacional = grupoOrganizacional;
    }

    public BigDecimal getRemuneracionDolares() {
        return remuneracionDolares;
    }

    public void setRemuneracionDolares(BigDecimal remuneracionDolares) {
        this.remuneracionDolares = remuneracionDolares;
    }

    public Long getGrado() {
        return grado;
    }

    public void setGrado(Long grado) {
        this.grado = grado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Date getDesde() {
        return desde;
    }

    public void setDesde(Date desde) {
        this.desde = desde;
    }

    public Date getHasta() {
        return hasta;
    }

    public void setHasta(Date hasta) {
        this.hasta = hasta;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + Objects.hashCode(this.id);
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
        final EscalaSalarial other = (EscalaSalarial) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "EscalaSalarial{" + "id=" + id + ", grupoOrganizacional=" + grupoOrganizacional + ", remuneracionDolares=" + remuneracionDolares + ", grado=" + grado + ", estado=" + estado + ", fechaActualizacion=" + fechaActualizacion + ", desde=" + desde + ", hasta=" + hasta + '}';
    }

}
