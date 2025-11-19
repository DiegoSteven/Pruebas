/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.LazyDataModel;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;

/**
 *
 * @author origami-idea
 */
@Named
@ViewScoped
public class Departamentos implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager acl;

    private LazyDataModel<GeDepartamento> departamentosLazy;
    private List<GeDepartamento> listDep = new ArrayList<>();
    private GeDepartamento departamento;
    private GeDepartamento padre;
    private Boolean nuevo = true;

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
        departamento = new GeDepartamento();
        departamentosLazy = new BaseLazyDataModel<>(GeDepartamento.class, "nombre");
        listDep = acl.findAll(Querys.getGeDepartamentoByEstado, new String[]{"estado"}, new Object[]{true});
    }

    /**
     *
     */
    public void showDlgNewDep() {
        nuevo = true;
        departamento = new GeDepartamento();
        JsfUtil.update("formNewDep");
        JsfUtil.executeJS("PF('dlgNDep').show();");
    }

    /**
     *
     * @param dep
     */
    public void showDlgEditDep(GeDepartamento dep) {
        nuevo = false;
        departamento = dep;
        if (dep.getPadre() != null) {
            padre = (GeDepartamento) acl.find(GeDepartamento.class, dep.getPadre());
        }
        JsfUtil.update("formNewDep");
        JsfUtil.executeJS("PF('dlgNDep').show();");
    }

    /**
     *
     */
    public void guardarDepartamento() {
        try {
            if (departamento.getNombre() != null) {
                if (padre == null) {
                    departamento.setPadre(null);
                } else {
                    departamento.setPadre(new BigInteger(padre.getId().toString()));
                }
                if (nuevo) {
                    departamento = (GeDepartamento) acl.persist(departamento);
                    if (departamento.getId() != null) {
                        JsfUtil.redirectFaces("/admin/users/departamentosList.xhtml");
                    } else {
                        JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                    }
                } else {
                    Boolean flag = acl.update(departamento);
                    if (flag) {
                        JsfUtil.redirectFaces("/admin/users/departamentosList.xhtml");
                    } else {
                        JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                    }
                }
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            Logger.getLogger(Departamentos.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     * @return
     */
    public Boolean getNuevo() {
        return nuevo;
    }

    /**
     *
     * @param nuevo
     */
    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    /**
     *
     * @return
     */
    public GeDepartamento getDepartamento() {
        return departamento;
    }

    /**
     *
     * @param departamento
     */
    public void setDepartamento(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    /**
     *
     * @return
     */
    public GeDepartamento getPadre() {
        return padre;
    }

    /**
     *
     * @param padre
     */
    public void setPadre(GeDepartamento padre) {
        this.padre = padre;
    }

    /**
     *
     * @return
     */
    public LazyDataModel<GeDepartamento> getDepartamentosLazy() {
        return departamentosLazy;
    }

    /**
     *
     * @param departamentosLazy
     */
    public void setDepartamentosLazy(LazyDataModel<GeDepartamento> departamentosLazy) {
        this.departamentosLazy = departamentosLazy;
    }

    /**
     *
     * @return
     */
    public List<GeDepartamento> getListDep() {
        return listDep;
    }

    /**
     *
     * @param listDep
     */
    public void setListDep(List<GeDepartamento> listDep) {
        this.listDep = listDep;
    }
}
