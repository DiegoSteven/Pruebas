/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.GuardarModel;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.entitymanager.TransactionManager;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.http.*;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @param <T>
 * @author dfcalderio
 */
@Transactional
public abstract class AbstractService<T> implements Serializable {

    /**
     *
     */
    private final Class<T> entityClass;
    @Inject
    private UserSession us;
    private String urlApi = SisVars.ws;
    private String pathBusqueda = "busquedas/findBy";
    private String pathExists = "busquedas/exists";

    public Object methodPOST(Object data, String url, Class resultClass) {
        System.out.println("url: " + url);
        try {
            ObjectMapper mapper = Utils.mapperDate();
            String json = mapper.writeValueAsString(data);
            System.out.println("gson.toJson(data): " + json);
        } catch (Exception ex) {
            System.out.println("JsonSyntaxException methodPOST: " + ex.getMessage());
        }
        try {
            RestTemplate restTemplate = new RestTemplate();
            restTemplate.getMessageConverters().add(0, new MappingJackson2HttpMessageConverter(Utils.mapperDate()));
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + us.getToken());
            headers.set("user", us.getName_user());
            headers.set("ip", us.getIpClient());
            headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
            URI uri = new URI(url);
            HttpEntity<Object> entity = new HttpEntity<>(data, headers);
            ResponseEntity<Object> response = restTemplate.exchange(uri, HttpMethod.POST, entity, resultClass);
            if (response != null) {
                Object body = response.getBody();
                if (resultClass.isArray()) {
                    if (body != null) {
                        return new LinkedList<>(Arrays.asList((Object[]) body));
                    }
                } else {
                    return body;
                }
            }
            return null;
        } catch (URISyntaxException | RestClientException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Error " + ex.getMessage());
        }
        return null;
    }

    /**
     * @param entityClass
     */
    public AbstractService(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    /**
     * @param entity
     * @return
     */
    public T create(T entity) {
        try {
            GuardarModel gm = new GuardarModel();
            gm.setEntity(entityClass.getSimpleName());
            gm.setData(Utils.toJson(entity));
            RespuestaWs respuestaWs = (RespuestaWs) methodPOST(gm, urlApi + "busquedas/save/entiti", RespuestaWs.class);
            if (respuestaWs != null) {
                return (T) Utils.gsonTransformDto(respuestaWs.getData().toString(), entityClass);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return entity;
    }

    /**
     * @param entity
     */
    public void edit(T entity) {
        create(entity);
    }

    /**
     * @param entity
     */
    public void remove(T entity) {
        boolean flag = false;
        try {

            GuardarModel gm = new GuardarModel();
            gm.setEntity(entityClass.getSimpleName());
            gm.setData(Utils.toJson(entity));
            RespuestaWs respuestaWs = (RespuestaWs) methodPOST(gm, urlApi + "busquedas/eliminar/entiti", RespuestaWs.class);
            if (respuestaWs != null) {
                flag = true;
            }

        } catch (Exception e) {
            flag = false;
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param id
     * @return
     */
    public T find(Object id) {
        T ob = null;
        try {
            BusquedaModel model = BusquedaModel.builder(entityClass.getSimpleName()).where("id", id).unicoResultado(true).build();
            ob = (T) methodPOST(model, urlApi.concat(pathBusqueda), entityClass);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ob;
    }

    /**
     * @return
     */
    public boolean exists(BusquedaModel model) {
        try {
            Boolean existe = (Boolean) methodPOST(model, urlApi.concat(pathExists), Boolean.class);
            return existe;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * @return
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<T> findAll() {
        try {
            BusquedaModel model = BusquedaModel.builder(entityClass.getSimpleName()).unicoResultado(false).build();
            Class clazz = entityClass;
            if (!entityClass.isArray()) {
                clazz = entityClass.arrayType();
            }
            return (List<T>) methodPOST(model, urlApi.concat(pathBusqueda), clazz);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * @return
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<T> findAll(BusquedaModel model) {
        try {
            Class clazz = entityClass;
            if (!entityClass.isArray()) {
                clazz = entityClass.arrayType();
            }
            return (List<T>) methodPOST(model, urlApi.concat(pathBusqueda), clazz);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * @param orders
     * @return
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public List<T> findAllOrder(Map<String, ? extends String> orders) {
        try {
            BusquedaModel model = BusquedaModel.builder(entityClass.getSimpleName()).unicoResultado(false).build();
            Class clazz = entityClass;
            if (!entityClass.isArray()) {
                clazz = entityClass.arrayType();
            }
            if (orders != null) {
                model.setOrders(new HashMap<>());
                for (Map.Entry<String, ? extends String> entry : orders.entrySet()) {
                    model.getOrders().put(entry.getKey(), entry.getValue() == null ? "ASC" : entry.getValue().toString());
                }
            }

            return (List<T>) methodPOST(model, urlApi.concat(pathBusqueda), clazz);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * @param name
     * @param params
     * @return
     */
    @SuppressWarnings("unchecked")
    public List<T> findByNamedQuery(final String name, Object... params) {
        /*try {
            jakarta.persistence.Query query = getEntityManager().createNamedQuery(
                    name);
            if (params != null && params.length > 0) {
                for (int i = 0; i < params.length; i++) {
                    query.setParameter(i + 1, params[i]);
                }
            }
            final List<T> result = (List<T>) query.getResultList();
            return result;
        } catch (NoResultException e) {
        } catch (Exception e) {
            Logger.getLogger(AbstractService.class.getName()).log(Level.SEVERE, name, e);
        }*/
        return null;
    }

    /**
     * @param <T>
     * @param name
     * @param params
     * @return
     */
    @SuppressWarnings({"unchecked", "hiding"})
    public <T> T findByNamedQuery1(final String name, Object... params) {
        /*jakarta.persistence.Query query = getEntityManager().createNamedQuery(
                name);
        if (params != null && params.length > 0) {
            for (int i = 0; i < params.length; i++) {
                query.setParameter(i + 1, params[i]);
            }
        }
        Object result = null;
        try {
            result = query.getSingleResult();
        } catch (NoResultException e) {
        }
        return (T) result;*/
        return null;
    }

    /**
     * @param exampleInstance
     * @return
     */
    public List<T> findByExample(T exampleInstance) {

        List<T> query = getQueryByExample(exampleInstance);
        if (query == null) {
            return null;
        } else {
            return query;
        }
    }

    private List<T> getQueryByExample(T exampleInstance) {
        try {
            BusquedaModel model = BusquedaModel.builder(entityClass.getSimpleName()).unicoResultado(false).build();
            Class clazz = entityClass;
            if (!entityClass.isArray()) {
                clazz = entityClass.arrayType();
            }
            if (exampleInstance != null) {
                Field[] fields = entityClass.getDeclaredFields();

                for (Field a : fields) {
                    String name = a.getName();
                    String javaName = a.getName();
                    String getter = "get"
                            + javaName.substring(0, 1).toUpperCase()
                            + javaName.substring(1);
                    Method m;
                    System.out.println("getter: " + getter);
                    m = entityClass.getMethod(getter, (Class<?>[]) null);
                    try {
                        Object invoked = m.invoke(exampleInstance, (Object[]) null);
                        if (invoked != null) {
                            if (model.getFilters() == null) {
                                model.setFilters(new HashMap<>());
                            }
                            model.getFilters().put(name, invoked);
                        }
                    } catch (Exception e) {
                        System.out.println(getter + " Error: " + e.getMessage());
                    }
                }
            }

            return (List<T>) methodPOST(model, urlApi.concat(pathBusqueda), clazz);

        } catch (SecurityException | NoSuchMethodException | IllegalArgumentException e) {

        }

        return null;

    }

}
