/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.lazy;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.deser.DeserializationProblemHandler;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.enterprise.inject.spi.CDI;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.core5.util.Timeout;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.springframework.http.*;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.*;

import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @param <T>
 * @author gutya
 */
public class LazyModelWS<T extends Object> extends LazyDataModel<T> implements Serializable {

    private Logger LOG = Logger.getLogger(LazyModelWS.class.getName());
    public static final long serialVersionUID = 1l;

    private final String pathBusqueda = "busquedas/findBy/page";
    private Class entitiArray;
    private final RestTemplate restTemplate;

    private HttpEntity<String> entity;
    private final String url;
    private List<T> result;
    protected BusquedaModel busqueda;
    private HttpHeaders headers;
    private Function<T, Object> loadFunction;
    private Map<String, SortMeta> orderBy;

    private RestTemplate createOptimizedRestTemplate() {
        // Connection Pool con Apache HttpClient
        PoolingHttpClientConnectionManager connectionManager =
                new PoolingHttpClientConnectionManager();
        connectionManager.setMaxTotal(100);
        connectionManager.setDefaultMaxPerRoute(20);

        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(Timeout.ofSeconds(5))
                .setResponseTimeout(Timeout.ofSeconds(30))
                .setConnectionRequestTimeout(Timeout.ofSeconds(5))
                .build();

        HttpClient httpClient = HttpClientBuilder.create()
                .setConnectionManager(connectionManager)
                .setDefaultRequestConfig(requestConfig)
//                .setRetryHandler(new DefaultHttpRequestRetryHandler(2, true)) // 2 reintentos
                .build();

        HttpComponentsClientHttpRequestFactory factory =
                new HttpComponentsClientHttpRequestFactory(httpClient);

        return new RestTemplate(factory);
    }

