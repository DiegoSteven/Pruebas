/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.common.lazy.LazyModel;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.AclRol;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.LazyDataModel;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.common.util.Utils;

/**
 *
 * @author origami-idea
 */
@Named
@ViewScoped
public class Roles implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager acl;
    private LazyModel<AclRol> rolesLazy;
    private List<GeDepartamento> listDep;
    private List<String> opciones;
    private GeDepartamento departamento;
    private AclRol aclRol = new AclRol();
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
        rolesLazy = new LazyModel<>(AclRol.class, "nombre");
        listDep = acl.findAll(Querys.getGeDepartamentoByEstado, new String[]{"estado"}, new Object[]{true});
    }

    /**
     *
     */
    public void showDlgNewRol() {
        nuevo = true;
        aclRol = new AclRol();
        departamento = null;
        opciones = new ArrayList<>();
        JsfUtil.update("formEditarRol");
        JsfUtil.executeJS("PF('dlgEditRol').show();");
    }

    /**
     *
     * @param r
     */
    public void showDlgEditRol(AclRol r) {
        nuevo = false;
        aclRol = r;
        if (r.getDepartamento() != null) {
            departamento = r.getDepartamento();
        }
        if (r.getOpcionesFicha() == null) {
            opciones = new ArrayList<>();
        } else {
            opciones = new ArrayList<>();
            for (String xd : r.getOpcionesFicha().split(",")) {
                opciones.add(xd);
            }
        }

        JsfUtil.update("formEditarRol");
        JsfUtil.executeJS("PF('dlgEditRol').show();");
    }

    public void filtrar(Integer tipo) {
        switch (tipo) {
            case 1:
                rolesLazy.addFilter("estado", true);
                break;
            case 2:
               rolesLazy.addFilter("estado", false);
                break;
            default:
                rolesLazy.getFilterss().remove("estado");
        }
    }
    
    /**
     *
     */
    public void guardarRol() {
        try {
            if (aclRol.getNombre() != null) {
                if (departamento == null) {
                    aclRol.setDepartamento(null);
                } else {
                    aclRol.setDepartamento(departamento);
                }
                if (Utils.isNotEmpty(opciones)) {
                    int x = 0;
                    String text = null;
                    for (String opcion : opciones) {
                        if (x == 0) {
                            text = opcion;
                        } else {
                            text = text + "," + opcion;
                        }
                        x++;
                    }
                    aclRol.setOpcionesFicha(text);
                }
                if (nuevo) {
                    aclRol = (AclRol) acl.persist(aclRol);
                    if (aclRol.getId() != null) {
                        JsfUtil.redirectFaces("/admin/users/rolesList.xhtml");
                    } else {
                        JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                    }
                } else {
                    Boolean flag = acl.update(aclRol);
                    if (flag) {
                        JsfUtil.redirectFaces("/admin/users/rolesList.xhtml");
                    } else {
                        JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                    }
                }
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            Logger.getLogger(Roles.class.getName()).log(Level.SEVERE, null, e);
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
    public AclRol getAclRol() {
        return aclRol;
    }

    /**
     *
     * @param aclRol
     */
    public void setAclRol(AclRol aclRol) {
        this.aclRol = aclRol;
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

    /**
     *
     * @return
     */
    public LazyModel<AclRol> getRolesLazy() {
        return rolesLazy;
    }

    /**
     *
     * @param rolesLazy
     */
    
    public void setRolesLazy(LazyModel<AclRol> rolesLazy) {
        this.rolesLazy = rolesLazy;
    }

    /**
     *
     * @return
     */
    public List<String> getOpciones() {
        return opciones;
    }

    /**
     *
     * @param opciones
     */
    public void setOpciones(List<String> opciones) {
        this.opciones = opciones;
    }
}
