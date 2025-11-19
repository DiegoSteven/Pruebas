/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.app.AppProps;
import java.util.regex.Pattern;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

/**
 *
 * @author Fernando
 */
@ApplicationScoped
@Named("fichaGeoVisor")
public class FichaGeoVisor {

    /**
     *
     */
    public FichaGeoVisor() {
    }

    /**
     *
     * @return
     */
    public Boolean getGeovisorEnabled() {
        return AppProps.getBoolean("com.origami.sgmee.FichaGeoVisor.geovisorEnabled", Boolean.TRUE);
    }

    /**
     *
     * @return
     */
    public String getJsIncludesFacelet() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.jsIncludesFacelet", "/geo/ficha-visor/jsinclude.xhtml");
    }

    /**
     *
     * @return
     */
    public String getFaceletMap() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.faceletMap", "/geo/ficha-visor/ficha-visor.xhtml");
    }

    /**
     *
     * @return
     */
    public String getFaceletJsData() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.faceletJsData", "/geo/ficha-visor/visor-datafields.xhtml");
    }

    /**
     *
     * @return
     */
    public String getGeoserverUrl() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.geoserverDomain", "http://localhost/geoserver");
    }

    /**
     *
     * @return
     */
    public String getGeoserverContextName() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.geoserverContextName", "geoserver");
    }

    /**
     *
     * @return
     */
    public String getSrid() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.srid", "EPSG:3857");
    }

    /**
     *
     * @return
     */
    public String getBackGroupLayer() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.backGroupLayer", "catastro:ficha");
    }

    /**
     *
     * @return
     */
    public String getPredioWfsLayer() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.predioWfsLayer", "catastro:geo_solar_prod");
    }

    /**
     *
     * @return
     */
    public String getPredioWfsLayer_type() {
        String[] parts = getPredioWfsLayer().split(Pattern.quote(":"));
        return parts[1];
    }

    /**
     *
     * @return
     */
    public String getPredioWfsLayer_prefix() {
        String[] parts = getPredioWfsLayer().split(Pattern.quote(":"));
        return parts[0];
    }

    /**
     *
     * @return
     */
    public String getPredioWfsNsuri() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.predioWfsNsuri", "catastro");
    }

    /**
     *
     * @return
     */
    public String getPredioWfsLayer_codigoField() {
        return AppProps.getString("com.origami.sgmee.FichaGeoVisor.predioWfsLayer_codigoField", "codigo");
    }

}
