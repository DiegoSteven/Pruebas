/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.entities.CatEdfCategProp;
import com.origami.sgm.entities.CatEdfProp;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 *
 * @author Mariuly
 */
@Named
@ViewScoped
public class CatEdfCategoriaMant implements Serializable {

    /**
     *
     */
    public static final long serialVersionUID = 1l;

    @jakarta.inject.Inject
    private Entitymanager manager;

    /**
     *
     */
    protected BaseLazyDataModel<CatEdfCategProp> categorias;

    /**
     *
     */
    protected CatEdfCategProp categoria;

    /**
     *
     */
    protected CatEdfProp propiedad;

    /**
     *
     */
    @PostConstruct
    public void init() {
        try {
            categorias = new BaseLazyDataModel<CatEdfCategProp>(CatEdfCategProp.class, "guiOrden", "ASC");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param editar
     */
    public void editar(CatEdfCategProp editar) {
        try {
            this.categoria = editar;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param editar
     */
    public void editarPropiedad(CatEdfProp editar) {
        try {
            this.propiedad = editar;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void nuevo() {
        categoria = new CatEdfCategProp();
    }

    /**
     *
     */
    public void nuevoPropiedad() {
        if (categoria == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe Ingresar Categoria");
            return;
        }
        if (categoria.getId() == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe Ingresar Categoria");
            return;
        }
        propiedad = new CatEdfProp();
        JsfUtil.executeJS("PF('dlgGuardar').show()");
    }

    /**
     *
     */
    public void guardar() {
        try {
            categoria.setCatEdfPropCollection(null);
            this.manager.persist(categoria);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void guardarPropiedad() {
        try {
            if (categoria == null) {
                return;
            }
            if (propiedad.getId() == null) {
                propiedad.setCategoria(categoria);
            }
            propiedad = (CatEdfProp) this.manager.persist(propiedad);
            if (!categoria.getCatEdfPropCollection().contains(propiedad)) {
                categoria.getCatEdfPropCollection().add(propiedad);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param delete
     */
    public void eliminar(CatEdfCategProp delete) {
        try {
            this.manager.delete(delete);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param delete
     */
    public void eliminarPropiedad(CatEdfProp delete) {
        try {
            this.categoria.getCatEdfPropCollection().remove(delete);
            this.manager.delete(delete);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CatEdfCategProp> getCategorias() {
        return categorias;
    }

    /**
     *
     * @param categorias
     */
    public void setCategorias(BaseLazyDataModel<CatEdfCategProp> categorias) {
        this.categorias = categorias;
    }

    /**
     *
     * @return
     */
    public CatEdfCategProp getCategoria() {
        return categoria;
    }

    /**
     *
     * @param categoria
     */
    public void setCategoria(CatEdfCategProp categoria) {
        this.categoria = categoria;
    }

    /**
     *
     * @return
     */
    public CatEdfProp getPropiedad() {
        return propiedad;
    }

    /**
     *
     * @param propiedad
     */
    public void setPropiedad(CatEdfProp propiedad) {
        this.propiedad = propiedad;
    }

}
