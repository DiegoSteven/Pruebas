/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.Expropiaciones;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Mantenimiento para las tablas de expropiacion
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class ExpropiacionesView implements Serializable {

    /**
     *
     */
    public static final long serialVersionUID = 1l;

    private static final Logger LOG = Logger.getLogger(ExpropiacionesView.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catastroServices;
    @Inject
    private UserSession userSession;
    @Inject
    protected ServletSession ss;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    private Boolean ver = true;
    private BaseLazyDataModel<Expropiaciones> expropiacionLazy;
    private Expropiaciones expropiacionTemp;

    /**
     * Inicializa los Lazy para cada uno de los data table
     */
    @PostConstruct
    public void load() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                expropiacionLazy = new BaseLazyDataModel<>(Expropiaciones.class, "claveNueva");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    public void nuevo(Expropiaciones dt) {
        try {
            Map<String, List<String>> params = new HashMap<>();
            List<String> p = new ArrayList<>();
            if (dt != null && dt.getId() != null) {
                p.add(dt.getId().toString());
                params.put("idCatPredioBloq", p);
            }
            p = new ArrayList<>();
            p.add(Boolean.toString((dt == null)));
            params.put("nuevo", p);
            p = new ArrayList<>();
            p.add(ver.toString());
            params.put("ver", p);
            ver = false;

            Utils.openDialog("/resources/dialog/nuevaExpropiacion", params, "630", "75");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Nuevo", e);
        }
    }

    public void eliminar(Expropiaciones dt) {
        dt.setEstado(EstadosPredio.INACTIVO);
        manager.update(dt);
    }

    public void imprimir(Expropiaciones expropiacion) {
        try {
            String footer = SisVars.sisLogo1.substring(0, SisVars.sisLogo1.length() - 6) + "-footer.png";
            ss.instanciarParametros();
            ss.setNombreReporte("expropiacionInformeTecnico");
            ss.setNombreSubCarpeta("/catastro/certificados/");
            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.logoReportes));
            ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
            ss.agregarParametro("LOGO_FOOTER", footer);
            ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
//            ss.agregarParametro("DETALLE", detalle);
            ss.agregarParametro("USUARIO", this.userSession.getNameUser());
            ss.agregarParametro("FECHA", new Date());
            expropiacion.setPredioGraficoServ(dataBaseIb.getDatosGraficosPredio(expropiacion.getPredio(), Arrays.asList("*")));
            ss.setDataSource(Arrays.asList(expropiacion));
            JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

    /**
     * Busca el registro del predio en la base de datos por la clave primaria
     *
     * @param idPredio
     * @return
     */
    public CatPredio getPredio(BigInteger idPredio) {
        if (idPredio != null) {
            return catastroServices.getPredioId(idPredio.longValue());
        }
        return null;
    }

    /**
     * @return
     */
    public Boolean getVer() {
        return ver;
    }

    /**
     * @param ver
     */
    public void setVer(Boolean ver) {
        this.ver = ver;
    }

    public BaseLazyDataModel<Expropiaciones> getExpropiacionLazy() {
        return expropiacionLazy;
    }

    public void setExpropiacionLazy(BaseLazyDataModel<Expropiaciones> expropiacionLazy) {
        this.expropiacionLazy = expropiacionLazy;
    }

    public Expropiaciones getExpropiacionTemp() {
        return expropiacionTemp;
    }

    public void setExpropiacionTemp(Expropiaciones expropiacionTemp) {
        this.expropiacionTemp = expropiacionTemp;
    }

}
