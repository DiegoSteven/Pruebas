/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modulo.catastro.models.session;

import com.origami.catastro.extras.procesos.ventanilla.models.TareaVariable;

import java.io.Serializable;

/**
 * @author ORIGAMI
 */
public class ServidorDatos implements Serializable {

    private Long id;
    private Long personaID;
    private String identificacion;
    private String servidor;
    private String nombres;
    private String apellidos;
    private String titulo;
    private String cargo;
    private Long unidadAdministrativaID;
    private String unidadAdministrativa;
    private String emailInstitucion;
    private String telefonoInstitucional;
    private String extensionTelefonica;
    private String fechaCumpleanio;
    private Boolean cumpleanio;
    private TareaVariable tareaAsignada;

    public ServidorDatos() {
    }

    public ServidorDatos(Long id, String servidor, String titulo, String cargo) {
        this.id = id;
        this.servidor = servidor;
        this.titulo = titulo;
        this.cargo = cargo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getServidor() {
        return servidor;
    }

    public void setServidor(String servidor) {
        this.servidor = servidor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Long getUnidadAdministrativaID() {
        return unidadAdministrativaID;
    }

    public void setUnidadAdministrativaID(Long unidadAdministrativaID) {
        this.unidadAdministrativaID = unidadAdministrativaID;
    }

    public String getUnidadAdministrativa() {
        return unidadAdministrativa;
    }

    public void setUnidadAdministrativa(String unidadAdministrativa) {
        this.unidadAdministrativa = unidadAdministrativa;
    }

    public Long getPersonaID() {
        return personaID;
    }

    public void setPersonaID(Long personaID) {
        this.personaID = personaID;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getEmailInstitucion() {
        return emailInstitucion;
    }

    public void setEmailInstitucion(String emailInstitucion) {
        this.emailInstitucion = emailInstitucion;
    }

    public String getTelefonoInstitucional() {
        return telefonoInstitucional;
    }

    public void setTelefonoInstitucional(String telefonoInstitucional) {
        this.telefonoInstitucional = telefonoInstitucional;
    }

    public String getExtensionTelefonica() {
        return extensionTelefonica;
    }

    public void setExtensionTelefonica(String extensionTelefonica) {
        this.extensionTelefonica = extensionTelefonica;
    }

    public String getFechaCumpleanio() {
        return fechaCumpleanio;
    }

    public void setFechaCumpleanio(String fechaCumpleanio) {
        this.fechaCumpleanio = fechaCumpleanio;
    }

    public Boolean getCumpleanio() {
        return cumpleanio;
    }

    public void setCumpleanio(Boolean cumpleanio) {
        this.cumpleanio = cumpleanio;
    }

    public TareaVariable getTareaAsignada() {
        return tareaAsignada;
    }

    public void setTareaAsignada(TareaVariable tareaAsignada) {
        this.tareaAsignada = tareaAsignada;
    }

    @Override
    public String toString() {
        return "ServidorDatos{" + "id=" + id + ", personaID=" + personaID + ", identificacion=" + identificacion + ", servidor=" + servidor + ", nombres=" + nombres + ", apellidos=" + apellidos + ", titulo=" + titulo + ", cargo=" + cargo + ", unidadAdministrativaID=" + unidadAdministrativaID + ", unidadAdministrativa=" + unidadAdministrativa + '}';
    }

    public String getCorreoInstitucional() {
        return emailInstitucion;
    }
}
