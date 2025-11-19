/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.lazymodels;

import com.origami.sgm.entities.HistoricoTramites;

/**
 *
 * @author AngelNavarro
 */
public class MisTramitesLazy extends BaseLazyDataModel<HistoricoTramites> {

    private String interviniente;

    /**
     *
     */
    public MisTramitesLazy() {
        super(HistoricoTramites.class, "id");
    }

    /**
     *
     * @param interviniente
     */
    public MisTramitesLazy(String interviniente) {
        super(HistoricoTramites.class);
        this.interviniente = interviniente;
    }

    /**
     *
     * @param crit
     * @param filters
     * @throws Exception
     */
    /*public void criteriaFilterSetup(Criteria crit, Map<String, Object> filters) throws Exception {
        if (interviniente != null) {
            ct = crit.createCriteria("observacionesCollection");
            ct.add(Restrictions.eq("userCre", interviniente));
            ct.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
        }
        if (filters.containsKey("id")) {
            crit.add(Restrictions.eq("id", Long.valueOf(filters.get("id").toString())));
        }
        if (filters.containsKey("estado")) {
            crit.add(Restrictions.ilike("estado", "%" + filters.get("estado").toString().trim() + "%"));
        }
        if (filters.containsKey("carpetaRep")) {
            crit.add(Restrictions.ilike("carpetaRep", "%" + filters.get("carpetaRep").toString().trim() + "%"));
        }
        if (filters.containsKey("nombrePropietario")) {
            crit.add(Restrictions.ilike("nombrePropietario", "%" + filters.get("nombrePropietario").toString().trim() + "%"));
        }

    }*/
}
