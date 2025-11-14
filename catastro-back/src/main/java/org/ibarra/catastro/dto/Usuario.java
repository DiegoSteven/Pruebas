package org.ibarra.catastro.dto;


public class Usuario {

    private Long id;
    private String usuario;
    private String estado;
    private Long personaId;
//    private ServidorDatos servidor;


    public Usuario() {
    }

    public Usuario(String usuario) {
        this.usuario = usuario;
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

    public Long getPersonaId() {
        return personaId;
    }

    public void setPersonaId(Long personaId) {
        this.personaId = personaId;
    }

//    public ServidorDatos getServidor() {
//        return servidor;
//    }
//
//    public void setServidor(ServidorDatos servidor) {
//        this.servidor = servidor;
//    }

    @Override
    public String toString() {
        return "UsuarioInicioSesion{" +
                "id=" + id +
                ", usuario='" + usuario + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}