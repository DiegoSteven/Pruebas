/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.inquilinato;

import com.origami.app.config.CONFIG;
import com.origami.common.service.AbstractService;
import com.origami.sgm.entities.CatalogoItemInquilinato;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author ORIGAMIEC
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class CatalogoItemInquilinatoService extends AbstractService<CatalogoItemInquilinato> {

    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = CONFIG.PERSISTENCE_UNIT)
    private EntityManager em;

    public CatalogoItemInquilinatoService() {
        super(CatalogoItemInquilinato.class);
    }

    
}
