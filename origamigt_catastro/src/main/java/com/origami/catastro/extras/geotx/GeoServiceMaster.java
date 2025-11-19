/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx;

import com.origami.app.config.SisVars;
import com.origami.entitymanager.Entitymanager;
import jakarta.inject.Inject;

/**
 * Clase abstracta que contiene las injecciones de los EJB necesarios para
 * realizar las consultas sobre la basegráfica.
 *
 * @author Fernando
 */
public abstract class GeoServiceMaster {

    /**
     *
     */
    @Inject
    protected PredioTableMetadata ptm;

    /**
     *
     */
    @Inject
    protected GeoPredioTempFacade tempFac;

    /**
     *
     */
    @Inject
    protected GeoPredioFacade predioFac;

    /**
     *
     */
    @Inject
    protected Entitymanager manager;

    @Inject
    protected TempBloqueFacade bloqTmpFac;


    /**
     *
     */
    protected Boolean activarCalidadSueloRural = true; // FALSE PARA NO VALIDAR LA CALIDAD DE SUELO


    /**
     *
     * @return
     */
    public GeoPredioTempFacade getTempFac() {
        return tempFac;
    }

    public TempBloqueFacade getBloqTmpFac() {
        return bloqTmpFac;
    }

    /**
     *
     * @return
     */
    public Boolean getActivarCalidadSueloRural() {
        return activarCalidadSueloRural;
    }

    public String getUrlBaseGeoApi() {
        String ur = SisVars.URLPLANOIMAGENPREDIO;
        return ur.substring(0, ur.lastIndexOf("/predio/"));
    }

}
