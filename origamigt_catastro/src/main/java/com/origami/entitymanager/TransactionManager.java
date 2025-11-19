/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.entitymanager;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.origami.common.models.commons.RespuestaWs;
import com.origami.common.util.BusquedaModel;
import com.origami.common.util.GuardarModel;
import com.origami.common.util.Utils;
import com.origami.session.UserSession;
import com.origami.sgm.acl.AccessLevelRequest;
import com.origami.sgm.acl.RespuestaAcceso;
import com.origami.sgm.acl.service.AclCache;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.services.ejbs.PersistenceState;
import com.origami.sgm.services.interfaces.SeqGenMan;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.springframework.http.*;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;
import java.sql.Connection;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Implementacion de los metodos de consultas y de guardados a las diferentes
 * entidades.
 *
 * @author AngelNavarro
 */
@Singleton(name = "manager")
@Lock(LockType.READ)
@ApplicationScoped
public class TransactionManager implements Entitymanager {

    private static final Logger LOG = Logger.getLogger(TransactionManager.class.getName());

    @Inject
    private SeqGenMan secuencia;
    @Inject
    private AclCache cacheServ;
    @Inject
    private PersistenceState pstate;
    @Inject
    private UserSession us;
    private String urlApi = "http://localhost:8733/catastro/";
    private String pathBusqueda = "busquedas/findBy";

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
            headers.set("user", us.getName_user()); //username
            headers.set("ip", us.getIpClient()); //ipclient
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
     * @param <T>
     * @param entity
     * @param id
     * @return
     */
    @Override
    public <T> T find(Class<T> entity, Object id) {
        T ob = null;
        try {
            BusquedaModel model = BusquedaModel.builder(entity.getSimpleName()).where("id", id).unicoResultado(true).build();
            ob = (T) methodPOST(model, urlApi.concat(pathBusqueda), entity);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return ob;
    }

    /**
     * @param <T>
     * @param entity
     * @return
     */
    @Override
    public <T> List<T> findAll(Class<T> entity) {
        try {
            BusquedaModel model = BusquedaModel.builder(entity.getSimpleName()).unicoResultado(false).build();
            Class clazz = entity;
            if (!entity.isArray()) {
                clazz = entity.arrayType();
            }
            return (List<T>) methodPOST(model, urlApi.concat(pathBusqueda), clazz);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Ejemplo this.find("SELECT c FROM CatEdfProp c WHERE c.id = :id", new
     * String[]{"id"}, new Object[]{12L})
     *
     * @param query Sentencia hql
     * @param par   Nombre de parametro
     * @param val   Valores
     * @return
     */
//    @Transactional
    @Override
    public Object find(String query, String[] par, Object[] val) {
        Object ob = null;
//        try {
//            Query q = getEntityManager().createQuery(query);
//            q.setMaxResults(1);
//            if (par != null) {
//                for (int i = 0; i < par.length; i++) {
//                    q.setParameter(par[i], val[i]);
//                }
//            }
//            ob = (Object) q.getSingleResult();
//        } catch (NoResultException e) {
//        } catch (Exception e) {
//            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
//        }
        return ob;
    }


    /**
     * @param query
     * @param par
     * @param val
     * @return
     */
    @Override
    public Object findNoProxy(String query, String[] par, Object[] val) {
        Object ob = null;
        try {
//            ob = find(query, par, val);
//            ob = EntityBeanCopy.clone(ob);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return ob;
    }


    /**
     * @param query
     * @param par
     * @param val
     * @param first
     * @param max
     * @return
     */
    @Override
    public List findFirstAndMaxResult(String query, String[] par, Object[] val, Integer first, Integer max) {
        List result = null;
        /*try {
            Query q = getEntityManager().createQuery(query);
            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    q.setParameter(par[i], val[i]);
                }
            }
            if (first != null) {
                q.setFirstResult(first);
            }
            if (max != null) {
                q.setMaxResults(max);
            }
            if (par != null) {
                for (int i = 0; i < par.length; i++) {
                    q.setParameter(par[i], val[i]);
                }
            }
            result = q.getResultList();
        } catch (NoResultException e) {
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }*/
        return result;
    }

    /**
     * @param query
     * @return
     */
    @Override
    public List findAll(String query) {
        List l = null;
        /*try {
            l = findFirstAndMaxResult(query, null, null, null, null);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }*/
        return l;
    }

    /**
     * @param query
     * @param par
     * @param val
     * @return
     */
    @Override
    public List findAll(String query, String[] par, Object[] val) {
        List l = null;
        /*try {
            l = findFirstAndMaxResult(query, par, val, null, null);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }*/
        return l;
    }

    /**
     * @param <T>
     * @param entity
     * @return
     */
    @Override
    public <T> List<T> findAllEntCopy(Class<T> entity) {
        List<T> list = null;
        try {
            return findAll(entity);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    /**
     * @param query
     * @param par
     * @param val
     * @return
     */
    @Override
    public List findAllEntCopy(String query, String[] par, Object[] val) {
        List list = null;
        try {
            list = findFirstAndMaxResult(query, par, val, null, null);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    /**
     * @param query
     * @return
     */
    @Override
    public List findAllEntCopy(String query) {
        List l = null;
        try {
            l = findFirstAndMaxResult(query, null, null, null, null);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return l;
    }

    /**
     * @param o
     * @return
     */
    @Override
    public Object persist(Object o) {
        if (!Boolean.TRUE.equals(pstate.getTransactionEnabled())) {
            return o;
        }
        try {
            GuardarModel gm = new GuardarModel();
            gm.setEntity(o.getClass().getSimpleName());
            gm.setData(Utils.toJson(o));
            RespuestaWs respuestaWs = (RespuestaWs) methodPOST(gm, urlApi + "busquedas/save/entiti", RespuestaWs.class);
            if (respuestaWs != null) {
                return Utils.gsonTransformDto(respuestaWs.getData().toString(), o.getClass());
            }

        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return o;
    }

    /**
     * @param entity
     * @return
     */
    @Override
    public Object saveAll(Object entity) {
        if (!Boolean.TRUE.equals(pstate.getTransactionEnabled())) {
            return entity;
        }
        Object ob = null;
        try {
            persist(entity);
            ob = entity;
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return ob;
    }

    /**
     * @param o
     * @return
     */
    @Override
    public boolean delete(Object o) {
        if (!Boolean.TRUE.equals(pstate.getTransactionEnabled())) {
            return true;
        }
        boolean flag = false;
        try {

            GuardarModel gm = new GuardarModel();
            gm.setEntity(o.getClass().getSimpleName());
            gm.setData(Utils.toJson(o));
            RespuestaWs respuestaWs = (RespuestaWs) methodPOST(gm, urlApi + "busquedas/eliminar/entiti", RespuestaWs.class);
            if (respuestaWs != null) {
                flag = true;
            }

        } catch (Exception e) {
            flag = false;
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return flag;
    }

    /**
     * @param o
     * @return
     */
    @Override
    public boolean update(Object o) {
        if (!Boolean.TRUE.equals(pstate.getTransactionEnabled())) {
            return true;
        }
        boolean flag;
        try {
            if (o == null) {
                return false;
            }
            persist(o);
            flag = true;
        } catch (Exception e) {
            flag = false;
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return flag;
    }

    /**
     * @param query
     * @param val
     * @return
     */
    @Override
    public boolean executeNativeQuery(String query, Object[] val) {
        try {
//            Query q = getEntityManager().createNativeQuery(query);
//            if (val != null) {
//                for (int i = 0; i < val.length; i++) {
//                    q.setParameter(i + 1, val[i]);
//                }
//            }
//            q.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("error al ejecutar la funcion + " + query + " - " + e.getMessage());
            return false;
        }
//        return false;
    }

    @Override
    public <T> List<T> nativeQuery(String query, Object[] val, Class<T> entity) {
        List<T> obj = new LinkedList<>();
        try {
//            Query q = null;
//            if (entity == null) {
//                q = getEntityManager().createNativeQuery(query);
//            } else {
//                q = getEntityManager().createNativeQuery(query, entity);
//            }
//            if (val != null) {
//                for (int i = 0; i < val.length; i++) {
//                    q.setParameter(i + 1, val[i]);
//                }
//            }
//            List<T> result = q.getResultList();
//            return result;
        } catch (Exception e) {
            System.out.println("error al ejecutar la funcion + " + query + " - " + e.getMessage());

        }
        return obj;
    }

    @Override
    public <T> List<T> nativeQuery1(String query, Object[] val, String mapping) {
        List<T> obj = new LinkedList<>();
        try {
//            Query q = null;
//            if (mapping == null) {
//                q = getEntityManager().createNativeQuery(query);
//            } else {
//                q = getEntityManager().createNativeQuery(query, mapping);
//            }
//            if (val != null) {
//                for (int i = 0; i < val.length; i++) {
//                    q.setParameter(i + 1, val[i]);
//                }
//            }
//            List<T> result = q.getResultList();
//            return result;
        } catch (Exception e) {
            System.out.println("error al ejecutar la funcion + " + query + " - " + e.getMessage());

        }
        return obj;
    }

    /**
     * @param query
     * @return
     */
    @Override
    public Object getNativeQuery(String query) {
        return getNativeQuery(query, null);
    }

    /**
     * @param query
     * @param val
     * @return
     */
    @Override
    public Object getNativeQuery(String query, Object[] val) {
        Object ob = null;
        try {
//            Query q = getEntityManager().createNativeQuery(query);
//            if (val != null) {
//                for (int i = 0; i < val.length; i++) {
//                    q.setParameter(i + 1, val[i]);
//                }
//            }
//            ob = q.getSingleResult();
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return ob;
    }

    /**
     * @param query
     * @return
     */
    @Override
    public List getSqlQuery(String query) {
        return nativeQuery(query, null, null);
    }

    /**
     * @param query
     * @param params
     * @param values
     * @return
     */
    @Override
    public List<Object[]> getManyColumnsResults(String query, String[] params, Object[] values) {
        return this.findFirstAndMaxResult(query, params, values, null, null);
    }

    /**
     * @param query
     * @return
     */
    @Override
    public List<Object[]> getManyColumnsResults(String query) {
        return this.findFirstAndMaxResult(query, null, null, null, null);
    }

    /**
     * @param query
     * @param entitiesNames
     * @param entities
     * @return
     */
    @Override
    public List findAllByEntities(String query, String[] entitiesNames, Object[] entities) {
        return findFirstAndMaxResult(query, entitiesNames, entities, null, null);
    }

    /**
     * @param entities
     * @return
     */
    @Override
    public boolean saveList(List entities) {
        if (!Boolean.TRUE.equals(pstate.getTransactionEnabled())) {
            return true;
        }
        try {
            entities.forEach(entitie -> {
                persist(entitie);
            });
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
        return true;
    }

    /**
     * @param entities
     * @return
     */
    @Override
    public boolean deleteList(Collection entities) {
        if (!Boolean.TRUE.equals(pstate.getTransactionEnabled())) {
            return true;
        }
        try {
            entities.forEach(entitie -> {
                this.delete(entitie);
            });
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
        return true;
    }

    /**
     * @param query
     * @return
     */
    @Override
    public Object find(String query) {
        Object result = null;
        try {
            result = this.find(query, null, null);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return result;
    }

    /**
     * @param <T>
     * @param entity
     * @param order
     * @param prior
     * @return
     */
    @Override
    public <T> List<T> findAllOrdered(Class<T> entity, String[] order, Boolean[] prior) {
        List result = null;
        try {
            BusquedaModel model = BusquedaModel.builder(entity.getSimpleName()).unicoResultado(false).build();
            Class clazz = entity;
            if (!entity.isArray()) {
                clazz = entity.arrayType();
            }
            if (order != null) {
                model.setOrders(new HashMap<>());
                for (int i = 0; i < order.length; i++) {
                    String key = order[i];
                    model.getOrders().put(key, ((prior[i] == true)? "SAC" : "DESC"));
                }
            }
            return (List<T>) methodPOST(model, urlApi.concat(pathBusqueda), clazz);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return result;
    }

    /**
     * @param <T>
     * @param entity
     * @param order
     * @param prior
     * @return
     */
    @Override
    public <T> List<T> findAllOrdEntCopy(Class<T> entity, String[] order, Boolean[] prior) {
        List<T> list = null;
        try {
            list = findAllOrdered(entity, order, prior);
            return list;
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return list;
    }

    /**
     * @param <T>
     * @param entity
     * @param paramt
     * @return
     */
    @Override
    public <T> T findObjectByParameter(Class entity, Map<String, Object> paramt) {
        T ob = null;
        try {
            BusquedaModel model = BusquedaModel.builder(entity.getSimpleName()).unicoResultado(true).build();
            Class clazz = entity;
            if (!entity.isArray()) {
                clazz = entity.arrayType();
            }

            if (paramt != null) {
                model.setFilters(new HashMap<>());
                for (Map.Entry<String, Object> entry : paramt.entrySet()) {
                   model.getFilters().put(entry.getKey(), entry.getValue().toString());
                }
            }
            return (T) methodPOST(model, urlApi.concat(pathBusqueda), clazz);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return ob;
    }

    /**
     * @param <T>
     * @param entity
     * @param paramt
     * @return
     */
    @Override
    public <T> List<T> findObjectByParameterList(Class entity, Map<String, Object> paramt) {
        return findObjectByParameterOrderList(entity, paramt, null, null);
    }

    @Override
    public <T> List<T> findObjectEntCopyList(Class entity, Map<String, Object> paramt) {
        try {
            return findObjectByParameterOrderList(entity, paramt, null, null);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
            return null;
        }
    }

    @Override
    public <T> List<T> findAllObjectOrder(Class entity, String[] order, Boolean ascDes) {
        return findObjectByParameterOrderList(entity, null, order, ascDes);
    }

    /**
     * @param <T>
     * @param entity
     * @param paramt
     * @param order
     * @param ascDes
     * @return
     */
    @Override
    public <T> List<T> findObjectByParameterOrderList(Class entity, Map<String, Object> paramt, String[] order, Boolean ascDes) {
        List<T> ob = null;
        try {
            BusquedaModel model = BusquedaModel.builder(entity.getSimpleName()).unicoResultado(true).build();
            Class clazz = entity;
            if (!entity.isArray()) {
                clazz = entity.arrayType();
            }

            if (order != null) {
                model.setOrders(new HashMap<>());
                for (int i = 0; i < order.length; i++) {
                    String key = order[i];
                    model.getOrders().put(key, (ascDes? "SAC" : "DESC"));
                }
            }

            if (paramt != null) {
                model.setFilters(new HashMap<>());
                for (Map.Entry<String, Object> entry : paramt.entrySet()) {
                    model.getFilters().put(entry.getKey(), entry.getValue().toString());
                }
            }
            return (List<T>) methodPOST(model, urlApi.concat(pathBusqueda), clazz);

        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return ob;
    }

    /**
     * @param query
     * @param paramt
     * @return
     */
    @Override
    public Object findObjectByParameter(String query, Map<String, Object> paramt) {
        List result = null;
        try {
            /*Query q = getEntityManager().createQuery(query);
            if (paramt != null) {
                paramt.entrySet().forEach(entry -> {
                    q.setParameter(entry.getKey(), entry.getValue());
                });
            }
            result = q.getResultList();*/
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return result;
    }

    /**
     * @param function
     * @param paramt
     * @param tipoVoid
     * @return
     */
    @Override
    public Object executeFunction(String function, Map<String, Object> paramt, Boolean tipoVoid) {
        if (!Boolean.TRUE.equals(pstate.getTransactionEnabled())) {
            return null;
        }
        Object o = null;
        try {
            String parametros = "";
            if (paramt != null) {
                for (Map.Entry<String, Object> entrySet : paramt.entrySet()) {
                    parametros = parametros + entrySet.getValue() + ",";
                }
                parametros = parametros.substring(0, parametros.length() - 1);
            }
            if (tipoVoid) {
                getNativeQuery("SELECT " + function + "(" + parametros + ");");
            } else {
                o = getNativeQuery("SELECT " + function + "(" + parametros + ");");
            }
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return o;
    }

    /**
     * @param function
     * @param paramt
     * @param tipoVoid
     * @return
     */
    @Override
    public Object executeFunction(String function, List<Object> paramt, Boolean tipoVoid) {
        Object o = null;
        try {
            /*if (tipoVoid) {
                Query q = getEntityManager().createNativeQuery(function);
                if (paramt != null) {
                    for (int i = 0; i < paramt.size(); i++) {
                        q.setParameter(i + 1, paramt.get(i));
                    }
                }
                q.executeUpdate();
                System.out.println("VOID EXECUTE FUNTION " + function);
            } else {
                if (function.startsWith("SELECT")) {
                    o = getNativeQuery(function, (paramt == null ? null : paramt.toArray()));
                    System.out.println("RETURN EXECUTE FUNTION " + function);
                } else {
                    String parametros = "";
                    if (paramt != null) {
                        for (Object entrySet : paramt) {
                            parametros = parametros + entrySet + ",";
                        }
                        parametros = parametros.substring(0, parametros.length() - 1);
                    }
                    o = getNativeQuery("SELECT " + function + "(" + parametros + ");");
                    System.out.println("RETURN EXECUTE FUNTION '" + "SELECT " + function + "(" + parametros + ");'");
                }
            }*/

        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return o;
    }

    /**
     * @param ente
     * @return
     */
    @Override
    public CatEnte guardarEnteCorreosTlfns(CatEnte ente) {
        try {

            if (ente.getNacionalidad() == null) {
                ente.setNacionalidad(new CatNacionalidad(1L));
                ente.setPais(new CatPais(1l));
            } else {
                ente.setNacionalidad(new CatNacionalidad(2L));
            }
            if (ente.getDiscapacidad() == null) {
                ente.setDiscapacidad(new CtlgItem(203l));
            }
            if (ente.getPorcentaje() == null) {
                ente.setPorcentaje(BigDecimal.ZERO);
            }
            ente = (CatEnte) persist(ente);
            if (!ente.getEnteCorreoCollection().isEmpty()) {
                for (EnteCorreo c : ente.getEnteCorreoCollection()) {
                    c.setEnte(ente);
                    persist(c);
                }
            }
            if (!ente.getEnteTelefonoCollection().isEmpty()) {
                for (EnteTelefono t : ente.getEnteTelefonoCollection()) {
                    t.setEnte(ente);
                    persist(t);
                }
            }
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return ente;
    }

    /**
     * @param ente
     * @return
     */
    @Override
    public CatEnte guardarEnteCorreosTlfnos(CatEnte ente) {
        try {
            if (ente.getNacionalidad() == null) {
                ente.setNacionalidad(new CatNacionalidad(1L));
                ente.setPais(new CatPais(1l));
            } else {
                ente.setNacionalidad(new CatNacionalidad(2L));
            }
            if (ente.getDiscapacidad() == null) {
                ente.setDiscapacidad(new CtlgItem(203l));
            }
            if (ente.getPorcentaje() == null) {
                ente.setPorcentaje(BigDecimal.ZERO);
            }
            if (!ente.getEsPersona()) {
                if (ente.getCiRuc() == null || ente.getCiRuc().equals("")) {
                    ente.setExcepcionales(Boolean.TRUE);
                    ente = secuencia.guardarOActualizarEnte(ente);
                } else {
                    if (ente.getId() == null) {
                        ente = (CatEnte) persist(ente);
                    } else {
                        persist(ente);
                    }
                }
            } else {
                if (ente.getId() == null) {
                    ente = (CatEnte) persist(ente);
                } else {
                    persist(ente);
                }
            }
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return ente;
    }

    /**
     * @param ente
     * @return
     */
    @Override
    public Boolean editarEnteCorreosTlfns(CatEnte ente) {
        try {
            ente = (CatEnte) persist(ente);
            if (ente == null) {
                return false;
            }
            if (!ente.getEnteCorreoCollection().isEmpty()) {
                for (EnteCorreo c : ente.getEnteCorreoCollection()) {
                    c.setEnte(ente);
                    c = (EnteCorreo) persist(c);
                }
            }
            if (!ente.getEnteTelefonoCollection().isEmpty()) {
                for (EnteTelefono t : ente.getEnteTelefonoCollection()) {
                    t.setEnte(ente);
                    t = (EnteTelefono) persist(t);
                }
            }
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
            return false;
        }
        return true;
    }

    /**
     * @param roles
     * @return
     */
    @Override
    public List<AclUser> getTecnicosByRol(List<Long> roles) {
        List<AclUser> lu = null;
        List<AclUser> temp;
        HashSet l = new HashSet<>();
        try {
            for (Long r1 : roles) {
                temp = findAll(Querys.getAclUserTecnicosByRol, new String[]{"idRol"}, new Object[]{r1});
                l.addAll(temp);
            }
            lu = new ArrayList<>(l);
        } catch (Exception e) {
            Logger.getLogger(TransactionManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return lu;
    }

    /**
     * @param alreq
     * @return
     */
    @Override
    public RespuestaAcceso checkAccessLevel(AccessLevelRequest alreq) {
        RespuestaAcceso respuesta = new RespuestaAcceso();
        // si el acl esta deshabilitado, dar acceso
        if (!Boolean.TRUE.equals(cacheServ.getEnabled())) {
            // acceso libre:
            respuesta.setAccessGranted(true);
            return respuesta;
        }
        // si es Super User, dar accesos:
        if (alreq.getEsSuperUser()) {
            respuesta.setAccessGranted(true);
            return respuesta;
        }
        // consulta cache-transaccional:
        Boolean ok = cacheServ.checkAccess(alreq.getUrlAcceso(), alreq.getIdUser(), alreq.getRolesIds());
        respuesta.setAccessGranted(ok);
        return respuesta;
    }

    /**
     * @param query
     * @return
     */
    @Override
    public Object getNativeQueryPropietarios(String query) {
        return this.find(query);
    }


    @Override
    public Connection getConnection() {
        try {
            return null;
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public List findAll(BusquedaModel model, Class clazz){
        return (List) methodPOST(model, urlApi.concat(pathBusqueda), clazz);
    }

}
