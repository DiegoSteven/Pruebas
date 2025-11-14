package com.origami.catastro.extras.procesos.ventanilla.models;

import java.io.Serializable;
import java.util.Objects;

public class NotificacionReferencias implements Serializable {

    private Long id;
    private NotificacionDoc notificacion;
    private String nroDocumento;
    private String observacion;
    private Boolean estado;

    public NotificacionReferencias() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public NotificacionDoc getNotificacion() {
        return notificacion;
    }

    public void setNotificacion(NotificacionDoc notificacion) {
        this.notificacion = notificacion;
    }

    public String getNroDocumento() {
        return nroDocumento;
    }

    public void setNroDocumento(String nroDocumento) {
        this.nroDocumento = nroDocumento;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 47 * hash + Objects.hashCode(this.id);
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
        final NotificacionReferencias other = (NotificacionReferencias) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NotificacionReferencias{");
        sb.append("id=").append(id);
        sb.append(", notificacion=").append(notificacion);
        sb.append(", nroDocumento=").append(nroDocumento);
        sb.append(", observacion=").append(observacion);
        sb.append('}');
        return sb.toString();
    }

}
