package com.origami.catastro.extras.geotx;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import jakarta.inject.Inject;

/**
 *
 * @author AngelNavarro
 */
public abstract class BpmServiceMaster extends GeoServiceMaster {

    /**
     *
     */
    @Inject
    protected GeoProcesosService geoServ;

    /**
     *
     */
    @Inject
    protected GeoValidations valid;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
}
