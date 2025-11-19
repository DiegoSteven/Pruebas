/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.common.lazy.LazyModel;
import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.Mercado;
import com.origami.sgm.services.ejbs.arriendo.MercadoService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author ORIGAMI
 */
@Named
@ViewScoped
public class NuevoMercadoMB implements Serializable {

    private static final Logger LOG = Logger.getLogger(NuevoMercadoMB.class.getName());

    @Inject
    private MercadoService mercadoService;
    @Inject
    private UserSession ss;
    private LazyModel<Mercado> lazy;
    private Mercado mercado;
    private CatPredio predio;
    private String claveCatastral;

    @PostConstruct
    public void init() {
        claveCatastral = "";
        predio = new CatPredio();
        lazy = new LazyModel<>(Mercado.class);
        lazy.getFilterss().put("estado", Boolean.TRUE);
        mercado = new Mercado();
    }

    public void buscarPredio() {
        try {
            predio = mercadoService.buscarPredioClaveCatastral(claveCatastral);
            if (predio != null) {
                JsfUtil.addInformationMessage("", "SE ENCONTRÓ LA CLAVE CATASTRAL");
                mercado.setNombre(predio.getNombreUrb());
                mercado.setUbicacion(predio.getCalle() + " " + predio.getCalleS());
                mercado.setPredio(predio);
            } else {
                JsfUtil.addInformationMessage("", "SIN RESULTADO");
            }
        } catch (Exception ex) {
            System.out.println("ERROR AL BUSCAR EL PREDIO: " + ex.getMessage());
        }
    }

    public void saveEdit() {
        if (mercado.getNombre() == null || mercado.getNombre().length() <= 0) {
            JsfUtil.addWarningMessage("ERROR", "DEBE AGREGAR DATOS...");
            return;
        }
        if (mercado.getId() == null) {
            mercado.setUsuarioCreacion(ss.getNameUser());
            mercado.setFechaCreacion(new Date());
            mercadoService.create(mercado);
            JsfUtil.addSuccessMessage("informacion", "Mercado Creado con Exito");
        } else {
            mercado.setUsuarioModificacion(ss.getNameUser());
            mercado.setFechaModificacion(new Date());
            mercadoService.edit(mercado);
            JsfUtil.addSuccessMessage("informacion", "Mercado Editado con Exito");
        }
        this.init();
        JsfUtil.update("mainForm");
    }

    public void eliminar(Mercado m) {
        m.setEstado(Boolean.FALSE);
        mercadoService.edit(m);
    }

    public void editar(Mercado m) {
        mercado = new Mercado();
        mercado = m;
    }

    public LazyModel<Mercado> getLazy() {
        return lazy;
    }

    public void setLazy(LazyModel<Mercado> lazy) {
        this.lazy = lazy;
    }

    public Mercado getMercado() {
        return mercado;
    }

    public void setMercado(Mercado mercado) {
        this.mercado = mercado;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public String getClaveCatastral() {
        return claveCatastral;
    }

    public void setClaveCatastral(String claveCatastral) {
        this.claveCatastral = claveCatastral;
    }

}
