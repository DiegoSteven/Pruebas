/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.services.interfaces;


import com.modulo.catastro.models.GuardarModel;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.session.Token;
import jakarta.ejb.Local;
import jakarta.faces.context.ExternalContext;
import jakarta.servlet.http.Cookie;

import java.util.List;

/**
 * @author jesus
 */
@Local
public interface RestService {

    public Object methodGET(String url, Class resultClazz);

    /**
     * @param data        el objecto a grabar o a consultar
     * @param url         la url a donde e consultará
     * @param resultClass la clase que devuelve el servicio web
     * @return El objeto del webservice
     */
    public Object methodPOST(Object data, String url, Class resultClass);

    /**
     * @param data        el objecto a grabar o a consultar
     * @param url         la url a donde e consultará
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

    public Object methodUploadFile(Object data, Object indice, String formato, String filename, byte[] file, String url, Class resultClass);

    //
//    public Object methodPOSTJs(String data, String url, Class resultClass);
//
    public Token autenticateToken(Cookie appKey);
//
//    /**
//     *
//     * @param data el objecto a grabar o a consultar
//     * @param url la url a donde e consultará
//     * @param resultClass la clase que devuelve el servicio web
//     * @return El objeto del webservice
//     */
//    public Object methodDelete(Object data, String url, Class resultClass);

    public Object methodPOST(Object data, String url, Class resultClass, ExternalContext ec);

    RespuestaWs guardarEntity(GuardarModel md);

    public List methodListGET(String url, Class resultClazz);
}
