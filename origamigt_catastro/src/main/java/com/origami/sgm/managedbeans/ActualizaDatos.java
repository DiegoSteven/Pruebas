/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.session.UserSession;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatEnte;
import com.origami.entitymanager.Entitymanager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.apache.shiro.authc.credential.DefaultPasswordService;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.CroppedImage;

/**
 * Muestra los datos del usuario que se encuentra logeado, ademas permite
 * actualizar la clave del usuario.
 *
 * @author Anyelo
 */
@Named
@ViewScoped
public class ActualizaDatos implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager acl;

    /**
     *
     */
    @Inject
    protected UserSession session;

    private String image = "/image/usuarios/avatar2.jpg";
    private String imageTemp;
    private CroppedImage croppedImage;
    private CatEnte ente;
    private AclUser aclUser;
    private Boolean foto = false;

    private String username = "";
    private String pass;
    private String passOne;
    private String passTwo;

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
        image = session.getPerfil();
        username = session.getName_user();
        aclUser = (AclUser) acl.find(AclUser.class, session.getUserId());
        if (aclUser != null) {
            if (aclUser.getEnte() != null) {
                ente = aclUser.getEnte();
            } else {
                ente = new CatEnte();
            }
        } else {
            JsfUtil.redirectFaces("/");
        }
    }

    /**
     *
     */
    public void showDlgClave() {
        JsfUtil.update("formChangePass");
        JsfUtil.executeJS("PF('dlgChangePass').show();");
    }

    /**
     *
     */
    public void cambioClave() {
        try {
            if (passOne != null && passTwo != null && pass != null) {
                DefaultPasswordService passService = new DefaultPasswordService();
                if (passService.passwordsMatch(pass, aclUser.getPass())) {
                    if (passOne.length() > 7) {
                        if (passOne.equals(passTwo)) {
                            aclUser.setPass(passService.encryptPassword(passOne));
                            boolean flag = acl.update(aclUser);
                            if (flag) {
                                JsfUtil.addInformationMessage("Datos actualizados con exito. Debe salir e iniciar sesion nuevamente para constatar los cambios.", "");
                                JsfUtil.executeJS("PF('dlgChangePass').hide();");
                                JsfUtil.update("mainForm");
                            } else {
                                JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                            }
                        } else {
                            JsfUtil.addErrorMessage(Messages.noCoincidenClaves, "");
                        }
                    } else {
                        JsfUtil.addErrorMessage("La clave debe tener minimo 8 caracteres.", "");
                    }
                } else {
                    JsfUtil.addErrorMessage("La clave actual ingresada no coincide.", "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            Logger.getLogger(ActualizaDatos.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     * @param event
     */
    public void uploadFile(FileUploadEvent event) {
        try {
            String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/image/usuarios");
            String archivo = path + File.separator + event.getFile().getFileName();
            FileOutputStream fileOutputStream = new FileOutputStream(archivo);
            byte[] buffer = new byte[6124];
            int bulk;
            InputStream inputStream = event.getFile().getInputStream();
            while (true) {
                bulk = inputStream.read(buffer);
                if (bulk < 0) {
                    break;
                }
                fileOutputStream.write(buffer, 0, bulk);
                fileOutputStream.flush();
            }
            fileOutputStream.close();
            inputStream.close();
            this.setImageTemp(event.getFile().getFileName());
            foto = true;
        } catch (Exception e) {
            foto = false;
            JsfUtil.addErrorMessage(Messages.error, "");
            Logger.getLogger(ActualizaDatos.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void crop() {

    }

    /**
     *
     * @return
     */
    public Boolean getFoto() {
        return foto;
    }

    /**
     *
     * @param foto
     */
    public void setFoto(Boolean foto) {
        this.foto = foto;
    }

    /**
     *
     * @return
     */
    public String getImage() {
        return image;
    }

    /**
     *
     * @param image
     */
    public void setImage(String image) {
        this.image = image;
    }

    /**
     *
     * @return
     */
    public String getImageTemp() {
        return imageTemp;
    }

    /**
     *
     * @param imageTemp
     */
    public void setImageTemp(String imageTemp) {
        this.imageTemp = imageTemp;
    }

    /**
     *
     * @return
     */
    public CatEnte getEnte() {
        return ente;
    }

    /**
     *
     * @param ente
     */
    public void setEnte(CatEnte ente) {
        this.ente = ente;
    }

    /**
     *
     * @return
     */
    public CroppedImage getCroppedImage() {
        return croppedImage;
    }

    /**
     *
     * @param croppedImage
     */
    public void setCroppedImage(CroppedImage croppedImage) {
        this.croppedImage = croppedImage;
    }

    /**
     *
     * @return
     */
    public String getUsername() {
        return username;
    }

    /**
     *
     * @param username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     *
     * @return
     */
    public String getPassOne() {
        return passOne;
    }

    /**
     *
     * @return
     */
    public String getPass() {
        return pass;
    }

    /**
     *
     * @param pass
     */
    public void setPass(String pass) {
        this.pass = pass;
    }

    /**
     *
     * @param passOne
     */
    public void setPassOne(String passOne) {
        this.passOne = passOne;
    }

    /**
     *
     * @return
     */
    public String getPassTwo() {
        return passTwo;
    }

    /**
     *
     * @param passTwo
     */
    public void setPassTwo(String passTwo) {
        this.passTwo = passTwo;
    }

    /**
     *
     * @return
     */
    public UserSession getSession() {
        return session;
    }

    /**
     *
     * @param session
     */
    public void setSession(UserSession session) {
        this.session = session;
    }

}
