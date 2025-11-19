/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.sgm.entities.CatCiudadela;
import com.origami.sgm.entities.CatParroquia;
import com.origami.sgm.entities.CatTipoConjunto;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 * Controlador para el facelet de mantenimiento de la tabla {@link CatCiudadela}
 *
 * @author adrian
 */
@Named
@ViewScoped
public class GestionCiudadelas implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager aclServices;
//    
    private BaseLazyDataModel<CatCiudadela> ciudadelaLazy;
    private CatCiudadela nuevaCiudadela = new CatCiudadela();
    private CatCiudadela editCiudadela = new CatCiudadela();
    private List<CatParroquia> parroquias;
    private List<CatTipoConjunto> conjuntoTipos;
    private List<CatTipoConjunto> conjuntoTiposMenu;

    /**
     *
     */
    public GestionCiudadelas() {
    }

    private String nombres;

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
        ciudadelaLazy = new BaseLazyDataModel<>(CatCiudadela.class);
        conjuntoTipos = aclServices.findAll(CatTipoConjunto.class);
        Map<String, Object> paramt = new HashMap<>();
//        paramt.put("idCanton", aclServices.find(Querys.getParroquiasByCanton, new String[]{"codigoNacional", "codNac"}, new Object[]{SisVars.CANTON, SisVars.PROVINCIA}));
//        parroquias = aclServices.findObjectByParameterOrderList(CatParroquia.class, paramt, new String[]{"codigoParroquia"}, true);
        parroquias = aclServices.findAllEntCopy(CatParroquia.class);
        conjuntoTiposMenu = aclServices.findAllEntCopy(CatTipoConjunto.class);
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CatCiudadela> getCiudadelaLazy() {
        return ciudadelaLazy;
    }

    /**
     *
     * @param ciudadelaLazy
     */
    public void setCiudadelaLazy(BaseLazyDataModel<CatCiudadela> ciudadelaLazy) {
        this.ciudadelaLazy = ciudadelaLazy;
    }

    /**
     *
     * @return
     */
    public SelectItem[] getLisTipoConjunto() {
        int cantRegis = conjuntoTipos.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(conjuntoTipos.get(i).getNombre(), conjuntoTipos.get(i).getNombre());
        }
        return options;
    }

    /**
     *
     */
    public void showDlgNew() {
        nuevaCiudadela = new CatCiudadela();
        JsfUtil.update("formNewCiudadela");
        JsfUtil.executeJS("PF('dlgAgrgCiudadela').show();");
    }

    /**
     *
     * @param c
     */
    public void showDlgEdit(CatCiudadela c) {
        editCiudadela = c;
        JsfUtil.update("frmEditarCiudadela");
        JsfUtil.executeJS("dlgEditCiu.show();");
    }

    /**
     *
     */
    public void guardarCiudadelaNuevo() {
        if (nuevaCiudadela.getNombre() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            //nuevaCiudadela.setEstado(Boolean.TRUE);
            nuevaCiudadela = (CatCiudadela) aclServices.persist(nuevaCiudadela);
            if (nuevaCiudadela.getId() != null) {
                JsfUtil.redirectFaces("/admin/catastro/ciudadelas.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     */
    public void guardarCiudadelaEditado() {
        if (editCiudadela.getNombre() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            Boolean b = aclServices.update(editCiudadela);
            if (b) {
                JsfUtil.redirectFaces("/admin/catastro/ciudadelas.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     * @return
     */
    public CatCiudadela getNuevaCiudadela() {
        return nuevaCiudadela;
    }

    /**
     *
     * @param nuevaCiudadela
     */
    public void setNuevaCiudadela(CatCiudadela nuevaCiudadela) {
        this.nuevaCiudadela = nuevaCiudadela;
    }

    /**
     *
     * @return
     */
    public CatCiudadela getEditCiudadela() {
        return editCiudadela;
    }

    /**
     *
     * @param editCiudadela
     */
    public void setEditCiudadela(CatCiudadela editCiudadela) {
        this.editCiudadela = editCiudadela;
    }

    /**
     *
     * @return
     */
    public List<CatTipoConjunto> getConjuntoTipos() {
        return conjuntoTipos;
    }

    /**
     *
     * @param conjuntoTipos
     */
    public void setConjuntoTipos(List<CatTipoConjunto> conjuntoTipos) {
        this.conjuntoTipos = conjuntoTipos;
    }

    /**
     *
     * @return
     */
    public List<CatTipoConjunto> getConjuntoTiposMenu() {
        return conjuntoTiposMenu;
    }

    /**
     *
     * @param conjuntoTiposMenu
     */
    public void setConjuntoTiposMenu(List<CatTipoConjunto> conjuntoTiposMenu) {
        this.conjuntoTiposMenu = conjuntoTiposMenu;
    }

    /**
     *
     * @return
     */
    public List<CatParroquia> getParroquias() {
        return parroquias;
    }

    /**
     *
     * @param parroquias
     */
    public void setParroquias(List<CatParroquia> parroquias) {
        this.parroquias = parroquias;
    }

}
