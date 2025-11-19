/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app;

import com.origami.common.util.JsfUtil;
import com.origami.sgm.services.interfaces.TitulosReporteCacheLocal;
import java.io.Serializable;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 * Controlador del adminitrador del menu.
 *
 * @author Angel Navarro
 * @Date 25/05/2016
 */
@Named
@ViewScoped
public class CPanelMain implements Serializable {

    /**
     * Creates a new instance of CPanelMain
     */
    public CPanelMain() {
    }

    @Inject
    private TitulosReporteCacheLocal menuTitulosReporte;

    @Inject
    private AppMenu menu;

    /**
     *
     */
    @PostConstruct
    public void initView() {

    }

    /**
     * Inicializar el menu
     */
    public void iniciarMenu() {
        this.menu.clearMenuWorkflow();
        this.menu.getMenuWorkflow();
        JsfUtil.redirectFaces("/cpanel/cpanelMain.xhtml");
    }

    /**
     *
     */
    public void iniciarArbol() {
        try {
            this.menuTitulosReporte.clearCache();
            this.menuTitulosReporte.getTree();
            JsfUtil.redirectFaces("/cpanel/cpanelMain.xhtml");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param urlFacelet
     * @param alto
     * @param ancho
     */
    public void mostrarDialog(String urlFacelet, String alto, String ancho) {
        JsfUtil.openDialog(urlFacelet, null, ancho, alto);
    }

    public void iniciarProp() {
        try {
            JsfUtil.redirectFaces("/ReloadConfig");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
