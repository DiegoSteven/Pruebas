/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.acl;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Fernando
 */
public class AccessLevelRequest implements Serializable {

    private String urlAcceso;

    private Long idUser;
    private String usuario;
    private List<Long> rolesIds;
    private Boolean esSuperUser = false;

    /**
     *
     */
    public AccessLevelRequest() {
    }

    /**
     *
     * @return
     */
    public Long getIdUser() {
        return idUser;
    }

    /**
     *
     * @param idUser
     */
    public void setIdUser(Long idUser) {
        this.idUser = idUser;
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
    public List<Long> getRolesIds() {
        return rolesIds;
    }

    /**
     *
     * @param rolesIds
     */
    public void setRolesIds(List<Long> rolesIds) {
        this.rolesIds = rolesIds;
    }

    /**
     *
     * @return
     */
    public String getUrlAcceso() {
        return urlAcceso;
    }

    /**
     *
     * @param urlAcceso
     */
    public void setUrlAcceso(String urlAcceso) {
        this.urlAcceso = urlAcceso;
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
        if (esSuperUser == null) {
            this.esSuperUser = false;
        }
        this.esSuperUser = esSuperUser;
    }

}
