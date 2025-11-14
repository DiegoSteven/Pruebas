/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.lazymodels;

import com.modulo.catastro.lazy.LazyModel;

/**
 * Lazy por defecto que realiza la búsqueda por demanda.
 *
 * @param <T> Entity Class
 */
public class BaseLazyDataModel<T> extends LazyModel<T> {

    /**
     * Constructor mínimo: solo la entidad.
     */
    public BaseLazyDataModel(Class<T> entityClass) {

        super(entityClass);
    }

    /**
     * Constructor con campo de ordenamiento (ASC por defecto).
     */
    public BaseLazyDataModel(Class<T> entity, String fieldSorted) {
        super(entity);
        if (fieldSorted != null && !fieldSorted.isEmpty()) {
            this.addOrder(fieldSorted, "ASC");
        }
    }

    /**
     * Constructor con campo y orden por defecto (ASC/DESC).
     */
    public BaseLazyDataModel(Class<T> entity, String fieldSorted, String defaultSortOrder) {
        super(entity);
        if (fieldSorted != null && !fieldSorted.isEmpty()) {
            String order = (defaultSortOrder == null || defaultSortOrder.trim().isEmpty())
                    ? "ASC"
                    : defaultSortOrder.trim().toUpperCase();
            this.addOrder(fieldSorted, order);
        }
    }
}
