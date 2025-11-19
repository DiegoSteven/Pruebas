/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.entitymanager;

import com.origami.common.util.BusquedaModel;
import com.origami.sgm.acl.AccessLevelRequest;
import com.origami.sgm.acl.RespuestaAcceso;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatEnte;
import jakarta.ejb.Local;

import java.sql.Connection;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * Metodos de consultas y de guardados a las diferentes entidades.
 *
 * @author AngelNavarro
 */
@Local
public interface Entitymanager {

    /**
     * @param <T>
     * @param entity
     * @param id
     * @return
     */
    public <T extends Object> T find(Class<T> entity, Object id);

    /**
     * @param <T>
     * @param entity
     * @return
     */
    public <T extends Object> List<T> findAll(Class<T> entity);

    /**
     * Ejemplo this.find("SELECT c FROM CatEdfProp c WHERE c.id = :id", new
     * String[]{"id"}, new Object[]{12L})
     *
     * @param query Sentencia hql
     * @param par   Nombre de parametro
     * @param val   Valores
     * @return
     */
    public Object find(String query, String[] par, Object[] val);

    /**
     * @param query
     * @return
     */
    public List findAll(String query);

    /**
     * @param query
     * @param par
     * @param val
     * @return
     */
    public Object findNoProxy(String query, String[] par, Object[] val);

    /**
     * @param query
     * @param par
     * @param val
     * @return
     */
    public List findAll(String query, String[] par, Object[] val);

    /**
     * @param <T>
     * @param entity
     * @return
     */
    public <T> List<T> findAllEntCopy(Class<T> entity);

    /**
     * @param query
     * @param par
     * @param val
     * @return
     */
    public List findAllEntCopy(String query, String[] par, Object[] val);

    /**
     * @param query
     * @return
     */
    public List findAllEntCopy(String query);

    /**
     * @param <T>
     * @param o
     * @return
     */
    public <T> T persist(Object o);

    /**
     * @param entity
     * @return
     */
    public Object saveAll(Object entity);

    /**
     * @param o
     * @return
     */
    public boolean delete(Object o);

    /**
     * @param o
     * @return
     */
    public boolean update(Object o);

    /**
     * Ejecuta query nativo
     *
     * @param query los parametros debe estar con ?1, ?2...
     * @param val
     * @return
     */
    public boolean executeNativeQuery(String query, Object[] val);

    /**
     * Consulta los datos incluidos en la consulta
     *
     * @param <T>
     * @param query  Query nativo los parametros debe estar con ?1, ?2...
     * @param val    values de la consulta
     * @param entity Objecto a transformar
     * @return
     */
    public <T> List<T> nativeQuery(String query, Object[] val, Class<T> entity);

    /**
     * @param query
     * @return
     */
    public Object getNativeQuery(String query);

    /**
     * @param query
     * @param val
     * @return
     */
    public Object getNativeQuery(String query, Object[] val);

    /**
     * @param query
     * @return
     */
    public List getSqlQuery(String query);

    /**
     * @param query
     * @param params
     * @param values
     * @return
     */
    public List<Object[]> getManyColumnsResults(String query, String[] params, Object[] values);

    /**
     * @param query
     * @return
     */
    public List<Object[]> getManyColumnsResults(String query);

    /**
     * @param query
     * @param entitiesNames
     * @param entities
     * @return
     */
    public List findAllByEntities(String query, String[] entitiesNames, Object[] entities);

    /**
     * @param entities
     * @return
     */
    public boolean saveList(List entities);

    /**
     * @param entities
     * @return
     */
    public boolean deleteList(Collection entities);

    /**
     * @param query
     * @return
     */
    public Object find(String query);

    /**
     * @param query
     * @param par
     * @param val
     * @param first
     * @param max
     * @return
     */
    public List findFirstAndMaxResult(String query, String[] par, Object[] val, Integer first, Integer max);

    /**
     * @param <T>
     * @param entity
     * @param order
     * @param prior
     * @return
     */
    public <T> List<T> findAllOrdered(Class<T> entity, String[] order, Boolean[] prior);

    /**
     * @param <T>
     * @param entity
     * @param order
     * @param prior
     * @return
     */
    public <T> List<T> findAllOrdEntCopy(Class<T> entity, String[] order, Boolean[] prior);

    /**
     * @param <T>
     * @param entity
     * @param paramt
     * @return
     */
    public <T> T findObjectByParameter(Class entity, Map<String, Object> paramt);

    /**
     * Por default el order es desc
     *
     * @param <T>
     * @param entity Entiti class
     * @param order  Nombre de Los campos a ordenar
     * @param ascDes True ordena Asc, False o Null Desc.
     * @return
     */
    public <T> List<T> findAllObjectOrder(Class entity, String[] order, Boolean ascDes);

    /**
     * @param <T>
     * @param entity
     * @param paramt
     * @return
     */
    public <T> List<T> findObjectByParameterList(Class entity, Map<String, Object> paramt);

    public <T> List<T> findObjectEntCopyList(Class entity, Map<String, Object> paramt);

    /**
     * @param <T>
     * @param entity
     * @param paramt
     * @param order
     * @param ascDes
     * @return
     */
    public <T> List<T> findObjectByParameterOrderList(Class entity, Map<String, Object> paramt, String[] order, Boolean ascDes);

    /**
     * @param query
     * @param paramt
     * @return
     */
    public Object findObjectByParameter(String query, Map<String, Object> paramt);

    /**
     * @param function
     * @param paramt
     * @param tipoVoid
     * @return
     */
    public Object executeFunction(String function, Map<String, Object> paramt, Boolean tipoVoid);

    /**
     * @param function
     * @param paramt
     * @param tipoVoid
     * @return
     */
    public Object executeFunction(String function, List<Object> paramt, Boolean tipoVoid);

    /**
     * @param ente
     * @return
     */
    public CatEnte guardarEnteCorreosTlfns(CatEnte ente);

    /**
     * @param ente
     * @return
     */
    public CatEnte guardarEnteCorreosTlfnos(CatEnte ente);

    /**
     * @param ente
     * @return
     */
    public Boolean editarEnteCorreosTlfns(CatEnte ente);

    /**
     * @param roles
     * @return
     */
    public List<AclUser> getTecnicosByRol(List<Long> roles);

    /**
     * @param alreq
     * @return
     */
    public RespuestaAcceso checkAccessLevel(AccessLevelRequest alreq);

    /**
     * @param query
     * @return
     */
    public Object getNativeQueryPropietarios(String query);

    public <T> List<T> nativeQuery1(String query, Object[] val, String mapping);

    public Connection getConnection();


    List findAll(BusquedaModel model, Class clazz);

}
