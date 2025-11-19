package com.origami.catastro.extras.procesos.ventanilla.services;

import com.origami.common.models.commons.Busqueda;
import com.origami.common.models.commons.RespuestaWs;
import com.origami.common.service.interfaces.RestService;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.sgm.entities.models.Usuario;
import com.origami.sgm.entities.view.GuardarModel;
import com.origami.catastro.extras.procesos.ventanilla.models.MensajeSms;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;

import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Stateless
@Dependent
public class AppServices {
    @Inject
    RestService service;

    public Usuario consultarUsuarioXpersona(Long persona) {
        return (Usuario) service.methodPOST(new RespuestaWs(persona), SisVars.wsZull + "/servicios/ibarra/api/suarioXpersona", Usuario.class);
    }

    public Persona buscarPersona(Persona persona) {
        try {
            Persona p = (Persona) service.methodPOST(persona, SisVars.wsAdministrativo + "cliente/consultar", Persona.class);
            if (p != null) {
                return p;
            }
            if (Utils.isNotEmptyString(persona.getNumIdentificacion())) {
                Busqueda busqueda = Busqueda.builder("Persona")
                        .where("numIdentificacion", persona.getNumIdentificacion()).unicoResultado(Boolean.TRUE).build();
                p = (Persona) service.methodPOST(busqueda,
                        SisVars.wsAdministrativo.concat("busquedas/findBy"), Persona.class);
                return p;
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return null;
    }

    public RespuestaWs guardarEntity(Object obj, String ws) {
        try {
            GuardarModel gm = new GuardarModel(obj.getClass().getSimpleName());
            gm.setData(Utils.toJson(obj));
            return (RespuestaWs) service.methodPOST(gm, ws + "busquedas/save/entiti", RespuestaWs.class);
        } catch (Exception e) {
            e.printStackTrace();
            return new RespuestaWs(Boolean.TRUE, e.getMessage());
        }
    }

    public Persona consultarPersonaXid(Long personaId) {
        return (Persona) service.methodPOST(SisVars.wsAdministrativo + "cliente/consultarSolicitante/" + personaId, Persona.class);
    }

    public void enviarSms(MensajeSms mensajeSms) {
        try {
            service.methodPOST(mensajeSms, SisVars.wsSms + "message/send", RespuestaWs.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
