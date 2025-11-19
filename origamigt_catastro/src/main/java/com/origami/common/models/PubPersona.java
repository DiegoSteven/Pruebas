/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.models;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author ANGEL NAVARRO
 */
public class PubPersona implements Serializable {

    private String identificacion;
    private String numIdentificacion;
    private String nombres;
    private String apellidos;
    private String tipoDocumento;
    private String direccion;
    private String telefono;
    private String celular;
    private String correo;
    private String estadoCivil;
    private String nombreConyuge;
    private String apellidoConyuge;
    private String profesion;
    private String condicionCiudadano;
    private String representanteLegal;
    private String actividadGeneral;
    private String actaDefuncion;
    private Integer edad;
    private String identificacionRepresentanteLegal;
    private String apellidosRepresentanteLegal;
    private String nombresRepresentanteLegal;
    private String cargoRepresentanteLegal;
    private String identificacionContador;
    private String apellidosContador;
    private String nombresContador;
    private String calificacionArtesanal;
    private String obligadoContabilidad;
    private String nombreAgenteRetencion;
    private String fechaExpedicion;
    private String fechaAltaParaEspecial;
    private String fechaCalificacionArtesanal;
    private String fechaCambioObligado;
    private String fechaExpiracion;
    private String fechaDefuncion;
    private String fechaInscripcionDefuncion;
    private String fechaNacimiento;
    private Parroquia parroquia;
    private Canton canton;
    private Provincia provincia;

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    public PubPersona() {
    }

    /**
     *
     * @return
     */
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     *
     * @param identificacion
     */
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNumIdentificacion() {
        return numIdentificacion;
    }

    public void setNumIdentificacion(String numIdentificacion) {
        this.numIdentificacion = numIdentificacion;
    }

    /**
     *
     * @return
     */
    public String getNombres() {
        return nombres;
    }

    /**
     *
     * @param nombres
     */
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    /**
     *
     * @return
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     *
     * @param apellidos
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     *
     * @return
     */
    public String getTipoDocumento() {
        return tipoDocumento;
    }

    /**
     *
     * @param tipoDocumento
     */
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    /**
     *
     * @return
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     *
     * @param direccion
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     *
     * @return
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     *
     * @param telefono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     *
     * @return
     */
    public String getCelular() {
        return celular;
    }

    /**
     *
     * @param celular
     */
    public void setCelular(String celular) {
        this.celular = celular;
    }

    /**
     *
     * @return
     */
    public String getCorreo() {
        return correo;
    }

    /**
     *
     * @param correo
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     *
     * @return
     */
    public String getEstadoCivil() {
        return estadoCivil;
    }

    /**
     *
     * @param estadoCivil
     */
    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    /**
     *
     * @return
     */
    public String getNombreConyuge() {
        return nombreConyuge;
    }

    /**
     *
     * @param nombreConyuge
     */
    public void setNombreConyuge(String nombreConyuge) {
        this.nombreConyuge = nombreConyuge;
    }

    /**
     *
     * @return
     */
    public String getApellidoConyuge() {
        return apellidoConyuge;
    }

    /**
     *
     * @param apellidoConyuge
     */
    public void setApellidoConyuge(String apellidoConyuge) {
        this.apellidoConyuge = apellidoConyuge;
    }

    /**
     *
     * @return
     */
    public String getProfesion() {
        return profesion;
    }

    /**
     *
     * @param profesion
     */
    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    /**
     *
     * @return
     */
    public String getCondicionCiudadano() {
        return condicionCiudadano;
    }

    /**
     *
     * @param condicionCiudadano
     */
    public void setCondicionCiudadano(String condicionCiudadano) {
        this.condicionCiudadano = condicionCiudadano;
    }

    /**
     *
     * @return
     */
    public String getRepresentanteLegal() {
        return representanteLegal;
    }

    /**
     *
     * @param representanteLegal
     */
    public void setRepresentanteLegal(String representanteLegal) {
        this.representanteLegal = representanteLegal;
    }

    /**
     *
     * @return
     */
    public String getActividadGeneral() {
        return actividadGeneral;
    }

    /**
     *
     * @param actividadGeneral
     */
    public void setActividadGeneral(String actividadGeneral) {
        this.actividadGeneral = actividadGeneral;
    }

    /**
     *
     * @return
     */
    public String getActaDefuncion() {
        return actaDefuncion;
    }

