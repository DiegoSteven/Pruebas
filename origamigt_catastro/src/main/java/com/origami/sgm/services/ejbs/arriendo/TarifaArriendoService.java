/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.arriendo;

import com.origami.app.config.CONFIG;
import com.origami.common.service.AbstractService;
import com.origami.sgm.entities.Mercado;
import com.origami.sgm.entities.TarifasArriendo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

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
public class TarifaArriendoService extends AbstractService<TarifasArriendo> {

    private static final Logger LOG = Logger.getLogger(TarifaArriendoService.class.getName());
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = CONFIG.PERSISTENCE_UNIT)
    private EntityManager em;

    public TarifaArriendoService() {
        super(TarifasArriendo.class);
    }

    

    public Boolean findRelacionados(TarifasArriendo tarifasArriendo) {
//        try {
//            Query query = em.createQuery("SELECT l FROM Locales l WHERE l.estado = true AND l.idTarifa = ?1 AND l.estadoLocal = FALSE")
//                    .setParameter(1, tarifasArriendo);
//            List<Locales> resultado = (List<Locales>) query.getResultList();
//            return resultado != null && !resultado.isEmpty();
//        } catch (NoResultException e) {
            return false;
//        }
    }

    public List<TarifasArriendo> getTarifasList() {
        try {
            Query query = em.createQuery("SELECT ta FROM TarifasArriendo ta WHERE ta.estado = TRUE ORDER BY ta.codigo ASC");
            List<TarifasArriendo> resultado = (List<TarifasArriendo>) query.getResultList();
            return resultado;
        } catch (NoResultException e) {
            return new ArrayList<>();
        }
    }

    public List<TarifasArriendo> getTarifasList(Mercado mc) {
        try {
            Query query = em.createQuery("SELECT ta FROM TarifasArriendo ta WHERE ta.estado = TRUE AND ta.mercado=:mercado ORDER BY ta.codigo ASC")
                    .setParameter("mercado", mc);
            List<TarifasArriendo> resultado = (List<TarifasArriendo>) query.getResultList();
            return resultado;
        } catch (NoResultException e) {
            return new ArrayList<>();
        }
    }

    public List<Mercado> getMercadosActivos() {
        List<Mercado> mercados = new ArrayList<>();
        try {
            Query query = em.createQuery("SELECT m FROM Mercado m where m.estado = TRUE ");
            mercados = (List<Mercado>) query.getResultList();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            return null;
        }
        return mercados;
    }

    public Long getMaxcodigo(Mercado mc, TarifasArriendo tr) {
        try {

            return null;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            return null;
        }
    }
}
