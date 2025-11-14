/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.modulo.catastro.entities.*;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.services.PersonaService;

import com.modulo.catastro.services.interfaces.ConfiguracionService;

import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Messages;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.entitymanager.Entitymanager;


import com.origami.sgm.database.Querys;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.ejbs.ServiceLists;


import com.origami.sgm.database.Querys;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.ejbs.ServiceLists;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Anyelo
 */
@Named
@ViewScoped
public class Usuarios implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @Inject
    private Entitymanager aclServices;

    @Inject
    private ServletSession servletSession;
    @Inject
    private ServiceLists catalogo;
    @Inject
    private PersonaService personaService;
    @Inject
    private ConfiguracionService configuracionService;

    private BaseLazyDataModel<AclUser> usuariosLazy;
    private AclUser acluser;
    private AclRol rol;
    private CatEnte ente;
    private List<AclRol> rolsUser;
    private List<EnteCorreo> listCorreos;
    private List<EnteTelefono> listTlfns;
    private String passOne;
    private String passTwo;
    private String cedula;
    private String usuario;

    //REPORTE
    /**
     *
     */
    protected List<GeDepartamento> departamentos;

    /**
     *
     */
    protected GeDepartamento departamento;

    /**
     *
     */
    protected Long estadoDepartamento;

    /**
     *
     */
    protected Long tipoDepartamento;

    /**
     *
     */
    protected Long tipoUsuario;

    /**
     *
     */
    protected Long estadoUsuario;

    /**
     *
     */
    public void doPreRenderView() {
        if (!JsfUtil.isAjaxRequest()) {
            iniView();
        }
    }

    /**
     *
     */
    protected void iniView() {
        usuariosLazy = new BaseLazyDataModel<>(AclUser.class);
        usuariosLazy.addSorted("usuario", "ASC");
        acluser = new AclUser();

        departamentos = catalogo.getDepartamentos();
    }

    /**
     *
     */
    public void inicializarVariables() {
        acluser = new AclUser();
        ente = new CatEnte();
        rolsUser = new ArrayList<>();
        listCorreos = new ArrayList<>();
        listTlfns = new ArrayList<>();
        passOne = "";
        passTwo = "";
        cedula = "";
        usuario = "";
    }

    /**
     *
     */
    public void showDlgNewUser() {
        this.inicializarVariables();
        JsfUtil.update("frmNewUsr");
        JsfUtil.executeJS("PF('dlgNUsr').show();");
    }

    /**
     * @param u
     */
    public void showDlgEditUser(AclUser u) {
        acluser = u;
        passOne = "";
        passTwo = "";
        JsfUtil.update("formCambioClave");
        JsfUtil.executeJS("PF('dlgCambioClave').show();");
    }

    public void filtrar(Integer tipo) {
        switch (tipo) {
            case 1:
                usuariosLazy.addFilter("sisEnabled", true);
                break;
            case 2:
                usuariosLazy.addFilter("sisEnabled", false);
                break;
            default:
                usuariosLazy.getFilterss().remove("sisEnabled");
        }
    }

    /**
     *
     */
    public void cambioClave() {
        try {
            if (acluser.getUsuario() != null) {
                if (passOne != null && passTwo != null) {
                    if (passOne.equals(passTwo)) {
                        System.out.println("Ënviar al back a verificar la clave");
//                        DefaultPasswordService passService = new DefaultPasswordService();
//                        acluser.setPass(passService.encryptPassword(passOne));
                        boolean flag = aclServices.update(acluser);
                        if (flag) {
                            JsfUtil.redirectFaces("/admin/users/usersList.xhtml");
                        } else {
                            JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                        }
                    } else {
                        JsfUtil.addErrorMessage(Messages.noCoincidenClaves, "");
                    }
                } else {
                    JsfUtil.addErrorMessage(Messages.faltanCampos, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            Logger.getLogger(Usuarios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param u
     */
    public void showDlgEditarRoles(AclUser u) {
        this.inicializarVariables();
        acluser = u;
        if (acluser.getAclRolCollection() != null) {
            for (AclRol r : acluser.getAclRolCollection()) {
                rolsUser.add(r);
            }
        }
        JsfUtil.update("formCambioRol");
        JsfUtil.executeJS("PF('dlgRoles').show();");
    }

    /**
     *
     */
    public void agregarRol() {
        if (rol == null) {
            JsfUtil.addErrorMessage(Messages.campoVacio, "");
        } else {
            if (rolsUser.contains(rol)) {
                JsfUtil.addErrorMessage(Messages.elementoRepetido, "");
            } else {
                rolsUser.add(rol);
            }
        }
    }

    /**
     * @param r
     */
    public void eliminarRol(AclRol r) {
        rolsUser.remove(r);
    }

    /**
     *
     */
    public void editarRoles() {
        try {
            if (rolsUser.isEmpty()) {
                JsfUtil.addErrorMessage(Messages.noListaVacia, "");
            } else {
                acluser.setAclRolCollection(rolsUser);
                boolean flag = aclServices.update(acluser);
                if (flag) {
                    JsfUtil.redirectFaces("/admin/users/usersList.xhtml");
                } else {
                    JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                }
            }
        } catch (Exception e) {
            Logger.getLogger(Usuarios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param u
     */
    public void showDlgDetalleUser(AclUser u) {
        if (u.getEnte() == null) {
            JsfUtil.addErrorMessage(Messages.noAsignadoPersona, "");
        } else {
            this.inicializarVariables();
            ente = u.getEnte();
            listCorreos = u.getEnte().getEnteCorreoCollection();
            listTlfns = u.getEnte().getEnteTelefonoCollection();
            JsfUtil.update("formDetalleCliente");
            JsfUtil.executeJS("PF('dlgDetalleClient').show();");
        }
    }

    /**
     *
     */
    public void buscarEnte() {
        if (cedula != null) {
            ente = personaService.buscarPersona(new Persona(cedula));
            if (ente != null) {
                if (ente.getEnteCorreoCollection() != null) {
                    listCorreos = ente.getEnteCorreoCollection();
                }
                if (ente.getEnteTelefonoCollection() != null) {
                    listTlfns = ente.getEnteTelefonoCollection();
                }
            } else {
                ente = new CatEnte();
                JsfUtil.addErrorMessage(Messages.sinCoincidencias, "");
            }
        } else {
            JsfUtil.addErrorMessage(Messages.campoVacio, "");
        }
    }

    /**
     * @return
     */
    public Boolean userDisponible() {
        AclUser u = configuracionService.findByUsuario(usuario);
        return u == null;
    }

    /**
     *
     */
    public void comprobarUsuario() {
        if (usuario != null) {
            if (this.userDisponible()) {
                JsfUtil.addErrorMessage(Messages.userDisponible, "");
            } else {
                JsfUtil.addErrorMessage(Messages.enteExiste, "");
            }
        } else {
            JsfUtil.addErrorMessage(Messages.campoVacio, "");
        }
    }

    /**
     *
     */
    public void guardarNuevoUser() {
        try {
            if (ente.getId() != null) {
                if (!listCorreos.isEmpty()) {
                    if (usuario != null) {
                        if (this.userDisponible()) {
                            if (!rolsUser.isEmpty()) {
                                if (passOne != null && passTwo != null) {
                                    if (passOne.equals(passTwo)) {
                                        acluser.setSisEnabled(true);
                                        acluser.setUserIsDirector(false);
                                        acluser.setUsuario(usuario);
                                        acluser.setEsSuperUser(Boolean.FALSE);
                                        acluser.setPass(Utils.encriptSHAHex(passOne));
//                                        acluser.setPass(passOne);
                                        acluser.setEnte(ente);
                                        acluser = (AclUser) aclServices.persist(acluser);
                                        if (acluser.getId() != null) {
                                            this.editarRoles();
                                        } else {
                                            JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                                        }
                                    } else {
                                        JsfUtil.addErrorMessage(Messages.noCoincidenClaves, "");
                                    }
                                } else {
                                    JsfUtil.addErrorMessage(Messages.noCoincidenClaves, "");
                                }
                            } else {
                                JsfUtil.addErrorMessage("El usuario debe tener ingresado mínimo un Rol.", "");
                            }
                        } else {
                            JsfUtil.addErrorMessage(Messages.enteExiste, "");
                        }
                    } else {
                        JsfUtil.addErrorMessage("Debe ingresar el nombre de Usuario.", "");
                    }
                } else {
                    JsfUtil.addErrorMessage(Messages.userSinCorreo, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.noAsignadoPersona, "");
            }
        } catch (Exception e) {
            Logger.getLogger(Usuarios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void generarReporteUsuarios() {
        try {
            servletSession.instanciarParametros();
            servletSession.setTieneDatasource(true);
            servletSession.setNombreReporte("usuarios");
            servletSession.setNombreSubCarpeta("administracion");
            servletSession.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo1));
            servletSession.agregarParametro("DEPARTAMENTO", departamento != null ? departamento.getId() : null);
            servletSession.agregarParametro("TIPO_DEP", tipoDepartamento);
            servletSession.agregarParametro("ESTADO_DEP", estadoDepartamento);
            servletSession.agregarParametro("USUARIOS", tipoUsuario);
            servletSession.agregarParametro("ESTADO_USUARIOS", estadoUsuario);
            JsfUtil.redirectNewTab(SisVars.urlbase + "/Documento");

        } catch (Exception e) {
            Logger.getLogger(Usuarios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @return
     */
    public List<AclRol> getRoles() {
        if (departamento != null) {
            return aclServices.findAll(Querys.getIdAclRolByDepts, new String[]{"dept"}, new Object[]{departamento});
        } else {
            return null;
        }
    }

    /**
     * @return
     */
    public BaseLazyDataModel<AclUser> getUsuariosLazy() {
        return usuariosLazy;
    }

    /**
     * @param usuariosLazy
     */
    public void setUsuariosLazy(BaseLazyDataModel<AclUser> usuariosLazy) {
        this.usuariosLazy = usuariosLazy;
    }

    /**
     * @return
     */
    public AclUser getAcluser() {
        return acluser;
    }

    /**
     * @param acluser
     */
    public void setAcluser(AclUser acluser) {
        this.acluser = acluser;
    }

    /**
     * @return
     */
    public CatEnte getEnte() {
        return ente;
    }

    /**
     * @param ente
     */
    public void setEnte(CatEnte ente) {
        this.ente = ente;
    }

    /**
     * @return
     */
    public List<EnteCorreo> getListCorreos() {
        return listCorreos;
    }

    /**
     * @param listCorreos
     */
    public void setListCorreos(List<EnteCorreo> listCorreos) {
        this.listCorreos = listCorreos;
    }

    /**
     * @return
     */
    public List<EnteTelefono> getListTlfns() {
        return listTlfns;
    }

    /**
     * @param listTlfns
     */
    public void setListTlfns(List<EnteTelefono> listTlfns) {
        this.listTlfns = listTlfns;
    }

    /**
     * @return
     */
    public String getPassOne() {
        return passOne;
    }

    /**
     * @param passOne
     */
    public void setPassOne(String passOne) {
        this.passOne = passOne;
    }

    /**
     * @return
     */
    public String getPassTwo() {
        return passTwo;
    }

    /**
     * @param passTwo
     */
    public void setPassTwo(String passTwo) {
        this.passTwo = passTwo;
    }

    /**
     * @return
     */
    public AclRol getRol() {
        return rol;
    }

    /**
     * @param rol
     */
    public void setRol(AclRol rol) {
        this.rol = rol;
    }

    /**
     * @return
     */
    public List<AclRol> getRolsUser() {
        return rolsUser;
    }

    /**
     * @param rolsUser
     */
    public void setRolsUser(List<AclRol> rolsUser) {
        this.rolsUser = rolsUser;
    }

    /**
     * @return
     */
    public String getCedula() {
        return cedula;
    }

    /**
     * @param cedula
     */
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    /**
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public List<GeDepartamento> getDepartamentos() {
        return departamentos;
    }

    /**
     * @param departamentos
     */
    public void setDepartamentos(List<GeDepartamento> departamentos) {
        this.departamentos = departamentos;
    }

    /**
     * @return
     */
    public GeDepartamento getDepartamento() {
        return departamento;
    }

    /**
     * @param departamento
     */
    public void setDepartamento(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    /**
     * @return
     */
    public Long getEstadoDepartamento() {
        return estadoDepartamento;
    }

    /**
     * @param estadoDepartamento
     */
    public void setEstadoDepartamento(Long estadoDepartamento) {
        this.estadoDepartamento = estadoDepartamento;
    }

    /**
     * @return
     */
    public Long getTipoDepartamento() {
        return tipoDepartamento;
    }

    /**
     * @param tipoDepartamento
     */
    public void setTipoDepartamento(Long tipoDepartamento) {
        this.tipoDepartamento = tipoDepartamento;
    }

    /**
     * @return
     */
    public Long getTipoUsuario() {
        return tipoUsuario;
    }

    /**
     * @param tipoUsuario
     */
    public void setTipoUsuario(Long tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    /**
     * @return
     */
    public Long getEstadoUsuario() {
        return estadoUsuario;
    }

    /**
     * @param estadoUsuario
     */
    public void setEstadoUsuario(Long estadoUsuario) {
        this.estadoUsuario = estadoUsuario;
    }

    /**
     * @return
     */
    public ServletSession getServletSession() {
        return servletSession;
    }

    /**
     * @param servletSession
     */
    public void setServletSession(ServletSession servletSession) {
        this.servletSession = servletSession;
    }

}
