/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.models.session;

import com.modulo.catastro.models.configuracion.CatalogoItem;
import com.modulo.catastro.utils.Utils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class Persona implements Serializable {

    private Long id;
    private String numIdentificacion;
    private String nombre;
    private String apellido;
    private String domicilio;
    private String correo;
    private String telefono;
    private String celular;
    private Date fechaNacimiento;
    private Boolean discapacidad;
    private String numConadis;
    private Boolean estado;
    private Date fechaCreacion;
    private String estadoCivil;
    private Canton canton;
    private Long tipoIdentificacion;
    private Integer porcentajeDiscapacidad;
    private Boolean sexo;
    private String condicionCiudadano;
    private String representanteLegal;
    private String nombreCompleto;
    private String correoEncriptado;
    private Boolean actualizar;
    private CatalogoItem tipoDoc;
    private String apellidoNombre;
    private List<PersonaContacto> contactos;
    private Boolean contactable;
    private String userCre;
    private String cargo;
    private String tituloProfesional;


    public Persona() {
    }

    public Persona(Long id) {
        this.id = id;
    }

    public Persona(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
    }

    public Persona(Long personaID, String identificacion, String nombres, String apellidos) {

    }

    public String getCorreoEncriptado() {
        if (!Utils.isEmptyString(this.correo)) {
            correoEncriptado = this.correo.replaceAll("(?<=.{3}).(?=.*@)", "*");
        }
        return correoEncriptado;
    }

    public Persona(String numIdentificacion, String nombres, String apellidos) {
        this.numIdentificacion = numIdentificacion;
        this.nombre = nombres;
        this.apellido = apellidos;
    }


    public String getUserCre() {
        return userCre;
    }

    public void setCorreoEncriptado(String correoEncriptado) {
        this.correoEncriptado = correoEncriptado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumIdentificacion() {
        return numIdentificacion;
    }

    public void setNumIdentificacion(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombreApellido() {
        if (tipoDoc != null) {
            if (tipoDoc.getCodigo() == "R") {
                return nombre;
            } else {
                return ((nombre == null ? "" : nombre) + " " + (apellido == null ? "" : apellido)).trim();
            }
        }
        return ((nombre == null ? "" : nombre) + " " + (apellido == null ? "" : apellido)).trim();
    }

    public String getApellidoNombre() {
        if (tipoDoc != null) {
            if (tipoDoc.getCodigo() == "R") {
                apellidoNombre = nombre;
            } else {
                apellidoNombre = ((apellido == null ? "" : apellido) + " " + (nombre == null ? "" : nombre)).trim();
            }
        }
        return apellidoNombre;
    }

    public void setApellidoNombre(String apellidoNombre) {
        this.apellidoNombre = apellidoNombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Boolean getDiscapacidad() {
        return discapacidad;
    }

    public void setDiscapacidad(Boolean discapacidad) {
        this.discapacidad = discapacidad;
    }

    public String getNumConadis() {
        return numConadis;
    }

    public void setNumConadis(String numConadis) {
        this.numConadis = numConadis;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public Canton getCanton() {
        return canton;
    }

    public void setCanton(Canton canton) {
        this.canton = canton;
    }

    public Long getTipoIdentificacion() {
        return tipoIdentificacion;
    }

    public void setTipoIdentificacion(Long tipoIdentificacion) {
        this.tipoIdentificacion = tipoIdentificacion;
    }

    public Integer getPorcentajeDiscapacidad() {
        return porcentajeDiscapacidad;
    }

    public void setPorcentajeDiscapacidad(Integer porcentajeDiscapacidad) {
        this.porcentajeDiscapacidad = porcentajeDiscapacidad;
    }

    public Boolean getSexo() {
        return sexo;
    }

    public void setSexo(Boolean sexo) {
        this.sexo = sexo;
    }

    public String getCondicionCiudadano() {
        return condicionCiudadano;
    }

    public void setCondicionCiudadano(String condicionCiudadano) {
        this.condicionCiudadano = condicionCiudadano;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Boolean getActualizar() {
        return actualizar;
    }

    public void setActualizar(Boolean actualizar) {
        this.actualizar = actualizar;
    }

    public CatalogoItem getTipoDoc() {
        return tipoDoc;
    }

    public void setTipoDoc(CatalogoItem tipoDoc) {
        this.tipoDoc = tipoDoc;
    }

    public List<PersonaContacto> getContactos() {
        if (contactos == null) {
            contactos = new ArrayList<>();
        }
        return contactos;
    }

    public void setContactos(List<PersonaContacto> contactos) {
        this.contactos = contactos;
    }

    public Boolean getContactable() {
        return contactable;
    }

    public void setContactable(Boolean contactable) {
        this.contactable = contactable;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Persona persona = (Persona) o;
        return Objects.equals(id, persona.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", numIdentificacion='" + numIdentificacion + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", celular='" + celular + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", discapacidad=" + discapacidad +
                ", numConadis='" + numConadis + '\'' +
                ", estado=" + estado +
                ", fechaCreacion=" + fechaCreacion +
                ", estadoCivil='" + estadoCivil + '\'' +
                ", canton=" + canton +
                ", tipoIdentificacion=" + tipoIdentificacion +
                ", porcentajeDiscapacidad=" + porcentajeDiscapacidad +
                ", sexo=" + sexo +
                ", condicionCiudadano='" + condicionCiudadano + '\'' +
                ", representanteLegal='" + representanteLegal + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", correoEncriptado='" + correoEncriptado + '\'' +
                ", actualizar=" + actualizar +
                '}';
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

}
