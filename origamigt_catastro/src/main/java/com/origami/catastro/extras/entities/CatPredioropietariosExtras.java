/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;

import java.io.Serializable;

/**
 *
 * @author Angel Navarro
 */

public class CatPredioropietariosExtras implements Serializable {

    @ReportField(description = "Nombres")
    
    @Expose
    private String nombresCompletos;
    private CiuCiudadano ciudadano;
    @ReportField(description = "Observación coopropietario")
    @Expose
    private String otros;

    /**
     *
     * @return
     */
    public String getNombresCompletos() {
        return nombresCompletos;
    }

    /**
     *
     * @param nombresCompletos
     */
    public void setNombresCompletos(String nombresCompletos) {
        this.nombresCompletos = nombresCompletos;
    }

    /**
     *
     * @return
     */
    public CiuCiudadano getCiudadano() {
        return ciudadano;
    }

    /**
     *
     * @param ciudadano
     */
    public void setCiudadano(CiuCiudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    /**
     *
     * @return
     */
    public String getOtros() {
        return otros;
    }

    /**
     *
     * @param otros
     */
    public void setOtros(String otros) {
        this.otros = otros;
    }

}
