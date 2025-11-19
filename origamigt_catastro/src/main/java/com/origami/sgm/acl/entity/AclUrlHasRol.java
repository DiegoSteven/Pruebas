/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.acl.entity;

import com.origami.sgm.database.SchemasConfig;
import com.origami.sgm.entities.AclRol;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 *
 * @author Fernando
 */


public class AclUrlHasRol implements Serializable {

    private static final long serialVersionUID = 1L;



    


    private Long id;

    
    
    private AclUrl url;

    
    
    private AclRol rol;

    /**
     *
     */
    public AclUrlHasRol() {
    }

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
    public AclUrl getUrl() {
        return url;
    }

    /**
     *
     * @param url
     */
    public void setUrl(AclUrl url) {
        this.url = url;
    }

    /**
     *
     * @return
     */
    public AclRol getRol() {
        return rol;
    }

    /**
     *
     * @param rol
     */
    public void setRol(AclRol rol) {
        this.rol = rol;
    }

}
