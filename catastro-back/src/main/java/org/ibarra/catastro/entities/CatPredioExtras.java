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
import jakarta.persistence.Transient;
import org.ibarra.catastro.entity.ibarra.CiuCiudadano;

import java.io.Serializable;
import java.util.List;

/**
 * @author Angel Navarro
 */
@Embeddable
public class CatPredioExtras implements Serializable {

    @Transient
    private CiuCiudadano ciudadanoActualizador;
    @Transient
    private CiuCiudadano ciudadanoFiscalizador;
    @Column(name = "tiene_aumentoph")
    @Expose
    @ReportField(description = "Tiene aumento PH")
    private Boolean tieneAumentoph;

    @Transient
    private List<CatPredioCerramiento> cerramientos;

    /**
     * @return
     */
    public CiuCiudadano getCiudadanoActualizador() {
        return ciudadanoActualizador;
    }

    /**
     * @param ciudadanoActualizador
     */
    public void setCiudadanoActualizador(CiuCiudadano ciudadanoActualizador) {
        this.ciudadanoActualizador = ciudadanoActualizador;
    }

    /**
     * @return
     */
    public CiuCiudadano getCiudadanoFiscalizador() {
        return ciudadanoFiscalizador;
    }

    /**
     * @param ciudadanoFiscalizador
     */
    public void setCiudadanoFiscalizador(CiuCiudadano ciudadanoFiscalizador) {
        this.ciudadanoFiscalizador = ciudadanoFiscalizador;
    }

    /**
     * @return
     */
    public List<CatPredioCerramiento> getCerramientos() {
        return cerramientos;
    }

    /**
     * @param cerramientos
     */
    public void setCerramientos(List<CatPredioCerramiento> cerramientos) {
        this.cerramientos = cerramientos;
    }

    /**
     * @return
     */
    public Boolean getTieneAumentoph() {
        return tieneAumentoph;
    }

    /**
     * @param tieneAumentoph
     */
    public void setTieneAumentoph(Boolean tieneAumentoph) {
        this.tieneAumentoph = tieneAumentoph;
    }

}
