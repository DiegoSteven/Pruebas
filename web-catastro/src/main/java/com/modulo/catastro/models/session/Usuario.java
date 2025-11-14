/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.models.session;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Anyelo
 */
public class Usuario implements Serializable {

    private Long id;
    private String usuario;
    private String estado;
    private String codigo;
    private String activeDirectory;
    private Persona persona;
    private Long personaId;
    private Date fechaCaducidad;
    private Boolean caducarClave;
    private Boolean dobleVerificacion;
    private ServidorDatos servidor;
    private Boolean notificarCorreo;

    public Usuario() {
    }

    public Usuario(Persona persona) {
        this.persona = persona;
        this.estado = "ACTIVO";
    }

    public Usuario(Long id) {
        this.id = id;
    }

    public Usuario(String usuario, Long id) {
        this.id = id;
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getActiveDirectory() {
        return activeDirectory;
    }

    public void setActiveDirectory(String activeDirectory) {
        this.activeDirectory = activeDirectory;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Date getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(Date fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public Boolean getCaducarClave() {
        return caducarClave;
    }

    public void setCaducarClave(Boolean caducarClave) {
        this.caducarClave = caducarClave;
    }

    public Boolean getDobleVerificacion() {
        return dobleVerificacion;
    }

    public void setDobleVerificacion(Boolean dobleVerificacion) {
        this.dobleVerificacion = dobleVerificacion;
    }

    public Long getPersonaId() {
        return personaId;
    }

    public void setPersonaId(Long personaId) {
        this.personaId = personaId;
    }

    public ServidorDatos getServidor() {
        return servidor;
    }

    public void setServidor(ServidorDatos servidor) {
        this.servidor = servidor;
    }

    public Boolean getNotificarCorreo() {
        return notificarCorreo;
    }

    public void setNotificarCorreo(Boolean notificarCorreo) {
        this.notificarCorreo = notificarCorreo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Usuario)) {
            return false;
        }
        Usuario other = (Usuario) object;
        return !((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id)));
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", usuario='" + usuario + '\'' +
                ", estado='" + estado + '\'' +
                ", codigo='" + codigo + '\'' +
                ", activeDirectory='" + activeDirectory + '\'' +
                ", persona=" + persona +
                ", personaId=" + personaId +
                ", fechaCaducidad=" + fechaCaducidad +
                ", caducarClave=" + caducarClave +
                ", dobleVerificacion=" + dobleVerificacion +
                ", servidor=" + servidor +
                ", notificarCorreo=" + notificarCorreo +
                '}';
    }
}
