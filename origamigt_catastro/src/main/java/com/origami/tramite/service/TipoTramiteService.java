/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.tramite.service;

import com.origami.common.service.AbstractService;
import com.origami.session.UserSession;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.GeTipoTramite;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author gutya
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class TipoTramiteService extends AbstractService<GeTipoTramite> {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(TipoTramiteService.class.getName());

    

    @Inject
    private UserSession userSession;

    /**
     *
     */
    public TipoTramiteService() {
        super(GeTipoTramite.class);
    }

    /**
     *
     * @param tipoTramite
     * @return
     */
    public GeTipoTramite save(GeTipoTramite tipoTramite) {
        try {
            if (tipoTramite.getId() == null) {
                GeTipoTramite tipoT = this.create(tipoTramite);
                return tipoT;
            } else {
                this.edit(tipoTramite);
                return tipoTramite;
            }
        } catch (Exception e) {
            Logger.getLogger(TipoTramiteService.class.getName()).log(Level.SEVERE, "guardar proceso", e);
        }
        return null;
    }

    /**
     *
     * @return
     */
    

    /**
     *
     * @param unidadAdministrativa
     * @return
     */
    public List<GeTipoTramite> findByUnidad(GeDepartamento unidadAdministrativa) {
        if (unidadAdministrativa == null) {
            Map<String, String> orders = new HashMap<>();
            orders.put("descripcion", "ASC");
            return this.findAllOrder(orders);
        } else {
            if (unidadAdministrativa.getId() == null) {
                Map<String, String> orders = new HashMap<>();
                orders.put("descripcion", "ASC");
                return this.findAllOrder(orders);
            } else {
                return this.findByNamedQuery("TipoTramite.unidadAdministrativa", unidadAdministrativa);
            }
        }
    }

    /**
     *
     * @param codigo
     * @return
     */
    public GeTipoTramite findByCodigo(String codigo) {
        try {
            return this.findByNamedQuery1("TipoTramite.abreviatura", codigo);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, codigo, e);
        }
        return null;
    }

}
