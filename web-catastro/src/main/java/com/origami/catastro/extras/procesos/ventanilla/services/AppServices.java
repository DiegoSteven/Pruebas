package com.origami.catastro.extras.procesos.ventanilla.services;

import com.modulo.catastro.entities.models.Usuario;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.GuardarModel;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.procesos.ventanilla.models.MensajeSms;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

import java.io.Serializable;

@Stateless
@Dependent
public class AppServices implements Serializable {
    private static final long serialVersionUID = 1L;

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
                BusquedaModel busqueda =  BusquedaModel.builder("Persona")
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
