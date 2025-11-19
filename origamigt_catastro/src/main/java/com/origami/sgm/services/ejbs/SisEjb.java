/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs;

import com.origami.common.util.EjbUtil;
import com.origami.sgm.acl.service.AclCache;
import com.origami.entitymanager.Entitymanager;

/**
 * Obtiene la Ejb {@link Entitymanager}, ademas tambien el {@link AclCache},
 * utils para las clase normales donde se realizan transacciones y no son ningun
 * tipo de bean
 *
 * @author Fernando
 */
public abstract class SisEjb {

    /**
     *
     * @return
     */
    public static Entitymanager aclService() {
        return (Entitymanager) EjbUtil.getEjb("manager");
    }

    /**
     *
     * @return
     */
    public static AclCache aclCacheServ() {
        return (AclCache) EjbUtil.getEjb("AclCacheServ");
    }

}
