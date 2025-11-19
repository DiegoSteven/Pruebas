/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.origami.common.util.JsfUtil;
import com.origami.app.config.SisVars;
import jakarta.annotation.PostConstruct;
import jakarta.faces.component.FacesComponent;
import jakarta.faces.component.UINamingContainer;

/**
 *
 * @author Angel Navarro
 * @date 29/08/2016
 */
@FacesComponent(value = "detalleTareasCont")
public class detalleTareasControler extends UINamingContainer {

    /**
     *
     */
    @PostConstruct
    public void init() {

    }

    /**
     *
     * @param url
     */
    public void descargarDocumento(String url) {
        String s[] = url.split("nodeRef=");
        JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "DescargarDocsRepositorio?idDoc=" + s[1]);
    }

    /**
     *
     * @param url
     */
    public void showDocument(String url) {
        JsfUtil.redirectNewTab(url);
    }

    /**
     *
     * @param url
     * @param type
     */
    public void descargarDocumento(String url, String type) {
        if (url != null && url.trim().length() > 0) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "DescargarDocsRepositorio?idDoc=" + url + "&type=" + type);
        }
    }

    /**
     *
     * @param url
     * @param type
     */
    public void showDocument1(String url, String type) {
        if (url != null && url.trim().length() > 0) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "showDocuments?idDoc=" + url + "&type=" + type);
        }
    }

}
