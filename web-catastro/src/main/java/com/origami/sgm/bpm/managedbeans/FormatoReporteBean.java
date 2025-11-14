package com.origami.sgm.bpm.managedbeans;

import com.modulo.catastro.entities.FormatoReporte;
import com.modulo.catastro.utils.JsfUtil;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Date;

@Named
@ViewScoped
public class FormatoReporteBean implements Serializable {


    @Inject
    private Entitymanager manager;
    protected BaseLazyDataModel<FormatoReporte> formatos;
    protected FormatoReporte formato;


    @PostConstruct
    public void init() {
        try {
            formatos = new BaseLazyDataModel<FormatoReporte>(FormatoReporte.class, "codigo", "DESC");
            formato = new FormatoReporte();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void editar(FormatoReporte editar) {
        try {
            this.formato = editar;
            JsfUtil.executeJS("PF('dlgGuardar').show()");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void nuevo() {
        formato = new FormatoReporte();
        JsfUtil.executeJS("PF('dlgGuardar').show()");
    }

    public void guardar() {
        try {
            if (formato.getId() == null) {
                formato.setFecCre(new Date());
            } else {
                formato.setFecAct(new Date());
            }
            this.manager.persist(formato);
        } catch (Exception e) {
        }

    }

    public void eliminar(FormatoReporte delete) {
        try {
            this.manager.delete(delete);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public BaseLazyDataModel<FormatoReporte> getFormatos() {
        return formatos;
    }

    public void setFormatos(BaseLazyDataModel<FormatoReporte> formatos) {
        this.formatos = formatos;
    }

    public FormatoReporte getFormato() {
        return formato;
    }

    public void setFormato(FormatoReporte formato) {
        this.formato = formato;
    }
}
