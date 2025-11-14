package com.origami.catastro.extras.procesos.ventanilla.services;

import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.session.Correo;
import com.modulo.catastro.services.RestEjb;
import com.modulo.catastro.utils.SisVars;
import jakarta.ejb.*;
import jakarta.enterprise.context.ApplicationScoped;

import java.io.Serializable;
import java.util.List;

@Singleton(name = "asyncEjb")
@ApplicationScoped
public class AsyncServices implements Serializable {
    private static final long serialVersionUID = 1L;

    @Asynchronous
    @Lock(LockType.READ)
    @AccessTimeout(-1)
    public void enviarCorreos(List<Correo> correos) {
        if (correos != null && correos.size() > 0) {
            for (Correo correo : correos) {
                new RestEjb().methodPOSTwithouAuth(correo, SisVars.wsMail + "enviarCorreo", RespuestaWs.class);
            }
        }
    }

    @Asynchronous
    @Lock(LockType.READ)
    @AccessTimeout(-1)
    public void enviarCorreo(Correo correo) {
        try {
            new RestEjb().methodPOSTwithouAuth(correo, SisVars.wsMail + "enviarCorreo", RespuestaWs.class);
        } catch (Exception e) {
        }
    }
}
