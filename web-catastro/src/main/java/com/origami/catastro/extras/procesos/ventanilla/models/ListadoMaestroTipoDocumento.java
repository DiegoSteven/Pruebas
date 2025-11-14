package com.origami.catastro.extras.procesos.ventanilla.models;

import java.util.Objects;

public class ListadoMaestroTipoDocumento {
    private Long id;
    private String tipoDocumento;

    public ListadoMaestroTipoDocumento() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    @Override
    public String toString() {
        return "ListadoMaestroTipoDocumento{"
                + "id=" + id
                + ", tipoDocumento='" + tipoDocumento + '\''
                + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ListadoMaestroTipoDocumento that = (ListadoMaestroTipoDocumento) o;
        return id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
