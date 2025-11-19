/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.restful.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;
import java.util.Collection;

/**
 * Modelo de datos para webservices de incio de session al sistema
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class Acceso implements Serializable {

    private Long id;
    private String user;
    private String pass;
    private String descripcion;
    private String identificacion;
    private boolean estado;
    private String mensaje;
    private Collection<Roles> roles;
    private Collection<Departamentos> departamentos;
    private static final long serialVersionUID = 1L;

    /**
     *
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getUser() {
        return user;
    }

    /**
     *
     * @param user
     */
    public void setUser(String user) {
        this.user = user;
    }

    /**
     *
     * @return
     */
    public String getPass() {
        return pass;
    }

    /**
     *
     * @param pass
     */
    public void setPass(String pass) {
        this.pass = pass;
    }

    /**
     *
     * @return
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     *
     * @param descripcion
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     *
     * @return
     */
    public String getIdentificacion() {
        return identificacion;
    }

    /**
     *
     * @param identificacion
     */
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    /**
     *
     * @return
     */
    public boolean getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     *
     * @param mensaje
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    /**
     *
     * @return
     */
    public Collection<Roles> getRoles() {
        return roles;
    }

    /**
     *
     * @param roles
     */
    public void setRoles(Collection<Roles> roles) {
        this.roles = roles;
    }

    /**
     *
     * @return
     */
    public Collection<Departamentos> getDepartamentos() {
        return departamentos;
    }

    /**
     *
     * @param departamentos
     */
    public void setDepartamentos(Collection<Departamentos> departamentos) {
        this.departamentos = departamentos;
    }

}
