/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Messages;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.AclRol;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.sgm.entities.ParametrosDisparador;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.LazyDataModel;

/**
 * Controlador para realizar el mantenimiento de la tabla
 * {@link ParametrosDisparador}, que permite pasarle los parametro definidos en
 * los tramites
 *
 * @author MauricioGuzmán
 */
@Named
@ViewScoped
public class DisparadorParametros implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    @jakarta.inject.Inject
    private Entitymanager aclServices;

    private LazyDataModel<ParametrosDisparador> parametrosDisparadorLazy;
    private BaseLazyDataModel<ParametrosDisparador> lisParametrosDisparadorLazy;
    private ParametrosDisparador nuevaParametrosDisparador = new ParametrosDisparador();
    private ParametrosDisparador editParametrosDisparador = new ParametrosDisparador();
    private List<GeTipoTramite> lisGeTipoTramite = new ArrayList<GeTipoTramite>();
    private List<AclUser> lisAclUser = new ArrayList<AclUser>();
    private GeDepartamento dep;
    private AclRol rol;

    /**
     *
     */
    public DisparadorParametros() {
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
    public LazyDataModel<ParametrosDisparador> getParametrosDisparadorLazy() {
        return parametrosDisparadorLazy;
    }

    /**
     *
     * @param parametrosDisparadorLazy
     */
    public void setParametrosDisparadorLazy(LazyDataModel<ParametrosDisparador> parametrosDisparadorLazy) {
        this.parametrosDisparadorLazy = parametrosDisparadorLazy;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<ParametrosDisparador> getLisParametrosDisparadorLazy() {
        return lisParametrosDisparadorLazy;
    }

    /**
     *
     * @param lisParametrosDisparadorLazy
     */
    public void setLisParametrosDisparadorLazy(BaseLazyDataModel<ParametrosDisparador> lisParametrosDisparadorLazy) {
        this.lisParametrosDisparadorLazy = lisParametrosDisparadorLazy;
    }

    /**
     *
     * @return
     */
    public ParametrosDisparador getNuevaParametrosDisparador() {
        return nuevaParametrosDisparador;
    }

    /**
     *
     * @param nuevaParametrosDisparador
     */
    public void setNuevaParametrosDisparador(ParametrosDisparador nuevaParametrosDisparador) {
        this.nuevaParametrosDisparador = nuevaParametrosDisparador;
    }

    /**
     *
     * @return
     */
    public ParametrosDisparador getEditParametrosDisparador() {
        return editParametrosDisparador;
    }

    /**
     *
     * @param editParametrosDisparador
     */
    public void setEditParametrosDisparador(ParametrosDisparador editParametrosDisparador) {
        this.editParametrosDisparador = editParametrosDisparador;
    }

    /**
     *
     * @return
     */
    public List<AclUser> getLisAclUser() {
        return lisAclUser;
    }

    /**
     *
     * @param lisAclUser
     */
    public void setLisAclUser(List<AclUser> lisAclUser) {
        this.lisAclUser = lisAclUser;
    }

    /**
     *
     * @return
     */
    public GeDepartamento getDep() {
        return dep;
    }

    /**
     *
     * @param dep
     */
    public void setDep(GeDepartamento dep) {
        this.dep = dep;
    }

    /**
     *
     * @return
     */
    public AclRol getRol() {
        return rol;
    }

    /**
     *
     * @param rol
     */
    public void setRol(AclRol rol) {
        this.rol = rol;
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
    @PostConstruct
    protected void iniView() {
        parametrosDisparadorLazy = new BaseLazyDataModel<>(ParametrosDisparador.class);
        lisGeTipoTramite = aclServices.findAllOrdered(GeTipoTramite.class, new String[]{"descripcion"}, new Boolean[]{true});
        lisAclUser = aclServices.findAllOrdered(AclUser.class, new String[]{"usuario"}, new Boolean[]{true});
    }

    private void borrarVar() {
        dep = null;
        rol = null;
    }

    /**
     *
     */
    public void showDlgNew() {
        borrarVar();
        JsfUtil.update("formNewParametrosDisparador");
        JsfUtil.executeJS("PF('dlgAgrgParametrosDisparador').show();");
    }

    /**
     *
     * @param c
     */
    public void showDlgEdit(ParametrosDisparador c) {
        borrarVar();
        editParametrosDisparador = c;
        if (c.getResponsable() != null) {
            if (c.getResponsable().getAclRolCollection() != null) {
                for (AclRol r : c.getResponsable().getAclRolCollection()) {
                    if (r.getAclUserCollection().contains(c.getResponsable())) {
                        rol = (AclRol) aclServices.find(AclRol.class, r.getId());
                        dep = rol.getDepartamento();
                        break;
                    }
                }
            }
        }
        JsfUtil.update("frmEditarParametrosDisparador");
        JsfUtil.executeJS("PF('dlgEditParametrosDisparador').show();");
    }

    /**
     *
     */
    public void guardarParametrosDisparadorNuevo() {
//        if (nuevaParametrosDisparador.getInterfaz() == null) {
//            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
//        } else {
        nuevaParametrosDisparador.setEstado(Boolean.TRUE);
        nuevaParametrosDisparador.setFecCre(new Date());
        nuevaParametrosDisparador = (ParametrosDisparador) aclServices.persist(nuevaParametrosDisparador);
        if (nuevaParametrosDisparador.getId() != null) {
            JsfUtil.executeJS("PF('dlgAgrgParametrosDisparador').hide();");
            JsfUtil.update("@all");
            nuevaParametrosDisparador = new ParametrosDisparador();
        } else {
            JsfUtil.addErrorMessage( Messages.error, "");
        }
//        }
    }

    /**
     *
     */
    public void guardarParametrosDisparadorEditado() {
//        if (editParametrosDisparador.getInterfaz() == null) {
//            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
//        } else {
        Boolean b = aclServices.update(editParametrosDisparador);
        if (b) {
            JsfUtil.executeJS("PF('dlgEditParametrosDisparador').hide();");
            JsfUtil.update("@all");
        } else {
            JsfUtil.addErrorMessage( Messages.error, "");
        }
//        }
    }

    /**
     *
     * @return
     */
    public List<GeDepartamento> getDepartamentos() {
        return aclServices.findAllOrdered(GeDepartamento.class, new String[]{"nombre"}, new Boolean[]{true});
    }

    /**
     *
     * @return
     */
    public List<AclRol> getRolesDepartamento() {
        if (dep != null) {
            return aclServices.findAll(Querys.getListAclRolByDep, new String[]{"departamento"}, new Object[]{dep.getId()});
        } else {
            return null;
        }
    }

    /**
     *
     * @return
     */
    public List<AclUser> getUsers() {
        if (rol != null) {
            return aclServices.findAll(Querys.getListAclUserByRol, new String[]{"idRol"}, new Object[]{rol.getId()});
        } else {
            return null;
        }
    }

}
