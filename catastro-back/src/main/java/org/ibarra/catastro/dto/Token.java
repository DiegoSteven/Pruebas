/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.dto;

/**
 * @author ORIGAMI1
 */
public class Token {

    private String token;
    private String mensaje;
    private String response;
    private Boolean estado;
    private UsuarioInicioSesion session;

    public Token(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }


    public UsuarioInicioSesion getSession() {
        return session;
    }

    public void setSession(UsuarioInicioSesion session) {
        this.session = session;
    }
}
