package com.origami.catastro.extras.procesos.ventanilla.models;

import java.io.Serializable;
import java.util.Objects;

public class CargoEscala implements Serializable {

    private Long id;
    private Cargo cargo;
    private EscalaSalarial escala;
    private Integer periodo;
    private String estado;

    public CargoEscala() {
    }

    public CargoEscala(EscalaSalarial escala) {
        this.escala = escala;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public EscalaSalarial getEscala() {
        return escala;
    }

    public void setEscala(EscalaSalarial escala) {
        this.escala = escala;
    }

    public Integer getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Integer periodo) {
        this.periodo = periodo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CargoEscala that = (CargoEscala) o;
        return Objects.equals(id, that.id) && Objects.equals(cargo, that.cargo) && Objects.equals(escala, that.escala) && Objects.equals(periodo, that.periodo) && Objects.equals(estado, that.estado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cargo, escala, periodo, estado);
    }
}
