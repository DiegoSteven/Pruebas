/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.sgm.entities.GeRequisitosTramite;
import com.origami.sgm.entities.GeTipoConsultas;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.LazyDataModel;

/**
 * Controlador para el facelet de mantenimiento de la tabla
 * {@link GeRequisitosTramite} que permite administrar los requisitos que se
 * nesetan para iniciar un tramite no implemantado esta opcion para version de
 * ibarra
 *
 * @author MauricioGuzmán
 */
@Named
@ViewScoped
public class TramiteRequisitos implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager aclServices;

    private LazyDataModel<GeRequisitosTramite> tramiteRequisitosLazy;
    private LazyDataModel<GeTipoTramite> tiposTramiteLazy;
    private BaseLazyDataModel<GeRequisitosTramite> listTramiteRequisitosLazy = new BaseLazyDataModel<GeRequisitosTramite>(GeRequisitosTramite.class);
    private BaseLazyDataModel<GeTipoTramite> lisTiposTramiteLazy = new BaseLazyDataModel<GeTipoTramite>(GeTipoTramite.class, "descripcion");
    private GeRequisitosTramite nuevaTramiteRequisitos = new GeRequisitosTramite();
    private GeRequisitosTramite editTramiteRequisitos = new GeRequisitosTramite();
    private List<GeTipoConsultas> geTipoConsultas;
    private List<GeTipoTramite> lisGeTipoTramite = new ArrayList<GeTipoTramite>();
    private Boolean esDialogAgregar = true;
    private String nombres;

    /**
     *
     */
    public TramiteRequisitos() {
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
    public LazyDataModel<GeRequisitosTramite> getTramiteRequisitosLazy() {
        return tramiteRequisitosLazy;
    }

    /**
     *
     * @param tramiteRequisitosLazy
     */
    public void setTramiteRequisitosLazy(LazyDataModel<GeRequisitosTramite> tramiteRequisitosLazy) {
        this.tramiteRequisitosLazy = tramiteRequisitosLazy;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<GeRequisitosTramite> getListTramiteRequisitosLazy() {
        return listTramiteRequisitosLazy;
    }

    /**
     *
     * @param listTramiteRequisitosLazy
     */
    public void setListTramiteRequisitosLazy(BaseLazyDataModel<GeRequisitosTramite> listTramiteRequisitosLazy) {
        this.listTramiteRequisitosLazy = listTramiteRequisitosLazy;
    }

    /**
     *
     * @return
     */
    public GeRequisitosTramite getNuevaTramiteRequisitos() {
        return nuevaTramiteRequisitos;
    }

    /**
     *
     * @param nuevaTramiteRequisitos
     */
    public void setNuevaTramiteRequisitos(GeRequisitosTramite nuevaTramiteRequisitos) {
        this.nuevaTramiteRequisitos = nuevaTramiteRequisitos;
    }

    /**
     *
     * @return
     */
    public GeRequisitosTramite getEditTramiteRequisitos() {
        return editTramiteRequisitos;
    }

    /**
     *
     * @param editTramiteRequisitos
     */
    public void setEditTramiteRequisitos(GeRequisitosTramite editTramiteRequisitos) {
        this.editTramiteRequisitos = editTramiteRequisitos;
    }

    /**
     *
     * @return
     */
    public List<GeTipoConsultas> getGeTipoConsultas() {
        return geTipoConsultas;
    }

    /**
     *
     * @param geTipoConsultas
     */
    public void setGeTipoConsultas(List<GeTipoConsultas> geTipoConsultas) {
        this.geTipoConsultas = geTipoConsultas;
    }

    /**
     *
     * @return
     */
    public List<GeTipoTramite> getLisGeTipoTramite() {
        return lisGeTipoTramite;
    }

    /**
     *
     * @param lisGeTipoTramite
     */
    public void setLisGeTipoTramite(List<GeTipoTramite> lisGeTipoTramite) {
        this.lisGeTipoTramite = lisGeTipoTramite;
    }

    /**
     *
     * @return
     */
    public LazyDataModel<GeTipoTramite> getTiposTramiteLazy() {
        return tiposTramiteLazy;
    }

    /**
     *
     * @param tiposTramiteLazy
     */
    public void setTiposTramiteLazy(LazyDataModel<GeTipoTramite> tiposTramiteLazy) {
        this.tiposTramiteLazy = tiposTramiteLazy;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<GeTipoTramite> getLisTiposTramiteLazy() {
        return lisTiposTramiteLazy;
    }

    /**
     *
     * @param lisTiposTramiteLazy
     */
    public void setLisTiposTramiteLazy(BaseLazyDataModel<GeTipoTramite> lisTiposTramiteLazy) {
        this.lisTiposTramiteLazy = lisTiposTramiteLazy;
    }

    /**
     *
     * @return
     */
    public Boolean getEsDialogAgregar() {
        return esDialogAgregar;
    }

    /**
     *
     * @param esDialogAgregar
     */
    public void setEsDialogAgregar(Boolean esDialogAgregar) {
        this.esDialogAgregar = esDialogAgregar;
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
        tiposTramiteLazy = new BaseLazyDataModel<GeTipoTramite>(GeTipoTramite.class, "descripcion");
        tramiteRequisitosLazy = new BaseLazyDataModel<GeRequisitosTramite>(GeRequisitosTramite.class);
        geTipoConsultas = aclServices.findAll(GeTipoConsultas.class);
    }

    /**
     *
     * @return
     */
    public SelectItem[] getLisTipoConsulta() {
        int cantRegis = geTipoConsultas.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(geTipoConsultas.get(i).getConsultaPor(), geTipoConsultas.get(i).getConsultaPor());
        }
        return options;
    }

    /**
     *
     */
    public void showDlgNew() {
        nuevaTramiteRequisitos = new GeRequisitosTramite();
        JsfUtil.update("formNewTramiteRequisitos");
        JsfUtil.executeJS("PF('dlgAgrgTramiteRequisitos').show();");
    }

    /**
     *
     * @param c
     */
    public void showDlgEdit(GeRequisitosTramite c) {
        editTramiteRequisitos = c;
        lisGeTipoTramite = (List<GeTipoTramite>) editTramiteRequisitos.getGeTipoTramiteCollection();
        JsfUtil.update("frmEditarTramiteRequisitos");
        JsfUtil.executeJS("PF('dlgEditTramiteRequisitos').show();");
    }

    /**
     *
     */
    public void abrirDialogTipoTramite() {
        esDialogAgregar = true;
        JsfUtil.update("formSelectTramite");
        JsfUtil.executeJS("PF('dlgTiposTramiteLazy').show();");
    }

    /**
     *
     */
    public void abrirDialogTipoTramiteEdit() {
        esDialogAgregar = false;
        JsfUtil.update("formSelectTramite");
        JsfUtil.executeJS("PF('dlgTiposTramiteLazy').show();");
    }

    /**
     *
     * @param item
     */
    public void eliminarTipoTramite(GeTipoTramite item) {
        for (int p = 0; p < lisGeTipoTramite.size(); p++) {
            if (lisGeTipoTramite.get(p).equals(item)) {
                lisGeTipoTramite.remove(p);
            }
        }
        if (esDialogAgregar) {
            JsfUtil.update("formNewTramiteRequisitos");
        } else {
            JsfUtil.update("frmEditarTramiteRequisitos");
        }
    }

    /**
     *
     * @param item
     */
    public void agregarTiposTramite(GeTipoTramite item) {
        if (item.getEstado()) {
            if (lisGeTipoTramite.contains(item)) {
                JsfUtil.addErrorMessage( Messages.elementoRepetido, "");
            } else {
                lisGeTipoTramite.add(item);
                if (esDialogAgregar) {
                    JsfUtil.update("formNewTramiteRequisitos");
                } else {
                    JsfUtil.update("frmEditarTramiteRequisitos");
                }
            }
        } else {
            JsfUtil.addErrorMessage( Messages.elementoInactivo, "");
        }
    }

    /**
     *
     */
    public void guardarTramiteRequisitosNuevo() {
        if (nuevaTramiteRequisitos.getNombre() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            nuevaTramiteRequisitos.setGeTipoTramiteCollection(lisGeTipoTramite);
            nuevaTramiteRequisitos = (GeRequisitosTramite) aclServices.persist(nuevaTramiteRequisitos);
            if (nuevaTramiteRequisitos.getId() != null) {
                JsfUtil.redirectFaces("/admin/catastro/tramiteRequisitos.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     */
    public void guardarTramiteRequisitosEditado() {
        if (editTramiteRequisitos.getNombre() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            editTramiteRequisitos.setGeTipoTramiteCollection(lisGeTipoTramite);
            Boolean b = aclServices.update(editTramiteRequisitos);
            if (b) {
                JsfUtil.redirectFaces("/admin/catastro/tramiteRequisitos.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

}
