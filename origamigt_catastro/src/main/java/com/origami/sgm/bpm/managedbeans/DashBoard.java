/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans;

import com.origami.common.lazy.TareasWFLazy;
import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 *
 * @author Administrador
 */
@Named
@ViewScoped
public class DashBoard extends BpmManageBeanBaseRoot implements Serializable {

    /**
     *
     */
    protected UserSession us1 = new UserSession();
    //protected List<TareaWF> tareasWF = new ArrayList<>();

    /**
     *
     */
    protected Boolean esAdmin = false;

    /**
     *
     */
    protected Boolean userRegistro = false;
    private String usuario;
    private Integer cantidad = 0;

    /**
     *
     */
    protected TareasWFLazy lazy;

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
        try {
            usuario = session.getNameUser();
            if (usuario != null) {
                esAdmin = this.validateAdmin(session.getRoles());
                userRegistro = this.validarUsuariosRegistro(session.getDepts());
                //tareasWF = this.getListaTareasPersonales(usuario,null);
                //System.out.println("// tareas dashboard: " + tareasWF.size());
                lazy = new TareasWFLazy(usuario);
                cantidad = this.getCantidadTareasUser(usuario);
            }
        } catch (Exception e) {
            Logger.getLogger(DashBoard.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void actualizarTramitePendiente() {
        try {
            //tareasWF = this.getListaTareasPersonales(usuario,null);
            //System.out.println("// tareas dashboard: " + tareasWF.size());
            lazy = new TareasWFLazy(usuario);
            cantidad = this.getCantidadTareasUser(usuario);
            JsfUtil.update("formMain");
        } catch (Exception e) {
            Logger.getLogger(DashBoard.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     * @param list
     * @return
     */
    public Boolean validateAdmin(List<Long> list) {
        for (Long id : list) {
            if (id.equals(9L)) {
                return true;
            }
        }
        return false;
    }

    /**
     *
     * @param list
     * @return
     */
    public Boolean validarUsuariosRegistro(List<Long> list) {
        for (Long id : list) {
            if (id.equals(4L) || id.equals(2L)) { // departamento Registro Propiedad 4 - Catastro 2
                return true;
            }
        }
        return false;
    }

    /*public List<TareaWF> getTareasWF() {
        return tareasWF;
    }

    public void setTareasWF(List<TareaWF> tareasWF) {
        this.tareasWF = tareasWF;
    }*/

    /**
     *
     * @return
     */

    public String getUsuario() {
        return usuario;
    }

    /**
     *
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     *
     * @return
     */
    public Boolean getEsAdmin() {
        return esAdmin;
    }

    /**
     *
     * @param esAdmin
     */
    public void setEsAdmin(Boolean esAdmin) {
        this.esAdmin = esAdmin;
    }

    /**
     *
     * @return
     */
    public Boolean getUserRegistro() {
        return userRegistro;
    }

    /**
     *
     * @param userRegistro
     */
    public void setUserRegistro(Boolean userRegistro) {
        this.userRegistro = userRegistro;
    }

    /**
     *
     * @return
     */
    public TareasWFLazy getLazy() {
        return lazy;
    }

    /**
     *
     * @param lazy
     */
    public void setLazy(TareasWFLazy lazy) {
        this.lazy = lazy;
    }

    /**
     *
     * @return
     */
    public Integer getCantidad() {
        return cantidad;
    }

    /**
     *
     * @param cantidad
     */
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

}