    public LazyModelWS(Class entitiArray, BusquedaModel busqueda, String token, String user) {
        this.restTemplate = new RestTemplate();
        verificarBusqueda(entitiArray, busqueda);
        this.entitiArray = entitiArray;
        this.url = SisVars.wsRecaudacion.concat(pathBusqueda);
        try {
            initVariable(token, user);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
    }

    public LazyModelWS(Class entitiArray, BusquedaModel busqueda, UserSession session) {
        this.restTemplate = new RestTemplate();
        verificarBusqueda(entitiArray, busqueda);
        this.entitiArray = entitiArray;
        this.url = SisVars.wsRecaudacion.concat(pathBusqueda);
        try {
            initVariable(session.getToken(), session.getNameUser());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
    }

    public LazyModelWS(Class entitiArray, BusquedaModel busqueda, String token, String user, String moduleUrl) {
        this.restTemplate = new RestTemplate();
        verificarBusqueda(entitiArray, busqueda);
        this.entitiArray = entitiArray;
        this.url = moduleUrl.concat(pathBusqueda);
        try {
            initVariable(token, user);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
    }

    public LazyModelWS(Class entitiArray, BusquedaModel busqueda, UserSession session, String moduleUrl) {
        this.restTemplate = new RestTemplate();
        restTemplate.setErrorHandler(new DefaultResponseErrorHandler());
        verificarBusqueda(entitiArray, busqueda);
        this.entitiArray = entitiArray;
        this.url = moduleUrl.concat(pathBusqueda);
        try {
            initVariable(session.getToken(), session.getNameUser());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
    }

    public LazyModelWS(Class entitiArray, UserSession session, String moduleUrl) {
        this.restTemplate = new RestTemplate();
        restTemplate.setErrorHandler(new DefaultResponseErrorHandler());
        this.entitiArray = entitiArray;
        this.url = moduleUrl;
        verificarBusqueda(entitiArray, busqueda);
        if (entitiArray.isArray()) {
            Class<?> componentType = entitiArray.getComponentType();
            this.busqueda = new BusquedaModel(componentType.getSimpleName());
        } else {
            this.busqueda = new BusquedaModel(entitiArray.getSimpleName());
        }
        try {
            initVariable(session.getToken(), session.getNameUser());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
    }

    public LazyModelWS(String url, Class entitiArray, String token) {
        this.restTemplate = new RestTemplate();
        this.entity = Utils.headers(token);
        this.url = url;
        this.entitiArray = entitiArray;
        verificarBusqueda(entitiArray, busqueda);
        try {
            initVariable(token, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void verificarBusqueda(Class entitiArray, BusquedaModel busqueda) {
        if (busqueda == null) {
            if (entitiArray.isArray()) {
                Class<?> componentType = entitiArray.getComponentType();
                this.busqueda = new BusquedaModel(componentType.getSimpleName());
            } else {
                this.busqueda = new BusquedaModel(entitiArray.getSimpleName());
            }
        } else {
            this.busqueda = busqueda;
        }
    }


    public Map<String, SortMeta> getOrderBy() {
        if (orderBy == null) {
            orderBy = new HashMap<>();
        }
        return orderBy;
    }

    private void initVariable(String token, String user) {
        if (Utils.isEmptyString(token)) {
            UserSession session = CDI.current().select(UserSession.class).get();
            token = session.getToken();
            user = session.getNameUser();
        }

        restTemplate.setErrorHandler(new ResponseErrorHandler() {
            @Override
            public boolean hasError(ClientHttpResponse response) throws IOException {
                return !HttpStatus.Series.SUCCESSFUL.equals(response.getStatusCode());
            }

//            @Override
//            public void handleError(ClientHttpResponse response) throws IOException {
//                if (response.getStatusCode().is4xxClientError()) {
//                    System.out.println("Error del cliente: " + response.getStatusCode());
//                } else if (response.getStatusCode().is5xxServerError()) {
//                    System.out.println("Error del servidor: " + response.getStatusCode());
//                }
//                System.out.println("Error: " + response.getStatusText() + " headers " + response.getHeaders());
//            }
        });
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
        objectMapper.addHandler(new DeserializationProblemHandler() {

            @Override
            public Object handleUnexpectedToken(DeserializationContext ctxt, JavaType targetType, JsonToken t, JsonParser p, String failureMsg) throws IOException {
                System.out.println("handleUnexpectedToken " + failureMsg + " token " + t.name() + " Text " + p.getText() + " targetType " + targetType.getRawClass().getSimpleName() + "");
                return super.handleUnexpectedToken(ctxt, targetType, t, p, failureMsg);
            }

            @Override
            public boolean handleUnknownProperty(DeserializationContext ctxt, JsonParser p, JsonDeserializer<?> deserializer, Object beanOrClass, String propertyName) throws IOException {
                System.out.println("handleUnknownProperty " + propertyName + " Text " + p.getText() + " beanOrClass " + beanOrClass.getClass().getSimpleName() + "");
                return super.handleUnknownProperty(ctxt, p, deserializer, beanOrClass, propertyName);
            }

            @Override
            public Object handleMissingInstantiator(DeserializationContext ctxt, Class<?> instClass, ValueInstantiator valueInsta, JsonParser p, String msg) throws IOException {
                System.out.println("handleMissingInstantiator " + msg + " instClass " + instClass.getSimpleName() + " Text " + p.getText() + "");
                return super.handleMissingInstantiator(ctxt, instClass, valueInsta, p, msg);
            }
        });
        this.restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(objectMapper));
        headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("user", user);
    }

    @Override
    public List<T> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
        result = null;
        try {
            Class clazzEntitiArray = entitiArray;
            System.out.println("Class Entity: "  + clazzEntitiArray);
            if(!clazzEntitiArray.isArray()){
                clazzEntitiArray = Array.newInstance(entitiArray, 0).getClass();;
            }
            System.out.println("Class Entity: "  + clazzEntitiArray);
            if (entitiArray == null) {
                System.out.println("Debe pasar la a parsear.");
            }
            this.busqueda.setFirst(this.getCurrentPage(first));
            this.busqueda.setFirst(first);
            this.busqueda.setPageSize(pageSize);
            URI uri = new URI(url);
            this.processFilter(filterBy);
            this.processOrder(sortBy);
            String jsData = Utils.toJsonObjectMapper(this.busqueda);
            System.out.println("load " + uri + " JsData  " + jsData);
            HttpEntity<Object> entity = new HttpEntity<>(this.busqueda, headers);
            try {
                ResponseEntity<Object[]> response = restTemplate.exchange(uri, HttpMethod.POST, entity, clazzEntitiArray);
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
                rc.printStackTrace();
            } catch (NumberFormatException nf) {
                LOG.log(Level.SEVERE, "Convertir page size {0}", nf.getMessage());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, url, e);
        }
        return result;
    }

    @Override
    public int count(Map<String, FilterMeta> filterBy) {
        try {
            String urlCount = url;
            if (urlCount.contains("busquedas/findBy")) {
                urlCount = urlCount.replace("/page", "/count");
            }
            URI uri = new URI(urlCount);
            this.processFilter(filterBy);
            String jsData = Utils.toJsonObjectMapper(this.busqueda);
            System.out.println("load " + uri + " JsData  " + jsData);
            HttpEntity<Object> entity = new HttpEntity<>(this.busqueda, headers);
            try {
                ResponseEntity<Long> response = restTemplate.exchange(uri, HttpMethod.POST, entity, Long.class);
                if (response.hasBody()) {
                    return (int) response.getBody().intValue();
                }
                for (Map.Entry<String, FilterMeta> entry : filterBy.entrySet()) {
                    if (this.busqueda.getFilters() != null) {
                        this.busqueda.getFilters().remove(entry.getKey());
                    }
                }
            } catch (RestClientException rc) {
                System.out.println("RestClientException Error al buscar lazy count: " + rc.getMessage());
            } catch (NumberFormatException nf) {
                System.out.println("RestClientException Error al buscar lazy count: " + nf.getMessage());
            }
        } catch (Exception e) {
            return getRowCount();
        }
        return getRowCount();
    }

    @Override
    public T getRowData(String rowKey) {
        T ob = null;
        try {
            if (rowKey != null && rowKey.trim().length() > 0) {
                if (result != null) {
                    Optional<T> first = result.stream().filter((dt) -> {
                        T campo = Utils.getCampo(dt, "id");
                        return rowKey.equalsIgnoreCase(campo.toString());
                    }).findFirst();
                    if (first.isPresent()) {
                        ob = first.get();
                        if (ob != null) {
                            return ob;
                        }
                    }
                }
                if (ob == null) {
                    ResponseEntity response = restTemplate.postForEntity(url, BusquedaModel.builder(busqueda.getEntity()).where("id", rowKey).unicoResultado(Boolean.TRUE).build(), entitiArray);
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
            T campo = (T) Utils.getCampo(enttiClass, "id");
            return campo + "";
        }
        return "";
    }

    protected void processFilter(Map<String, FilterMeta> filters) {
        for (FilterMeta meta : filters.values()) {
            String filterField = meta.getField();
            Object filterValue = meta.getFilterValue();
            if (meta.isActive()) {
                System.out.println("Field: " + filterField + " Value " + filterValue + " es activo " + meta.isActive());
                BusquedaModel.WhereCondition where = null;
                if (filterValue instanceof Collection) {
                    where = new BusquedaModel.WhereCondition(meta.getMatchMode().operator(), (List<Object>) filterValue);
                } else {
                    if (filterValue instanceof String) {
                        where = new BusquedaModel.WhereCondition(meta.getMatchMode().operator(), Arrays.asList(((String) filterValue).toUpperCase()));
                    } else {
                        where = new BusquedaModel.WhereCondition(meta.getMatchMode().operator(), Arrays.asList(filterValue));
                    }
                }
                this.addFilter(filterField, where);
            }
        }
    }

    protected void processOrder(Map<String, SortMeta> sortBy) {
        if (sortBy != null) {
            for (Map.Entry<String, SortMeta> entry : sortBy.entrySet()) {
                if (entry.getValue().isActive()) {
                    if (entry.getValue().getOrder().isDescending()) {
                        this.busqueda.addSort(entry.getKey(), "DESC");
                    } else {
                        this.busqueda.addSort(entry.getKey(), "ASC");
                    }
                }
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
     * @param nameField Campo a agregar en el filtro ejemplo persona.nombre
     * @param value     Puede recibir el valor o un la clase
     * @{Busqueda.WhereCondition}
     */
    public void addFilter(String nameField, Object value) {
        if (value instanceof BusquedaModel.WhereCondition) {
            this.busqueda.addFilter(nameField, (BusquedaModel.WhereCondition) value);
        } else {
            BusquedaModel.WhereCondition where = null;
            if (value instanceof Collection) {
                where = new BusquedaModel.WhereCondition((List<Object>) value);
            } else {
                if (value instanceof String) {
                    where = new BusquedaModel.WhereCondition(Arrays.asList(((String) value).toUpperCase()));
                } else {
                    where = new BusquedaModel.WhereCondition(Arrays.asList(value));
                }
            }
            this.busqueda.addFilter(nameField, where);
        }
    }

    /**
     * @param nameField Campo a ordenar ejemplo persona.nombre
     * @param order     Valores 'ASC' o 'DESC'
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
            String jsData = Utils.toJsonObjectMapper(this.busqueda);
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

    public void addSorted(String fechaCreacion, String asc) {
        busqueda.addSort(fechaCreacion, asc);
    }


    public Map<String, Object> getFilterss() {
        return busqueda.getFilters();

    }


}
