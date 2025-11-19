/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx;

import com.origami.catastro.extras.geotx.model.PredioAllService;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.logging.Logger;

/**
 * Contiene los metodos transacionales y de consulta sobre los poligonos de los
 * predios.
 *
 * @author Fernando
 */
@Singleton
@ApplicationScoped
@Lock(LockType.READ)
public class GeoPredioFacade extends GeoServiceMaster {

    private static final Logger LOG = Logger.getLogger(GeoPredioFacade.class.getName());

    /**
     *
     * @param codigo
     */
    public void deleteByCodigo(String codigo) {
        LOG.warning("Migrar a servicio");
        StringBuilder sb = new StringBuilder();
        sb.append(" DELETE FROM ").append(this.ptm.getTablename()).append(" WHERE codigo = ?1 ; ");
//        this.manager.executeNativeQuery(sb.toString(), new Object[]{codigo});
    }

    /**
     *
     * @param poligonosModif
     */
    public void actualizarEstadoPredioTx(List<PredioAllService> poligonosModif) {
        for (PredioAllService polygonData : poligonosModif) {
//            this.manager.executeNativeQuery("SELECT geodata.\"actualizarModificados\"( ?1 ) ;", new java.lang.Object[]{polygonData.getPredio().getCodigo()});
        }

    }

}
