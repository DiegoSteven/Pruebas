/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.lazymodels;

/**
 * @author TIC
 */

import com.modulo.catastro.entities.CatPredioPropietario;

/**
 *
 * @author AngelNavarro
 */
public class CatPredioPropietarioLazy extends BaseLazyDataModel<CatPredioPropietario> {

    /**
     *
     */
    public CatPredioPropietarioLazy() {
        super(CatPredioPropietario.class, "id", "ASC");

    }

    /**
     *
     * @param crit
     * @param filters
     * @throws Exception
     */
//    public void criteriaFilterSetup(Criteria crit, Map<String, Object> filters) throws Exception {
//        if (filters.containsKey("ciuCedRuc")) {
//            crit.add(Restrictions.ilike("ciuCedRuc", "%" + filters.get("ciuCedRuc").toString().trim() + "%"));
//        }
//    }
}
