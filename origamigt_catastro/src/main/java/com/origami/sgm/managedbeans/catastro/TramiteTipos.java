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
import com.origami.sgm.entities.DisparadorTramites;
import com.origami.sgm.entities.GeCategoriasOnlinea;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.GeTipoProcesos;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.LazyDataModel;

/**
 * Controlador para el facelet de mantenimiento de la tabla
 * {@link GeTipoTramite} que permite administrar los tipos de tramites
 * disponibles para el activiti bpmn
 *
 * @author MauricioGuzmán
 */
@Named
@ViewScoped
public class TramiteTipos implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(TramiteTipos.class.getName());

    @jakarta.inject.Inject
    private Entitymanager aclServices;

    private LazyDataModel<GeTipoTramite> tipoTramiteLazy;
    private BaseLazyDataModel<GeTipoTramite> lisTipoTramiteLazy = new BaseLazyDataModel<GeTipoTramite>(GeTipoTramite.class);
    private GeTipoTramite nuevoTipoTramite = new GeTipoTramite();
    private GeTipoTramite editTipoTramite = new GeTipoTramite();
    private List<GeCategoriasOnlinea> lisCategoriasEnLinea;
    private List<DisparadorTramites> lisDisparadorTramites;
    private List<GeTipoProcesos> lisTipoProcesos;
    private List<GeDepartamento> departamentos;
    private List<AclRol> lisAclRol;
    private List<AclUser> lisUsers;
    private String nombres;

    /**
     *
     */
    public TramiteTipos() {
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
    public LazyDataModel<GeTipoTramite> getTipoTramiteLazy() {
        return tipoTramiteLazy;
    }

    /**
     *
     * @param tipoTramiteLazy
     */
    public void setTipoTramiteLazy(LazyDataModel<GeTipoTramite> tipoTramiteLazy) {
        this.tipoTramiteLazy = tipoTramiteLazy;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<GeTipoTramite> getLisTipoTramiteLazy() {
        return lisTipoTramiteLazy;
    }

    /**
     *
     * @param lisTipoTramiteLazy
     */
    public void setLisTipoTramiteLazy(BaseLazyDataModel<GeTipoTramite> lisTipoTramiteLazy) {
        this.lisTipoTramiteLazy = lisTipoTramiteLazy;
    }

    /**
     *
     * @return
     */
    public GeTipoTramite getNuevoTipoTramite() {
        return nuevoTipoTramite;
    }

    /**
     *
     * @param nuevoTipoTramite
     */
    public void setNuevoTipoTramite(GeTipoTramite nuevoTipoTramite) {
        this.nuevoTipoTramite = nuevoTipoTramite;
    }

    /**
     *
     * @return
     */
    public GeTipoTramite getEditTipoTramite() {
        return editTipoTramite;
    }

    /**
     *
     * @param editTipoTramite
     */
    public void setEditTipoTramite(GeTipoTramite editTipoTramite) {
        this.editTipoTramite = editTipoTramite;
    }

    /**
     *
     * @return
     */
    public List<GeCategoriasOnlinea> getLisCategoriasEnLinea() {
        return lisCategoriasEnLinea;
    }

    /**
     *
     * @param lisCategoriasEnLinea
     */
    public void setLisCategoriasEnLinea(List<GeCategoriasOnlinea> lisCategoriasEnLinea) {
        this.lisCategoriasEnLinea = lisCategoriasEnLinea;
    }

    /**
     *
     * @return
     */
    public List<DisparadorTramites> getLisDisparadorTramites() {
        return lisDisparadorTramites;
    }

    /**
     *
     * @param lisDisparadorTramites
     */
    public void setLisDisparadorTramites(List<DisparadorTramites> lisDisparadorTramites) {
        this.lisDisparadorTramites = lisDisparadorTramites;
    }

    /**
     *
     * @return
     */
    public List<GeTipoProcesos> getLisTipoProcesos() {
        return lisTipoProcesos;
    }

    /**
     *
     * @param lisTipoProcesos
     */
    public void setLisTipoProcesos(List<GeTipoProcesos> lisTipoProcesos) {
        this.lisTipoProcesos = lisTipoProcesos;
    }

    /**
     *
     * @return
     */
    public List<AclRol> getLisAclRol() {
        return lisAclRol;
    }

    /**
     *
     * @param lisAclRol
     */
    public void setLisAclRol(List<AclRol> lisAclRol) {
        this.lisAclRol = lisAclRol;
    }

    /**
     *
     */
    @PostConstruct
    public void iniView() {
        try {
            departamentos = aclServices.findAllOrdered(GeDepartamento.class, new String[]{"nombre"}, new Boolean[]{true});
            tipoTramiteLazy = new BaseLazyDataModel<GeTipoTramite>(GeTipoTramite.class);
            lisCategoriasEnLinea = aclServices.findAllOrdered(GeCategoriasOnlinea.class, new String[]{"nombre"}, new Boolean[]{true});
            lisDisparadorTramites = aclServices.findAllOrdered(DisparadorTramites.class, new String[]{"descripcion"}, new Boolean[]{true});
            lisTipoProcesos = aclServices.findAllOrdered(GeTipoProcesos.class, new String[]{"descripcion"}, new Boolean[]{true});
            lisAclRol = aclServices.findAllOrdered(AclRol.class, new String[]{"nombre"}, new Boolean[]{true});
        } catch (Exception e) {
            LOG.log(Level.OFF, null, e);
        }
    }

    /**
     *
     * @return
     */
    public SelectItem[] getLisCategoriasEnLineaSlt() {
        int cantRegis = lisCategoriasEnLinea.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(lisCategoriasEnLinea.get(i).getNombre(), lisCategoriasEnLinea.get(i).getNombre());
        }
        return options;
    }

    /**
     *
     * @return
     */
    public SelectItem[] getLisDisparadorTramitesSlt() {
        int cantRegis = lisDisparadorTramites.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(lisDisparadorTramites.get(i).getDescripcion(), lisDisparadorTramites.get(i).getDescripcion());
        }
        return options;
    }

    /**
     *
     * @return
     */
    public SelectItem[] getLisTipoProcesosSlt() {
        int cantRegis = lisTipoProcesos.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(lisTipoProcesos.get(i).getDescripcion(), lisTipoProcesos.get(i).getDescripcion());
        }
        return options;
    }

    /**
     *
     */
    public void showDlgNew() {
        nuevoTipoTramite = new GeTipoTramite();
        JsfUtil.update("formNewTipoTramite");
        JsfUtil.executeJS("PF('dlgAgrgTipoTramite').show();");
    }

    /**
     *
     * @param c
     */
    public void showDlgEdit(GeTipoTramite c) {
        editTipoTramite = c;
        actualizarRoles(2);
        actualizarUsuario(2);
        JsfUtil.executeJS("PF('dlgEditTipoTramite').show();");
        JsfUtil.update("frmEditarTipoTramite");
    }

    /**
     *
     */
    public void guardarTipoTramiteNuevo() {
        if (nuevoTipoTramite.getDescripcion() == null) {
            JsfUtil.addErrorMessage( Messages.faltanCampos, "");
        } else {
            nuevoTipoTramite.setEstado(Boolean.TRUE);
            nuevoTipoTramite.setFlagOne(Boolean.FALSE);
            nuevoTipoTramite = (GeTipoTramite) aclServices.persist(nuevoTipoTramite);
            if (nuevoTipoTramite.getId() != null) {
                JsfUtil.redirectFaces("/admin/catastro/tramiteTipos.xhtml");
            } else {
                JsfUtil.addErrorMessage( Messages.error, "");
            }
        }
    }

    /**
     *
     */
    public void guardarTipoTramiteEditado() {
        Boolean b = aclServices.update(editTipoTramite);
        if (b) {
            JsfUtil.redirectFaces("/admin/catastro/tramiteTipos.xhtml");
        } else {
            JsfUtil.addErrorMessage( Messages.error, "");
        }
    }

    /**
     *
     * @param x
     */
    public void actualizarRoles(int x) {
        if (x == 1) {
            if (nuevoTipoTramite.getDepartamento() != null) {
                lisAclRol = getRolesDepartamento(nuevoTipoTramite.getDepartamento().getId());
            }
        } else {
            if (editTipoTramite.getDepartamento() != null) {
                lisAclRol = getRolesDepartamento(editTipoTramite.getDepartamento().getId());
            }
        }
    }

    /**
     *
     * @param x
     */
    public void actualizarUsuario(int x) {

        List<Long> ids = new ArrayList<>();
        if (x == 1) {
            if (nuevoTipoTramite.getRol() != null) {
                ids.add(nuevoTipoTramite.getRol().getId());
            }
        } else {
            if (editTipoTramite.getRol() != null) {
                ids.add(editTipoTramite.getRol().getId());
            }
        }
        if (ids.size() > 0) {
            lisUsers = getUsers(ids);
        }
    }

    /**
     *
     * @return
     */
    public List<GeDepartamento> getDepartamentos() {
        return departamentos;
    }

    /**
     *
     * @param departamentos
     */
    public void setDepartamentos(List<GeDepartamento> departamentos) {
        this.departamentos = departamentos;
    }

    private List<AclRol> getRolesDepartamento(Long id) {
        return aclServices.findAll(Querys.getListAclRolByDep, new String[]{"departamento"}, new Object[]{id});
    }

    /**
     *
     * @return
     */
    public List<AclUser> getLisUsers() {
        return lisUsers;
    }

    /**
     *
     * @param lisUsers
     */
    public void setLisUsers(List<AclUser> lisUsers) {
        this.lisUsers = lisUsers;
    }

    /**
     *
     * @param ids
     * @return
     */
    public List<AclUser> getUsers(List<Long> ids) {
        return aclServices.getTecnicosByRol(ids);
    }

}
