/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.ayuda;

import com.origami.common.util.JsfUtil;
import java.io.Serializable;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 *
 * @author origami
 */
@Named
@ViewScoped
public class Manuales implements Serializable {

    /**
     *
     * @param url
     */
    public void descargarDocumento(String url) {
        JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "DescargarDocsRepositorio?id=" + url);
    }
}
