/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.common.util.PhoneUtils;
import com.origami.common.util.Utils;
import com.origami.common.util.VerCedulaUtils;
import com.origami.app.config.SisVars;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.EnteCorreo;
import com.origami.sgm.entities.EnteTelefono;
import java.io.Serializable;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 *
 * @author Anyelo
 */
@Named
@ViewScoped
public class ClienteTramite extends BpmManageBeanBaseRoot implements Serializable {

    /**
     *
     */
    protected String emailNew = "";

    /**
     *
     */
    protected String tlfnNew = "";

    /**
     *
     */
    protected VerCedulaUtils vcu = new VerCedulaUtils();

    /**
     *
     */
    protected CatEnte persona = new CatEnte();

    /**
     *
     */
    protected EnteCorreo email = new EnteCorreo();

    /**
     *
     */
    protected EnteTelefono telefono = new EnteTelefono();

    /**
     *
     */
    public void inicializarVariables() {
        emailNew = "";
        tlfnNew = "";
        persona = new CatEnte();
    }

    /**
     *
     */
    public void agregarEmail() {
        if (emailNew != null) {
            emailNew = emailNew.trim();
            Boolean flag = true;
            for (EnteCorreo c : persona.getEnteCorreoCollection()) {
                if (c.getEmail().equals(emailNew)) {
                    flag = false;
                }
            }
            if (flag) {
                if (Utils.validarEmailConExpresion(emailNew)) {
                    email = new EnteCorreo();
                    email.setEmail(emailNew);
                    persona.getEnteCorreoCollection().add(email);
                    emailNew = "";
                } else {
                    JsfUtil.addErrorMessage(Messages.correoInvalido, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.elementoRepetido, "");
            }
        } else {
            JsfUtil.addErrorMessage(Messages.campoVacio, "");
        }
    }

    /**
     *
     * @param c
     */
    public void eliminarEmail(EnteCorreo c) {
        if (c.getId() != null) {
            persona.getEnteCorreoCollection().remove(c);
            manager.delete(c);
        } else {
            int ind = -1;
            int cont = 0;
            for (EnteCorreo co : persona.getEnteCorreoCollection()) {
                if (co.getEmail().equals(c.getEmail())) {
                    ind = cont;
                }
                cont++;
            }
            if (ind >= 0) {
                persona.getEnteCorreoCollection().remove(ind);
            }
        }
    }

    /**
     *
     */
    public void agregarTlfn() {
        if (tlfnNew != null) {
            tlfnNew = tlfnNew.trim();
            Boolean flag = true;
            for (EnteTelefono t : persona.getEnteTelefonoCollection()) {
                if (t.getTelefono().equals(tlfnNew)) {
                    flag = false;
                }
            }
            if (flag) {
                if (Utils.validateNumberPattern(tlfnNew)) {
                    if (PhoneUtils.getValidNumber(tlfnNew, SisVars.region)) {
                        telefono = new EnteTelefono();
                        telefono.setTelefono(tlfnNew);
                        persona.getEnteTelefonoCollection().add(telefono);
                        tlfnNew = "";
                    } else {
                        JsfUtil.addErrorMessage(Messages.tlfnInvalido, "");
                    }
                } else {
                    JsfUtil.addErrorMessage(Messages.tlfnInvalido, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.elementoRepetido, "");
            }
        } else {
            JsfUtil.addErrorMessage(Messages.campoVacio, "");
        }
    }

    /**
     *
     * @param t
     */
    public void eliminarTlfn(EnteTelefono t) {
        if (t.getId() != null) {
            persona.getEnteTelefonoCollection().remove(t);
            manager.delete(t);
        } else {
            int ind = -1;
            int cont = 0;
            for (EnteTelefono te : persona.getEnteTelefonoCollection()) {
                if (te.getTelefono().equals(t.getTelefono())) {
                    ind = cont;
                }
                cont++;
            }
            if (ind >= 0) {
                persona.getEnteTelefonoCollection().remove(ind);
            }
        }
    }

    /**
     *
     * @param ciruc
     * @return
     */
    public Boolean existeEnte(String ciruc) {
        CatEnte temp = (CatEnte) manager.findNoProxy(Querys.getEnteByIdent, new String[]{"ciRuc"}, new Object[]{ciruc});
        return temp != null;
    }

    /**
     *
     */
    public void agregarCorreoGenerico() {
        emailNew = SisVars.correoClienteGenerico;
        this.agregarEmail();
    }

    /**
     *
     * @param e
     * @return
     */
    public Boolean validarEnte(CatEnte e) {
        if (e.getCiRuc() != null) {
            if (e.getEsPersona()) {
                return ((e.getApellidos() != null) && (e.getNombres() != null));
            } else {
                return e.getRazonSocial() != null;
            }
        } else {
            return false;
        }
    }

    /**
     *
     * @return
     */
    public Boolean guardarCliente() {
        Boolean flag = false;
        try {
            if (this.validarEnte(persona)) {
                if (!persona.getEnteCorreoCollection().isEmpty()) {
                    persona.setUserCre(session.getName_user());
                    persona.setFechaCre(new Date());
                    persona = manager.guardarEnteCorreosTlfns(persona);
                    flag = persona.getId() != null;
                } else {
                    JsfUtil.addErrorMessage(Messages.userSinCorreo, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            flag = false;
            Logger.getLogger(ClienteTramite.class.getName()).log(Level.SEVERE, null, e);
        }
        return flag;
    }

    /**
     *
     * @return
     */
    public Boolean guardarClienteSinCorreo() {
        Boolean flag = false;
        try {
            if (this.validarEnte(persona)) {
                persona.setUserCre(session.getName_user());
                persona.setFechaCre(new Date());
                persona = manager.guardarEnteCorreosTlfns(persona);
                flag = true;
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            flag = false;
            Logger.getLogger(ClienteTramite.class.getName()).log(Level.SEVERE, null, e);
        }
        return flag;
    }

    /**
     *
     * @return
     */
    public Boolean editarCliente() {
        Boolean flag = false;
        try {
            if (this.validarEnte(persona)) {
                if (!persona.getEnteCorreoCollection().isEmpty()) {
                    persona.setUserMod(session.getName_user());
                    persona.setFechaMod(new Date());
                    flag = manager.editarEnteCorreosTlfns(persona);
                } else {
                    JsfUtil.addErrorMessage(Messages.userSinCorreo, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            flag = false;
            Logger.getLogger(ClienteTramite.class.getName()).log(Level.SEVERE, null, e);
        }
        return flag;
    }

    /**
     *
     * @return
     */
    public Boolean editarClienteSinCorreo() {
        Boolean flag = false;
        try {
            if (this.validarEnte(persona)) {
                persona.setUserMod(session.getName_user());
                persona.setFechaMod(new Date());
                flag = manager.editarEnteCorreosTlfns(persona);
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            flag = false;
            Logger.getLogger(ClienteTramite.class.getName()).log(Level.SEVERE, null, e);
        }
        return flag;
    }

    /**
     *
     * @return
     */
    public String getEmailNew() {
        return emailNew;
    }

    /**
     *
     * @param emailNew
     */
    public void setEmailNew(String emailNew) {
        this.emailNew = emailNew;
    }

    /**
     *
     * @return
     */
    public String getTlfnNew() {
        return tlfnNew;
    }

    /**
     *
     * @param tlfnNew
     */
    public void setTlfnNew(String tlfnNew) {
        this.tlfnNew = tlfnNew;
    }

    /**
     *
     * @return
     */
    public EnteCorreo getEmail() {
        return email;
    }

    /**
     *
     * @param email
     */
    public void setEmail(EnteCorreo email) {
        this.email = email;
    }

    /**
     *
     * @return
     */
    public EnteTelefono getTelefono() {
        return telefono;
    }

    /**
     *
     * @param telefono
     */
    public void setTelefono(EnteTelefono telefono) {
        this.telefono = telefono;
    }

    /**
     *
     * @return
     */
    public CatEnte getPersona() {
        return persona;
    }

    /**
     *
     * @param persona
     */
    public void setPersona(CatEnte persona) {
        this.persona = persona;
    }

    /**
     *
     */
    public void buscarEnteDlg() {
        JsfUtil.openDialog("/resources/dialog/dialogEnte", null, "75%", null);
    }

}
