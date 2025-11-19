/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.tramite.beans;

import com.origami.app.auth.services.UsuarioService;
import com.origami.common.service.interfaces.FileUploadDoc;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.tramite.service.TipoTramiteService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.shiro.authc.credential.DefaultPasswordService;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.file.UploadedFile;

/**
 *
 * @author ANGEL NAVARRO
 */
@Named
@ViewScoped
public class IniciarTramiteView extends BpmnBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(IniciarTramiteView.class.getName());
    private static final long serialVersionUID = 1L;
    private List<GeTipoTramite> tipoTramites;

    @Inject
    private TipoTramiteService tipotramiteService;
    private AclUser usuario;
    @Inject
    private UsuarioService usuarioService;
    @Inject
    private FileUploadDoc uploadDoc;
    private UploadedFile file;
    private List<UploadedFile> files;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        if (!JsfUtil.isAjaxRequest()) {
            tipoTramites = tipotramiteService.findByUnidad(null);
            setTramite(new HistoricoTramites());
            getTramite().setTipoTramite(tipotramiteService.findByCodigo("C_US"));
            this.usuario = new AclUser();
            if (this.usuario.getFuncionario() == null) {
                this.usuario.setFuncionario(new CatEnte());
            }
        }
    }

    /**
     *
     */
    public void buscarFuncionario() {
        try {
            if (usuario.getFuncionario() == null) {
                Utils.openDialog("/facelet/talentoHumano/dialogCatEnte", null);
                return;
            }
            if (usuario.getFuncionario().getIdentificacion() != null) {
                AclUser temp = usuarioService.findByIdentificacion(usuario.getFuncionario().getIdentificacion());
                if (temp == null) {
                    CatEnte servidor = usuarioService.findByIdentificacione(usuario.getFuncionario().getIdentificacion());
                    if (servidor != null) {
                        usuario.setFuncionario(servidor);
                        createNameUser();
                    } else {
                        Utils.openDialog("/facelet/talentoHumano/dialogCatEnte", null);
                    }
                } else {
                    usuario = temp;
                }
                JsfUtil.update("@(.ui-panelgrid)");
            } else {
                Utils.openDialog("/facelet/talentoHumano/dialogCatEnte", null);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, usuario.getFuncionario().getIdentificacion(), e);
        }
    }

    /**
     *
     * @param evt
     */
    public void listener(SelectEvent evt) {
        try {
            usuario.setFuncionario((CatEnte) evt.getObject());
            this.createNameUser();
            JsfUtil.update("@(.ui-panelgrid)");
            JsfUtil.update("docUser");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Cliente Select", e);
        }
    }

    private void createNameUser() {
        CatEnte servidor = usuario.getFuncionario();
        String userTemp = servidor.getNombres().subSequence(0, 1) + servidor.getApellidos().split(" ")[0];
        usuario.setUsuario(userTemp);
    }

    /**
     *
     * @return
     */
    public boolean saveUser() {
        try {
            if (usuario.getFuncionario() == null) {
                JsfUtil.addErrorMessage("Funcionario", "Debe buscar un funcionario");
                return false;
            }
            if (usuario.getFuncionario().getId() == null) {
                JsfUtil.addErrorMessage("Funcionario", "Debe buscar un funcionario");
                return false;
            }
            if (usuario.getUsuario() == null) {
                JsfUtil.addErrorMessage("Usuario", "Debe ingresar el usuario");
                return false;
            }
            AclUser temp = usuarioService.findByUsuario(usuario.getUsuario());
            if (temp != null) {
                JsfUtil.addErrorMessage("Validacion de usuario", "Usuario ya existe.");
                return false;
            }
            usuario.setEstado(Boolean.FALSE);
            DefaultPasswordService passwordService = new DefaultPasswordService();
            usuario.setPass(passwordService.encryptPassword(RandomStringUtils.randomAlphanumeric(10)));
            usuario = usuarioService.save(usuario);
            if (usuario != null) {
                JsfUtil.addInformationMessage("Usuario", "Datos almacenados correctamente");

                this.usuario = new AclUser();
                this.usuario.setFuncionario(new CatEnte());
                return true;
            } else {
                JsfUtil.addErrorMessage("Usuario", "Ocurrio un error al guardar los datos del usuario");
                return false;
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Cliente Select", e);
        }
        return false;
    }

    /**
     *
     */
    public void iniciarTramite() {
        try {
            if (tramite.getTipoTramite() == null) {
                JsfUtil.addErrorMessage("Tipo Tramite", "Dede seleccionar el tipo de trámite");
                return;
            }
            if (saveUser()) {
                this.getParamts().put("formulario", "procesos/usuario/nuevo.xhtml");
                this.getParamts().put("usuario", "anavarro");
                this.getParamts().put("usuarios", Arrays.asList("anavarro", "JIntriago", "SSalinas"));
//                this.getParamts().put("usuario", this.session.getNameUser());
                this.getParamts().put("USUARIO_NUEVO", usuario.getId());
                this.getParamts().put("TRAMITE", this.tramite.getNumTramite());

                HistoricoTramites saveTramite = this.saveTramite();
                if (saveTramite != null) {
                    tramite = saveTramite;
                    testRepo();
                    this.continuar();
                }
            } else {

            }
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     *
     */
    public void testRepo() {
        if (file == null) {
            JsfUtil.addErrorMessage("Archivo Vacio", "Debe subir un archivo");
            return;
        }
        // EJEMPLO CON UN SOLO ARCHIVO
//        uploadDoc.upload(tramite, file);
        // EJEMPLO CON MULTIPLES ARCHIVOS
        uploadDoc.upload(tramite, files);
    }

    /**
     *
     * @param event
     */
    public void handleFileUpload(FileUploadEvent event) {
        if (files == null) {
            files = new ArrayList<>();
        }
        file = event.getFile();
        files.add(event.getFile());
    }

    /**
     *
     * @return
     */
    public List<GeTipoTramite> getTipoTramites() {
        return tipoTramites;
    }

    /**
     *
     * @param tipoTramites
     */
    public void setTipoTramites(List<GeTipoTramite> tipoTramites) {
        this.tipoTramites = tipoTramites;
    }

    /**
     *
     * @return
     */
    public AclUser getUsuario() {
        return usuario;
    }

    /**
     *
     * @param usuario
     */
    public void setUsuario(AclUser usuario) {
        this.usuario = usuario;
    }

    /**
     *
     * @return
     */
    public UploadedFile getFile() {
        return file;
    }

    /**
     *
     * @param file
     */
    public void setFile(UploadedFile file) {
        this.file = file;
    }

    /**
     *
     * @return
     */
    public List<UploadedFile> getFiles() {
        return files;
    }

    /**
     *
     * @param files
     */
    public void setFiles(List<UploadedFile> files) {
        this.files = files;
    }

}
