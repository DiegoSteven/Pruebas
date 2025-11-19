/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.lazy;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.origami.app.config.SisVars;
import com.origami.common.models.commons.Busqueda;
import com.origami.common.util.ReflexionEntity;
import migrarprops.JsonUtil;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.SortOrder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author gutya
 * @param <T>
 */
public class LazyModelWS<T extends Object> extends LazyDataModel<T> {

    private Logger LOG = Logger.getLogger(LazyModelWS.class.getName());
    private Class entitiArray;
    private final RestTemplate restTemplate;
    private final String url;
    private List<T> result;
    private Busqueda busqueda;
    private HttpHeaders headers;
    private Function<T, Object> loadFunction;

    public LazyModelWS(Class entitiArray, Busqueda busqueda, String token, String user) {
        this.restTemplate = new RestTemplate();
        this.busqueda = busqueda;
        this.entitiArray = entitiArray;
        this.url = SisVars.wsInterna.concat("busquedas/findBy/page");
        try {
            initVariable(token, user);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
    }

    public LazyModelWS(Class entitiArray, Busqueda busqueda, String token, String user, String moduleUrl) {
        this.restTemplate = new RestTemplate();
        this.busqueda = busqueda;
        this.entitiArray = entitiArray;
        this.url = moduleUrl.concat("busquedas/findBy/page");
        try {
            initVariable(token, user);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
    }

    private void initVariable(String token, String user) {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        objectMapper.setTimeZone(TimeZone.getDefault());
        objectMapper.disable(DeserializationFeature.READ_DATE_TIMESTAMPS_AS_NANOSECONDS);
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNRESOLVED_OBJECT_IDS, false);
        objectMapper.configure(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE, false);
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addDeserializer(Date.class, new JsonDeserializer() {
            @Override
            public Object deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
                try {
                    return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(p.getText());
                } catch (IOException | ParseException e) {
                    try {
                        return new SimpleDateFormat("yyyy-MM-dd").parse(p.getText());
                    } catch (ParseException ex) {
                        LOG.log(Level.SEVERE, null, ex);
                    }
                } catch (Exception e) {
                    return null;
                }
                return null;
            }
        });
        objectMapper.registerModule(simpleModule);
        this.restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(objectMapper));
        headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token); //accessToken can be the secret key you generate.
        headers.set("user", user);
    }

    @Override
    public int count(Map<String, FilterMeta> filterBy) {
        return 0;
    }

    @Override
    public List<T> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
        result = null;
        try {
            if (entitiArray == null) {
                System.out.println("Debe pasar la a parsear.");
            }
            this.busqueda.setFirst(this.getCurrentPage(first));
            this.busqueda.setFirst(first);
            this.busqueda.setPageSize(pageSize);
            URI uri = new URI(url);
            this.processFilter(filterBy);
            this.processOrder(sortBy);
            String jsData = new JsonUtil().toJson(this.busqueda);
            System.out.println("load " + uri + " JsData  " + jsData);
            HttpEntity<Object> entity = new HttpEntity<>(this.busqueda, headers);
            try {
                ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, entitiArray);
                if (response.hasBody()) {
                    List<String> listSize = response.getHeaders().get("rootSize");
                    if (listSize != null) {
                        this.setRowCount(Integer.valueOf(listSize.get(0)));
                    }
                    result = (List<T>) Arrays.asList(response.getBody());
                    if (result != null) {
                        if (loadFunction != null) {
                            for (T t : result) {
                                loadFunction.apply(t);
                            }
                        }
                    }
                }
                for (Map.Entry<String, FilterMeta> entry : filterBy.entrySet()) {
                    if (this.busqueda.getFilters() != null) {
                        this.busqueda.getFilters().remove(entry.getKey());
                    }
                }
                for (Map.Entry<String, SortMeta> entry : sortBy.entrySet()) {
                    if (this.busqueda.getOrders() != null) {
                        this.busqueda.getOrders().remove(entry.getKey());
                    }
                }
            } catch (RestClientException rc) {
                LOG.log(Level.SEVERE, "RestClientException {0}", rc.getMessage() + " Url: " + url);
            } catch (NumberFormatException nf) {
                LOG.log(Level.SEVERE, "Convertir page size {0}", nf.getMessage());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
        return result;
    }

    @Override
    public T getRowData(String rowKey) {
        T ob = null;
        Object x = null;
        try {
            if (rowKey != null && rowKey.trim().length() > 0) {
                if (result != null) {
                    ob = result.stream().filter((dt) -> {
                        T campo = ReflexionEntity.getCampo(dt, "id");
                        return rowKey.equalsIgnoreCase(campo.toString());
                    }).findFirst().get();
                    if (ob != null) {
                        return ob;
                    }
                }
                if (ob == null) {
                    ResponseEntity response = restTemplate.postForEntity(url, Busqueda.builder(busqueda.getEntity()).where("id", rowKey).unicoResultado(Boolean.TRUE).build(), entitiArray);
                    if (response.hasBody()) {
                        ob = (T) response.getBody();
                    }
                }
            }
        } catch (RestClientException e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return ob;
    }

    @Override
    public String getRowKey(Object enttiClass) {
        if (enttiClass != null) {
            T campo = (T) ReflexionEntity.getCampo(enttiClass, "id");
            return campo + "";
        }
        return "";
    }

    protected void processFilter(Map<String, FilterMeta> filters) {
        for (FilterMeta meta : filters.values()) {
            String filterField = meta.getField();
            Object filterValue = meta.getFilterValue();
            if (filterValue != null) {
                System.out.println("Field: " + filterField + " Value " + filterValue);
                Busqueda.WhereCondition where = null;
                if (filterValue instanceof Collection) {
                    where = new Busqueda.WhereCondition(meta.getMatchMode().operator(), (List<Object>) filterValue);
                } else {
                    if (filterValue instanceof String) {
                        where = new Busqueda.WhereCondition(meta.getMatchMode().operator(), Arrays.asList(((String) filterValue).toUpperCase()));
                    } else {
                        where = new Busqueda.WhereCondition(meta.getMatchMode().operator(), Arrays.asList(filterValue));
                    }
                }
                this.addFilter(filterField, where);
            }
        }
    }

    protected void processOrder(Map<String, SortMeta> sortBy) {
        if (sortBy != null) {
            for (Map.Entry<String, SortMeta> entry : sortBy.entrySet()) {
                //if (entry.getValue().isActive()) {
                    if (entry.getValue().getOrder().equals(SortOrder.ASCENDING)) {
                        this.busqueda.addSort(entry.getKey(), "DESC");
                    } else {
                        this.busqueda.addSort(entry.getKey(), "ASC");
                    }
               // }
            }
        }
    }

    private Integer getCurrentPage(int first) {
        if (first == 0) {
            return 0;
        }
        return (first / this.getPageSize());
    }

    public Class getEntitiArray() {
        return entitiArray;
    }

    public void setEntitiArray(Class entitiArray) {
        this.entitiArray = entitiArray;
    }

    public List<T> getResult() {
        return result;
    }

    public void setResult(List<T> result) {
        this.result = result;
    }

    /**
     *
     * @param nameField Campo a agregar en el filtro ejemplo persona.nombre
     * @param value Puede recibir el valor o un la clase
     * @{Busqueda.WhereCondition}
     */
    public void addFilter(String nameField, Object value) {
        if (value instanceof Busqueda.WhereCondition) {
            this.busqueda.addFilter(nameField, (Busqueda.WhereCondition) value);
        } else {
            Busqueda.WhereCondition where = null;
            if (value instanceof Collection) {
                where = new Busqueda.WhereCondition((List<Object>) value);
            } else {
                if (value instanceof String) {
                    where = new Busqueda.WhereCondition(Arrays.asList(((String) value).toUpperCase()));
                } else {
                    where = new Busqueda.WhereCondition(Arrays.asList(value));
                }
            }
            this.busqueda.addFilter(nameField, where);
        }
    }

    /**
     *
     * @param nameField Campo a ordenar ejemplo persona.nombre
     * @param order Valores 'ASC' o 'DESC'
     */
    public void addOrder(String nameField, String order) {
        this.busqueda.addSort(nameField, order);
    }

    public void setLoadFunction(Function<T, Object> loadFunction) {
        this.loadFunction = loadFunction;
    }

    public boolean filterCuston(Object value, Object filter, Locale locale) {
        System.out.println("value " + value + " filter " + " locale " + locale);
        String filterText = (filter == null) ? null : filter.toString().trim();
        if (filterText == null || filterText.equals("")) {
            return true;
        }

        if (value == null) {
            return false;
        }

        return value != null;
    }

    public List getAllData() {
        try {
            this.busqueda.setFirst(0);
            this.busqueda.setPageSize(10000000);
            URI uri = new URI(url);
            String jsData = new JsonUtil().toJson(this.busqueda);
            System.out.println("load " + uri + " JsData  " + jsData);
            HttpEntity<Object> entity = new HttpEntity<>(this.busqueda, headers);
            try {
                ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, entitiArray);
                if (response.hasBody()) {
                    List result1 = (List) Arrays.asList(response.getBody());
                    if (result1 != null) {
                        if (loadFunction != null) {
                            try {
                                for (Object t : result1) {
                                    loadFunction.apply((T) t);
                                }
                            } catch (Exception e) {
                                System.out.println("Error loadFunction:: " + e.getMessage());
                            }
                        }
                    }
                    return result1;
                }
            } catch (HttpClientErrorException.Unauthorized rc) {
                LOG.log(Level.SEVERE, "Unauthorized {0}", rc);
            } catch (RestClientException rc) {
                LOG.log(Level.SEVERE, "RestClientException {0}", rc);
            } catch (NumberFormatException nf) {
                LOG.log(Level.SEVERE, "Convertir page size {0}", nf.getMessage());
            }
        } catch (URISyntaxException ex) {
            Logger.getLogger(LazyModelWS.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

}