    /**
     *
     * @param actaDefuncion
     */
    public void setActaDefuncion(String actaDefuncion) {
        this.actaDefuncion = actaDefuncion;
    }

    /**
     *
     * @return
     */
    public Integer getEdad() {
        return edad;
    }

    /**
     *
     * @param edad
     */
    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    /**
     *
     * @return
     */
    public String getIdentificacionRepresentanteLegal() {
        return identificacionRepresentanteLegal;
    }

    /**
     *
     * @param identificacionRepresentanteLegal
     */
    public void setIdentificacionRepresentanteLegal(String identificacionRepresentanteLegal) {
        this.identificacionRepresentanteLegal = identificacionRepresentanteLegal;
    }

    /**
     *
     * @return
     */
    public String getApellidosRepresentanteLegal() {
        return apellidosRepresentanteLegal;
    }

    /**
     *
     * @param apellidosRepresentanteLegal
     */
    public void setApellidosRepresentanteLegal(String apellidosRepresentanteLegal) {
        this.apellidosRepresentanteLegal = apellidosRepresentanteLegal;
    }

    /**
     *
     * @return
     */
    public String getNombresRepresentanteLegal() {
        return nombresRepresentanteLegal;
    }

    /**
     *
     * @param nombresRepresentanteLegal
     */
    public void setNombresRepresentanteLegal(String nombresRepresentanteLegal) {
        this.nombresRepresentanteLegal = nombresRepresentanteLegal;
    }

    /**
     *
     * @return
     */
    public String getCargoRepresentanteLegal() {
        return cargoRepresentanteLegal;
    }

    /**
     *
     * @param cargoRepresentanteLegal
     */
    public void setCargoRepresentanteLegal(String cargoRepresentanteLegal) {
        this.cargoRepresentanteLegal = cargoRepresentanteLegal;
    }

    /**
     *
     * @return
     */
    public String getIdentificacionContador() {
        return identificacionContador;
    }

    /**
     *
     * @param identificacionContador
     */
    public void setIdentificacionContador(String identificacionContador) {
        this.identificacionContador = identificacionContador;
    }

    /**
     *
     * @return
     */
    public String getApellidosContador() {
        return apellidosContador;
    }

    /**
     *
     * @param apellidosContador
     */
    public void setApellidosContador(String apellidosContador) {
        this.apellidosContador = apellidosContador;
    }

    /**
     *
     * @return
     */
    public String getNombresContador() {
        return nombresContador;
    }

    /**
     *
     * @param nombresContador
     */
    public void setNombresContador(String nombresContador) {
        this.nombresContador = nombresContador;
    }

    /**
     *
     * @return
     */
    public String getCalificacionArtesanal() {
        return calificacionArtesanal;
    }

    /**
     *
     * @param calificacionArtesanal
     */
    public void setCalificacionArtesanal(String calificacionArtesanal) {
        this.calificacionArtesanal = calificacionArtesanal;
    }

    /**
     *
     * @return
     */
    public String getObligadoContabilidad() {
        return obligadoContabilidad;
    }

    /**
     *
     * @param obligadoContabilidad
     */
    public void setObligadoContabilidad(String obligadoContabilidad) {
        this.obligadoContabilidad = obligadoContabilidad;
    }

    /**
     *
     * @return
     */
    public String getNombreAgenteRetencion() {
        return nombreAgenteRetencion;
    }

    /**
     *
     * @param nombreAgenteRetencion
     */
    public void setNombreAgenteRetencion(String nombreAgenteRetencion) {
        this.nombreAgenteRetencion = nombreAgenteRetencion;
    }

    /**
     *
     * @return
     */
    public String getFechaExpedicion() {
        return fechaExpedicion;
    }

    /**
     *
     * @param fechaExpedicion
     */
    public void setFechaExpedicion(String fechaExpedicion) {
        this.fechaExpedicion = fechaExpedicion;
    }

    /**
     *
     * @return
     */
    public String getFechaAltaParaEspecial() {
        return fechaAltaParaEspecial;
    }

    /**
     *
     * @param fechaAltaParaEspecial
     */
    public void setFechaAltaParaEspecial(String fechaAltaParaEspecial) {
        this.fechaAltaParaEspecial = fechaAltaParaEspecial;
    }

    /**
     *
     * @return
     */
    public String getFechaCalificacionArtesanal() {
        return fechaCalificacionArtesanal;
    }

