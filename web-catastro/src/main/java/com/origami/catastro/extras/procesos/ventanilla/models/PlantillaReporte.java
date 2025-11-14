package com.origami.catastro.extras.procesos.ventanilla.models;


import java.io.Serializable;

public class PlantillaReporte implements Serializable {
    private Long id;
    private String code;
    private String texto;
    private Boolean habilitado;
    private String tipoPredio;

    public PlantillaReporte() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(Boolean habilitado) {
        this.habilitado = habilitado;
    }

    public String getTipoPredio() {
        return tipoPredio;
    }

    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    @Override
    public String toString() {
        return "PlantillaReporte{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", texto='" + texto + '\'' +
                '}';
    }
}
