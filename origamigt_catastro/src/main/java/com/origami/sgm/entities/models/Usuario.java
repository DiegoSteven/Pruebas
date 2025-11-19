/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.entities.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;

/**
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class Usuario implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String usuario;
    private String pass;
    private boolean sisEnabled;
    private Boolean userIsDirector;
    private String rutaImagen;
    private String imagenPerfil;
    private Boolean esSuperUser = false;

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
    public String getUsuario() {
        return usuario;
    }

    /**
     *
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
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
    public boolean isSisEnabled() {
        return sisEnabled;
    }

    /**
     *
     * @param sisEnabled
     */
    public void setSisEnabled(boolean sisEnabled) {
        this.sisEnabled = sisEnabled;
    }

    /**
     *
     * @return
     */
    public Boolean getUserIsDirector() {
        return userIsDirector;
    }

    /**
     *
     * @param userIsDirector
     */
    public void setUserIsDirector(Boolean userIsDirector) {
        this.userIsDirector = userIsDirector;
    }

    /**
     *
     * @return
     */
    public String getRutaImagen() {
        return rutaImagen;
    }

    /**
     *
     * @param rutaImagen
     */
    public void setRutaImagen(String rutaImagen) {
        this.rutaImagen = rutaImagen;
    }

    /**
     *
     * @return
     */
    public String getImagenPerfil() {
        return imagenPerfil;
    }

    /**
     *
     * @param imagenPerfil
     */
    public void setImagenPerfil(String imagenPerfil) {
        this.imagenPerfil = imagenPerfil;
    }

    /**
     *
     * @return
     */
    public Boolean getEsSuperUser() {
        return esSuperUser;
    }

    /**
     *
     * @param esSuperUser
     */
    public void setEsSuperUser(Boolean esSuperUser) {
        this.esSuperUser = esSuperUser;
    }

}
