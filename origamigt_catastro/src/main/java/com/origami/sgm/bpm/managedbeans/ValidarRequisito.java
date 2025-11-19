/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans;

import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.GeRequisitosTramite;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author origami-idea, AngelNavarro
 */
@Named
@ViewScoped
public class ValidarRequisito implements Serializable {

    @Inject
    private UserSession session;

    private List<GeTipoTramite> tramites;
    private GeTipoTramite tipoTramite;
    private List<GeRequisitosTramite> requisitos;
    private String entrada;
    private ArrayList entradas;

    @jakarta.inject.Inject
    private Entitymanager aclServices;

    /**
     *
     */
    @PostConstruct
    public void init() {
        entradas = new ArrayList<>();
        tramites = aclServices.findAll(Querys.getGeTipoTramiteById, new String[]{"id"}, new Object[]{1L});
    }

    /**
     *
     * @return
     */
    public String agregarEntrada() {
        String s = "";
        entradas.add(s);
        return s;
    }

    /**
     *
     * @param tr
     */
    public void comenzarTramiteRedirect(GeTipoTramite tr) {
        try {
            session.setActKey(tr.getActivitykey());
            JsfUtil.redirectFaces(tr.getFaceletInicial());
        } catch (Exception e) {
            Logger.getLogger(ValidarRequisito.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     * @return
     */
    public List<GeTipoTramite> getTramites() {
        return tramites;
    }

    /**
     *
     * @param tramites
     */
    public void setTramites(List<GeTipoTramite> tramites) {
        this.tramites = tramites;

    }

    /**
     *
     * @return
     */
    public GeTipoTramite getTipoTramite() {
        return tipoTramite;
    }

    /**
     *
     * @param tipoTramite
     */
    public void setTipoTramite(GeTipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
    }

    /**
     *
     * @return
     */
    public List<GeRequisitosTramite> getRequisitos() {
        return requisitos;
    }

    /**
     *
     * @param requisitos
     */
    public void setRequisitos(List<GeRequisitosTramite> requisitos) {
        this.requisitos = requisitos;
    }

    /**
     *
     * @return
     */
    public String getEntrada() {
        return entrada;
    }

    /**
     *
     * @param entrada
     */
    public void setEntrada(String entrada) {
        this.entrada = entrada;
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
