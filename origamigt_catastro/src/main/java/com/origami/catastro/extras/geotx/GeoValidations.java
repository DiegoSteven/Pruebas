/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx;

import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

/**
 * Realiza las validaciones sobre los poligonos
 *
 * @author Fernando
 */
@ApplicationScoped
@Singleton
@Lock(LockType.READ)
public class GeoValidations extends GeoServiceMaster {

    /**
     * No implementado
     *
     * @param codigos
     */
    public void checkPrediosJuntos(List<String> codigos) {

    }

    /*
     * Validad si los poliginos no estan solapados
     *
     * @param gid clave a Validar
     */
    public void checkPredioPolygonConflictos(Long gid) {
//        List<Object[]> rl = this.manager.nativeQuery(QueryGeo.checkPredioPolygonConflictosGid, new Object[]{gid}, null);
//        if (!rl.isEmpty()) {
//            if (rl.get(0)[2] != null) {
//                com.origami.common.util.JsfUtil.addErrorMessage("Error al validar interseccion en poligono", "El" + rl.get(0)[1] + " polígono sobrepone/intersecta con otro polígono existente. Gid " + rl.get(0)[3] + " y Clave Catastral " + rl.get(0)[2]);
//                throw new GeoProcesosException("El polígono sobrepone/intersecta con otro polígono existente. Gid " + rl.get(0)[0] + " Clave Catastral " + rl.get(0)[1]);
//            }
//        }
    }

    /**
     * Validad si los poliginos no estan solapados
     *
     * @param codigo1 clave a Validar
     */
    public void checkPredioPolygonConflictos(String codigo1) throws GeoProcesosException {
//        List<Object[]> rl = manager.nativeQuery(QueryGeo.checkPredioPolygonConflictos, new Object[]{codigo1}, null);
//        if (!rl.isEmpty()) {
//            if (rl.get(0)[2] != null) {
//                JsfUtil.addErrorMessage("Error al validar interseccion en poligono", "El" + rl.get(0)[1] + " polígono sobrepone/intersecta con otro polígono existente. Gid " + rl.get(0)[3] + " y Clave Catastral " + rl.get(0)[2]);
//                throw new GeoProcesosException("El" + rl.get(0)[1] + " polígono sobrepone/intersecta con otro polígono existente. Gid " + rl.get(0)[0] + " y Clave Catastral " + rl.get(0)[2]);
//            }
//        }
    }

    /**
     * Validad el lostado de claves que no esten solapados
     *
     * @param codigos Lista de codigos a validar;
     */
    public void checkPredioPolygonConflictos(List<String> codigos) {
        for (String codigo : codigos) {
            this.checkPredioPolygonConflictos(codigo);
        }
    }

    /**
     * Validad si los poliginos no estan solapados
     *
     * @param codigo1 clave a Validar
     */
    public void checkPredioPolygonConflictosCalidad(String codigo1) {
//        SQLQuery q1 = sessGis().createSQLQuery(QueryGeo.checkPredioPolygonConflictosCalidad);
//        q1.setString("codigo", codigo1);
//        List<Object[]> rl = q1.list();
//        if (!rl.isEmpty()) {
//            com.origami.common.util.JsfUtil.addErrorMessage("Error al validar interseccion en poligono tabla ct_calidad_suelo_rural_predio", "El" + rl.get(0)[1] + " polígono sobrepone/intersecta con otro polígono existente. Clave Catastral " + rl.get(0)[2]);
//            throw new GeoProcesosException("El polígono sobrepone/intersecta con otro polígono existente. Clave Catastral " + rl.get(0)[1]);
//        }
    }

    /**
     * Validad el lostado de claves que no esten solapados
     *
     * @param codigos Lista de codigos a validar;
     */
    public void checkPredioPolygonConflictosCalidad(List<String> codigos) {
        for (String codigo : codigos) {
            this.checkPredioPolygonConflictosCalidad(codigo);
        }
    }

    /**
     * Validad si los poliginos no estan solapados
     *
     * @param gitPredio gid de predios_tx
     */
    public void checkPredioPolygonConflictosCalidad(Integer gitPredio) {
//        SQLQuery q1 = sessGis().createSQLQuery(QueryGeo.checkPredioPolygonConflictosCalidadGidPT);
//        q1.setInteger("gitPredio", gitPredio);
//        List<Object[]> rl = q1.list();
//        if (!rl.isEmpty()) {
//            com.origami.common.util.JsfUtil.addErrorMessage("Error al validar interseccion en poligono", "El" + rl.get(0)[1] + " polígono sobrepone/intersecta con otro polígono existente. Clave Catastral " + rl.get(0)[2]);
//            throw new GeoProcesosException("El polígono sobrepone/intersecta con otro polígono existente. Clave Catastral " + rl.get(0)[1]);
//        }
    }

}
