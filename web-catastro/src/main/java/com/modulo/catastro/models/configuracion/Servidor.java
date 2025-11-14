package com.modulo.catastro.models.configuracion;


import com.modulo.catastro.models.session.Persona;
import com.origami.catastro.extras.procesos.ventanilla.models.TareaVariable;

import java.util.Date;

public class Servidor {

    private Long id;
    private Date ingreso;
    private Date salida;
    private String estado;
    private String emailInstitucion;
    private String telefonoOficina;
    private String actividad;
    private String nombreConyugue;
    private String cedulaConyugue;
    private String codBiometrico;
    private String rutaFirmaDigital;
    private Persona persona;
    private String cargo;
    private TareaVariable tareaAsignada;


    public Servidor() {
    }

    public Servidor(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getIngreso() {
        return ingreso;
    }

    public void setIngreso(Date ingreso) {
        this.ingreso = ingreso;
    }

    public Date getSalida() {
        return salida;
    }

    public void setSalida(Date salida) {
        this.salida = salida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getEmailInstitucion() {
        return emailInstitucion;
    }

    public void setEmailInstitucion(String emailInstitucion) {
        this.emailInstitucion = emailInstitucion;
    }

    public String getTelefonoOficina() {
        return telefonoOficina;
    }

    public void setTelefonoOficina(String telefonoOficina) {
        this.telefonoOficina = telefonoOficina;
    }

    public String getActividad() {
        return actividad;
    }

    public void setActividad(String actividad) {
        this.actividad = actividad;
    }

    public String getNombreConyugue() {
        return nombreConyugue;
    }

    public void setNombreConyugue(String nombreConyugue) {
        this.nombreConyugue = nombreConyugue;
    }

    public String getCedulaConyugue() {
        return cedulaConyugue;
    }

    public void setCedulaConyugue(String cedulaConyugue) {
        this.cedulaConyugue = cedulaConyugue;
    }

    public String getCodBiometrico() {
        return codBiometrico;
    }

    public void setCodBiometrico(String codBiometrico) {
        this.codBiometrico = codBiometrico;
    }

    public String getRutaFirmaDigital() {
        return rutaFirmaDigital;
    }

    public void setRutaFirmaDigital(String rutaFirmaDigital) {
        this.rutaFirmaDigital = rutaFirmaDigital;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getNombres() {
        return getPersona().getApellidoNombre();
    }

    public TareaVariable getTareaAsignada() {
        return tareaAsignada;
    }

    public void setTareaAsignada(TareaVariable tareaAsignada) {
        this.tareaAsignada = tareaAsignada;
    }

    @Override
    public String toString() {
        return "Servidor{" +
                "id=" + id +
                ", ingreso=" + ingreso +
                ", salida=" + salida +
                ", actividad='" + actividad + '\'' +
                '}';
    }
}
