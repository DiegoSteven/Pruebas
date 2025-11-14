/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.ibarra.catastro.dto;

/**
 * @author ORIGAMI
 */
public class UsuarioInicioSesion {

    private Long id;
    private String usuario;
    private String activeDirectory;
    private Long persona;
    private ServidorDatos servidor;
    private String clave;
    private String estado;
    private String correo;
    private String correoEncriptado;
    private Boolean dobleVerificacion;
    private String frase;
    private FirmaElectronica firmaElectronica;

    public UsuarioInicioSesion() {
    }

    public UsuarioInicioSesion(Long id) {
        this.id = id;
    }

    public UsuarioInicioSesion(Long id, String usuario, String clave) {
        this.id = id;
        this.usuario = usuario;
        this.clave = clave;
    }

    public UsuarioInicioSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public String getCorreoEncriptado() {
        return correoEncriptado;
    }

    public void setCorreoEncriptado(String correoEncriptado) {
        this.correoEncriptado = correoEncriptado;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Boolean getDobleVerificacion() {
        return dobleVerificacion;
    }

    public void setDobleVerificacion(Boolean dobleVerificacion) {
        this.dobleVerificacion = dobleVerificacion;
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

    public String getActiveDirectory() {
        return activeDirectory;
    }

    public void setActiveDirectory(String activeDirectory) {
        this.activeDirectory = activeDirectory;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Long getPersona() {
        return persona;
    }

    public void setPersona(Long persona) {
        this.persona = persona;
    }

    public ServidorDatos getServidor() {
        return servidor;
    }

    public void setServidor(ServidorDatos servidor) {
        this.servidor = servidor;
    }

    public String getFrase() {
        return frase;
    }

    public void setFrase(String frase) {
        this.frase = frase;
    }

    public FirmaElectronica getFirmaElectronica() {
        return firmaElectronica;
    }

    public void setFirmaElectronica(FirmaElectronica firmaElectronica) {
        this.firmaElectronica = firmaElectronica;
    }

    @Override
    public String toString() {
        return "UsuarioInicioSesion{" + "id=" + id + ", usuario=" + usuario + ", clave=" + clave + ", estado=" + estado + ", correo=" + correo + ", correoEncriptado=" + correoEncriptado + ", dobleVerificacion=" + dobleVerificacion + '}';
    }

}
