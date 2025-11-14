/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.HistoriaDominioPredio;
import com.modulo.catastro.lazy.LazyModel;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;

import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class HistorialTransferenciaDominio implements Serializable {

    public static final long serialVersionUID = 1l;

    private static final Logger LOG = Logger.getLogger(HistorialTransferenciaDominio.class.getName());
    private LazyModel<HistoriaDominioPredio> historiaDominioPredios;
    private Long idPredio;

    /**
     *
     */
    public void initView() {
        try {
            historiaDominioPredios = new LazyModel<>(HistoriaDominioPredio.class);
            historiaDominioPredios.addSorted("numRegistro", "DESC");
            historiaDominioPredios.addFilter("predio", new CatPredio(idPredio));
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "initView", e);
        }
    }

    public void close() {
        PrimeFaces.current().dialog().closeDynamic(null);
    }

    public LazyModel<HistoriaDominioPredio> getHistoriaDominioPredios() {
        return historiaDominioPredios;
    }

    public void setHistoriaDominioPredios(LazyModel<HistoriaDominioPredio> historiaDominioPredios) {
        this.historiaDominioPredios = historiaDominioPredios;
    }

    public Long getIdPredio() {
        return idPredio;
    }

    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }
}
