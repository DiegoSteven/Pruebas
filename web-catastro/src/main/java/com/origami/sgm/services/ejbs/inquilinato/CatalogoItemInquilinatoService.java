/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.inquilinato;

import com.modulo.catastro.entities.CatalogoItemInquilinato;
import com.modulo.catastro.services.AbstractService;

/**
 * @author ORIGAMIEC
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class CatalogoItemInquilinatoService extends AbstractService<CatalogoItemInquilinato> {

    private static final long serialVersionUID = 1L;

    public CatalogoItemInquilinatoService() {
        super(CatalogoItemInquilinato.class);
    }


}
