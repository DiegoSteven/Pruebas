/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.acl.service;

import com.origami.sgm.acl.AccessLevelRequest;
import com.origami.sgm.acl.RespuestaAcceso;
import com.origami.sgm.acl.entity.AclUrl;
import com.origami.sgm.entities.AclRol;
import java.util.List;
import jakarta.ejb.Local;

/**
 *
 * @author Fernando
 */
@Local
public interface AclCache {

    /**
     *
     * @param url
     * @param idUser
     * @param rolesIds
     * @return
     */
    Boolean checkAccess(String url, Long idUser, List<Long> rolesIds);

    /**
     *
     */
    void clear();

    /**
     *
     * @return
     */
    public Boolean getEnabled();

    /**
     *
     * @param enabled
     */
    public void setEnabled(Boolean enabled);

    /**
     *
     * @param urlEnt
     * @return
     */
    public List<AclRol> getRoles_url(AclUrl urlEnt);

    /**
     *
     * @param idUrl
     * @return
     */
    public List<AclRol> getRoles_url(Long idUrl);

    /**
     *
     * @param alreq
     * @return
     */
    public RespuestaAcceso checkAccessLevel(AccessLevelRequest alreq);

}
