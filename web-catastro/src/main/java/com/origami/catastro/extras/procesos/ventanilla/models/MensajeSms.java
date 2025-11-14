package com.origami.catastro.extras.procesos.ventanilla.models;

import java.io.Serializable;
import java.util.Collection;

public class MensajeSms implements Serializable {


    private String datos;
    private String telefono;
    private String dni;
    private String receptor;
    private Collection<MensajeSms> envios_json;

    public String getDatos() {
        return datos;
    }

    public void setDatos(String datos) {
        this.datos = datos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getReceptor() {
        return receptor;
    }

    public void setReceptor(String receptor) {
        this.receptor = receptor;
    }

    public Collection<MensajeSms> getEnvios_json() {
        return envios_json;
    }

    public void setEnvios_json(Collection<MensajeSms> envios_json) {
        this.envios_json = envios_json;
    }
}
