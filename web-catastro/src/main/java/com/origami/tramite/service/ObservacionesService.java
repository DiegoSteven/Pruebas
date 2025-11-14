/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.tramite.service;

import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.entities.Observaciones;
import com.modulo.catastro.services.AbstractService;
import com.modulo.catastro.session.UserSession;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.inject.Inject;

import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author gutya
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class ObservacionesService extends AbstractService<Observaciones> {

    private static final Logger LOG = Logger.getLogger(ObservacionesService.class.getName());

    @Inject
    private UserSession us;

    /**
     *
     */
    public ObservacionesService() {
        super(Observaciones.class);
    }


    /**
     * @param tramite
     * @param usuario
     * @param textObs
     * @param tarea
     * @return
     */
    public Observaciones guardarObservaciones(HistoricoTramites tramite, String usuario, String textObs, String tarea) {
        try {
            Observaciones obs = new Observaciones();
            obs.setEstado(Boolean.TRUE);
            obs.setFecCre(new Date());
            obs.setIdTramite(tramite);
            obs.setObservacion(textObs);
            obs.setTarea(tarea);
            obs.setUserCre(usuario);
            return create(obs);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, tarea, e);
        }
        return null;
    }

    /**
     * @param tramite
     * @param textObs
     * @param tarea
     * @return
     */
    public Observaciones guardarObservaciones(HistoricoTramites tramite, String textObs, String tarea) {
        try {
            Observaciones obs = new Observaciones();
            obs.setEstado(Boolean.TRUE);
            obs.setFecCre(new Date());
            obs.setIdTramite(tramite);
            obs.setObservacion(textObs);
            obs.setTarea(tarea);
            obs.setUserCre(us.getName_user());
            obs = create(obs);
            return obs;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Save obs " + tarea, e);
        }
        return null;
    }

    /**
     * @param obs
     */
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void save(Observaciones obs) {
        obs.setId(null);
        create(obs);
    }

    /**
     * Busca todas las observaciones de un tramite.
     *
     * @param tramite {@link HistoricoTramites} a buscar las observaciones
     *                ingresadas
     * @return Lista de las observaciones asociadas al tramite.
     */
    public List<Observaciones> findAllTramite(HistoricoTramites tramite) {
        try {
            return this.findByExample(new Observaciones(tramite));
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Save obs " + tramite, e);
        }
        return null;
    }
}
