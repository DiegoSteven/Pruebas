/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx;

import com.origami.app.config.SisVars;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.common.util.Utils;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Contiene los metodos de validacion y consulta de los poligonos de predios
 *
 * @author Fernando
 */
@Singleton
@ApplicationScoped
@Lock(LockType.READ)
public class GeoPredioTempFacade extends GeoServiceMaster {

    private static final Logger LOG = Logger.getLogger(GeoPredioTempFacade.class.getName());

    /**
     *
     */
    protected String polygonSqlSelect = "gid, codigo, round(CAST(ST_Area(geom) AS numeric), 2) AS area, habilitado, numeracion";

    /**
     * @param codigoPredial
     * @return
     */
    public PrediosTx getPolygon(String codigoPredial) {
        List<PrediosTx> polygons = this.tempFac.getPolygons(Arrays.asList(codigoPredial));
        if (polygons == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error en Poligono", "No se encontró polígono con ese código catastral, "
                    + codigoPredial);
            throw new GeoProcesosException("No se encontró polígono con ese código catastral, en tabla pre-transaccional.");
        }
        if (polygons.size() > 1) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error en Poligono", "Se encontró más de un polígono con ese código catastral, "
                    + "en tabla pre-transaccional. Indicar al tecnico para que realize la correccion.");
            throw new GeoProcesosException("Se encontró más de un polígono con ese código catastral, en tabla pre-transaccional.");
        }
        if (polygons.size() == 0) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error en Poligono", "No se encontró polígono con ese código catastral, "
                    + codigoPredial);
            throw new GeoProcesosException("No se encontró polígono con ese código catastral, en tabla pre-transaccional.");
        }
        return polygons.get(0);
    }

    /**
     * @param codigos
     * @return
     */
    public List<PrediosTx> getPolygons(List<String> codigos) {
        try {
            if (Utils.isNotEmpty(codigos)) {
                return Utils.httpConsumerServiceGetList(SisVars.getPathGeoApi() + "predio/proceso/byCodigo/" + String.join(",", codigos), PrediosTx[].class);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
            return null;
        }
        return null;
    }

    /**
     * @param codigos
     * @return
     */
    public List<PrediosTx> getPolygonsNroPredio(List<Long> codigos) {
        try {
            if (Utils.isNotEmpty(codigos)) {
                List<String> r = new ArrayList<String>();
                for (Long s : codigos) {
                    r.add(s + "");
                }
                return Utils.httpConsumerServiceGetList(SisVars.getPathGeoApi() + "predio/proceso/bynroPredio/" + String.join(",", r), PrediosTx[].class);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
            return null;
        }
        return null;
    }

    /**
     * Validacion de adyacencia poligonal múltiple
     *
     * @param solares
     * @return TRUE si para todos los casos al menos otro polígono es adyacente
     */
    public ResultadoProceso checkAdjacentPolygons(List<PrediosTx> solares) {
        ResultadoProceso r = (ResultadoProceso) Utils.httpConsumerServicePost(solares, SisVars.getPathGeoApi() + "predio/proceso/tramite/logs", ResultadoProceso.class);
        return r;
    }

    /**
     * @return
     */
    public String getTableName() {
        return ptm.getTransTableName();
    }

    /**
     * @param codigo
     */
    public void asentarBloques_porCodigo(String codigo) {
        LOG.warning("Modificar a servico");
//        this.manager.getNativeQuery("SELECT geodata.\"bloquesAsentarPorCod\"(?1)", new Object[]{codigo});
    }
}
