package com.origami.catastro.extras.procesos.ventanilla.services;

import com.origami.common.models.Correo;
import com.origami.common.models.commons.RespuestaWs;
import com.origami.common.service.RestServiceEjb;
import com.origami.app.config.SisVars;

import jakarta.ejb.*;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@Singleton(name = "asyncEjb")
@ApplicationScoped

public class AsyncServices {

    @Asynchronous
    @Lock(LockType.READ)
    @AccessTimeout(-1)
    public void enviarCorreos(List<Correo> correos) {
        if (correos != null && correos.size() > 0) {
            for (Correo correo : correos) {
                new RestServiceEjb().methodPOSTwithouAuth(correo, SisVars.wsMail + "enviarCorreo", RespuestaWs.class);
            }
        }
    }

    @Asynchronous
    @Lock(LockType.READ)
    @AccessTimeout(-1)
    public void enviarCorreo(Correo correo) {
        try {
            new RestServiceEjb().methodPOSTwithouAuth(correo, SisVars.wsMail + "enviarCorreo", RespuestaWs.class);
        } catch (Exception e) {
        }
    }
}
