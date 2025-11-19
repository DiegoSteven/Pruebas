/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import java.io.Serializable;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;

/**
 *
 * @author Fernando
 */
@ViewScoped
public class BloquesDialogConf implements Serializable {

    private Boolean transitorio = false;

    /**
     *
     */
    @PostConstruct
    public void inicializar() {
        transitorio = false;
    }

    /**
     *
     */
    public BloquesDialogConf() {
    }

    /**
     *
     * @return
     */
    public Boolean getTransitorio() {
        return transitorio;
    }

    /**
     *
     * @param transitorio
     */
    public void setTransitorio(Boolean transitorio) {
        this.transitorio = transitorio;
    }

}
