/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.ManyToOne;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.JoinColumnOrFormula;
import org.hibernate.annotations.JoinFormula;
import org.ibarra.catastro.entity.ibarra.CiuCiudadano;

import java.io.Serializable;

/**
 * @author Angel Navarro
 */
@Embeddable
public class CatPredioropietariosExtras implements Serializable {

    //    @Transient
    @ReportField(description = "Nombres")
    @Column(name = "nombres_completos")
    @Expose
    private String nombresCompletos;
    @ManyToOne
    @JoinColumnOrFormula(
            formula = @JoinFormula(value = "(SELECT cc.ciu_ced_ruc FROM pciudadano.ciu_ciudadano cc WHERE cc.ciu_ced_ruc = ciu_ced_ruc)"))
    @Fetch(FetchMode.JOIN)
    private CiuCiudadano ciudadano;

    @ReportField(description = "Observación coopropietario")
    @Column(name = "otros")
    @Expose
    private String otros;

    /**
     * @return
     */
    public String getNombresCompletos() {
        return nombresCompletos;
    }

    /**
     * @param nombresCompletos
     */
    public void setNombresCompletos(String nombresCompletos) {
        this.nombresCompletos = nombresCompletos;
    }

    /**
     * @return
     */
    public CiuCiudadano getCiudadano() {
        return ciudadano;
    }

    /**
     * @param ciudadano
     */
    public void setCiudadano(CiuCiudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    /**
     * @return
     */
    public String getOtros() {
        return otros;
    }

    /**
     * @param otros
     */
    public void setOtros(String otros) {
        this.otros = otros;
    }

}
