/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.common.util.VerCedulaUtils;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.lazymodels.CatEnteLazy;
import com.origami.sgm.services.interfaces.SeqGenMan;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author Anyelo
 */
@Named
@ViewScoped
public class AdministradorEnte implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    private static final Logger LOG = Logger.getLogger(AdministradorEnte.class.getName());

    @jakarta.inject.Inject
    private Entitymanager em;

//    @javax.inject.Inject
//    private DatoSeguroServices dss;
    @jakarta.inject.Inject
    private SeqGenMan sg;

    @Inject
    private UserSession us;

    private VerCedulaUtils vcu;
    private CatEnteLazy cel;
    private CatEnte ente = new CatEnte();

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
        try {
            cel = new CatEnteLazy();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void showDlgNewEnte() {
        ente = new CatEnte();
        ente.setExcepcionales(false);
        ente.setEsPersona(true);
        JsfUtil.update("formNewEnte");
        JsfUtil.executeJS("PF('dlgNewCliente').show();");
    }

    /**
     *
     * @param catente
     */
    public void showDlgEditEnte(CatEnte catente) {
        ente = catente;
        JsfUtil.update("formEditEnte");
        JsfUtil.executeJS("PF('dlgEditEnte').show();");
    }

    /**
     *
     */
    public void editEnte() {
        try {
            if (ente.getNombres() != null || ente.getApellidos() != null || ente.getRazonSocial() != null) {
                ente.setUserMod(us.getName_user());
                ente.setFechaMod(new Date());
                em.update(ente);
                cel = new CatEnteLazy();
                JsfUtil.update("mainForm");
                JsfUtil.executeJS("PF('dlgEditEnte').hide();");
            } else {
                JsfUtil.addErrorMessage("Error", "Los campos de nombres o razon social son abligatorios");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("MENSAJE DE ERROR", "ERROR DE APLICACION!!!");
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void validacionCedula() {
        try {
            if (ente.getCiRuc() != null) {
                if (this.existeEnte(ente.getCiRuc())) {
                    JsfUtil.addErrorMessage( Messages.ciRucExiste, "");
                } else {
                    if (ente.getEsPersona()) {
                        this.buscarDatoSeguro();
                    }
                }
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("MENSAJE DE ERROR", "ERROR DE APLICACION!!!");
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     * @param ciruc
     * @return
     */
    public Boolean existeEnte(String ciruc) {
        CatEnte temp = (CatEnte) em.find(Querys.getEnteByIdent, new String[]{"ciRuc"}, new Object[]{ciruc});
        return temp != null;
    }

    /*
    * SOLO FUNCIONA PARA PERSONAS NATURALES
     */

    /**
     *
     */

    public void buscarDatoSeguro() {
        try {
//            DatoSeguro ds = dss.getDatos(ente.getCiRuc(), false, 0);
//            if (ds != null) {
//                ente = dss.llenarEnte(ds, ente, false);
//            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("MENSAJE DE ERROR", "ERROR DE APLICACION!!!");
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void saveEnte() {
        try {
            if (ente.getNombres() != null || ente.getApellidos() != null || ente.getRazonSocial() != null) {
                if (ente.getCiRuc() == null) {
                    ente.setUserCre(us.getName_user());
                    ente.setFechaCre(new Date());
                    ente.setExcepcionales(true);
                    sg.guardarOActualizarEnte(ente);
                    this.hideDlg();
                } else if (this.existeEnte(ente.getCiRuc())) {
                    JsfUtil.addErrorMessage( Messages.ciRucExiste, "");
                } else {
                    vcu = new VerCedulaUtils();
                    ente.setUserCre(us.getName_user());
                    ente.setFechaCre(new Date());
                    if (ente.getEsPersona()) {
                        if (vcu.isCIValida(ente.getCiRuc())) {
                            em.persist(ente);
                            this.hideDlg();
                        } else {
                            JsfUtil.addErrorMessage( "Tipo Persona NATURAL", Messages.cedulaCIinvalida);
                        }
                    } else {
                        if (vcu.isRucValido(ente.getCiRuc())) {
                            em.persist(ente);
                            this.hideDlg();
                        } else {
                            JsfUtil.addErrorMessage( "Tipo Persona JURIDICA", Messages.cedulaCIinvalida);
                        }
                    }
                }
            } else {
                JsfUtil.addErrorMessage("Error", "Los campos de nombres o razon social son abligatorios");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("MENSAJE DE ERROR", "ERROR DE APLICACION!!!");
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void hideDlg() {
        ente = new CatEnte();
        cel = new CatEnteLazy();
        JsfUtil.executeJS("PF('dlgNewCliente').hide();");
        JsfUtil.update("mainForm");
    }

    /**
     *
     * @return
     */
    public CatEnteLazy getCel() {
        return cel;
    }

    /**
     *
     * @param cel
     */
    public void setCel(CatEnteLazy cel) {
        this.cel = cel;
    }

    /**
     *
     * @return
     */
    public UserSession getUs() {
        return us;
    }

    /**
     *
     * @param us
     */
    public void setUs(UserSession us) {
        this.us = us;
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

}
