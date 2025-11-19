/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.acl.entity;

import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.SequenceGenerator;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;

/**
 *
 * @author Fernando
 */


//@GenericGenerator(name=SchemasConfig.APPUNISEQ_ORM, strategy = "sequence",
//    parameters = {
//        @Parameter(name="sequence", value = SchemasConfig.APP1+"."+SchemasConfig.APPUNISEQ_DB) })
public class AclUrl implements Serializable {

    private static final long serialVersionUID = 1L;

    
    //
    
    
    
    
    private Long id;

    
    
    private String url;

    
    private Collection<AclUrlHasRol> urlHasRolColl;

    
    
    private Boolean sisEnabled = true;

    /**
     *
     */
    public AclUrl() {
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
    public String getUrl() {
        return url;
    }

    /**
     *
     * @param url
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     *
     * @return
     */
    public Collection<AclUrlHasRol> getUrlHasRolColl() {
        return urlHasRolColl;
    }

    /**
     *
     * @param urlHasRolColl
     */
    public void setUrlHasRolColl(Collection<AclUrlHasRol> urlHasRolColl) {
        this.urlHasRolColl = urlHasRolColl;
    }

    /**
     *
     * @return
     */
    public Boolean getSisEnabled() {
        return sisEnabled;
    }

    /**
     *
     * @param sisEnabled
     */
    public void setSisEnabled(Boolean sisEnabled) {
        this.sisEnabled = sisEnabled;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 13 * hash + Objects.hashCode(this.id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final AclUrl other = (AclUrl) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        return true;
    }

}
