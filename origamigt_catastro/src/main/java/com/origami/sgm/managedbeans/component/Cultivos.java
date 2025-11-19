/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatPredioCultivo;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author elcid
 */
@Named
@ViewScoped
public class Cultivos implements Serializable {

    private static final Logger LOG = Logger.getLogger(Cultivos.class.getName());

    private Boolean nuevo;
    private CatPredioCultivo cult;
    private String idCatPredioCult;
    private String idPredio;
    private String esNuevo;
    private String ver;
    private Boolean esVer;

    private List<CatPredioCultivo> seleccionados;

    @jakarta.inject.Inject
    private CatastroServices ejb;
    @jakarta.inject.Inject
    private Entitymanager manager;
    @Inject
    private UserSession us;

    private Long padreItem;
    private Long hijoItem;

    /**
     *
     */
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                nuevo = Boolean.valueOf(esNuevo);
                esVer = Boolean.valueOf(ver);
                if (nuevo) {
                    if (idPredio == null) {
                        return;
                    }
                    cult = new CatPredioCultivo();
                    cult.setPredio(ejb.getPredioId(Long.valueOf(idPredio)));
                    cult.setUsuario(us.getName_user());
                    cult.setEstado("A");
                } else {
                    if (idCatPredioCult == null) {
                        return;
                    }
                    if (Long.valueOf(idCatPredioCult) > 0l) {
                        cult = ejb.getPredioCultivoById(Long.valueOf(idCatPredioCult));
                        CtlgItem hijo = ejb.getCtlgitemById(cult.getTipo().getHijo().longValue());
                        hijoItem = cult.getTipo().getHijo().longValue();
                        padreItem = hijo.getPadre().longValue();
                    } else {
                        cult = (CatPredioCultivo) JsfUtil.getSessionBean("cultivo");
                        JsfUtil.setSessionBean("cultivo", null);
                        if (cult == null) {
                            return;
                        }
                    }
                }
            }
        } catch (NumberFormatException ne) {
            LOG.log(Level.SEVERE, null, ne);
        }
    }

    /**
     *
     */
    public void agregarCultivo() {
        try {
            if (cult == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a guardar");
                return;
            }
            cult.setFecha(new Date());
            JsfUtil.closeDialog(ejb.guardarCultivo(cult, us.getName_user()));
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void modificarCultivo() {
        try {
            if (cult == null) {
                JsfUtil.addErrorMessage("Error", "No se encontro registro a actualizar");
                return;
            }
            cult.setModificado(us.getName_user());
            cult = ejb.guardarCultivo(cult, us.getName_user());
            JsfUtil.closeDialog(cult);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     * @return
     */
    public List<CtlgItem> getListadoCultivos() {
        if (padreItem != null && padreItem > 0) {
            return manager.findAllEntCopy(Querys.getCtlgItemaByCultivos, new String[]{"padre"}, new Object[]{BigInteger.valueOf(padreItem)});
        }
        return null;
    }

    /**
     *
     * @return
     */
    public List<CtlgItem> getListadoItemsCultivos() {
        if (hijoItem != null && hijoItem > 0) {
            return manager.findAllEntCopy(Querys.getCtlgItemaByCultivosHijos, new String[]{"hijo"}, new Object[]{BigInteger.valueOf(hijoItem)});
        }
        return null;
    }

    /**
     *
     */
    public void selecCultivos() {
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
    public CatPredioCultivo getCult() {
        return cult;
    }

    /**
     *
     * @param cult
     */
    public void setCult(CatPredioCultivo cult) {
        this.cult = cult;
    }

    /**
     *
     * @return
     */
    public String getIdCatPredioCult() {
        return idCatPredioCult;
    }

    /**
     *
     * @param idCatPredioCult
     */
    public void setIdCatPredioCult(String idCatPredioCult) {
        this.idCatPredioCult = idCatPredioCult;
    }

    /**
     *
     * @return
     */
    public String getIdPredio() {
        return idPredio;
    }

    /**
     *
     * @param idPredio
     */
    public void setIdPredio(String idPredio) {
        this.idPredio = idPredio;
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
    public List<CatPredioCultivo> getSeleccionados() {
        return seleccionados;
    }

    /**
     *
     * @param seleccionados
     */
    public void setSeleccionados(List<CatPredioCultivo> seleccionados) {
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
    public Long getPadreItem() {
        return padreItem;
    }

    /**
     *
     * @param padreItem
     */
    public void setPadreItem(Long padreItem) {
        this.padreItem = padreItem;
    }

    /**
     *
     * @return
     */
    public Long getHijoItem() {
        return hijoItem;
    }

    /**
     *
     * @param hijoItem
     */
    public void setHijoItem(Long hijoItem) {
        this.hijoItem = hijoItem;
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
