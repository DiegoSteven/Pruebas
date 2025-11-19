/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.lazy;

import com.origami.common.util.OpcionBusqueda;
import com.origami.sgm.entities.view.TareasActivas;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import org.primefaces.model.FilterMeta;

import java.util.List;
import java.util.Map;

/**
 *
 * @author User
 */
public class TareasWFLazy extends LazyModel<TareasActivas> {

    /**
     *
     */
    protected String taskDefKey;

    /**
     *
     */
    protected String usuario = "admin";

    /**
     *
     */
    protected OpcionBusqueda busqueda;

    /**
     *
     */
    public TareasWFLazy() {
        super(TareasActivas.class, "numTramite");
//        this.setDistinct(false);
        busqueda = new OpcionBusqueda();
    }

    /**
     *
     * @param user
     */
    public TareasWFLazy(String user) {
        super(TareasActivas.class, "numTramite");
        this.usuario = user;
        busqueda = new OpcionBusqueda();
//        this.setDistinct(false);
    }

    /**
     *
     * @param user
     * @param opcionBusqueda
     */
    public TareasWFLazy(String user, OpcionBusqueda opcionBusqueda) {
        super(TareasActivas.class, "numTramite");
        this.usuario = user;
        busqueda = opcionBusqueda;
//        this.setDistinct(false);
    }

//    @Override
    public List<Predicate> criteriaFilterSetup(CriteriaQuery crit, Map<String, FilterMeta> filters) throws Exception {
//        try {
//            if (filters == null) {
//                filters = new HashMap<>();
//            }
//            List<Predicate> predicates = new ArrayList<>();
//            if (usuario != null) {
//                predicates.add(this.getOrPredicate(root, Arrays.asList("assignee", "candidate"), Arrays.asList(usuario)));
//            }
//            if (this.busqueda.getAnio() != null) {
//                predicates.add(this.builder.equal(root.get("periodo"), this.busqueda.getAnio()));
//            }
//            if (!filters.isEmpty()) {
//                predicates.addAll(this.findPropertyFilter1(root, filters));
//            }
//            if (!getFilterss().isEmpty()) {
//                predicates.addAll(this.findPropertyFilter(root, getFilterss()));
//            }
//            return predicates;
//        } catch (Exception e) {
//            Logger.getLogger(TareasWFLazy.class.getName()).log(Level.SEVERE, null, e);
//        }
        return null;
    }

}
