/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.geo;

import com.origami.app.config.SisVars;
import com.origami.entitymanager.Entitymanager;
import java.util.logging.Logger;
import jakarta.annotation.Resource;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.inject.Inject;

/**
 *
 * @author Fernando
 */
@Singleton
@Lock(LockType.READ)
public class GeodataService {

    private static final Logger LOG = Logger.getLogger(GeodataService.class.getName());

    /**
     *
     */
    protected static final Integer ENVELOPE_EXTENDED = 30;

    /**
     *
     */
    protected static final Integer ENVELOPE_COLINDANTES = 50;

    @Inject
    protected Entitymanager manager;

    @Resource
    private String geoserverUrl;

    /**
     *
     */
    @jakarta.inject.Inject
    protected GeodataIdentifiers geoIdent;

    /**
     *
     */
    @jakarta.inject.Inject
    protected GeoserverIdentifiers geoserverIdnt;

    /**
     *
     * @return
     */
    protected Boolean existSchema() {
        Object result = manager.getNativeQuery("SELECT count(*) FROM pg_namespace pn INNER JOIN pg_tables pt ON pn.nspname = pt.schemaname WHERE nspname = ? AND pt.tablename=?",
                new Object[]{geoIdent.getGeodataSchema(), geoIdent.getTblGeoPredio()});
        if (result != null) {
            Boolean name = Integer.valueOf(result.toString()) != 0;
            return name;
        } else {
            return false;
        }
    }

    /**
     *
     * @param clave
     * @param esPh
     * @param ancho
     * @param alto
     * @return
     */
    public String getUrlColindantesImage(String clave, Boolean esPh) {
        if (clave == null) {
            return "/css/homeIconsImages/reselladoPlanos.png";
        }
        return String.format(SisVars.URLPLANOIMAGENPREDIO_COL, clave, esPh);
    }

    /**
     * Genera la url de la imagen del predio
     *
     * @param clave
     * @param esPh * @param ancho
     * @param alto
     * @return
     */
    public String getUrlPredioImage(String clave, Boolean esPh) {
        if (clave == null) {
            return "/css/homeIconsImages/reselladoPlanos.png";
        }
        System.out.println(SisVars.URLPLANOIMAGENPREDIO + " " + clave + " " + esPh);
        return String.format(SisVars.URLPLANOIMAGENPREDIO, clave, esPh);
    }

    /**
     *
     * @return
     */
    public String getGeoserverUrl() {
        return geoserverUrl;
    }

}
