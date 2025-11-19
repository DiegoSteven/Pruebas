/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.lazymodels;

import com.origami.common.lazy.LazyModel;

/**
 * Lazy por defecto que realiza la busqueda por demanda
 *
 * @author AngelNavarro
 * @param <T> Entity Class
 */
public class BaseLazyDataModel<T extends Object> extends LazyModel<T> {

    /**
     *
     * @param entityClass
     */
    public BaseLazyDataModel(Class entityClass) {
        super(entityClass);
    }

    /**
     *
     * @param entity
     * @param fieldSorted
     */
    public BaseLazyDataModel(Class<T> entity, String fieldSorted) {
        super(entity, fieldSorted);
    }

    /**
     *
     * @param entity
     * @param fieldSorted
     * @param defaultSortOrder
     */
    public BaseLazyDataModel(Class<T> entity, String fieldSorted, String defaultSortOrder) {
        super(entity, fieldSorted, defaultSortOrder);
    }

}
