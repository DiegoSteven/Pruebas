/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.models;

import java.util.List;

/**
 *
 * @author AngelNavarro
 */
public class Correo {

    private String destinatario; //SI SE ENVIA A MAS PERSONAS separar por punto y coma
    private String asunto;
    private String mensaje; //html
    private List<CorreoArchivo> archivos;
    private String correoModulo;

    /**
     *
     * @param destinatario
     * @param asunto
     * @param mensaje
     * @param archivos
     */
    public Correo(String destinatario, String asunto, String mensaje, List<CorreoArchivo> archivos) {
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.archivos = archivos;
    }

    /**
     *
     */
    public Correo() {
    }

    /**
     * SI SE ENVIA A MAS PERSONAS separar por punto y coma
     *
     * @return
     */
    public String getDestinatario() {
        return destinatario;
    }

    /**
     * SI SE ENVIA A MAS PERSONAS separar por punto y coma
     *
     * @param destinatario
     */
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    /**
     *
     * @return
     */
    public String getAsunto() {
        return asunto;
    }

    /**
     *
     * @param asunto
     */
    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    /**
     *
     * @return
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     *
     * @param mensaje
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    /**
     *
     * @return
     */
    public List<CorreoArchivo> getArchivos() {
        return archivos;
    }

    /**
     *
     * @param archivos
     */
    public void setArchivos(List<CorreoArchivo> archivos) {
        this.archivos = archivos;
    }

    public String getCorreoModulo() {
        return correoModulo;
    }

    public void setCorreoModulo(String correoModulo) {
        this.correoModulo = correoModulo;
    }

    @Override
    public String toString() {
        return "Correo{" + "destinatario=" + destinatario + ", asunto=" + asunto + ", mensaje=" + mensaje + ", archivos=" + archivos + '}';
    }

}
