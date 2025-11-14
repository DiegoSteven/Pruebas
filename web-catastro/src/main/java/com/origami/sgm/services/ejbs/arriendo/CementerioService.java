/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.arriendo;

import com.modulo.catastro.entities.CemInventario;
import com.modulo.catastro.services.AbstractService;

/**
 * @author eduar
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class CementerioService extends AbstractService<CemInventario> {


    public CementerioService() {
        super(CemInventario.class);
    }

}
