package com.modulo.catastro.models;

public class BusquedaPredial {

    private String claveCat;
    private Long idPredio;
    private Boolean editable;

    public BusquedaPredial(String claveCat, Long idPredio, Boolean editable) {
        this.claveCat = claveCat;
        this.idPredio = idPredio;
        this.editable = editable;
    }

    public String getClaveCat() {
        return claveCat;
    }

    public void setClaveCat(String claveCat) {
        this.claveCat = claveCat;
    }

    public Long getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    public Boolean getEditable() {
        return editable;
    }

    public void setEditable(Boolean editable) {
        this.editable = editable;
    }

    @Override
    public String toString() {
        return "BusquedaPredial{" +
                "claveCat='" + claveCat + '\'' +
                ", idPredio=" + idPredio +
                ", editable=" + editable +
                '}';
    }
}