    /**
     *
     * @param fechaCalificacionArtesanal
     */
    public void setFechaCalificacionArtesanal(String fechaCalificacionArtesanal) {
        this.fechaCalificacionArtesanal = fechaCalificacionArtesanal;
    }

    /**
     *
     * @return
     */
    public String getFechaCambioObligado() {
        return fechaCambioObligado;
    }

    /**
     *
     * @param fechaCambioObligado
     */
    public void setFechaCambioObligado(String fechaCambioObligado) {
        this.fechaCambioObligado = fechaCambioObligado;
    }

    /**
     *
     * @return
     */
    public String getFechaExpiracion() {
        return fechaExpiracion;
    }

    /**
     *
     * @param fechaExpiracion
     */
    public void setFechaExpiracion(String fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    /**
     *
     * @return
     */
    public String getFechaDefuncion() {
        return fechaDefuncion;
    }

    /**
     *
     * @param fechaDefuncion
     */
    public void setFechaDefuncion(String fechaDefuncion) {
        this.fechaDefuncion = fechaDefuncion;
    }

    /**
     *
     * @return
     */
    public String getFechaInscripcionDefuncion() {
        return fechaInscripcionDefuncion;
    }

    /**
     *
     * @param fechaInscripcionDefuncion
     */
    public void setFechaInscripcionDefuncion(String fechaInscripcionDefuncion) {
        this.fechaInscripcionDefuncion = fechaInscripcionDefuncion;
    }

    /**
     *
     * @return
     */
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     *
     * @param fechaNacimiento
     */
    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    /**
     *
     * @return
     */
    public Parroquia getParroquia() {
        return parroquia;
    }

    /**
     *
     * @param parroquia
     */
    public void setParroquia(Parroquia parroquia) {
        this.parroquia = parroquia;
    }

    /**
     *
     * @return
     */
    public Canton getCanton() {
        return canton;
    }

    /**
     *
     * @param canton
     */
    public void setCanton(Canton canton) {
        this.canton = canton;
    }

    /**
     *
     * @return
     */
    public Provincia getProvincia() {
        return provincia;
    }

    /**
     *
     * @param provincia
     */
    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public String getNombrePersona() {

        String nombrePersona = (this.apellidos == null ? "" : apellidos)
                + " " + (nombres == null ? "" : nombres);
        return nombrePersona.trim();
    }

    @Override
    public String toString() {
        return "PubPersona{" + "identificacion=" + identificacion + ", nombres=" + nombres + ", apellidos=" + apellidos + ", tipoDocumento=" + tipoDocumento + ", direccion=" + direccion + ", telefono=" + telefono + ", celular=" + celular + ", correo=" + correo + ", estadoCivil=" + estadoCivil + ", nombreConyuge=" + nombreConyuge + ", apellidoConyuge=" + apellidoConyuge + ", profesion=" + profesion + ", condicionCiudadano=" + condicionCiudadano + ", representanteLegal=" + representanteLegal + ", actividadGeneral=" + actividadGeneral + ", actaDefuncion=" + actaDefuncion + ", edad=" + edad + ", identificacionRepresentanteLegal=" + identificacionRepresentanteLegal + ", apellidosRepresentanteLegal=" + apellidosRepresentanteLegal + ", nombresRepresentanteLegal=" + nombresRepresentanteLegal + ", cargoRepresentanteLegal=" + cargoRepresentanteLegal + ", identificacionContador=" + identificacionContador + ", apellidosContador=" + apellidosContador + ", nombresContador=" + nombresContador + ", calificacionArtesanal=" + calificacionArtesanal + ", obligadoContabilidad=" + obligadoContabilidad + ", nombreAgenteRetencion=" + nombreAgenteRetencion + ", fechaExpedicion=" + fechaExpedicion + ", fechaAltaParaEspecial=" + fechaAltaParaEspecial + ", fechaCalificacionArtesanal=" + fechaCalificacionArtesanal + ", fechaCambioObligado=" + fechaCambioObligado + ", fechaExpiracion=" + fechaExpiracion + ", fechaDefuncion=" + fechaDefuncion + ", fechaInscripcionDefuncion=" + fechaInscripcionDefuncion + ", fechaNacimiento=" + fechaNacimiento + ", parroquia=" + parroquia + ", canton=" + canton + ", provincia=" + provincia + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Objects.hashCode(this.identificacion);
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
        final PubPersona other = (PubPersona) obj;
        if (!Objects.equals(this.identificacion, other.identificacion)) {
            return false;
        }
        return true;
    }

}
