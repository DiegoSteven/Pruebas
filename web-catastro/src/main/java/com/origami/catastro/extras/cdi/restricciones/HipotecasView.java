/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi.restricciones;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.FinanPrestamoPredio;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.Querys;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.SelectEvent;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author TIC
 */
@Named
@ViewScoped
public class HipotecasView implements Serializable {

    private static final Logger LOG = Logger.getLogger(HipotecasView.class.getName());

    @Inject
    private Entitymanager manager;

    private Boolean ver = false;
    private BaseLazyDataModel<FinanPrestamoPredio> hipotecasLazy;
    private String cedula;
    private List<CatPredio> predios = new ArrayList<>();
    private FinanPrestamoPredio fpp = new FinanPrestamoPredio();

    /**
     * Inicializa los datos de la vista
     */
    @PostConstruct
    public void load() {
        try {
            if (!JsfUtil.isAjaxRequest()) {

                hipotecasLazy = new BaseLazyDataModel<>(FinanPrestamoPredio.class, "codCatastralPredio");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    public void nuevo(FinanPrestamoPredio cd) {
        Map<String, List<String>> params = null;
        List<String> p = null;
        if (cd != null) {
            params = new HashMap<>();
            p = new ArrayList<>();
            p.add(cd.getCodigoPrestamo().toString());

            params.put("codigoPrestamo", p);
            p = new ArrayList<>();
//            p.add(cd.getPredio().getId().toString());
//            params.put("idPredio",p);
        }
        if (ver) {
            p = new ArrayList<>();
            p.add(ver.toString());
            params.put("ver", p);
            ver = false;
        }
        Utils.openDialog("/mantenimientos/hipotecas/newHipoteca", params, "550", "50");
    }

    public void openAdjuntos(FinanPrestamoPredio cd) {

        Map<String, List<String>> params = null;
        List<String> p = null;
        if (cd != null) {
            params = new HashMap<>();
            p = new ArrayList<>();
            p.add(cd.getCodigoPrestamo().toString());

            params.put("codigoPrestamo", p);
            p = new ArrayList<>();
//            p.add(cd.getPredio().getId().toString());
//            params.put("idPredio",p);
        } else {

        }

        Utils.openDialog("/mantenimientos/adjuntosHipoteca", params, "450", "70");
    }

    public void buscarPorCedula() {
        try {
            if (cedula == null || cedula.isEmpty()) {
                JsfUtil.addWarningMessage("Adventencia", "Ingrese en numero de cedula para la consulta");
            } else {
                predios = manager.findAll(Querys.findPredioFromPropietario, new String[]{"documento", "estado"}, new Object[]{cedula, "A"});
                //System.out.println(predios);
                if (predios.isEmpty()) {
                    JsfUtil.addWarningMessage("Advertencia", "No se ha encontrado predios con esa cedula");
                } else {
                    JsfUtil.update("dlgFormPredio");
                    JsfUtil.executeJS("PF('dlgPredio').show();");

                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public void predioSeleccionado(CatPredio pr) {
        try {
            fpp = (FinanPrestamoPredio) manager.find(Querys.getHipotecaByPredio,
                    new String[]{"objeto"}, new Object[]{pr});
            if (fpp == null) {
                JsfUtil.addWarningMessage("Adventencia", "No se encuentra Hipoteca para el predio seleccionado");
                fpp = new FinanPrestamoPredio();
            } else {
                JsfUtil.update("frmHipotecas:tvRest:pnlHipoteca");
                JsfUtil.executeJS("PF('dlgPredio').hide();");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void visualizar(boolean flag) {
        if (fpp != null) {
            ver = flag;
            this.nuevo(fpp);
        }
    }

    public List<CatPredio> getPredios() {
        return predios;
    }

    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    public Boolean getVer() {
        return ver;
    }

    public void procesarReturnDialog(SelectEvent event) {
        JsfUtil.update("frmHipotecas");
    }

    public void setVer(Boolean ver) {
        this.ver = ver;
    }

    public BaseLazyDataModel<FinanPrestamoPredio> getHipotecasLazy() {
        return hipotecasLazy;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setHipotecasLazy(BaseLazyDataModel<FinanPrestamoPredio> hipotecasLazy) {
        this.hipotecasLazy = hipotecasLazy;
    }

    public FinanPrestamoPredio getFpp() {
        return fpp;
    }

    public void setFpp(FinanPrestamoPredio fpp) {
        this.fpp = fpp;
    }

}
