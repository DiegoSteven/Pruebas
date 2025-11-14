/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.beans;

import com.modulo.catastro.entities.CtlgItem;
import com.modulo.catastro.models.BusquedaModel;
import com.origami.entitymanager.Entitymanager;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * @author Anyelo
 */
@Named
@ApplicationScoped
public class AppSimpleList implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @Inject
    protected Entitymanager manager;

    /**
     * @param nameCatalogo
     * @return
     */
    public List<CtlgItem> findCatalogoItem(String nameCatalogo) {
        BusquedaModel bm = BusquedaModel.builder("CtlgItem")
                .where("catalogo.nombre", nameCatalogo)
                .unicoResultado(false)
                .build();
        return manager.findAll(bm, CtlgItem[].class);
    }

    public CtlgItem findCatalogoItem(String nameCatalogo, String nombreItem) {
        BusquedaModel bm = BusquedaModel.builder("CtlgItem")
                .where("catalogo.nombre", nameCatalogo)
                .where("valor", nombreItem)
                .unicoResultado(true)
                .build();
        return (CtlgItem) manager.findModel(CtlgItem.class, bm);
    }

    public List<CtlgItem> findItemPadre(CtlgItem padre) {
        // "select e from CtlgItem e where e.padre = :padre ORDER BY e.orden";
        BusquedaModel bm = BusquedaModel.builder("CtlgItem")
                .where("padre", padre.getId())
                .unicoResultado(false)
                .build();
        return manager.findAll(bm, CtlgItem[].class);
    }
}
