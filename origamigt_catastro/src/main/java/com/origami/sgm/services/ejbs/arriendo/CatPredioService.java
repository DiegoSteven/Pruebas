/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.arriendo;

import com.origami.app.config.CONFIG;
import com.origami.common.service.AbstractService;
import com.origami.sgm.entities.CatPredio;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.logging.Logger;

/**
 *
 * @author ORIGAMI
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class CatPredioService extends AbstractService<CatPredio> {

    private static final Logger LOG = Logger.getLogger(FichaMercadoService.class.getName());
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = CONFIG.PERSISTENCE_UNIT)
    private EntityManager em;

    public CatPredioService() {
        super(CatPredio.class);
    }

    

}
