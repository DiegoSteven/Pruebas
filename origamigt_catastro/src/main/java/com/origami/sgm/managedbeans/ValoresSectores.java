/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.entities.avaluos.SectorValorizacion;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class ValoresSectores implements Serializable {

    private BaseLazyDataModel<SectorValorizacion> lazy;
    private SectorValorizacion sector;

    @jakarta.inject.Inject
    private Entitymanager manager;
    @Inject
    private UserSession session;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        lazy = new BaseLazyDataModel<>(SectorValorizacion.class, "sector", "desc");
    }

    /**
     *
     */
    public void editar() {
        if (sector == null) {
            JsfUtil.addErrorMessage("Sector", "No ha seleccionado ningun sector");
            return;
        }
        sector.setFecAct(new Date());
        sector.setUsrAct(session.getName_user());
        manager.persist(sector);
    }

    /**
     *
     * @param sv
     */
    public void eliminar(SectorValorizacion sv) {
        manager.delete(sv);
    }

    /**
     *
     */
    public void nuevo() {
        if (sector.getSector() == null) {
            JsfUtil.addErrorMessage("Sector", "Debe Ingresar el Sector");
            return;
        }
        if (sector.getValorM2() == null) {
            JsfUtil.addErrorMessage("Valor por metros", "Debe ingresar el valor por metros");
            return;
        }
        if (sector.getServicios() == null) {
            JsfUtil.addErrorMessage("Servicios", "Debe ingresar los servicos del sector");
            return;
        }

        sector.setFecCre(new Date());
        sector.setUsrCre(session.getName_user());
        manager.persist(sector);
    }

    /**
     *
     * @param sv
     */
    public void mostrar(SectorValorizacion sv) {
        if (sv == null) {
            sector = new SectorValorizacion();
        } else {
            sector = sv;
        }
    }

    /**
     *
     * @param argumento
     * @return
     */
    public List<CtlgItem> getListado(String argumento) {
        return manager.findAllEntCopy(Querys.getCtlgItemaASC, new String[]{"catalogo"}, new Object[]{argumento});
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<SectorValorizacion> getLazy() {
        return lazy;
    }

    /**
     *
     * @param lazy
     */
    public void setLazy(BaseLazyDataModel<SectorValorizacion> lazy) {
        this.lazy = lazy;
    }

    /**
     *
     * @return
     */
    public SectorValorizacion getSector() {
        return sector;
    }

    /**
     *
     * @param sector
     */
    public void setSector(SectorValorizacion sector) {
        this.sector = sector;
    }

}
