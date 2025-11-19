/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatBloqueObraEspecial;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author OrigamiSolutions
 */
@Named
@ViewScoped
public class ObrasEspeciales implements Serializable {

    private static final Logger LOG = Logger.getLogger(ObrasEspeciales.class.getName());
    private Boolean nuevo;
    private CatBloqueObraEspecial obrEspecial;
    private String idCatBloqueObrEspecial;
    private String idBloque;
    private String esNuevo;
    private String ver;
    private Boolean esVer;

    private List<CtlgItem> orden;

    private BaseLazyDataModel<CatBloqueObraEspecial> obrasEspeciales;
    private List<CatBloqueObraEspecial> seleccionados;
    @jakarta.inject.Inject
    private CatastroServices ejb;
    @Inject
    private UserSession us;
    @jakarta.inject.Inject
    private Entitymanager manager;

    /**
     *
     */
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                obrasEspeciales = new BaseLazyDataModel<>(CatBloqueObraEspecial.class);
                nuevo = Boolean.valueOf(esNuevo);
                esVer = Boolean.valueOf(ver);
                if (nuevo) {
                    if (idBloque == null) {
                        return;
                    }
                    obrEspecial = new CatBloqueObraEspecial();
//                    obrEspecial.setBloque(new CatPredioBloque(Long.valueOf(idBloque)));                    
                    obrEspecial.setUsuario(us.getName_user());
                    obrEspecial.setEstado("A");
                } else {
                    if (idCatBloqueObrEspecial == null) {
                        return;
                    }
                    obrEspecial = ejb.getBloqueObraEspecialById(Long.valueOf(idCatBloqueObrEspecial));
                }
            }
        } catch (Exception ne) {
            LOG.log(Level.SEVERE, null, ne);
        }
    }

    /**
     *
     */
    public void agregarObraEspecial() {
        try {
            if (obrEspecial == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a guardar");
                return;
            }
            obrEspecial.setFecha(new Date());
            JsfUtil.closeDialog(ejb.guardarObraEspecial(obrEspecial, us.getName_user()));
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void modificarObraEspecial() {
        try {
            if (obrEspecial == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a actualizar");
                return;
            }
            obrEspecial.setModificado(us.getName_user());
            obrEspecial = ejb.guardarObraEspecial(obrEspecial, us.getName_user());
            JsfUtil.closeDialog(obrEspecial);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void selecObrasEspeciales() {
        if (seleccionados != null) {
            JsfUtil.closeDialog(seleccionados);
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
    public CatBloqueObraEspecial getObrEspecial() {
        return obrEspecial;
    }

    /**
     *
     * @param obrEspecial
     */
    public void setObrEspecial(CatBloqueObraEspecial obrEspecial) {
        this.obrEspecial = obrEspecial;
    }

    /**
     *
     * @return
     */
    public String getIdCatBloqueObrEspecial() {
        return idCatBloqueObrEspecial;
    }

    /**
     *
     * @param idCatBloqueObrEspecial
     */
    public void setIdCatBloqueObrEspecial(String idCatBloqueObrEspecial) {
        this.idCatBloqueObrEspecial = idCatBloqueObrEspecial;
    }

    /**
     *
     * @return
     */
    public String getIdBloque() {
        return idBloque;
    }

    /**
     *
     * @param idBloque
     */
    public void setIdBloque(String idBloque) {
        this.idBloque = idBloque;
    }

    /**
     *
     * @return
     */
    public String getEsNuevo() {
        return esNuevo;
    }

    /**
     *
     * @param esNuevo
     */
    public void setEsNuevo(String esNuevo) {
        this.esNuevo = esNuevo;
    }

    /**
     *
     * @return
     */
    public List<CtlgItem> getOrden() {
        return orden;
    }

    /**
     *
     * @param orden
     */
    public void setOrden(List<CtlgItem> orden) {
        this.orden = orden;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CatBloqueObraEspecial> getObrasEspeciales() {
        return obrasEspeciales;
    }

    /**
     *
     * @param obrasEspeciales
     */
    public void setObrasEspeciales(BaseLazyDataModel<CatBloqueObraEspecial> obrasEspeciales) {
        this.obrasEspeciales = obrasEspeciales;
    }

    /**
     *
     * @return
     */
    public List<CatBloqueObraEspecial> getSeleccionados() {
        return seleccionados;
    }

    /**
     *
     * @param seleccionados
     */
    public void setSeleccionados(List<CatBloqueObraEspecial> seleccionados) {
        this.seleccionados = seleccionados;
    }

    /**
     *
     * @return
     */
    public CatastroServices getEjb() {
        return ejb;
    }

    /**
     *
     * @param ejb
     */
    public void setEjb(CatastroServices ejb) {
        this.ejb = ejb;
    }

    /**
     *
     * @return
     */
    public UserSession getUs() {
        return us;
    }

    /**
     *
     * @param us
     */
    public void setUs(UserSession us) {
        this.us = us;
    }

    /**
     *
     * @return
     */
    public Entitymanager getManager() {
        return manager;
    }

    /**
     *
     * @param manager
     */
    public void setManager(Entitymanager manager) {
        this.manager = manager;
    }

    /**
     *
     * @return
     */
    public String getVer() {
        return ver;
    }

    /**
     *
     * @param ver
     */
    public void setVer(String ver) {
        this.ver = ver;
    }

    /**
     *
     * @return
     */
    public Boolean getEsVer() {
        return esVer;
    }

    /**
     *
     * @param esVer
     */
    public void setEsVer(Boolean esVer) {
        this.esVer = esVer;
    }

}
