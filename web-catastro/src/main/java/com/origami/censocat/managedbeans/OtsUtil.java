/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.managedbeans;

import com.modulo.catastro.entities.CatPredio;
import com.origami.censocat.querys.Querys;
import com.origami.entitymanager.Entitymanager;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 * Metodos para el prosamiento de las ordenes enviadas por las tablas.
 *
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class OtsUtil implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private Entitymanager manag;

    @PostConstruct
    private void init() {

    }

    /**
     * @param p
     * @return
     */
    protected Boolean existe(CatPredio p) {
        if (p != null) {
            Object id = manag.find(Querys.getOrdenPredio, new String[]{"idPredio"}, new Object[]{p});
            return id != null;
        } else {
            return false;
        }
    }


}
