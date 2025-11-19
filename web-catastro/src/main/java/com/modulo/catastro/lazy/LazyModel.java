package com.modulo.catastro.lazy;


import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LazyModel<T extends Object> extends LazyModelWS<T> {


    private boolean distinct = true;

    public LazyModel(Class entitiArray) {
        super(entitiArray, null, null, null, SisVars.ws);
    }

    public LazyModel(Class entitiArray, BusquedaModel busqueda, String token, String user) {
        super(entitiArray, busqueda, token, user);
    }

    public LazyModel(Class entitiArray, BusquedaModel busqueda, UserSession session) {
        super(entitiArray, busqueda, session);
    }

    public LazyModel(Class entitiArray, BusquedaModel busqueda, String token, String user, String moduleUrl) {
        super(entitiArray, busqueda, token, user, moduleUrl);
    }

    public LazyModel(Class entitiArray, BusquedaModel busqueda, UserSession session, String moduleUrl) {
        super(entitiArray, busqueda, session, moduleUrl);
    }

    public LazyModel(Class<T> entityClass, String fieldSorted) {
        this(entityClass, fieldSorted, "ASC");
    }


    /**
     * Orden configurable (ASC/DESC) sobre fieldSorted.
     */
    public LazyModel(Class<T> entityClass, String fieldSorted, String defaultSortOrder) {
        super(entityClass, null, null, null, SisVars.ws);
        ensureBusqueda();
        if (fieldSorted != null && !fieldSorted.isEmpty()) {
            String order = (defaultSortOrder == null || defaultSortOrder.trim().isEmpty())
                    ? "ASC"
                    : defaultSortOrder.trim().toUpperCase();
            this.addOrder(fieldSorted, order);
        }
    }


    public Map<String, String> getSorteds() {
        if (busqueda.getOrders() == null) {
            busqueda.setOrders(new HashMap<>());
        }
        return busqueda.getOrders();
    }

    public Map<String, Object> getFilterss() {
        if (busqueda.getFilters() == null) {
            busqueda.setFilters(new HashMap<>());
        }
        return busqueda.getFilters();
    }

    public void addFilter(String field, Object b) {
        // Delegar en LazyModelWS para construir WhereCondition correctamente
        super.addFilter(field, b);
    }


    private void ensureBusqueda() {
        if (this.busqueda == null) {
            Class<?> clazz = this.getEntitiArray();
            this.busqueda = new BusquedaModel(clazz != null ? clazz.getName() : "");
        }

        if (this.busqueda.getEntity() == null || this.busqueda.getEntity().isBlank()) {
            Class<?> clazz = this.getEntitiArray();
            if (clazz != null) {
                this.busqueda.setEntity(clazz.getName());
            }
        }

        // Garantiza mapas no nulos (usa LinkedHashMap para conservar orden de inserción)
        if (this.busqueda.getOrders() == null) {
            this.busqueda.setOrders(new LinkedHashMap<>());
        }
        if (this.busqueda.getFilters() == null) {
            this.busqueda.setFilters(new LinkedHashMap<>());
        }
    }

    /**
     * Verifica si existen joins fetch en la consulta que puedan causar duplicados
     * y por lo tanto requieran el uso de distinct
     *
     * @return true si hay joins que requieran distinct, false en caso contrario
     */


    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }


}
