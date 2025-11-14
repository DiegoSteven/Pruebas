package com.modulo.catastro.models;

import com.modulo.catastro.models.session.ServidorDatos;

public class UsuarioDetalle {
    private Long id;
    private ServidorDatos servidor;
    private String usuario;
    private String estado;

    public UsuarioDetalle() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ServidorDatos getServidor() {
        return servidor;
    }

    public void setServidor(ServidorDatos servidor) {
        this.servidor = servidor;
    }

    @Override
    public String toString() {
        return "UsuarioInicioSesion{"
                + "id=" + id
                + ", usuario='" + usuario + '\''
                + ", estado='" + estado + '\''
                + '}';
    }
}
