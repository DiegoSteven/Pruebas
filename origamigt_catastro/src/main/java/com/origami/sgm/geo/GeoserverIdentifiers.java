/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.geo;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;

/**
 *
 * @author Fernando
 */
@Singleton
@Lock(LockType.READ)
@ApplicationScoped
public class GeoserverIdentifiers {

    private String separatorNs = ":";

    /**
     *
     */
    protected String namespaceDefault = "catastro";

    /**
     *
     */
    protected String colindanteLayer = "catastro_colindantes";

    /**
     *
     */
    protected String predioSeleccionadoLayer = "ficha";

    /**
     *
     */
    protected String predioSeleccionadoLayerPH = "fichaPh";

    /**
     *
     */
    public GeoserverIdentifiers() {
    }

    /**
     *
     */
    @PostConstruct
    public void load() {
        namespaceDefault = "catastro";
        colindanteLayer = "catastro_colindantes";
        predioSeleccionadoLayer = "ficha";
    }

    /**
     *
     * @return
     */
    public String getNamespaceDefault() {
        return namespaceDefault;
    }

    /**
     *
     * @return
     */
    public String getColindanteLayer() {
        return colindanteLayer;
    }

    /**
     *
     * @return
     */
    public String getPredioSeleccionadoLayer() {
        return predioSeleccionadoLayer;
    }

    /**
     *
     * @return
     */
    public String getPredioSeleccionadoLayerPh() {
        return predioSeleccionadoLayerPH;
    }

    /**
     *
     * @param capa
     * @return
     */
    public String concatNs(String capa) {
        if (getNamespaceDefault() == null || getNamespaceDefault().trim().isEmpty()) {
            return capa;
        } else {
            return getNamespaceDefault() + getSeparatorNs() + capa;
        }
    }

    /**
     *
     * @return
     */
    public String getSeparatorNs() {
        return separatorNs;
    }

}
