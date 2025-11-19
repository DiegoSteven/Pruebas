/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.arriendo;

import com.origami.app.config.CONFIG;
import com.origami.common.service.AbstractService;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.Mercado;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ORIGAMI
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class MercadoService extends AbstractService<Mercado> {

    private static final Logger LOG = Logger.getLogger(MercadoService.class.getName());
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = CONFIG.PERSISTENCE_UNIT)
    private EntityManager em;

    public MercadoService() {
        super(Mercado.class);
    }

    

    public List<Mercado> getMercadosActivos() {
        try {
            return (List<Mercado>) em.createQuery("SELECT m FROM Mercado m WHERE m.estado = TRUE").getResultList();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            return null;
        }
    }

    public CatPredio buscarPredioClaveCatastral(String claveCatastral) {
        List<CatPredio> prediosMatrizMercado = new ArrayList<>();
        CatPredio mercado = new CatPredio();
        try {
            prediosMatrizMercado = (List<CatPredio>) em.createQuery("SELECT a from CatPredio as a where a.claveCat = ?1 and a.propiedadHorizontal = false and a.estado='A' ").setParameter(1, claveCatastral).getResultList();
            if (!prediosMatrizMercado.isEmpty()) {
                mercado = prediosMatrizMercado.get(0);
            } else {
                mercado = null;
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            return null;
        }
        return mercado;
    }
}
