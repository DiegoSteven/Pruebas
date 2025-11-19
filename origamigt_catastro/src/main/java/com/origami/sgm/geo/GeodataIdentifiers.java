/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.geo;

import com.origami.sgm.database.DbFunctions;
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
public class GeodataIdentifiers {

    @jakarta.inject.Inject
    private DbFunctions dbFunc;

    /**
     *
     */
    protected String geodataSchema = "geodata";

    /**
     *
     */
    protected String tblGeoPredio = "geo_solar";

    /**
     *
     */
    @PostConstruct
    public void load() {
        geodataSchema = "geodata";
        tblGeoPredio = "geo_solar";
    }

    /**
     *
     * @return
     */
    public String getGeoPredio() {
        return dbFunc.schemaTableIdentifier(getGeodataSchema(), getTblGeoPredio());
    }

    /**
     *
     */
    public GeodataIdentifiers() {
    }

    /**
     *
     * @return
     */
    public String getGeodataSchema() {
        return geodataSchema;
    }

    /**
     *
     * @return
     */
    public String getTblGeoPredio() {
        return tblGeoPredio;
    }

}
