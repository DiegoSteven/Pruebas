/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.common.service.interfaces;

import com.origami.common.models.commons.Token;

import jakarta.ejb.Local;
import jakarta.servlet.http.Cookie;
import java.util.List;

/**
 *
 * @author anava
 */
@Local
public interface RestService {
    
    public Object methodGET(String url, Class resultClazz);

    public List methodListGET(String url, Class resultClazz);

    /**
     *
     * @param data el objecto a grabar o a consultar
     * @param url la url a donde e consultará
     * @param resultClass la clase que devuelve el servicio web
     * @return El objeto del webservice
     */
    public Object methodPOST(Object data, String url, Class resultClass);

    /**
     *
     * @param data el objecto a grabar o a consultar
     * @param url la url a donde e consultará
     * @param resultClass la clase que devuelve el servicio web
     * @return listado de objetos del webservice
     */
    public List methodListPOST(Object data, String url, Class resultClass);

    public List methodListPOST(List data, String url, Class resultClass);

    public Object methodPUT(Object data, String url, Class resultClass);

    public List methodListPUT(List data, String url, Class resultClass);

    public Object methodPOST(String url, Class resultClass);

    public List methodListPOST(String url, Class resultClass);

    public Token autenticate(String user, String pass);

    public Token autenticateActiveDirectory(String user, String pass);

    public Object methodPOSTwithouAuth(Object data, String url, Class resultClass);

    public Object methodPOSTwithouAuth(String url, Class resultClass);

    public Object methodGETwithouAuth(String url, Class resultClazz);

    public Object methodPUTwithouAuth(Object data, String url, Class resultClass);

    /**
     *
     * @param data puede ser cualquier objeto pero en el lado del backend se
     * debe configurar que objeto se recibira
     * @param indice son los datos de la indexacion del documento
     * @param filename el nombre del archivo
     * @param formato el formato del archivo pdf - imagen - etc
     * @param file el archvo en bytes
     * @param url la url para guardar
     * @param resultClass que modelo devolverá
     * @return
     */
    public Object methodUploadFile(Object data, Object indice, String formato, String filename, byte[] file, String url, Class resultClass);

    public Object methodPOSTJs(String data, String url, Class resultClass);

    public Token autenticateToken(Cookie appKey);

    /**
     *
     * @param data el objecto a grabar o a consultar
     * @param url la url a donde e consultará
     * @param resultClass la clase que devuelve el servicio web
     * @return El objeto del webservice
     */
    public Object methodDelete(Object data, String url, Class resultClass);

    
}
