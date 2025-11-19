/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.sgm.entities.CatTipoConjunto;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.LazyDataModel;

/**
 * Controlador para el facelet de mantenimiento de la tabla
 * {@link CatTipoConjunto}
 *
 * @author MauricioGuzmán
 */
@Named
@ViewScoped
public class GestionConjuntoTipos implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(GestionConjuntoTipos.class.getName());

    @jakarta.inject.Inject
    private Entitymanager aclServices;
//    
    private LazyDataModel<CatTipoConjunto> tipoConjuntoLazy;
    private BaseLazyDataModel<CatTipoConjunto> listConjuntoTiposLazy = new BaseLazyDataModel<CatTipoConjunto>(CatTipoConjunto.class);
    private CatTipoConjunto nuevoTipoConjunto = new CatTipoConjunto();
    private CatTipoConjunto editTipoConjunto = new CatTipoConjunto();
    private String nombres;

    /**
     *
     */
    public GestionConjuntoTipos() {
    }

    /**
     *
     * @return
     */
    public String getNombres() {
        return nombres;
    }

    /**
     *
     * @param nombres
     */
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    /**
     *
     * @return
     */
    public LazyDataModel<CatTipoConjunto> getTipoConjuntoLazy() {
        return tipoConjuntoLazy;
    }

    /**
     *
     * @param tipoConjuntoLazy
     */
    public void setTipoConjuntoLazy(LazyDataModel<CatTipoConjunto> tipoConjuntoLazy) {
        this.tipoConjuntoLazy = tipoConjuntoLazy;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CatTipoConjunto> getListConjuntoTiposLazy() {
        return listConjuntoTiposLazy;
    }

    /**
     *
     * @param listConjuntoTiposLazy
     */
    public void setListConjuntoTiposLazy(BaseLazyDataModel<CatTipoConjunto> listConjuntoTiposLazy) {
        this.listConjuntoTiposLazy = listConjuntoTiposLazy;
    }

    /**
     *
     * @return
     */
    public CatTipoConjunto getNuevoTipoConjunto() {
        return nuevoTipoConjunto;
    }

    /**
     *
     * @param nuevoTipoConjunto
     */
    public void setNuevoTipoConjunto(CatTipoConjunto nuevoTipoConjunto) {
        this.nuevoTipoConjunto = nuevoTipoConjunto;
    }

    /**
     *
     * @return
     */
    public CatTipoConjunto getEditTipoConjunto() {
        return editTipoConjunto;
    }

    /**
     *
     * @param editTipoConjunto
     */
    public void setEditTipoConjunto(CatTipoConjunto editTipoConjunto) {
        this.editTipoConjunto = editTipoConjunto;
    }

//    public void doPreRenderView() {
//        if (!JsfUtil.isAjaxRequest()) {
//            iniView();
//        }
//    }

    /**
     *
     */
    @PostConstruct
    protected void iniView() {
        tipoConjuntoLazy = new BaseLazyDataModel<CatTipoConjunto>(CatTipoConjunto.class);
    }

    /**
     *
     */
    public void showDlgNew() {
        nuevoTipoConjunto = new CatTipoConjunto();
        JsfUtil.update("formNewTipoConjunto");
        JsfUtil.executeJS("PF('dlgAgrgTipoConjunto').show();");
    }

    /**
     *
     * @param c
     */
    public void showDlgEdit(CatTipoConjunto c) {
        editTipoConjunto = c;
        JsfUtil.update("frmEditarTipoConjunto");
        JsfUtil.executeJS("dlgEditTipoConjunto.show();");
    }

    /**
     *
     */
    public void guardarTipoConjuntoNuevo() {
        if (nuevoTipoConjunto.getNombre() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            nuevoTipoConjunto = (CatTipoConjunto) aclServices.persist(nuevoTipoConjunto);
            if (nuevoTipoConjunto.getId() != null) {
                JsfUtil.redirectFaces("/admin/catastro/conjuntoTipos.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     */
    public void guardarTipoConjuntoEditado() {
        if (editTipoConjunto.getNombre() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            Boolean b = aclServices.update(editTipoConjunto);
            if (b) {
                JsfUtil.redirectFaces("/admin/catastro/conjuntoTipos.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     * @param delete
     */
    public void eliminarTipoCon(CatTipoConjunto delete) {
        try {
            aclServices.delete(delete);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Eliminat tipo Conj.", e);
        }
    }

}
