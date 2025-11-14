/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.services;

import com.modulo.catastro.entities.AclLogin;
import jakarta.ejb.Stateless;

/**
 * @author gutya
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class AclLoginService extends AbstractService<AclLogin> {

    /**
     *
     */
    public AclLoginService() {
        super(AclLogin.class);
    }


}
