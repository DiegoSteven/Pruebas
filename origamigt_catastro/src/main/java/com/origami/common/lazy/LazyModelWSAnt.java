package com.origami.common.lazy;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.origami.common.models.commons.Busqueda;
import com.origami.common.util.Utils;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.SortOrder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
public class LazyModelWSAnt<T extends Object> extends LazyDataModel<T> {
    private Class entitiArray;
    private Class entiti;
    private Map<String, Object> filterss;
    private Map<String, SortMeta> orderBy;
    private final RestTemplate restTemplate;
    private final String url;
    private String urlFilter;
    private HttpEntity<String> entity;
    private Function<T, Object> loadFunction;
    private List<T> result;
    private Busqueda busqueda;
    private Map<String, FilterMeta> filters;
    private ResponseEntity<Object[]> responseEntity;

    private RestTemplate createRestTemplate() {
        PoolingHttpClientConnectionManager connectionManager = new PoolingHttpClientConnectionManager();
        connectionManager.setMaxTotal(100);
        connectionManager.setDefaultMaxPerRoute(20);

        HttpClientBuilder httpClientBuilder = HttpClientBuilder.create().setConnectionManager(connectionManager).setKeepAliveStrategy((response, context) -> 30 * 1000);

        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory(httpClientBuilder.build());
        requestFactory.setConnectTimeout(5000);
        requestFactory.setReadTimeout(10000);
        requestFactory.setConnectionRequestTimeout(3000);

        return new RestTemplate(requestFactory);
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
                        e.printStackTrace();
                    }
                } catch (Exception e) {
                    return null;
                }
                return null;
            }
        });
        objectMapper.registerModule(simpleModule);
        this.restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(objectMapper));
        if (token != null && user != null) {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token); //accessToken can be the secret key you generate.
            headers.set("user", user);
        }
    }

    public LazyModelWSAnt(String url, Class entitiArray, String token) {
//        this.restTemplate = createRestTemplate();
        this.restTemplate = new RestTemplate();
        this.entity = Utils.headers(token);
        this.url = url;
        this.entitiArray = entitiArray;
        try {
            initVariable(token, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected String formatFilter(Map<String, FilterMeta> filters) {
        String predicate = "";
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd");
        for (FilterMeta meta : filters.values()) {
            FilterMeta filterMeta = (FilterMeta) meta;
            String filterField = filterMeta.getField();
            Object filterValue = filterMeta.getFilterValue();
            if (filterValue != null && !filterValue.toString().isEmpty()) {
                if (filterValue.toString().contains("[")) {
                    String predicateTemp = "";
                    String[] array = filterValue.toString().substring(1, filterValue.toString().length() - 1).split(",");
                    if (array != null) {
                        try {
                            for (int i = 0; i < array.length; i++) {
                                if (i == 0) {
                                    predicateTemp = filterField + "=" + array[i].trim() + "&" + predicateTemp;
                                } else if (i == 1) {
                                    predicateTemp = filterField + i + "=" + array[i].trim() + "&" + predicateTemp;
                                }
                            }
                            predicate += predicateTemp;
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    predicate += filterField + "=" + filterValue + "&";
                }
            }
        }
        return predicate;
    }

    protected String formatFilter1(Map<String, Object> filters) {
        String predicate = "";
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd");
        for (Map.Entry<String, Object> filterMeta : filters.entrySet()) {
            String filterField = filterMeta.getKey();
            Object filterValue = filterMeta.getValue();
            if (filterValue != null && !filterValue.toString().isEmpty()) {
                if (filterValue.toString().contains("[")) {
                    String predicateTemp = "";
                    String[] array = filterValue.toString().substring(1, filterValue.toString().length() - 1).split(",");
                    if (array != null) {
                        try {
                            for (int i = 0; i < array.length; i++) {
                                if (i == 0) {
                                    predicateTemp = filterField + "=" + array[i].trim() + "&" + predicateTemp;
                                } else if (i == 1) {
                                    predicateTemp = filterField + i + "=" + array[i].trim() + "&" + predicateTemp;
                                }
                            }
                            predicate += predicateTemp;
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    predicate += filterField + "=" + filterValue + "&";
                }
            }
        }
        return predicate;
    }

    protected String formatOrder(Map<String, SortMeta> orders) {
        String orderby = "";
        if (orders != null) {
            for (Map.Entry<String, SortMeta> entry : orders.entrySet()) {
                if (entry.getValue() != null && !entry.getValue().toString().isEmpty()) {
                    if (entry.getValue().getOrder().equals(SortOrder.DESCENDING)) {
                        orderby += String.format("sort=%s,%s&", entry.getKey(), "desc");
                    } else {
                        orderby += String.format("sort=%s,%s&", entry.getKey(), "asc");
                    }
                }
            }
        }
        return orderby;
    }

    @Override
    public int count(Map<String, FilterMeta> filterBy) {
        return 0;
    }

    @Override
    public List<T> load(int first, int pageSize, Map<String, SortMeta> sortBy, Map<String, FilterMeta> filterBy) {
        System.out.println("load");
        result = null;
        String tempUrl = null;
        try {
            System.out.println("first " + first + " pageSize " + pageSize);
            this.setRowCount(0);
            this.setPageSize(pageSize);
            String predicate = "", order = "";
            predicate += formatFilter(filterBy);
            predicate += formatFilter(getFilters());
            order = formatOrder(orderBy);
            if (!url.contains("?")) {
                urlFilter = url + "?" + predicate + order;
            } else {
                //char lastUrl = url.charAt(url.length() - 1);
                urlFilter = url + "&" + predicate + order;
            }

            tempUrl = String.format("%spage=%d&size=%d", urlFilter, this.getCurrentPage(first), pageSize);
            System.out.println("//Url tempUrl " + tempUrl);
            responseEntity = restTemplate.exchange(tempUrl, HttpMethod.GET, entity, this.entitiArray == null ? Object[].class : this.entitiArray);
            Object[] forObject = responseEntity.getBody();
            if (forObject != null) {
                HttpHeaders headers = responseEntity.getHeaders();
                List<String> listSize = headers.get("rootSize");
                if (listSize != null) {
                    this.setRowCount(Integer.valueOf(listSize.get(0)));
                }
                result = Arrays.asList((T[]) forObject);
                if (result != null) {
                    if (loadFunction != null) {
                        for (T t : result) {
                            loadFunction.apply(t);
                        }
//                        PrimeRequestContext context = PrimeRequestContext.getCurrentInstance();
//                        FacesContext facesContext = FacesContext.getCurrentInstance();
//                        CompletableFuture.runAsync(() -> {
//                            try {
//                                PrimeRequestContext.setCurrentInstance(context, facesContext);
//                                for (T t : result) {
//                                    loadFunction.apply(t);
//                                }
//                            } finally {
//                                PrimeRequestContext.setCurrentInstance(null, null);
//                            }
//                        });
                    }
                }

            }
        } catch (ResourceAccessException ex) {
            System.out.println("Servicio no responde " + url);
        } catch (RestClientException ex) {
            Logger.getLogger(LazyModelWSAnt.class.getName()).log(Level.SEVERE, tempUrl, ex);
            return result;
        }
        return result;
    }

    public Map<String, FilterMeta> getFilters() {
        if (filters == null) {
            filters = new HashMap<>();
        }
        return filters;
    }

    @Override
    public T getRowData(String rowKey) {
        T ob = null;
        Object x = rowKey;
        try {
            Object[] forObject = (Object[]) restTemplate.getForObject(url + "?id=" + rowKey, this.entitiArray == null ? Object[].class : this.entitiArray);
            if (forObject != null) {
                ob = (T) forObject[0];
            }
        } catch (RestClientException e) {
            Logger.getLogger(LazyModelWSAnt.class.getName()).log(Level.SEVERE, null, e);
        }
        return ob;
    }

    private Integer getCurrentPage(int first) {
        return (first / this.getPageSize());
    }

    public Class getEntitiArray() {
        return entitiArray;
    }

    public void setEntitiArray(Class entitiArray) {
        this.entitiArray = entitiArray;
    }

    public Class getEntiti() {
        return entiti;
    }

    public void setEntiti(Class entiti) {
        this.entiti = entiti;
    }

    public Map<String, Object> getFilterss() {
        if (filterss == null) {
            filterss = new HashMap<>();
        }
        return filterss;
    }

    public void setFilterss(Map<String, Object> filterss) {
        this.filterss = filterss;
    }

    public String getUrlFilter() {
        return urlFilter;
    }

    public void setUrlFilter(String urlFilter) {
        this.urlFilter = urlFilter;
    }

    public String getUrlReport() {
        if (filterss != null) {
            String predicate = "";
            predicate += formatFilter1(filterss) + formatOrder(orderBy);
            return urlFilter = url + "?" + predicate;
        }
        return null;
    }

    public Map<String, SortMeta> getOrderBy() {
        if (orderBy == null) {
            orderBy = new HashMap<>();
        }
        return orderBy;
    }

    public void setOrderBy(Map<String, SortMeta> orderBy) {
        this.orderBy = orderBy;
    }

    public Function<T, Object> getLoadFunction() {
        return loadFunction;
    }

    public void setLoadFunction(Function<T, Object> loadFunction) {
        this.loadFunction = loadFunction;
    }


    @Override
    public String getRowKey(Object enttiClass) {
        return enttiClass.toString();
    }

}