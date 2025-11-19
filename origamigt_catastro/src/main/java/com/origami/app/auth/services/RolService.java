/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.auth.services;

import com.origami.common.service.AbstractService;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.AclRol;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.GeDepartamento;
import jakarta.ejb.Stateless;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Angel Navarro
 */
@Stateless
@jakarta.enterprise.context.Dependent
public class RolService extends AbstractService<AclRol> {

    private static final Logger LOG = Logger.getLogger(RolService.class.getName());

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    public RolService() {
        super(AclRol.class);
    }


    /**
     * @param rol
     * @return
     */
    public AclRol save(AclRol rol) {
        if (rol != null) {
            if (rol.getId() == null) {
                rol.setEstado(true);
                return this.create(rol);
            } else {
                this.edit(rol);
                return rol;
            }
        }
        return null;
    }

    /**
     * @param ua
     * @return
     */
    public List<AclRol> rolesUnidadAdministrativa(GeDepartamento ua) {
        try {
//            return this.findByNamedQuery("Rol.findByUnidadAdministrativa", new Object[]{ua});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
        return null;
    }

    /**
     * @param rol
     * @return
     */
    public boolean existe(AclRol rol) {
        if (rol.getId() == null) {
            AclRol r = findByNamedQuery1("Rol.findByNombre", rol.getNombre());
            return (r != null);
        } else {
            AclRol r = findByNamedQuery1("Rol.findByNombreDistinctId", rol.getNombre(), rol.getId());
            return (r != null);
        }
    }

    public List<AclUser> buscarUsuarioRol(String nombreRol) {
        AclRol rb = new AclRol();
        rb.setEstado(true);
        rb.setEsSubDirector(null);
        rb.setIsDirector(null);
        rb.setNombre(nombreRol);
        List<AclRol> rols = findByExample(rb);
        if (Utils.isEmpty(rols)) {
            return null;
        }
        AclRol r = rols.get(0);
        if (r != null) {
            if (Utils.isNotEmpty(r.getAclUserCollection())) {
                List<AclUser> users = new ArrayList<>();
                for (AclUser u : r.getAclUserCollection()) {
                    if (Boolean.TRUE.equals(u.getSisEnabled()) && u.getEnte() != null) {
                        users.add(u);
                    }
                }
                return users;
            }
        }
        return null;
    }

}
