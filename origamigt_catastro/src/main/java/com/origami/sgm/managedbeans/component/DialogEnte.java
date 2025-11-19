/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.origami.common.util.JsfUtil;
import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.models.DatoSeguro;
import com.origami.sgm.lazymodels.CatEnteLazy;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;

/**
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class DialogEnte implements Serializable {

//    @javax.inject.Inject
//    private DatoSeguroServices datoSeguroSeguro;
    private Boolean esPersona = true;
    private CatEnteLazy entes;
    private CatEnte ente;
    private String cedula;
    private DatoSeguro data;
    private String msg;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        data = null;
        entes = new CatEnteLazy(esPersona, "A");
    }

    /**
     *
     * @param intentos
     * @return
     */
    public Boolean buscarEnteDatoSeguro(Integer intentos) {
        try {
//            data = datoSeguroSeguro.getDatos(cedula, false, 0);
            if (data == null) {
                msg = "No se ha encontrado al ente";
                return false;
            }
//            ente = datoSeguroSeguro.getEnteFromDatoSeguro(data);
            //JsfUtil.addErrorMessage( "Info", "Se ha encontrado al ente "+ente.getNombres());
            msg = "Se ha encontrado al cliente " + ente.getNombres() + " " + ente.getApellidos();
            JsfUtil.update("frmEnte");
            JsfUtil.executeJS("PF('dlgMsg').show()");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     *
     */
    public void cambioTipoPersona() {
        entes = new CatEnteLazy(esPersona, "A");
    }

    /**
     *
     */
    public void agregar() {
        JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "generic/entefaces.xhtml");
    }

    /**
     *
     */
    public void returnEnte() {
        if (ente != null) {
            selectEnte(ente);
        }
    }

    /**
     *
     * @param ente
     */
    public void selectEnte(CatEnte ente) {
        JsfUtil.closeDialog(ente);
    }

    /**
     *
     * @return
     */
    public CatEnteLazy getEntes() {
        return entes;
    }

    /**
     *
     * @param entes
     */
    public void setEntes(CatEnteLazy entes) {
        this.entes = entes;
    }

    /**
     *
     * @return
     */
    public Boolean getEsPersona() {
        return esPersona;
    }

    /**
     *
     * @param esPersona
     */
    public void setEsPersona(Boolean esPersona) {
        this.esPersona = esPersona;
    }

    /**
     *
     */
    public DialogEnte() {
    }

    /**
     *
     * @return
     */
    public String getCedula() {
        return cedula;
    }

    /**
     *
     * @param cedula
     */
    public void setCedula(String cedula) {
        this.cedula = cedula;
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
    public String getMsg() {
        return msg;
    }

    /**
     *
     * @param msg
     */
    public void setMsg(String msg) {
        this.msg = msg;
    }

}
