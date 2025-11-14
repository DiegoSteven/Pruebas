/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modulo.catastro.services;


import com.modulo.catastro.models.LogsTransaccionales;
import com.modulo.catastro.models.session.Correo;
import com.modulo.catastro.models.session.UsuarioInicioSesion;
import com.modulo.catastro.models.session.UsuarioRegistroSesion;
import com.modulo.catastro.services.interfaces.AsyncServices;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.ejb.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ORIGAMI
 */
@Singleton(name = "asyncEjbRecaudacion")
@ApplicationScoped
public class AsyncEjb implements AsyncServices {

    @Inject
    private UserSession sess;
    private static final Logger logger = Logger.getLogger(AsyncEjb.class.getName());

    @Override
    @Asynchronous
    @Lock(LockType.READ)
    @AccessTimeout(-1)
    public void guardarLog(String descripcion, String accion, String response, String request, String usuario, String usuarioApp, String ip, String mac, String osClient) {
        try {
            LogsTransaccionales logs = new LogsTransaccionales();
            logs.setApp(SisVars.app);
            logs.setAccion(accion);
            logs.setDescripcion(Utils.quitarTildes(descripcion));
            logs.setResponse(response);
            logs.setUsuario(usuario);
            logs.setUsuarioApp(usuarioApp);
            logs.setIp(ip);
            logs.setMac(mac);
            logs.setRequest(request);
            logs.setOsClient(osClient);
            logger.log(Level.INFO, "{0}logs/guardar", SisVars.wsLogs);
            new RestEjb().methodPOSTwithouAuth(logs, SisVars.wsLogs + "logs/guardar", LogsTransaccionales.class);
        } catch (Exception e) {
            logger.info("guardarLog");
        }
    }

    @Override
    @Asynchronous
    @Lock(LockType.READ)
    @AccessTimeout(-1)
    public void enviarCorreo(Correo correo) {
        new RestEjb().methodPOSTwithouAuth(correo, SisVars.wsMail + "enviarCorreo", String.class);
    }

    @Override
    @Asynchronous
    @Lock(LockType.READ)
    @AccessTimeout(-1)
    public void guardarAclLog(UsuarioInicioSesion u) {
        try {
            //Datos del equipo cliente
            sess.getDatosEquipo();
            sess.getMACAddressEquipo();
            sess.getOsEquipo();
            // Log de inicio de sessión
            UsuarioRegistroSesion aclLogin = new UsuarioRegistroSesion();
            aclLogin.setIpUserSession(sess.getIpClient());
            aclLogin.setMacClient(sess.getMacClient());
            aclLogin.setOsClient(sess.getOsClient());
            aclLogin.setUserSessionId(u.getId());
            aclLogin.setUserSessionName(sess.getNameUser());
            aclLogin.setFechaDoLogin(Utils.getDate(new Date()));
            aclLogin.setEvento("Iniciar sesion");
            aclLogin.setNombres(sess.getNombrePersonaLogeada());
            aclLogin.setApp(SisVars.app);
            aclLogin = (UsuarioRegistroSesion) new RestEjb().methodPOST(aclLogin, SisVars.wsLogs + "logsInicioSesion/guardar", UsuarioRegistroSesion.class);
            if (aclLogin != null) {
                sess.setAclLogin(aclLogin);
                sess.setIdAclLogin(aclLogin.getId());
            }
        } catch (Exception e) {
            logger.info("guardarAclLog");
        }
    }
}
