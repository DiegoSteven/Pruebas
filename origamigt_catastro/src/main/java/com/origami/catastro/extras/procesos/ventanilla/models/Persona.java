/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos.ventanilla.models;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Anyelo
 */
public class Persona implements Serializable {

    private Long id;
    private String apellido;
    private String celular;
    private String correo;
    private String correoSecundario;
    private String direccion;
    private Date fechaCre;
    private Date fechaExpedicion;
    private Date fechaMod;
    private Date fechaNacimiento;
    private String numIdentificacion;
    private String nombreComercial;
    private String nombre;
    private String razonSocial;
    private String representanteLegal;
    private String telefono;
    private String tipoIdentificacion;
    private String tituloProf;
    private String userCre;
    private String userMod;
    private Boolean esPersona;
    private Boolean sexo;
    private Boolean estado;
    private String correoVentanilla;
    private String listaCorreo;
    private String nombreCompleto;
    private String domicilio;
    private String prefijoProfesion;
    private String condicionCiudadano;
    private String tituloProfesional;

    public Persona() {
    }

    public Persona(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
    }

    public Persona(String numIdentificacion, String nombres, String apellidos) {
        this.numIdentificacion = numIdentificacion;
        this.nombre = nombres;
        this.apellido = apellidos;
    }

    public Persona(Long id, String numIdentificacion, String nombres, String apellidos) {
        this.id = id;
        this.numIdentificacion = numIdentificacion;
        this.nombre = nombres;
        this.apellido = apellidos;
    }

    public Persona(Long id) {
        this.id = id;
    }

    public Persona(Long id, String correo) {
        this.id = id;
        this.correo = correo;
    }

    public Persona(Long id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public Persona(String numIdentificacion, Boolean estado) {
        this.numIdentificacion = numIdentificacion;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCorreoSecundario() {
        return correoSecundario;
    }

    public void setCorreoSecundario(String correoSecundario) {
        this.correoSecundario = correoSecundario;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Date getFechaCre() {
        return fechaCre;
    }

    public void setFechaCre(Date fechaCre) {
        this.fechaCre = fechaCre;
    }

    public Date getFechaExpedicion() {
        return fechaExpedicion;
    }

    public void setFechaExpedicion(Date fechaExpedicion) {
        this.fechaExpedicion = fechaExpedicion;
    }

    public Date getFechaMod() {
        return fechaMod;
    }

    public void setFechaMod(Date fechaMod) {
        this.fechaMod = fechaMod;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNumIdentificacion() {
        return numIdentificacion;
    }

    public void setNumIdentificacion(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(String tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public String getTituloProf() {
        return tituloProf;
    }

    public void setTituloProf(String tituloProf) {
        this.tituloProf = tituloProf;
    }

    public String getUserCre() {
        return userCre;
    }

    public void setUserCre(String userCre) {
        this.userCre = userCre;
    }

    public String getUserMod() {
        return userMod;
    }

    public void setUserMod(String userMod) {
        this.userMod = userMod;
    }

    public Boolean getEsPersona() {
        return esPersona;
    }

    public void setEsPersona(Boolean esPersona) {
        this.esPersona = esPersona;
    }

    public Boolean getSexo() {
        return sexo;
    }

    public void setSexo(Boolean sexo) {
        this.sexo = sexo;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public String getCorreoVentanilla() {
        return correoVentanilla;
    }

    public void setCorreoVentanilla(String correoVentanilla) {
        this.correoVentanilla = correoVentanilla;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getPrefijoProfesion() {
        return prefijoProfesion;
    }

    public void setPrefijoProfesion(String prefijoProfesion) {
        this.prefijoProfesion = prefijoProfesion;
    }

    public String getListaCorreo() {
        return listaCorreo;
    }

    public void setListaCorreo(String listaCorreo) {
        this.listaCorreo = listaCorreo;
    }

    public String getCondicionCiudadano() {
        return condicionCiudadano;
    }

    public void setCondicionCiudadano(String condicionCiudadano) {
        this.condicionCiudadano = condicionCiudadano;
    }

    /**
     * Cuando se consulta de Administrativo
     *
     * @return
     */
    public String getTituloProfesional() {
        return tituloProfesional;
    }

    public void setTituloProfesional(String tituloProfesional) {
        this.tituloProfesional = tituloProfesional;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", apellido='" + apellido + '\'' +
                ", celular='" + celular + '\'' +
                ", correo='" + correo + '\'' +
                ", correoSecundario='" + correoSecundario + '\'' +
                ", direccion='" + direccion + '\'' +
                ", fechaCre=" + fechaCre +
                ", fechaExpedicion=" + fechaExpedicion +
                ", fechaMod=" + fechaMod +
                ", fechaNacimiento=" + fechaNacimiento +
                ", numIdentificacion='" + numIdentificacion + '\'' +
                ", nombreComercial='" + nombreComercial + '\'' +
                ", nombre='" + nombre + '\'' +
                ", razonSocial='" + razonSocial + '\'' +
                ", representanteLegal='" + representanteLegal + '\'' +
                ", telefono='" + telefono + '\'' +
                ", tipoIdentificacion='" + tipoIdentificacion + '\'' +
                ", tituloProf='" + tituloProf + '\'' +
                ", userCre='" + userCre + '\'' +
                ", userMod='" + userMod + '\'' +
                ", esPersona=" + esPersona +
                ", sexo=" + sexo +
                ", estado=" + estado +
                ", correoVentanilla='" + correoVentanilla + '\'' +
                ", listaCorreo='" + listaCorreo + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", prefijoProfesion='" + prefijoProfesion + '\'' +
                '}';
    }
}
