/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.modulo.catastro.entities.CatCiudadela;
import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.utils.JsfUtil;
import com.origami.entitymanager.Entitymanager;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

/**
 * @author Angel Navarro
 * @Date 06/06/2016
 */
@Named
@ViewScoped
public class PrediosDLG implements Serializable {
    private LazyModel<CatPredio> predios;
    private List<CatCiudadela> ciudadelas;
    private boolean filtro;
    private List<CatPredio> predioSelect;

    private String parroquia;
    private String zona;
    private String sector;
    private String mz;

    @Inject
    private Entitymanager serv;

//    @PostConstruct

    /**
     *
     */
    public void initView() {
        try {
            predios = new LazyModel<>(CatPredio.class);
            predios.addFilter("estado", "A");
            if (parroquia != null && zona != null && sector != null && mz != null) {
                predios.addFilter("parroquia", Short.valueOf(parroquia));
                predios.addFilter("zona", Short.valueOf(zona));
                predios.addFilter("sector", Short.valueOf(sector));
                predios.addFilter("mz", Short.valueOf(mz));
            }
            ciudadelas = serv.findAllOrdered(CatCiudadela.class, new String[]{"nombre"}, new Boolean[]{true});
            filtro = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * @return
     */
    public SelectItem[] getLisUrbanizaciones() {
        if (ciudadelas != null) {
            int cantRegis = ciudadelas.size();
            SelectItem[] options = new SelectItem[cantRegis + 1];
            options[0] = new SelectItem("", "Seleccione");
            for (int i = 0; i < cantRegis; i++) {
                options[i + 1] = new SelectItem(ciudadelas.get(i).getNombre(), ciudadelas.get(i).getNombre());
            }
            return options;
        }
        return null;
    }

    /**
     *
     */
    public void seleccionarPredios() {
        JsfUtil.closeDialog(predioSelect);
    }

    /**
     * @return
     */
    public LazyModel<CatPredio> getPredios() {
        return predios;
    }

    /**
     * @param predios
     */
    public void setPredios(LazyModel<CatPredio> predios) {
        this.predios = predios;
    }

    /**
     * @return
     */
    public List<CatCiudadela> getCiudadelas() {
        return ciudadelas;
    }

    /**
     * @param ciudadelas
     */
    public void setCiudadelas(List<CatCiudadela> ciudadelas) {
        this.ciudadelas = ciudadelas;
    }

    /**
     * @return
     */
    public boolean isFiltro() {
        return filtro;
    }

    /**
     * @param filtro
     */
    public void setFiltro(boolean filtro) {
        this.filtro = filtro;
    }

    /**
     * @return
     */
    public List<CatPredio> getPredioSelect() {
        return predioSelect;
    }

    /**
     * @param predioSelect
     */
    public void setPredioSelect(List<CatPredio> predioSelect) {
        this.predioSelect = predioSelect;
    }

    /**
     * @return
     */
    public String getParroquia() {
        return parroquia;
    }

    /**
     * @param parroquia
     */
    public void setParroquia(String parroquia) {
        this.parroquia = parroquia;
    }

    /**
     * @return
     */
    public String getZona() {
        return zona;
    }

    /**
     * @param zona
     */
    public void setZona(String zona) {
        this.zona = zona;
    }

    /**
     * @return
     */
    public String getSector() {
        return sector;
    }

    /**
     * @param sector
     */
    public void setSector(String sector) {
        this.sector = sector;
    }

    /**
     * @return
     */
    public String getMz() {
        return mz;
    }

    /**
     * @param mz
     */
    public void setMz(String mz) {
        this.mz = mz;
    }

    /**
     *
     */
    public PrediosDLG() {
    }

}
