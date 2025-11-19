package com.origami.common.lazy;

import org.primefaces.component.api.UIColumn;
import org.primefaces.component.datatable.DataTable;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @param <T>
 * @author ANGEL NAVARRO
 */
@SuppressWarnings("serial")
public class LazyModel<T extends Object> extends LazyDataModel<T> {

    private static final Logger LOG = Logger.getLogger(LazyModel.class.getName());


    /**
     *
     */
    @SuppressWarnings("rawtypes")
    protected Class entity;

    /**
     *
     */
    protected int rowCount = 0;

    /**
     *
     */
    protected String defaultSorted = "id";

    /**
     *
     */
    protected String defaultSortOrder = "ASC";

    /**
     *
     */
    protected Map<String, Object> filterss;

    /**
     *
     */
    protected List<String> ignoreFilters;

    /**
     *
     */
    protected Map<String, String> Sorteds;
    private Map<String, FilterMatchMode> filterMatchMode;
    private boolean distinct = true;
    private DataTable table;
    private List<UIColumn> columns;
    private Map<String, FilterMeta> filtersExport;

//<editor-fold defaultstate="collapsed" desc="Constructores">

    /**
     * Lazy por defecto que realiza la busqueda por demanda
     *
     * @param entityClass Class de la entidad
     */
    public LazyModel(Class<T> entityClass) {
        try {
            this.entity = entityClass;
            ignoreFilters = new ArrayList<>();
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Lazy por defecto que realiza la busqueda por demanda
     *
     * @param entity
     * @param fieldSorted Propiedad por defecto para realizar el order by
     */
    public LazyModel(Class<T> entity, String fieldSorted) {
        try {
            this.entity = entity;
            this.defaultSorted = fieldSorted;
            if (fieldSorted != null) {
                Sorteds = new HashMap<>();
            }
            Sorteds.put(fieldSorted, "ASC");
            ignoreFilters = new ArrayList<>();
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Lazy por defecto que realiza la busqueda por demanda
     *
     * @param entity
     * @param defaultSorted    Propiedad por defecto para realizar el filtro
     * @param defaultSortOrder Propiedad por defecto para realizar el ordenado
     */
    public LazyModel(Class<T> entity, String defaultSorted, String defaultSortOrder) {
        try {
            this.entity = entity;
            if (defaultSorted != null) {
                Sorteds = new HashMap<>();
            }
            Sorteds.put(defaultSorted, defaultSortOrder);
            ignoreFilters = new ArrayList<>();
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }
//</editor-fold>

    @Override
    public int count(Map<String, FilterMeta> filterBy) {
        return 0;
    }

    /**
     * @param first
     * @param pageSize
     * @param map
     * @param filters
     * @return
     */
    @Override
    public List<T> load(int first, int pageSize, Map<String, SortMeta> map, Map<String, FilterMeta> filters) {
//        FacesContext facesContext = FacesContext.getCurrentInstance();
//        long startTime = System.currentTimeMillis();
//        long startTime1 = startTime;
//        String msg = "";
        List result = null;
//        result = new ArrayList();
//        table = (DataTable) UIComponent.getCurrentComponent(facesContext);
//        try {
//            filtersExport = filters;
//            columns = table.getColumns();
//
//            boolean needsDistinct = checkIfNeedsDistinct(filters, map);
//            ignoreFilters = new ArrayList<>();
//            //CREAMOS UN CRITERIA QUERY PARA EL CONTEO DE LOS REGISTROS
//            String pk = ReflexionEntity.getNameIdEntity(entity);
//            CriteriaQuery<Long> countQuery = builder.createQuery(Long.class);
//            // CREAMOS EL SELECT DE LA ENTITY
//            root = countQuery.from(entity);
//            countQuery = countQuery.select(builder.countDistinct(root.get(pk))); //CREAMOS EL ROOT ENTITY
//            // Agregamos las clausulas where
//            addWhere(this.criteriaFilterSetup(countQuery, filters), countQuery);
//            // OBTENEMOS ELCONTEO
//            rowCount = manager.createQuery(countQuery.distinct(distinct)).getSingleResult().intValue();
//            msg += "Tiempo count " + (System.currentTimeMillis() - startTime);
//            startTime = System.currentTimeMillis();
//            // CREAMOS EL QUERY PARA LOS DATOS
//            CriteriaQuery<Object> query = builder.createQuery(entity);
//            //CREAMOS EL ROOT ENTITY
//            root = query.from(entity);
//            // SELECT DE LA ENTITY
//            query.select(root);
//            // Agregamos las clausulas where
//            msg += " Inicio Filter " + (System.currentTimeMillis() - startTime);
//            startTime = System.currentTimeMillis();
//            addWhere(this.criteriaFilterSetup(query, filters), query);
//            msg += " Filters " + (predicates == null ? 0 : predicates.length);
//            // ORDENAMOS LOS REGISTROS
//            this.criteriaSortSetup(query, map);
//            msg += " Fin Filter Order " + (System.currentTimeMillis() - startTime);
//            startTime = System.currentTimeMillis();
//            query.distinct(distinct);
//            startTime = System.currentTimeMillis();
//            result = this.criteriaPageSetup(query, first, pageSize).getResultList();
//            msg += " select " + (System.currentTimeMillis() - startTime) + " ejecucion " + (System.currentTimeMillis() - startTime1);
//            System.out.println(table.getId() + " needsDistinct " + needsDistinct + " " + msg);
//        } catch (Exception ex) {
//            LOG.log(Level.SEVERE, this.getEntity().getName(), ex);
//            System.out.println("Componente actual " + table.getId());
//        }
        return result;
    }

    @SuppressWarnings("rawtypes")
    /*public List<Predicate> criteriaFilterSetup(CriteriaQuery crit, Map<String, FilterMeta> filters) throws Exception {
        List<Predicate> predicates = new ArrayList<>();
        if (this.filterss != null) {
            predicates.addAll(this.findPropertyFilter(root, this.filterss));
        }

        if (filters != null && !filters.isEmpty()) {
            predicates.addAll(this.findPropertyFilter1(root, filters));
        }

        return predicates;

    }

    *//**
     * @param crit
     * @param filters
     * @return
     *//*
    @SuppressWarnings("rawtypes")
    protected List<Predicate> findPropertyFilter(Root crit, Map<String, Object> filters) {

        List<Predicate> predicates = new ArrayList<>();
        if (filters == null) {
            return predicates;
        }
        filters.entrySet().forEach((Map.Entry<String, Object> entry) -> {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!ignoreFilters.contains(key)) {
                Predicate findProperty = this.findProperty(crit, key, value);
                if (findProperty != null) {
                    predicates.add(findProperty);
                }
            }
        });
        return predicates;
    }

    *//**
     * @param crit
     * @param filters
     * @return
     *//*
    @SuppressWarnings("rawtypes")
    protected List<Predicate> findPropertyFilter1(Root crit, Map<String, FilterMeta> filters) {
        List<Predicate> predicates = new ArrayList<>();
        if (filters == null) {
            return predicates;
        }

        filters.entrySet().stream()
                .filter(entry -> entry.getValue().getFilterValue() != null)
                .filter(entry -> !ignoreFilters.contains(entry.getKey()))
                .map(entry -> this.findProperty(crit, entry.getKey(), entry.getValue()))
                .filter(Objects::nonNull)
                .forEach(predicates::add);

        return predicates;
    }

    *//**
     * Realiza la busqueda de la propiedad que esta en el filter si hay una
     * propieda que esta dentro de otra entity entonces se obtiene la entity y
     * se agrega ese criteria al criteria principal
     *
     * @param crit {@link Criteria} para realizar la cunsulta a la db
     * @param filters {@link Map} con los filter ingresados en el dataTable
     * @return Listado de predicados
     *//*
    *//**
     * Realiza el recorrido realizando un split sobre el nombre del campo.
     *
     * @param crit Criteria
     * @param key  Campo en para realizar el ordenamiento
     * @return Criteria para el campo solicitado.
     *//*
    @SuppressWarnings({"rawtypes", "unchecked"})
    private Predicate findProperty(Root crit, String key, Object value) {
        FilterMeta meta = null;
        FilterMatchMode fieldMatchMode = null;
        if (value instanceof FilterMeta) {
            meta = (FilterMeta) value;
            value = meta.getFilterValue();
        }
        Join join = null;
        String filterFuntion = null;
        String keyAux = null;
        if (filterMatchMode != null) {
            fieldMatchMode = filterMatchMode.get(key);
        } else {
            fieldMatchMode = FilterMatchMode.CONTAINS;
        }

        if (key.contains(":")) {
            String[] split = key.split(":");
            key = split[0];
            filterFuntion = split[1];
            if (split.length > 2) {
                keyAux = split[2];
            }
        }
        // Si es una clave Conpuesta solo se realiza envia busca esa propiedad en la misma entity
        // No soporta relaciones de entity con clave compuestas.
        if (key.contains(".") && !key.contains("PK")) {
            String[] split = key.split("\\.");
            int index = 0;
            try {
                for (String sp : split) {
                    if (index == 0) { // PRIMER RECORRIDO SETEA CRITERIA PRINCIPAL
                        join = crit.join(sp);
                    } else if (index < (split.length - 1)) {
                        join = join.join(sp);
                    } else {
                        Class type = (Class) ReflexionEntity.getTypeObject(LazyModel.this.entity, key);
                        key = sp;
                        return getPredicateField(sp, type, join, value, filterFuntion, fieldMatchMode);
                    }
                    index++;
                }
            } catch (Exception e) {
                LOG.log(Level.SEVERE, "findProperty key " + key, e);
            }
        } else {
            if (filterFuntion != null) {
                if ((filterFuntion.equalsIgnoreCase("notEqual")
                        || filterFuntion.equalsIgnoreCase("noEqual")) && value == null) {
                    return builder.isNotNull(root.get(key));
                } else if (filterFuntion.equalsIgnoreCase("equal") && value == null) {
                    return builder.isNull(root.get(key));
                } else if (filterFuntion.equalsIgnoreCase("or")) {
                    List<String> fields = new ArrayList<>();
                    fields.add(key);
                    if (keyAux.contains(";")) {
                        fields.addAll(Arrays.asList(keyAux.split(";")));
                    }
                    if (value instanceof Collection) {
                        return getOrPredicate(root, fields, (List) value);
                    } else {
                        return getOrPredicate(root, fields, Arrays.asList(value));
                    }
                } else {
                    Class type = (Class) ReflexionEntity.getTypeObject(LazyModel.this.entity, key);
                    return getPredicateField(key, type, root, value, filterFuntion, fieldMatchMode);
                }
            } else {
                Class type = (Class) ReflexionEntity.getTypeObject(LazyModel.this.entity, key);
                return getPredicateField(key, type, root, value, filterFuntion, fieldMatchMode);
            }
        }
        return null;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private Predicate getPredicateField(String key, Class type, From join, Object value, String filterFuntion, FilterMatchMode fieldFilterMatchMode) {
        if (value == "") {
            return null;
        }
        if (filterFuntion != null && filterFuntion.equalsIgnoreCase("between")) {
            if (value instanceof Collection) {
                List<Comparable> dates = (List<Comparable>) value;
                return builder.between(join.get(key), dates.get(0), dates.get(1));
            }
        }
//        System.out.println("Value " + value + " type " + type);
        if (value instanceof Collection) {
            if (filterFuntion != null) {
                if (filterFuntion.equalsIgnoreCase("notEqual")) {
                    fieldFilterMatchMode = FilterMatchMode.NOT_EQUAL;
                }
            } else {
                fieldFilterMatchMode = FilterMatchMode.EXACT;
            }
            if (fieldFilterMatchMode == null) {
                fieldFilterMatchMode = FilterMatchMode.EXACT;
            }
            switch (fieldFilterMatchMode) {
                case NOT_EQUAL:
                    return builder.not(join.get(key).in((Collection) value));
                default:
                    return join.get(key).in((Collection) value);
            }
        } else if (value instanceof Object[]) {
            Object[] values = (Object[]) value;
            if (values[0] instanceof String) {
                Collection c = new ArrayList(values.length);
                for (Object data : (Object[]) value) {
                    c.add(ReflexionEntity.instanceConsString((Class) type, data.toString()));
                }
                return join.get(key).in(c);
            } else {
                return join.get(key).in(((Object[]) value));
            }
        } else if (value instanceof Date) {
            if (filterFuntion != null) {
                if (filterFuntion.equalsIgnoreCase("equal")) {
                    fieldFilterMatchMode = FilterMatchMode.EXACT;
                } else if (filterFuntion.equalsIgnoreCase("notEqual")) {
                    fieldFilterMatchMode = FilterMatchMode.NOT_EQUAL;
                } else {
                    fieldFilterMatchMode = FilterMatchMode.fromUiParam(filterFuntion);
                }
            }
//            System.out.println(key + " Fechas " + value + " fieldMatchMode " + fieldMatchMode);
            if (value instanceof Collection) {
                List dates = (List) value;
                if (dates.size() > 1) {
                    return builder.between(join.get(key), (Comparable) dates.get(0), (Comparable) dates.get(1));
                } else {
                    Calendar cal = Calendar.getInstance();
                    cal.setTime((Date) dates.get(0));
                    cal.add(Calendar.DAY_OF_MONTH, 1);
                    cal.add(Calendar.SECOND, -1);
                    return this.builder.between(join.get(key), (Date) dates.get(0), cal.getTime());
                }
            } else {
                if (fieldFilterMatchMode == null) {
                    fieldFilterMatchMode = FilterMatchMode.EQUALS;
                }
                Date date = (Date) value;
                switch (fieldFilterMatchMode) {
                    case LESS_THAN:
                        return builder.lessThan(join.get(key), date);
                    case LESS_THAN_EQUALS:
                        Calendar cal1 = Calendar.getInstance();
                        cal1.setTime(date);
                        cal1.add(Calendar.DAY_OF_MONTH, 1);
                        cal1.add(Calendar.SECOND, -1);
                        return builder.lessThanOrEqualTo(join.get(key), cal1.getTime());
                    case GREATER_THAN:
                        Calendar cal2 = Calendar.getInstance();
                        cal2.setTime(date);
                        cal2.add(Calendar.DAY_OF_MONTH, 1);
                        cal2.add(Calendar.SECOND, -1);
                        return builder.greaterThan(join.get(key), date);
                    case GREATER_THAN_EQUALS:
                        return builder.greaterThanOrEqualTo(join.get(key), date);
                    case NOT_EQUAL:
                        return builder.notEqual(join.get(key), date);
                    default:
                        Calendar cal = Calendar.getInstance();
                        cal.setTime(date);
                        cal.add(Calendar.DAY_OF_MONTH, 1);
                        cal.add(Calendar.SECOND, -1);
                        return this.builder.between(join.get(key), date, cal.getTime());
                }
            }
        } else if (type.equals(String.class) || type.equals(Character.class)) {
            if (value == null) {
                return null;
            }
            String val = value.toString().trim().toUpperCase();
            if (filterFuntion != null) {
                if (filterFuntion.equalsIgnoreCase("equal")) {
                    fieldFilterMatchMode = FilterMatchMode.EXACT;
                } else if (filterFuntion.equalsIgnoreCase("notEqual")) {
                    fieldFilterMatchMode = FilterMatchMode.NOT_EQUAL;
                } else {
                    fieldFilterMatchMode = FilterMatchMode.fromUiParam(filterFuntion);
                }
            }
            if (fieldFilterMatchMode == null) {
                fieldFilterMatchMode = FilterMatchMode.CONTAINS;
            }
            switch (fieldFilterMatchMode) {
                case STARTS_WITH:
                    val = val + "%";
                    return builder.like(builder.upper(join.get(key)), val);
                case ENDS_WITH:
                    val = "%" + val;
                    return builder.like(builder.upper(join.get(key)), val);
                case CONTAINS:
                    val = "%" + val + "%";
                    return builder.like(builder.upper(join.get(key)), val);
                case NOT_EQUAL:
                    return builder.notEqual(builder.upper(join.get(key)), val);
                default:
                    return builder.equal(builder.upper(join.get(key)), val);
            }
        } else if (NumberUtils.isDigits(value + "")) {
            Number val = (Number) ReflexionEntity.instanceConsString((Class) type, value.toString().trim());
            if (filterFuntion != null) {
                if (filterFuntion.equalsIgnoreCase("equal")) {
                    fieldFilterMatchMode = FilterMatchMode.EXACT;
                } else if (filterFuntion.equalsIgnoreCase("notEqual")) {
                    fieldFilterMatchMode = FilterMatchMode.NOT_EQUAL;
                } else {
                    fieldFilterMatchMode = FilterMatchMode.fromUiParam(filterFuntion);
                }
            }
            if (fieldFilterMatchMode == null) {
                fieldFilterMatchMode = FilterMatchMode.EXACT;
            }
            switch (fieldFilterMatchMode) {
                case LESS_THAN:
                    return builder.lessThan(join.get(key), (Comparable) val);
                case LESS_THAN_EQUALS:
                    return builder.lessThanOrEqualTo(join.get(key), (Comparable) val);
                case GREATER_THAN:
                    return builder.greaterThan(join.get(key), (Comparable) val);
                case NOT_EQUAL:
                    return builder.notEqual(join.get(key), (Comparable) val);
                case GREATER_THAN_EQUALS:
                    return builder.greaterThanOrEqualTo(join.get(key), (Comparable) val);
                default:
                    return builder.equal(join.get(key), ReflexionEntity.instanceConsString((Class) type, value.toString().trim()));
            }
        } else {
            return builder.equal(join.get(key), value);
        }
    }

    *//**
     * @param predicates
     * @param crit
     *//*
    @SuppressWarnings("rawtypes")
    protected void addWhere(List<Predicate> predicates, CriteriaQuery crit) {
        if (Utils.isNotEmpty(predicates)) {
            Predicate[] result = new Predicate[predicates.size()];
            this.predicates = predicates.toArray(result);
            crit.where(predicates.toArray(result));
        }
    }*/

    /**
     * @param rowKey
     * @return
     */
    @Override
    public T getRowData(String rowKey) {
        /*T ob = null;
        try {
            if (NumberUtils.isDigits(rowKey)) {
                ob = (T) manager.find(entity, Long.parseLong(rowKey));
            } else {
                ob = (T) manager.find(entity, rowKey);
            }
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return ob;*/
        return null;
    }

    /**
     * @param rowIndex
     */
    @Override
    public void setRowIndex(int rowIndex) {
        try {
            if (rowIndex == -1 || getPageSize() == 0) {
                super.setRowIndex(-1);
            } else {
                super.setRowIndex(rowIndex % getPageSize());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param crit
     * @param first
     * @param pageSize
     * @return
     */
    /*@SuppressWarnings("rawtypes")
    public TypedQuery criteriaPageSetup(CriteriaQuery crit, int first, int pageSize) {
        try {
            TypedQuery typedQuery = this.manager.createQuery(crit);
            typedQuery.setFirstResult(first);
            typedQuery.setMaxResults(pageSize);
            typedQuery.setHint("org.hibernate.readOnly", true);
            typedQuery.setHint("org.hibernate.cacheable", true);

            return typedQuery;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return null;
    }

    *//**
     * @param crit
     * @param sorts
     *//*
    @SuppressWarnings("rawtypes")
    public void criteriaSortSetup(CriteriaQuery crit, Map<String, SortMeta> sorts) {
        try {
            if (sorts != null && !sorts.isEmpty()) {
                List<Order> orders = new ArrayList<>(getSorteds().size());
                for (Map.Entry<String, SortMeta> entry : sorts.entrySet()) {
                    if (entry.getValue().getOrder().equals(SortOrder.ASCENDING)) {
                        orders.add(builder.asc(this.getExpression(root, entry.getKey(), JoinType.LEFT)));
                    } else if (entry.getValue().getOrder().equals(SortOrder.DESCENDING)) {
                        orders.add(builder.desc(this.getExpression(root, entry.getKey(), JoinType.LEFT)));
                    }
                }
                allOrders = orders;
                crit.orderBy(orders);
            } else {
                if (!getSorteds().isEmpty()) {
                    List<Order> orders = new ArrayList<>(getSorteds().size());
                    for (Map.Entry<String, String> entry : getSorteds().entrySet()) {
                        if (entry.getValue().toUpperCase().startsWith("ASC")) {
                            orders.add(builder.asc(this.getExpression(root, entry.getKey(), JoinType.LEFT)));
                        } else {
                            orders.add(builder.desc(this.getExpression(root, entry.getKey(), JoinType.LEFT)));
                        }
                    }
                    allOrders = orders;
                    crit.orderBy(orders);
                } else {
                    Order name = (defaultSortOrder.equalsIgnoreCase("ASC")) ? builder.asc(root.get(defaultSorted))
                            : builder.desc(root.get(defaultSorted));
                    allOrders = new ArrayList<>();
                    allOrders.add(name);
                    crit.orderBy(name);
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "" + sorts, e);
        }
    }*/
//<editor-fold defaultstate="collapsed" desc="PEDICATES">

    /**
     * @param crit
     * @param key
     * @param joinType
     * @return
     */
    /*@SuppressWarnings("rawtypes")
    protected Expression getExpression(Root crit, String key, JoinType joinType) {
        if (key.contains(".") && !key.contains("PK")) {
            Join join = null;
            String[] split = key.split("\\.");
            int index = 0;
            for (String sp : split) {
                if (index == 0) {
                    join = crit.join(sp, joinType);
                } else if (index < (split.length - 1)) {
                    join = join.join(sp, joinType);
                } else {
                    return join.get(sp);
                }
                index++;
            }
        } else {
            return crit.get(key);
        }
        return null;
    }

    *//**
     * @param from
     * @param field2
     * @param orList
     * @return
     *//*
    @SuppressWarnings({"unchecked", "rawtypes"})
    public Predicate getOrPredicate(From from, List<String> field2, List orList) {
        if (orList != null) {
            Predicate[] p = new Predicate[orList.size()];
            int index = 0;
            for (Object or : orList) {
                if (or instanceof String) {
                    Predicate[] pf = new Predicate[field2.size()];
                    int indexf = 0;
                    for (String field : field2) {
                        pf[indexf] = this.builder.like(builder.upper(from.get(field)), "%".concat(or.toString().toUpperCase()).concat("%"));
                        indexf++;
                    }
                    p[index] = this.builder.or(pf);
                } else {
                    Predicate[] pf = new Predicate[field2.size()];
                    int indexf = 0;
                    for (String field : field2) {
                        pf[indexf] = this.builder.equal(from.get(field), or);
                        indexf++;
                    }
                    p[index] = this.builder.or(pf);
                }
                index++;
            }
            return this.builder.or(p);
        }
        return null;
    }*/

//</editor-fold>
//<editor-fold defaultstate="collapsed" desc="Getter and Setter">

    /**
     * @return
     */
    public boolean isDistinct() {
        return distinct;
    }

    /**
     * @param distinct
     */
    public void setDistinct(boolean distinct) {
        this.distinct = distinct/* && hasJoinFetch()*/;
    }

    /**
     * @return
     */
    @SuppressWarnings("unchecked")
    public Class<T> getEntity() {
        return entity;
    }

    /**
     * @return
     */
    public String getDefaultSorted() {
        return defaultSorted;
    }

    /**
     * @param defaultSorted
     */
    public void setDefaultSorted(String defaultSorted) {
        this.defaultSorted = defaultSorted;
    }

    /**
     * @return
     */
    public String getDefaultSortOrder() {
        return defaultSortOrder;
    }

    /**
     * @param defaultSortOrder
     */
    public void setDefaultSortOrder(String defaultSortOrder) {
        this.defaultSortOrder = defaultSortOrder;
    }

    /**
     * Aqui puede agregar los filtro ejemplos de filtros sobre las propiedades
     * de la entidad:
     *
     * <ul>
     * <li>Normal: getFilterss().put("orden", 1)</li>
     * <li>Objeto: getFilterss().put("modulo", new Modulo(1L))</li>
     * <li>Join: getFilterss().put("modulo.orden", 1)</li>
     * <li>In list: getFilterss().put("modulo.orden", Arrays.asList(1,2,3))</li>
     * <li>In list: getFilterss().put("campo1:or:campo2",
     * Arrays.asList(1,2,3))</li>
     * <li>In list: getFilterss().put("modulo", Arrays.asList(new Modulo(1L),new
     * Modulo(2L)))</li>
     * </ul>
     * Ejemplo con equal, notEqual Between
     * <ul>
     * <li>NotEqual: getFilterss().put("funcionario:notEqual", null);</li>
     * <li>Equal: getFilterss().put("funcionario:equal", null);</li>
     * <li>Between: lazyModel.getFilterss().put("fechaConstatacion",
     * Arrays.asList(getFechaDesde(), getFechaHasta()));</li>
     * </ul>
     *
     * @return Mapa de parametro.
     */
    public Map<String, Object> getFilterss() {
        if (filterss == null) {
            filterss = new HashMap<>();
        }
        return filterss;
    }

    /**
     * Valor de los filtros ingresados <code>filterss</code>
     *
     * @param filterss El key es el nombre de la propiedad y el value el valor
     *                 del campo
     *                 <p>
     *                 Ver especificaciones {@link LazyModel#getFilterss()}
     *                 </p>
     */
    public void setFilterss(Map<String, Object> filterss) {
        this.filterss = filterss;
    }

    /**
     * @return
     */
    public Map<String, String> getSorteds() {
        if (Sorteds == null) {
            Sorteds = new LinkedHashMap<>();
        }
        return Sorteds;
    }

    /**
     * @param Sorteds
     */
    public void setSorteds(Map<String, String> Sorteds) {
        this.Sorteds = Sorteds;
    }

//</editor-fold>

    /**
     * @return
     */
    @Override
    public int getRowCount() {
        return rowCount;
    }

    /**
     * @param actual
     * @return
     */
    public Date getFechaHasta(Date actual) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(actual);
        cal.add(Calendar.DAY_OF_MONTH, 1);
        cal.add(Calendar.SECOND, -1);
        return cal.getTime();
    }

    /**
     * Aqui puede agregar los filtro ejemplos de filtros sobre las propiedades
     * de la entidad:
     *
     * <ul>
     * <li>Normal: getFilterss().put("orden", 1)</li>
     * <li>Objeto: getFilterss().put("modulo", new Modulo(1L))</li>
     * <li>Join: getFilterss().put("modulo.orden", 1)</li>
     * <li>In list: getFilterss().put("modulo.orden", Arrays.asList(1,2,3))</li>
     * <li>In list: getFilterss().put("modulo", Arrays.asList(new Modulo(1L),new
     * <li>In list: getFilterss().put("modulo:notEqual", Arrays.asList(new
     * Modulo(1L),new Modulo(2L)))</li>
     * </ul>
     * Ejemplo con equal, notEqual Between
     * <ul>
     * <li>NotEqual: getFilterss().put("funcionario:notEqual", null);</li>
     * <li>Equal: getFilterss().put("funcionario:equal", null);</li>
     * <li>Between: lazyModel.getFilterss().put("fechaConstatacion",
     * Arrays.asList(getFechaDesde(), getFechaHasta()));</li>
     * </ul>
     *
     * @param field
     * @param b
     */
    public void addFilter(String field, Object b) {
        getFilterss().put(field, b);
    }

    /**
     * @param field
     * @param b
     */
    public void addSorted(String field, String b) {
        getSorteds().put(field, b);
    }

    public List getAllData() {
       /* try {
            CriteriaQuery<Object> query = builder.createQuery(entity);
            //CREAMOS EL ROOT ENTITY
            root = query.from(entity);
            // SELECT DE LA ENTITY
            query.select(root);
            List<Predicate> predicates = this.criteriaFilterSetup(query, filtersExport);
            if (predicates != null) {
                Predicate[] result = new Predicate[predicates.size()];
                query.where(predicates.toArray(result));
            }
            if (allOrders != null) {
                query.orderBy(allOrders);
            }
            query.distinct(distinct);
            TypedQuery typedQuery = this.manager.createQuery(query);
            List results = typedQuery.getResultList();
            return results;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }*/
        return null;
    }

//    public PaginatedResult getAllData(int pageSize, int first) {
//        try {
//            CriteriaQuery<Long> countQuery = builder.createQuery(Long.class);
//            root = countQuery.from(entity);
//            countQuery.select(builder.count(root));
//            // System.out.println("Filtros de exportacion: " + filtersExport);
//            List<Predicate> predicates = this.criteriaFilterSetup(countQuery, filtersExport);
//            if (predicates != null) {
//                Predicate[] result = new Predicate[predicates.size()];
//                countQuery.where(predicates.toArray(result));
//            }
//
//            Long totalRecords = manager.createQuery(countQuery).getSingleResult();
//
//            if (totalRecords == 0) {
//                return new PaginatedResult(Collections.emptyList(), 0, 0, 0, pageSize, 0);
//            }
//
//            boolean needsPagination = totalRecords > pageSize;
//
//            CriteriaQuery<Object> query = builder.createQuery(entity);
//            root = query.from(entity);
//            query.select(root);
//
//            predicates = this.criteriaFilterSetup(query, filtersExport);
//            if (predicates != null) {
//                Predicate[] result = new Predicate[predicates.size()];
//                query.where(predicates.toArray(result));
//            }
//
//            if (allOrders != null) {
//                query.orderBy(allOrders);
//            }
//            boolean distinct = checkIfNeedsDistinct(filtersExport, null);
//            query.distinct(distinct);
//
//            TypedQuery<Object> typedQuery = this.manager.createQuery(query);
//
//            if (needsPagination) {
//                typedQuery.setFirstResult(first)
//                        .setMaxResults(pageSize);
//            }
//
//            List<Object> results;
//            try (Stream<Object> stream = typedQuery.getResultStream()) {
//                results = stream.collect(Collectors.toList());
//            }
//
//            int totalPages = (int) Math.ceil((double) totalRecords / pageSize);
//            int currentPage = (first / pageSize) + 1;
//
//            return new PaginatedResult(results, totalRecords.intValue(), currentPage, totalPages, pageSize, first);
//
//        } catch (Exception e) {
//            LOG.log(Level.SEVERE, "Error fetching paginated data", e);
//            return new PaginatedResult(Collections.emptyList(), 0, 0, 0, pageSize, 0);
//        }
//    }
//
//    public PaginatedResult getNextPage(int currentPage, int pageSize) {
//        try {
//            CriteriaQuery<Long> countQuery = builder.createQuery(Long.class);
//            root = countQuery.from(entity);
//            countQuery.select(builder.count(root));
//
//            List<Predicate> predicates = this.criteriaFilterSetup(countQuery, filtersExport);
//            if (predicates != null) {
//                Predicate[] result = new Predicate[predicates.size()];
//                countQuery.where(predicates.toArray(result));
//            }
//
//            Long totalRecords = manager.createQuery(countQuery).getSingleResult();
//            int totalPages = (int) Math.ceil((double) totalRecords / pageSize);
//
//            if (currentPage >= totalPages) {
//                LOG.info("Ya estás en la última página");
//                return new PaginatedResult(Collections.emptyList(), totalRecords.intValue(), currentPage, totalPages, pageSize, 0);
//            }
//
//            int nextPageOffset = currentPage * pageSize;
//
//
//            CriteriaQuery<Object> query = builder.createQuery(entity);
//            root = query.from(entity);
//            query.select(root);
//
//            predicates = this.criteriaFilterSetup(query, filtersExport);
//            if (predicates != null) {
//                Predicate[] result = new Predicate[predicates.size()];
//                query.where(predicates.toArray(result));
//            }
//
//            if (allOrders != null) {
//                query.orderBy(allOrders);
//            }
//            boolean distinct = checkIfNeedsDistinct(filtersExport, null);
//            query.distinct(distinct);
//            System.out.println("First: " + nextPageOffset + " PageSize: " + pageSize);
//            TypedQuery<Object> typedQuery = this.manager.createQuery(query)
//                    .setFirstResult(nextPageOffset)
//                    .setMaxResults(pageSize);
//
//            List<Object> results;
//            try (Stream<Object> stream = typedQuery.getResultStream()) {
//                results = stream.collect(Collectors.toList());
//            }
//
//            return new PaginatedResult(
//                    results,
//                    totalRecords.intValue(),
//                    currentPage + 1,
//                    totalPages,
//                    pageSize,
//                    nextPageOffset
//            );
//
//        } catch (Exception e) {
//            LOG.log(Level.SEVERE, "Error al obtener la siguiente página", e);
//            return new PaginatedResult(Collections.emptyList(), 0, currentPage, 0, pageSize, 0);
//        }
//    }

    /*public void exportData(String fileName) {
        try {
            generarFormatoRest(fileName, null);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al descargar formato de archivo:: " + fileName, e);
        }
    }

    private void generarFormatoRest(String fileName, List data) {
        int PAGE_SIZE = 500;
        try {
            PaginatedResult result;
            if (data == null) {
                result = getAllData(PAGE_SIZE, 0);
            } else {
                result = new PaginatedResult(data, data.size(), 1, 1, PAGE_SIZE, 0);
            }

            FacesContext context = FacesContext.getCurrentInstance();
            ExternalContext externalContext = context.getExternalContext();

            int totalRecords = result.getTotalRecords();
            int processedRecords = 0;

            File f = File.createTempFile(fileName, ".xlsx");
            f.createNewFile();
            SXSSFWorkbook workbook = new SXSSFWorkbook(1000);
            workbook.setCompressTempFiles(true);

            SXSSFSheet sheet = workbook.createSheet(fileName);
            sheet.setAutobreaks(true);
            sheet.setFitToPage(true);
            SXSSFRow header = sheet.createRow(0);
            // Create header
            int index = 0;
            Map<Integer, ValueExpression> model = new LinkedHashMap<>();
            String var = table.getVar();
            // se crea la cabecera
            for (UIColumn column : columns) {
                if (column.isExportable()) {
                    CellType type = CellType.STRING;
                    if (column.getCellEditor() != null) {
                        CellEditor editor = column.getCellEditor();
                        UIComponent output = editor.getFacet("output");
                        ValueExpression ve = output.getValueExpression("value");
                        if (ve != null) {
                            model.put(index, ve);
                            String es = getKeyField(ve, var);
                            Class typec = (Class) ReflexionEntity.getTypeObject(this.entity, es);
                            if (typec != null && (typec.equals(BigDecimal.class) || typec.equals(Double.class))) {
                                type = CellType.NUMERIC;
                            }
                        }
                    } else {
                        for (UIComponent child : column.getChildren()) {
                            if (child instanceof ValueHolder && (child instanceof Tooltip) == false) {
                                ValueExpression valueExpression = child.getValueExpression("value");
                                if (valueExpression != null) {
                                    model.put(index, valueExpression);
                                    String es = getKeyField(valueExpression, var);
                                    Class typec = (Class) ReflexionEntity.getTypeObject(this.entity, es);
                                    if (typec != null && (typec.equals(BigDecimal.class) || typec.equals(Double.class))) {
                                        type = CellType.NUMERIC;
                                    }
                                }
                            }
                        }
                    }

                    for (UIComponent child : column.getChildren()) {
                        if (child instanceof ValueHolder && (child instanceof Tooltip) == false) {

                            ValueExpression valueExpression = child.getValueExpression("value");
                            if (valueExpression != null) {
                                model.put(index, valueExpression);
                                String es = getKeyField(valueExpression, var);
                                Class typec = (Class) ReflexionEntity.getTypeObject(this.entity, es);
                                if (typec != null && (typec.equals(BigDecimal.class) || typec.equals(Double.class))) {
                                    type = CellType.NUMERIC;
                                }
                            }
                        }
                    }
                    addCellHeader(header, column.getHeaderText(), index, type, null);
                    index++;
                }
            }
            sheet.setAutoFilter(new CellRangeAddress(0, 0, 0, (header.getLastCellNum() - 1)));


            // Inicio de exportacion
            int count = 1;
            PrimeFaces.current().executeScript("PF('exportProgress').setValue(0); PF('exportProgressStatus').show();");

            try (FileOutputStream fileOut = new FileOutputStream(f)) {
                if (result.totalRecords > 0) {

                    System.out.println("Mostrando página " + result.getCurrentPage() +
                            " de " + result.getTotalPages() + " (Total registros: " + result.getTotalRecords()
                            + "), Inicia en el registro: " + result.getNextPageOffset());

                    count = copyDataSetworkbook(result.getData(), sheet, model, count, var);
                    int progress = (int) ((processedRecords * 100.0) / totalRecords);
                    PrimeFaces.current().executeScript("PF('exportProgress').setValue(" + progress + ");");
                    while (result.hasNextPage()) {
                        result = getNextPage(result.currentPage, result.pageSize);

                        processedRecords += result.getNextPageOffset();

                        progress = (int) ((processedRecords * 100.0) / totalRecords);
                        PrimeFaces.current().executeScript("PF('exportProgress').setValue(" + progress + ");");

                        System.out.println("Mostrando página " + result.getCurrentPage() +
                                " de " + result.getTotalPages() + " (Total registros: " + result.getTotalRecords()
                                + "), Inicia en el registro: " + result.getNextPageOffset());
                        count = copyDataSetworkbook(result.getData(), sheet, model, count, var);
                        if (count % 1000 == 0) {
                            workbook.write(fileOut);
                            sheet.flushRows();
                        }

                    }
                    workbook.write(fileOut);
                    System.out.println("Fin de exportacion: " + count);
                    PrimeFaces.current().executeScript("PF('exportProgressStatus').hide();");
                }
                workbook.dispose();
            }

            byte[] bytes = Files.readAllBytes(f.toPath());
            String contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

            externalContext.responseReset();
            externalContext.setResponseContentType(contentType);
            externalContext.setResponseHeader("Content-Disposition", "attachment; filename=\"" + fileName + (Utils.dateFormatPattern("yyyyMMddHHmmss", new Date())) + ".xlsx\"");
            externalContext.setResponseContentLength(bytes.length);

            try (OutputStream outputStream = externalContext.getResponseOutputStream()) {
                outputStream.write(bytes);
                outputStream.flush();
            }
            context.responseComplete();

            if (f.exists()) {
                System.out.println("Archivo generado: " + f.getAbsolutePath());
                //f.delete();
            }

        } catch (IOException c) {
            PrimeFaces.current().executeScript("PF('exportProgressStatus').hide();");
            LOG.log(Level.SEVERE, "Error al descargar formato de archivo", c);
        } catch (Exception c) {
            PrimeFaces.current().executeScript("PF('exportProgressStatus').hide();");
            LOG.log(Level.SEVERE, "Error al descargar formato de archivo", c);
        }
    }

    private int copyDataSetworkbook(List data, SXSSFSheet sheet, Map<Integer, ValueExpression> model, int count, String var) {
        if (Utils.isNotEmpty(data)) {
            try {
                Map<Integer, ColumnMetadata> columnsMetadata = new HashMap<>();
                for (Object rowData : data) {
                    SXSSFRow row = sheet.createRow(count);
                    for (Map.Entry<Integer, ValueExpression> entry : model.entrySet()) {
                        Object value = null;
                        SXSSFCell cellRow = row.createCell(entry.getKey());
                        CellType cellType = CellType.STRING;
                        String es = getKeyField(entry.getValue(), var);
                        try {
                            if (columnsMetadata.containsKey(entry.getKey())) {
                                ColumnMetadata metadata = columnsMetadata.get(entry.getKey());
                                cellType = metadata.cellType;
                            } else {
                                Class typec = (Class) ReflexionEntity.getTypeObject(this.entity, es);
                                if (typec.equals(BigDecimal.class) || typec.equals(Double.class)) {
                                    cellType = CellType.NUMERIC;
                                }
                                ColumnMetadata columnMetadata = new ColumnMetadata();
                                columnMetadata.cellType = cellType;
                                columnMetadata.type = typec;
                                columnsMetadata.put(entry.getKey(), columnMetadata);
                            }
                            cellRow.setCellType(cellType);
                            try {
                                value = ReflexionEntity.getValueObject(rowData, es, true);
                            } catch (Exception e) {

                            }
                        } catch (Exception e) {
                            //System.out.println("Error al obtener el valor de la columna " + entry.getKey() + " en la fila " + count + "cellRow " + es);
                            e.printStackTrace();
                        }
                        try {
                            if (value != null) {
                                if (value instanceof BigDecimal) {
                                    BigDecimal v = (BigDecimal) value;
                                    cellRow.setCellValue(v.doubleValue());
                                } else if (value instanceof Date) {
                                    cellRow.setCellValue((Date) value);
                                } else if (value instanceof Boolean) {
                                    cellRow.setCellValue((Boolean) value);
                                } else {
                                    cellRow.setCellValue(value.toString());
                                }
                            } else {
                                if (cellType.equals(CellType.NUMERIC)) {
                                    cellRow.setCellValue(Double.valueOf(0.00));
                                } else {
                                    cellRow.setCellValue("");
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    count++;
                }
            } catch (Exception e) {
                System.out.println("Error al copiar datos a la hoja de excel" + e.getMessage());
            }
            return count;
        }
        return count;
    }

    private static class ColumnMetadata {
        String fieldKey;
        Class type;
        CellType cellType;
    }

    private String getKeyField(ValueExpression valueExpression, String var) {
        try {
            String es = valueExpression.getExpressionString();
            es = es.replace("#{", "").replace("}", "");
            es = es.replace(var + ".", "");
            if (es.contains("(") && es.contains(")")) {
                es = es.substring(es.indexOf("(") + 1, es.indexOf(")"));
            }
            return es;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "getKeyField", e);
        }
        return null;
    }

    private void addCellHeader(SXSSFRow header, String nameHeader, int index, CellType type, String messageComment) {
        try {
            SXSSFCell cellHeader = header.createCell(index, type);
            cellHeader.setCellValue(nameHeader);
            if (messageComment != null) {
                CreationHelper factory = cellHeader.getSheet().getWorkbook().getCreationHelper();
                ClientAnchor anchor = factory.createClientAnchor();
                anchor.setCol1(cellHeader.getColumnIndex());
                anchor.setCol2(cellHeader.getColumnIndex() + 1);
                anchor.setRow1(cellHeader.getRowIndex());
                anchor.setRow2(cellHeader.getRowIndex() + 1);
                anchor.setDx1(100);
                anchor.setDx2(100);
                anchor.setDy1(100);
                anchor.setDy2(100);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al descargar formato de archivo", e);
        }
    }

    *//**
     * Verifica si existen joins fetch en la consulta que puedan causar duplicados
     * y por lo tanto requieran el uso de distinct
     *
     * @return true si hay joins que requieran distinct, false en caso contrario
     *//*
    private boolean hasJoinFetch() {
        if (root == null) {
            return false;
        }

        // Obtener todos los joins de la raíz
        Set<Join<?, ?>> joins = new HashSet<>();
        collectJoins(root, joins);

        // Si hay joins y alguno es de tipo collection, necesitamos distinct
        return !joins.isEmpty() && joins.stream()
                .anyMatch(join -> isCollectionJoin(join));
    }

    @SuppressWarnings("rawtypes")
    private void collectJoins(From<?, ?> from, Set<Join<?, ?>> joins) {
        // Agregar todos los joins directos
        joins.addAll(from.getJoins());

        // Recursivamente buscar joins en los joins existentes
        for (Join<?, ?> join : from.getJoins()) {
            collectJoins(join, joins);
        }
    }

    private boolean isCollectionJoin(Join<?, ?> join) {
        if (join == null || join.getAttribute() == null) {
            return false;
        }

        Attribute<?, ?> attribute = join.getAttribute();

        // Verificar si el atributo es una colección
        if (attribute.isCollection()) {
            return true;
        }

        // Verificar el tipo de relación si es un atributo de tipo PluralAttribute
        if (attribute instanceof PluralAttribute) {
            PluralAttribute<?, ?, ?> pluralAttribute = (PluralAttribute<?, ?, ?>) attribute;
            return pluralAttribute.getCollectionType() == PluralAttribute.CollectionType.LIST ||
                    pluralAttribute.getCollectionType() == PluralAttribute.CollectionType.SET ||
                    pluralAttribute.getCollectionType() == PluralAttribute.CollectionType.COLLECTION;
        }

        // Verificar anotaciones JPA en el campo correspondiente
        try {
            Class<?> declaringType = attribute.getDeclaringType().getJavaType();
            Field field = declaringType.getDeclaredField(attribute.getName());

            return field.isAnnotationPresent(OneToMany.class) ||
                    field.isAnnotationPresent(ManyToMany.class);
        } catch (NoSuchFieldException e) {
            // Si no podemos verificar las anotaciones, asumimos que no es una colección
            return false;
        }
    }

    public boolean needsDistinct(String joinPath) {
        if (root == null || joinPath == null || joinPath.isEmpty()) {
            return false;
        }

        String[] pathParts = joinPath.split("\\.");
        From<?, ?> current = root;

        // Recorrer el path del join
        for (String part : pathParts) {
            Set<? extends Join<?, ?>> joins = current.getJoins();
            Optional<Join<?, ?>> matchingJoin = (Optional<Join<?, ?>>) joins.stream()
                    .filter(j -> j.getAttribute().getName().equals(part))
                    .findFirst();

            if (matchingJoin.isPresent()) {
                Join<?, ?> join = matchingJoin.get();
                if (isCollectionJoin(join)) {
                    return true;
                }
                current = join;
            } else {
                break;
            }
        }

        return false;
    }

    private boolean checkIfNeedsDistinct(Map<String, FilterMeta> filters, Map<String, SortMeta> sortMeta) {
        // Verificar joins en filtros
        if (filters != null) {
            for (String filterPath : filters.keySet()) {
                if (needsDistinct(filterPath)) {
                    return true;
                }
            }
        }

        // Verificar joins en ordenamiento
        if (sortMeta != null) {
            for (String sortPath : sortMeta.keySet()) {
                if (needsDistinct(sortPath)) {
                    return true;
                }
            }
        }

        return false;
    }*/

    private class PaginatedResult {
        private final List<?> data;
        private final int totalRecords;
        private final int currentPage;
        private final int totalPages;
        private final int pageSize;
        private final int nextPageOffset;

        public PaginatedResult(List<?> data, int totalRecords, int currentPage, int totalPages, int pageSize, int nextPageOffset) {
            this.data = data;
            this.totalRecords = totalRecords;
            this.currentPage = currentPage;
            this.totalPages = totalPages;
            this.pageSize = pageSize;
            this.nextPageOffset = nextPageOffset;
        }

        public List<?> getData() {
            return data;
        }

        public int getTotalRecords() {
            return totalRecords;
        }

        public int getCurrentPage() {
            return currentPage;
        }

        public int getTotalPages() {
            return totalPages;
        }

        public boolean hasNextPage() {
            return currentPage < totalPages;
        }

        public boolean hasPreviousPage() {
            return currentPage > 1;
        }

        public int getPageSize() {
            return pageSize;
        }

        public int getNextPageOffset() {
            return nextPageOffset;
        }
    }


}
