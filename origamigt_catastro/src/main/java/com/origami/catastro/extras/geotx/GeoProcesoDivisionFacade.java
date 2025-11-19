/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx;

import com.origami.catastro.extras.geotx.entity.GeoProcesoDivision;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.logging.Logger;

/**
 * Permite realizar la verificacion en la tabla {@link GeoProcesoDivision} que
 * es para el proceso de fraccionamiento, en la cual de almacenan el
 * identificador de cada poligono nuevo.
 *
 * @author Fernando
 */
@Singleton
@ApplicationScoped
@Lock(LockType.READ)
public class GeoProcesoDivisionFacade extends GeoServiceMaster {

    private static final Logger LOG = Logger.getLogger(GeoProcesoDivisionFacade.class.getName());

    /**
     *
     * @param codigoPredial
     * @return
     */
    public GeoProcesoDivision getByCodigo(String codigoPredial) {
//        try {
//            return (GeoProcesoDivision) this.manager.find("SELECT pd1 FROM GeoProcesoDivision pd1 WHERE pd1.codigo = :codigo AND pd1.activo = true", new String[]{"codigo"}, new Object[]{codigoPredial});
//        } catch (Exception hibernateException) {
//            LOG.log(Level.SEVERE, codigoPredial, hibernateException);
//        }
        return null;
    }

}
