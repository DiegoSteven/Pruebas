/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.ayuda;

import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 * @author origami
 */
@Named
@ViewScoped
public class Manuales implements Serializable {

    /**
     * @param url
     */
    public void descargarDocumento(String url) {
        JsfUtil.redirectNewTab(SisVars.urlbase + "DescargarDocsRepositorio?id=" + url);
    }
}
