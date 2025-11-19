/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.beans;


import com.modulo.catastro.models.session.*;
import com.modulo.catastro.services.interfaces.AsyncServices;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Messages;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.TabChangeEvent;

import java.io.Serializable;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;


@Named
@ViewScoped
public class LoginMB implements Serializable {

    private static final Logger logger = Logger.getLogger(LoginMB.class.getName());
    public static final long serialVersionUID = 1l;

    @Inject
    private RestService service;
    @Inject
    private AsyncServices asyncServices;
    private String user;
    private String pass;
    private String activeDirectory;
    private String activeDirectoryPass;

    @Inject
    private UserSession sess;
    private String identificacion;
    private Usuario usuario;
    private String passConfirm;
    private String codeUser;
    private String codePass;
    private Boolean forgotPassword;
    private String tipoInicioSesion;

    public void doPreRenderView() {
        try {
            if (!Utils.isAjaxRequest()) {
                init();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void init() {
        tipoInicioSesion = SisVars.tipoInicioSesionGT;
        usuario = new Usuario();
        identificacion = "";
        forgotPassword = Boolean.FALSE;
    }

    public void onTabChange(TabChangeEvent evt) {
        System.out.println(evt.getTab().getId());
        tipoInicioSesion = evt.getTab().getId();
    }

    public void doLogin() {
        try {

            if (tipoInicioSesion.equals(SisVars.tipoInicioSesionGT)) {
                if (Utils.isEmptyString(user) && Utils.isEmptyString(pass)) {
                    JsfUtil.messageError(null, Messages.credencialesInvalidas, "");
                    return;
                }
            }
            if (tipoInicioSesion.equals(SisVars.tipoInicioSesionAD)) {
                if (Utils.isEmptyString(activeDirectory) && Utils.isEmptyString(activeDirectoryPass)) {
                    JsfUtil.messageError(null, Messages.credencialesInvalidas, "");
                    return;
                }
                if (activeDirectoryPass.length() < 12) {
                    JsfUtil.messageError(null, Messages.digitosClave, "");
                    return;
                }
            }
            Token token = null;
            if (tipoInicioSesion.equals(SisVars.tipoInicioSesionGT)) {
                token = service.autenticate(user, pass);
            } else {
                token = service.autenticateActiveDirectory(activeDirectory, activeDirectoryPass);
            }
            if (token != null && Boolean.TRUE.equals(token.getEstado())) {
                sess.setToken(token.getToken());
                try {
                    UsuarioInicioSesion u = (UsuarioInicioSesion) Utils.gsonTransformDto(token.getResponse(), UsuarioInicioSesion.class);
                    if (u != null) {
                        if (u.getDobleVerificacion() != null && u.getDobleVerificacion()) {
                            dobleVerificacion(u);
                            return;
                        }
                        sess.setUserId(u.getId());
                        sess.setNameUser(u.getUsuario());
                        sess.setTemp(true);

                        sess.setEsDirector(Boolean.FALSE);
                        sess.setSexoUser(Boolean.TRUE);
                        if (u.getServidor() != null) {
                            sess.setServidor(u.getServidor());
                            sess.setNombrePersonaLogeada(u.getServidor().getServidor());
                            sess.setNombres(u.getServidor().getNombres());
                            sess.setApellidos(u.getServidor().getApellidos());
                            sess.setDepartamento(u.getServidor().getUnidadAdministrativa() != null ? u.getServidor().getUnidadAdministrativa() : "");
                            sess.setCargo(u.getServidor().getCargo() != null ? u.getServidor().getCargo() : "");
                        } else {
                            sess.setNombrePersonaLogeada("");
                            sess.setNombres("");
                            sess.setDepartamento("");
                            sess.setCargo("");
                        }
                        sess.setFrase(u.getFrase());
                        asyncServices.guardarAclLog(u);

                        try{
                            FirmaElectronica firmaElectronica = (FirmaElectronica) service.methodGET(SisVars.wsDocs + "firmaElectronica/find?usuario.referenceId=" + u.getId().toString(), FirmaElectronica.class);
                            sess.setFirmaElectronica(firmaElectronica);
                        } catch (Exception e){
                            System.out.println("Error al buscar firma: " + e.getMessage());
                        }
                        sess.setUrlSolicitada(SisVars.urlbase + "procesos/tareasPendientes.xhtml");
                        sess.redirectUrlSolicitada();
                        JsfUtil.setSessionBean("userSession", sess);
                    } else {
                        JsfUtil.messageError(null, Messages.credencialesInvalidas, "");
                    }
                } catch (Exception e) {
                    Logger.getLogger(LoginMB.class.getName()).log(Level.SEVERE, null, e);
                    e.printStackTrace();
                }
            } else {
                JsfUtil.messageError(null, token == null ? "" : token.getMensaje(), "");
            }
        } catch (Exception e) {
            Logger.getLogger(LoginMB.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    private void dobleVerificacion(UsuarioInicioSesion u) {
        try {
            sess.setUserId(u.getId());
            UsuarioVerificacion uv = (UsuarioVerificacion) service.methodPOSTwithouAuth(SisVars.ws + "generar/codigo/verificacion/" + u.getId(), UsuarioVerificacion.class);
            if (uv != null && uv.getId() != null) {
                uv.getUsuario().setClave(pass);
                sess.setForgotPassword(forgotPassword);
                sess.setUsuarioVerificacion(uv);
                //se envia la notificacion del codigo
                asyncServices.enviarCorreo(new Correo(uv.getUsuario().getCorreo(), uv.getUsuario().getUsuario(), "Código de verificación.", "El código de verificación es <strong>"
                        + uv.getCodigoVerificacion() + "</strong><br>No se puede acceder a la cuenta sin este código de verificación, "
                        + "incluso aunque no hayas enviado esta solicitud. "
                        + "<br>Si tienes alguna pregunta, ponte en contacto con el Administrador de la aplicación", "", "", "Gracias por la atención brindada.<br>Este correo fue enviado de forma automática y no requiere respuesta."));
                JsfUtil.redirectFaces("/dobleVerificacion");
            }
        } catch (Exception e) {
            JsfUtil.messageError(null, "Error de la aplicación", "");
        }
    }

    public void olvidoContrasenia() {
        usuario = new Usuario();
        identificacion = "";
        forgotPassword = Boolean.TRUE;
    }

    public void cancelarOlvidoContrasenia() {
        usuario = new Usuario();
        forgotPassword = Boolean.FALSE;
    }

    public void findUsuario() {
        if (Utils.isEmptyString(identificacion)) {
            JsfUtil.messageError(null, "Debe ingresar la identificación", "");
            return;
        }
        usuario = (Usuario) service.methodPOSTwithouAuth(SisVars.ws + "user/find"
                        + Utils.armarUrlCamposObj(new Usuario(new Persona(identificacion)), Usuario.class, null),
                Usuario.class);
        if (usuario == null) {
            JsfUtil.messageError(null, "", "Error, no existen datos registrados.");
        }
    }

    public void enviarCodigoVerificacion() {
        try {
            if (usuario == null || usuario.getId() == null) {
                JsfUtil.messageError(null, "No se puede enviar el código de verificación", "");
                return;
            }
            dobleVerificacion(new UsuarioInicioSesion(usuario.getId()));
        } catch (Exception e) {
            JsfUtil.messageError(null, "Ocurrio un error en el envío del código de verificación", "");
        }
    }

    public void actualizarPass() {
        try {
            if (validar()) {
                Usuario userDB = (Usuario) service.methodGETwithouAuth(SisVars.ws + "usuario/find" + Utils.armarUrlCamposObj(new Usuario(sess.getUserId()), Usuario.class, null), Usuario.class);
                service.methodPUTwithouAuth(userDB, SisVars.ws + "update/password/user", Usuario.class);
                sess.setActKey(null);
                sess.setUserId(null);
                UsuarioRegistroSesion acl = new UsuarioRegistroSesion();
                acl.setEvento("Cambio de clave");
                acl.setIpUserSession(sess.getDatosEquipo());
                acl.setUserSessionId(userDB.getId());
                acl.setUserSessionName(userDB.getUsuario());
                acl.setFechaDoLogin(Utils.getDate(new Date()));
                acl.setMacClient(sess.getMACAddressEquipo());
                service.methodPOSTwithouAuth(acl, SisVars.ws + "create/aclLogin", UsuarioRegistroSesion.class);
//                updatePassword = Boolean.FALSE;
                JsfUtil.messageInfo(null, "Contraseña actualizada", "");
                sess.setUrlSolicitada(SisVars.urlbase + "login");
                sess.redirectUrlSolicitada();
            }
        } catch (Exception e) {
            System.out.println("Exception update password " + e.getMessage());
        }
    }

    public Boolean validar() {
        if (sess.getUserId() == null) {
            JsfUtil.redirect(SisVars.urlbase);
            return false;
        }
        if (Utils.isEmptyString(pass)) {
            JsfUtil.messageError(null, "Debe Ingresar la contraseña", "");
            return false;
        }
        if (Utils.isEmptyString(passConfirm)) {
            JsfUtil.messageError(null, "Debe confirmar la contraseña", "");
            return false;
        }
        if (!pass.equals(passConfirm)) {
            JsfUtil.messageError(null, "La contraseña es igual a la anterior por favor ingrese una nueva.", "");
            return false;
        }
        if (pass.length() <= 7) {
            System.out.println("Test. 4");
            JsfUtil.messageError(null, "Su contraseña debe ser mayor o igual a 8 caracteres", "");
            return false;
        }
        return true;
    }

    //<editor-fold defaultstate="collapsed" desc="Getters and Setters">
    public Boolean getForgotPassword() {
        return forgotPassword;
    }

    public void setForgotPassword(Boolean forgotPassword) {
        this.forgotPassword = forgotPassword;
    }

    public String getCodeUser() {
        return codeUser;
    }

    public void setCodeUser(String codeUser) {
        this.codeUser = codeUser;
    }

    public String getCodePass() {
        return codePass;
    }

    public void setCodePass(String codePass) {
        this.codePass = codePass;
    }

    public String getPassConfirm() {
        return passConfirm;
    }

    public void setPassConfirm(String passConfirm) {
        this.passConfirm = passConfirm;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public UserSession getSess() {
        return sess;
    }

    public void setSess(UserSession sess) {
        this.sess = sess;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getActiveDirectory() {
        return activeDirectory;
    }

    public void setActiveDirectory(String activeDirectory) {
        this.activeDirectory = activeDirectory;
    }

    public String getActiveDirectoryPass() {
        return activeDirectoryPass;
    }

    public void setActiveDirectoryPass(String activeDirectoryPass) {
        this.activeDirectoryPass = activeDirectoryPass;
    }

//</editor-fold>
}
