/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.auth.services;

import com.origami.app.config.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;
import com.origami.catastro.extras.procesos.ventanilla.models.TareaVariable;
import com.origami.catastro.extras.procesos.ventanilla.services.BpmnService;
import com.origami.common.models.commons.UsuarioInicioSesion;
import com.origami.common.service.AbstractService;
import com.origami.common.service.interfaces.RestService;
import com.origami.procesos.TareasPendientes;
import com.origami.session.UserSession;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatEnte;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Angel Navarro
 */
@Stateless
@Transactional
public class UsuarioService extends AbstractService<AclUser> {

    private static final Logger LOG = Logger.getLogger(UsuarioService.class.getName());

    private EntityManager em;
    @Inject
    private RestService restService;
    @Inject
    private UserSession userSession;
    @Inject
    private BpmnService bpmnService;

    /**
     *
     */
    public UsuarioService() {
        super(AclUser.class);
    }


    public void cargarServidor(Persona p) {
        try {
            try {
                UsuarioInicioSesion usuarioInicioSesion = (UsuarioInicioSesion) restService.methodPOST(
                        p,
                        SisVars.wsSeguridad.concat("usuario/identificacion"),
                        UsuarioInicioSesion.class
                );
                if (usuarioInicioSesion != null) {
                    userSession.setUsuarioErp(usuarioInicioSesion);
                    userSession.setServidor(usuarioInicioSesion.getServidor());
                }
            } catch (Exception throwable) {
                Logger.getLogger(TareasPendientes.class.getName())
                        .log(Level.SEVERE, "Error loading Servidor datos: " + throwable.getMessage(), throwable);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void cargarFirmaServidor(String idServidor) {
        try {
            try {
                com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica firmaElectronica =
                        (com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica) restService.methodGET(
                                SisVars.wsDocs + "firmaElectronica/find?usuario.referenceId=" + idServidor,
                                com.origami.catastro.extras.procesos.ventanilla.models.FirmaElectronica.class
                        );
                if (firmaElectronica != null) {
                    userSession.setFirmaElectronicaws(firmaElectronica);
                }
            } catch (Exception throwable) {
                Logger.getLogger(TareasPendientes.class.getName())
                        .log(Level.SEVERE, "Error loading Servidor datos: " + throwable.getMessage(), throwable);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @param user
     * @return
     */
    public AclUser findByUsuario(String user) {
        try {
//            AclUser usuario = (AclUser) getEntityManager().createQuery("SELECT d FROM AclUser d WHERE d.usuario=:user AND d.sisEnabled = TRUE")
//                    .setParameter("user", user).getSingleResult();
//            return usuario;

        } catch (NoResultException e) {
            return null;
        }
        return null;
    }

    /**
     * @param usuario
     * @return
     */
    public AclUser save(AclUser usuario) {
        try {
            if (usuario.getId() == null) {
                if (usuario.getEstado() == null) {
                    usuario.setEstado(Boolean.TRUE);
                }
                usuario = this.create(usuario);
            } else {
                try {
                    this.edit(usuario);
                } catch (EntityNotFoundException e) {
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Guardar usuario", e);
        }
        return usuario;
    }

    /**
     * @param identificacion
     * @return
     */
    public AclUser findByIdentificacion(String identificacion) {
        return findByNamedQuery1("AclUser.findByFuncionarioIdentifivacion", new Object[]{identificacion});
    }

    /**
     * @param identificacion
     * @return
     */
    public CatEnte findByIdentificacione(String identificacion) {
        return findByNamedQuery1("CatEnte.findByCiRuc", new Object[]{identificacion});
    }

    /**
     * @return
     */
    public List<AclUser> findAllOrderActivos() {
        try {
            return findByNamedQuery("AclUser.findByEstado", (Object[]) null);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Eliminar usuario roles", e);
        }
        return null;
    }

    public List<AclUser> findAllUsuariosActivosConTareas() {
        try {
            List<AclUser> listaUsuarios = findByNamedQuery("AclUser.findByEstado", (Object[]) null);

            for (AclUser u : listaUsuarios) {
                u.setTareaAsignada(bpmnService.tareasXusuario(new TareaVariable(u.getUsuario())));
            }
            return listaUsuarios;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Buscar usuarios por tareas", e);
        }
        return null;
    }


}
