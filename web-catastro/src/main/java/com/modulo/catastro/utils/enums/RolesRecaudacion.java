/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.modulo.catastro.utils.enums;

/**
 * @author ORIGAMI
 */
public enum RolesRecaudacion {
    CAJERO("cajero"),
    GESTOR_CARTERA("cartera_gestor"),
    CARTERA_CAMBIO_PROPIETARIO_APRUEBA("cartera_cambio_propietario_aprueba"),
    CARTERA_DIRECTOR("cartera_director"),
    TESORERO("tesorero"),
    ABOGADOCOACTIVA("coactiva_abogado_gestion"),
    GESTOR_COACTIVA("coactiva_gestor"),
    JUEZ_COACTIVA("coactiva_juez"),
    BAJA_TITULOC("baja_tituloc"),
    FINANCIERO("financiero_subgerente"),
    MUNICIPIO_CUENCA("MUNICIPIO_CUENCA"),
    GERENTE("gerente"),
    JURIDICO("juridico"),
    ;

    private String rol;

    private RolesRecaudacion(String rol) {
        this.rol = rol;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

}
