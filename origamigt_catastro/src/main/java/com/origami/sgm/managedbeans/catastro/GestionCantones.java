/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.sgm.entities.CatCanton;
import com.origami.sgm.entities.CatProvincia;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.List;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.LazyDataModel;

/**
 * Controlador para el facelet de mantenimiento de la tabla {@link CatCanton}
 *
 * @author MauricioGuzmán
 */
@Named
@ViewScoped
public class GestionCantones implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager aclServices;
//    
    private LazyDataModel<CatCanton> cantonLazy;
    private BaseLazyDataModel<CatCanton> listCantonLazy = new BaseLazyDataModel<>(CatCanton.class);
    private CatCanton nuevoCanton = new CatCanton();
    private CatCanton editCanton = new CatCanton();
    private List<CatProvincia> provincias;
    private List<CatProvincia> provinciasMenu;
    private String nombres;

    /**
     *
     */
    public GestionCantones() {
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
    public LazyDataModel<CatCanton> getCantonLazy() {
        return cantonLazy;
    }

    /**
     *
     * @param cantonLazy
     */
    public void setCantonLazy(LazyDataModel<CatCanton> cantonLazy) {
        this.cantonLazy = cantonLazy;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CatCanton> getListCantonLazy() {
        return listCantonLazy;
    }

    /**
     *
     * @param listCantonLazy
     */
    public void setListCantonLazy(BaseLazyDataModel<CatCanton> listCantonLazy) {
        this.listCantonLazy = listCantonLazy;
    }

    /**
     *
     * @return
     */
    public CatCanton getNuevoCanton() {
        return nuevoCanton;
    }

    /**
     *
     * @param nuevoCanton
     */
    public void setNuevoCanton(CatCanton nuevoCanton) {
        this.nuevoCanton = nuevoCanton;
    }

    /**
     *
     * @return
     */
    public CatCanton getEditCanton() {
        return editCanton;
    }

    /**
     *
     * @param editCanton
     */
    public void setEditCanton(CatCanton editCanton) {
        this.editCanton = editCanton;
    }

    /**
     *
     * @return
     */
    public List<CatProvincia> getProvincias() {
        return provincias;
    }

    /**
     *
     * @param provincias
     */
    public void setProvincias(List<CatProvincia> provincias) {
        this.provincias = provincias;
    }

    /**
     *
     * @return
     */
    public List<CatProvincia> getProvinciasMenu() {
        return provinciasMenu;
    }

    /**
     *
     * @param provinciasMenu
     */
    public void setProvinciasMenu(List<CatProvincia> provinciasMenu) {
        this.provinciasMenu = provinciasMenu;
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
        cantonLazy = new BaseLazyDataModel<>(CatCanton.class);
        provincias = aclServices.findAll(CatProvincia.class);
        provinciasMenu = aclServices.findAllEntCopy(CatProvincia.class);
    }

    /**
     *
     * @return
     */
    public SelectItem[] getLisProvincias() {
        int cantRegis = provincias.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(provincias.get(i).getDescripcion(), provincias.get(i).getDescripcion());
        }
        return options;
    }

    /**
     *
     */
    public void showDlgNew() {
        nuevoCanton = new CatCanton();
        JsfUtil.update("formNewCanton");
        JsfUtil.executeJS("PF('dlgAgrgCanton').show();");
    }

    /**
     *
     * @param c
     */
    public void showDlgEdit(CatCanton c) {
        editCanton = c;
        JsfUtil.update("frmEditarCanton");
        JsfUtil.executeJS("dlgEditCanton.show();");
    }

    /**
     *
     */
    public void guardarCantonNuevo() {
        if (nuevoCanton.getNombre() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            nuevoCanton = (CatCanton) aclServices.persist(nuevoCanton);
            if (nuevoCanton.getId() != null) {
                JsfUtil.redirectFaces("/admin/catastro/cantones.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     */
    public void guardarCantonEditado() {
        if (editCanton.getNombre() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            Boolean b = aclServices.update(editCanton);
            if (b) {
                JsfUtil.redirectFaces("/admin/catastro/cantones.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

}
