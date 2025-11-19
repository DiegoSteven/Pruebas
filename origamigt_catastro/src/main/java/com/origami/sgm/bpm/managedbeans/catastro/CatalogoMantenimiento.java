/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CtlgCatalogo;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

/**
 *
 * @author Mariuly
 */
@Named
@ViewScoped
public class CatalogoMantenimiento implements Serializable {

    /**
     *
     */
    public static final long serialVersionUID = 1l;

    @jakarta.inject.Inject
    private Entitymanager manager;

    /**
     *
     */
    protected BaseLazyDataModel<CtlgCatalogo> catalogos;

    /**
     *
     */
    protected CtlgCatalogo catalogo;

    /**
     *
     */
    protected CtlgItem item;

    /**
     *
     */
    protected CtlgItem itemHijo;

    /**
     *
     */
    protected List<CtlgItem> items;

    /**
     *
     */
    @PostConstruct
    public void init() {
        try {
            catalogos = new BaseLazyDataModel<CtlgCatalogo>(CtlgCatalogo.class, "nombre", "ASC");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void generarOrdenItems() {
        for (CtlgCatalogo ct : (List<CtlgCatalogo>) catalogos.getWrappedData()) {
            Object maxItem = manager.find("SELECT MAX(i.orden) FROM CtlgItem i WHERE i.catalogo=:catalogo", new String[]{"catalogo"}, new Object[]{ct});
            Integer max = Integer.valueOf(maxItem == null ? "1" : maxItem.toString());
            for (CtlgItem it : ct.getCtlgItemCollection()) {
                if (it.getOrden() == null) {
                    it.setOrden(max);
                    manager.persist(it);
                    max++;
                }
            }
        }
    }

    /**
     *
     * @param editar
     */
    public void editar(CtlgCatalogo editar) {
        try {
            this.catalogo = editar;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param editar
     */
    public void editarItem(CtlgItem editar) {
        try {
            this.item = editar;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void nuevo() {
        catalogo = new CtlgCatalogo();
    }

    /**
     *
     */
    public void nuevoItem() {
        if (catalogo == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe Ingresar Catalogo");
            return;
        }
        if (catalogo.getId() == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("error", "Debe ingresar Catalogo");
            return;
        }
        item = new CtlgItem();
        JsfUtil.executeJS("PF('dlgItemGuardar').show()");
    }

    /**
     *
     */
    public void guardar() {
        try {
            catalogo.setCtlgItemCollection(null);
            this.manager.persist(catalogo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void guardaritems() {
        if (itemHijo == null) {
            guardarItem();
        } else {
            guardarItemHijos();
        }
    }

    /**
     *
     */
    public void guardarItem() {
        try {
            if (item.getId() == null) {
                item.setCatalogo(catalogo);
            }
            item = (CtlgItem) this.manager.persist(item);
            if (!catalogo.getCtlgItemCollection().contains(item)) {
                catalogo.getCtlgItemCollection().add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param delete
     */
    public void eliminarItem(CtlgItem delete) {

        try {
            this.catalogo.getCtlgItemCollection().remove(delete);
            this.manager.delete(delete);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public void nuevoItemHijos() {
        if (itemHijo == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe Ingresar Catalogo");
            return;
        }
        item = new CtlgItem();
        JsfUtil.executeJS("PF('dlgItemGuardar').show()");
    }

    /**
     *
     * @param item
     */
    public void hijos(CtlgItem item) {
        this.itemHijo = item;
        if (itemHijo == null) {
            return;
        }
        items = manager.findAllEntCopy(Querys.getCtlgItemByParent, new String[]{"padre"}, new Object[]{itemHijo.getId()});
    }

    /**
     *
     */
    public void guardarItemHijos() {
        try {
            if (itemHijo == null) {
                com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe Guardar Item padre primero");
                return;
            }
            if (item.getId() == null) {
                item.setPadre(BigInteger.valueOf(itemHijo.getId()));
            }
            this.manager.persist(item);
            hijos(itemHijo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @param delete
     */
    public void eliminarItemHijos(CtlgItem delete) {
        try {
            this.items.remove(delete);
            this.manager.delete(delete);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<CtlgCatalogo> getCatalogos() {
        return catalogos;
    }

    /**
     *
     * @param catalogos
     */
    public void setCatalogos(BaseLazyDataModel<CtlgCatalogo> catalogos) {
        this.catalogos = catalogos;
    }

    /**
     *
     * @return
     */
    public CtlgCatalogo getCatalogo() {
        return catalogo;
    }

    /**
     *
     * @param catalogo
     */
    public void setCatalogo(CtlgCatalogo catalogo) {
        this.catalogo = catalogo;
    }

    /**
     *
     * @return
     */
    public CtlgItem getItem() {
        return item;
    }

    /**
     *
     * @param item
     */
    public void setItem(CtlgItem item) {
        this.item = item;
    }

    /**
     *
     * @return
     */
    public CtlgItem getItemHijo() {
        return itemHijo;
    }

    /**
     *
     * @param itemHijo
     */
    public void setItemHijo(CtlgItem itemHijo) {
        this.itemHijo = itemHijo;
    }

    /**
     *
     * @return
     */
    public List<CtlgItem> getItems() {
        return items;
    }

    /**
     *
     * @param items
     */
    public void setItems(List<CtlgItem> items) {
        this.items = items;
    }

}
