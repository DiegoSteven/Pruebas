/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.entities.CatConfig;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class VariablesConfig implements Serializable {

    /**
     *
     */
    public static final long serialVersionUID = 1l;

    @jakarta.inject.Inject
    private Entitymanager manager;

    /**
     *
     */
    protected BaseLazyDataModel<CatConfig> configs;

    /**
     *
     */
    protected CatConfig config;

    /**
     *
     */
    @PostConstruct
    public void init() {
        try {
            configs = new BaseLazyDataModel<CatConfig>(CatConfig.class, "nombre", "ASC");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param editar
     */
    public void editar(CatConfig editar) {
        try {
            this.config = editar;
        } catch (Exception e) {
        }
    }

    /**
     *
     */
    public void nuevo() {
        config = new CatConfig();
    }

    /**
     *
     */
    public void guardar() {
        try {
            this.manager.persist(config);
        } catch (Exception e) {
        }

    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CatConfig> getConfigs() {
        return configs;
    }

    /**
     *
     * @param configs
     */
    public void setConfigs(BaseLazyDataModel<CatConfig> configs) {
        this.configs = configs;
    }

    /**
     *
     * @return
     */
    public CatConfig getConfig() {
        return config;
    }

    /**
     *
     * @param config
     */
    public void setConfig(CatConfig config) {
        this.config = config;
    }

}
