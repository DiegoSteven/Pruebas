/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.sgm.entities.CatCanton;
import com.origami.sgm.entities.CatParroquia;
import com.origami.sgm.entities.CatProvincia;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.LazyDataModel;

/**
 * Controlador para el facelet de mantenimiento de la tabla {@link CatParroquia}
 *
 * @author MauricioGuzmán
 */
@Named
@ViewScoped
public class GestionParroquias implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager aclServices;
//    
    private LazyDataModel<CatParroquia> parroquiaLazy;
    private BaseLazyDataModel<CatParroquia> listParroquiaLazy = new BaseLazyDataModel<CatParroquia>(CatParroquia.class);
    private CatParroquia nuevaParroquia = new CatParroquia();
    private CatParroquia editParroquia = new CatParroquia();
    private List<CatCanton> cantones;
    private List<CatCanton> cantonesMenu;
    private List<CatProvincia> provincias;
    private String nombres;

    /**
     *
     */
    public GestionParroquias() {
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
    public LazyDataModel<CatParroquia> getParroquiaLazy() {
        return parroquiaLazy;
    }

    /**
     *
     * @param parroquiaLazy
     */
    public void setParroquiaLazy(LazyDataModel<CatParroquia> parroquiaLazy) {
        this.parroquiaLazy = parroquiaLazy;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CatParroquia> getListParroquiaLazy() {
        return listParroquiaLazy;
    }

    /**
     *
     * @param listParroquiaLazy
     */
    public void setListParroquiaLazy(BaseLazyDataModel<CatParroquia> listParroquiaLazy) {
        this.listParroquiaLazy = listParroquiaLazy;
    }

    /**
     *
     * @return
     */
    public CatParroquia getNuevaParroquia() {
        return nuevaParroquia;
    }

    /**
     *
     * @param nuevaParroquia
     */
    public void setNuevaParroquia(CatParroquia nuevaParroquia) {
        this.nuevaParroquia = nuevaParroquia;
    }

    /**
     *
     * @return
     */
    public CatParroquia getEditParroquia() {
        return editParroquia;
    }

    /**
     *
     * @param editParroquia
     */
    public void setEditParroquia(CatParroquia editParroquia) {
        this.editParroquia = editParroquia;
    }

    /**
     *
     * @return
     */
    public List<CatCanton> getCantones() {
        return cantones;
    }

    /**
     *
     * @param cantones
     */
    public void setCantones(List<CatCanton> cantones) {
        this.cantones = cantones;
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
    public List<CatCanton> getCantonesMenu() {
        return cantonesMenu;
    }

    /**
     *
     * @param cantonesMenu
     */
    public void setCantonesMenu(List<CatCanton> cantonesMenu) {
        this.cantonesMenu = cantonesMenu;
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
        parroquiaLazy = new BaseLazyDataModel<CatParroquia>(CatParroquia.class);
        cantones = aclServices.findAll(CatCanton.class);
        provincias = aclServices.findAll(CatProvincia.class);
        cantonesMenu = aclServices.findAllEntCopy(CatCanton.class);
    }

    /**
     *
     * @return
     */
    public SelectItem[] getLisCantones() {
        int cantRegis = cantones.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(cantones.get(i).getNombre(), cantones.get(i).getNombre());
        }
        return options;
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
        nuevaParroquia = new CatParroquia();
        JsfUtil.update("formNewParroquia");
        JsfUtil.executeJS("PF('dlgAgrgParroquia').show();");
    }

    /**
     *
     * @param c
     */
    public void showDlgEdit(CatParroquia c) {
        editParroquia = c;
        JsfUtil.update("frmEditarParroquia");
        JsfUtil.executeJS("dlgEditParroquia.show();");
    }

    /**
     *
     */
    public void guardarParroquiaNuevo() {
        if (nuevaParroquia.getDescripcion() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            nuevaParroquia = (CatParroquia) aclServices.persist(nuevaParroquia);
            if (nuevaParroquia.getId() != null) {
                JsfUtil.redirectFaces("/admin/catastro/parroquias.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     */
    public void addParroquia() {
        if (nuevaParroquia.getDescripcion() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            nuevaParroquia = (CatParroquia) aclServices.persist(nuevaParroquia);
            if (nuevaParroquia.getId() != null) {
                JsfUtil.redirectFaces("/vistaprocesos/catastro/parroquiasuser.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     */
    public void updateParroquia() {
        if (editParroquia.getDescripcion() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            Boolean b = aclServices.update(editParroquia);
            if (b) {
                JsfUtil.redirectFaces("/vistaprocesos/catastro/parroquiasuser.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     */
    public void guardarParroquiaEditado() {
        if (editParroquia.getDescripcion() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            Boolean b = aclServices.update(editParroquia);
            if (b) {
                JsfUtil.redirectFaces("/admin/catastro/parroquias.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /*ME  AGREGADO*/

    /**
     *
     */

    public void doPreRenderView() {
        if (!JsfUtil.isAjaxRequest()) {
            iniView();
        }
    }

}
