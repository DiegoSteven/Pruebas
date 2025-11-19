/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.common.models.commons;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author origamiec
 */
public class Busqueda implements Serializable {

    private String entity;
    private Map<String, String> orders;
    private Map<String, Object> filters;
    private Map<String, Object> functions;
    private List<String> ignoreFieldsGson;

    private Integer first;
    private Integer pageSize;
    private Boolean distinct = true;
    private Boolean unicoResultado = false;
    private Boolean gson = false;

    public Busqueda(String entity) {
        this.entity = entity;
    }

    public String getEntity() {
        return entity;
    }

    public void setEntity(String entity) {
        this.entity = entity;
    }

    public Map<String, String> getOrders() {
        return orders;
    }

    public void setOrders(Map<String, String> orders) {
        this.orders = orders;
    }

    public Map<String, Object> getFilters() {
        return filters;
    }

    public void setFilters(Map<String, Object> filters) {
        this.filters = filters;
    }

    public Integer getFirst() {
        return first;
    }

    public void setFirst(Integer first) {
        this.first = first;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Boolean getDistinct() {
        if (this.distinct == null) {
            this.distinct = true;
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    public Boolean getUnicoResultado() {
        return unicoResultado;
    }

    public void setUnicoResultado(Boolean unicoResultado) {
        this.unicoResultado = unicoResultado;
    }

    public Map<String, Object> getFunctions() {
        return functions;
    }

    public void setFunctions(Map<String, Object> functions) {
        this.functions = functions;
    }

    public List<String> getIgnoreFieldsGson() {
        return ignoreFieldsGson;
    }

    public void setIgnoreFieldsGson(List<String> ignoreFieldsGson) {
        this.ignoreFieldsGson = ignoreFieldsGson;
    }

    public Boolean getGson() {
        return gson;
    }

    public void setGson(Boolean gson) {
        this.gson = gson;
    }

    @Override
    public String toString() {
        return "BusquedaDinamica{"
                + "entity='" + entity + '\''
                + ", orders=" + orders
                + ", filters=" + filters
                + ", first=" + first
                + ", pageSize=" + pageSize
                + ", distinct=" + distinct
                + '}';
    }

    public void addFilter(String field, WhereCondition whereCondition) {
        if (filters == null) {
            filters = new LinkedHashMap<>();
        }
        filters.put(field, whereCondition);
    }

    public void addSort(String field, String order) {
        if (orders == null) {
            orders = new LinkedHashMap<>();
        }
        orders.put(field, order);
    }

    public void addFunctions(String field, Object v) {
        if (functions == null) {
            functions = new LinkedHashMap<>();
        }
        functions.put(field, v);
    }

    public static class WhereCondition {

        private String comparador = "EQ";
        private Boolean trim = true;
        private List<Object> values;

        public WhereCondition(List<Object> values) {
            this.values = values;
        }

        public WhereCondition(String comparador, List<Object> values) {
            this.comparador = comparador;
            this.values = values;
        }

        public WhereCondition(String comparador) {
            this.comparador = comparador;
        }

        public String getComparador() {
            return comparador;
        }

        public void setComparador(String comparador) {
            this.comparador = comparador;
        }

        public Boolean getTrim() {
            if (trim == null) {
                trim = true;
            }
            return trim;
        }

        public void setTrim(Boolean trim) {
            this.trim = trim;
        }

        public List<Object> getValues() {
            return values;
        }

        public void setValues(List<Object> values) {
            this.values = values;
        }

        @Override
        public String toString() {
            return "WhereCondition{" + "comparador='" + comparador + '\'' + ", values=" + values + '}';
        }

//        @JsonIgnore
    }

    public static BuilderBus builder(String entity) {
        return new BuilderBus(entity);
    }

    public static final class BuilderBus {

        private Busqueda b;

        public BuilderBus(String entity) {
            b = new Busqueda(entity);
        }

        public BuilderBus first(Integer first) {
            b.setFirst(first);
            return this;
        }

        public BuilderBus pageSize(Integer pageSize) {
            b.setPageSize(pageSize);
            return this;
        }

        public BuilderBus pageSize(Boolean distinct) {
            b.setDistinct(distinct);
            return this;
        }

        public BuilderBus where(String field, Object value) {
            if (b.getFilters() == null) {
                b.setFilters(new LinkedHashMap<>());
            }
            b.getFilters().put(field, value);
            return this;
        }

        public BuilderBus order(String field, String order) {
            if (b.getOrders() == null) {
                b.setOrders(new LinkedHashMap<>());
            }
            b.getOrders().put(field, order);
            return this;
        }

        public BuilderBus functions(String field, String order) {
            if (b.getFunctions() == null) {
                b.setFunctions(new LinkedHashMap<>());
            }
            b.getFunctions().put(field, order);
            return this;
        }

        public BuilderBus distinct(Boolean distinct) {
            b.setDistinct(distinct);
            return this;
        }

        public BuilderBus unicoResultado(Boolean unicoResultado) {
            b.setUnicoResultado(unicoResultado);
            return this;
        }

        public BuilderBus gson(Boolean gson) {
            b.setGson(gson);
            return this;
        }

        public BuilderBus ignoreFiled(String ignoreFiled) {
            if(b.getIgnoreFieldsGson() == null) {
                b.setIgnoreFieldsGson(new ArrayList<>());
            }
            b.getIgnoreFieldsGson().add(ignoreFiled);
            return this;
        }

        public Busqueda build() {
            return b;
        }
    }

}
