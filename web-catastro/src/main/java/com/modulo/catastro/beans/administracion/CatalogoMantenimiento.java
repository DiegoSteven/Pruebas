package com.modulo.catastro.beans.administracion;

import com.modulo.catastro.entities.CtlgCatalogo;
import com.modulo.catastro.entities.CtlgItem;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.services.administracion.CatalogoAdministracionService;
import com.modulo.catastro.utils.JsfUtil;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Named
@ViewScoped
public class CatalogoMantenimiento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private CatalogoAdministracionService catalogoService;

    private LazyModel<CtlgCatalogo> catalogos;
    private CtlgCatalogo catalogo;
    private CtlgItem item;
    private CtlgItem itemHijo;
    private List<CtlgItem> items;

    @PostConstruct
    public void init() {
        catalogos = catalogoService.crearLazyCatalogos();
    }

    public void generarOrdenItems() {
        if (catalogo != null && catalogo.getId() != null) {
            catalogoService.generarOrdenItems(catalogo.getId());
            cargarCatalogoCompleto();
            JsfUtil.addSuccessMessage("Éxito", "Orden generado correctamente");
        }
    }

    public void editar(CtlgCatalogo editar) {
        try {
            if (editar != null && editar.getId() != null) {
                this.catalogo = catalogoService.obtenerCatalogoCompleto(editar.getId());
            } else {
                this.catalogo = editar;
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al cargar catálogo: " + e.getMessage());
        }
    }

    public void editarItem(CtlgItem editar) {
        this.item = editar;
    }

    public void nuevo() {
        catalogo = new CtlgCatalogo();
    }

    public void nuevoItem() {
        if (catalogo == null) {
            JsfUtil.addErrorMessage("Error", "Debe Ingresar Catalogo");
            return;
        }
        if (catalogo.getId() == null) {
            JsfUtil.addErrorMessage("Error", "Debe ingresar Catalogo");
            return;
        }
        item = new CtlgItem();
        JsfUtil.executeJS("PF('dlgItemGuardar').show()");
    }

    public void guardar() {
        try {
            Collection<CtlgItem> itemsTemp = catalogo.getCtlgItemCollection();
            CtlgCatalogo catalogoGuardado = catalogoService.guardarCatalogo(catalogo);
            if (catalogoGuardado != null) {
                this.catalogo = catalogoGuardado;
                if (itemsTemp != null) {
                    this.catalogo.setCtlgItemCollection(new ArrayList<>(itemsTemp));
                }
                JsfUtil.addSuccessMessage("Éxito", "Catálogo guardado correctamente");
            } else {
                if (itemsTemp != null) {
                    catalogo.setCtlgItemCollection(new ArrayList<>(itemsTemp));
                }
                JsfUtil.addErrorMessage("Error", "No se pudo guardar el catálogo");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al guardar catálogo: " + e.getMessage());
        }
    }

    public void guardaritems() {
        if (itemHijo == null) {
            guardarItem();
        } else {
            guardarItemHijos();
        }
    }

    public void guardarItem() {
        try {
            if (catalogo == null || catalogo.getId() == null) {
                JsfUtil.addErrorMessage("Error", "Debe guardar el catálogo primero");
                return;
            }
            CtlgItem itemGuardado = catalogoService.guardarItem(catalogo, item, null);
            if (itemGuardado != null) {
                this.item = itemGuardado;
                actualizarItemsCatalogo(itemGuardado);
                JsfUtil.addSuccessMessage("Éxito", "Item guardado correctamente");
            } else {
                JsfUtil.addErrorMessage("Error", "No se pudo guardar el item");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al guardar item: " + e.getMessage());
        }
    }

    private void actualizarItemsCatalogo(CtlgItem itemGuardado) {
        if (catalogo.getCtlgItemCollection() != null) {
            List<CtlgItem> itemsList = new ArrayList<>(catalogo.getCtlgItemCollection());
            boolean encontrado = false;
            for (int i = 0; i < itemsList.size(); i++) {
                if (itemsList.get(i).getId() != null && itemsList.get(i).getId().equals(itemGuardado.getId())) {
                    itemsList.set(i, itemGuardado);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                itemsList.add(itemGuardado);
            }
            catalogo.setCtlgItemCollection(itemsList);
        } else {
            cargarCatalogoCompleto();
        }
    }

    public void eliminarItem(CtlgItem delete) {
        try {
            if (delete != null && delete.getId() != null) {
                catalogoService.eliminarItem(delete.getId());
                if (catalogo.getCtlgItemCollection() != null) {
                    catalogo.getCtlgItemCollection().remove(delete);
                }
                JsfUtil.addSuccessMessage("Éxito", "Item eliminado correctamente");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al eliminar item: " + e.getMessage());
        }
    }

    public void nuevoItemHijos() {
        if (itemHijo == null) {
            JsfUtil.addErrorMessage("Error", "Debe Ingresar Catalogo");
            return;
        }
        item = new CtlgItem();
        JsfUtil.executeJS("PF('dlgItemGuardar').show()");
    }

    public void hijos(CtlgItem item) {
        this.itemHijo = item;
        if (itemHijo == null || itemHijo.getId() == null) {
            return;
        }
        items = catalogoService.listarItemsHijos(itemHijo.getId());
    }

    public void guardarItemHijos() {
        try {
            if (itemHijo == null || itemHijo.getId() == null) {
                JsfUtil.addErrorMessage("Error", "Debe Guardar Item padre primero");
                return;
            }
            if (catalogo == null || catalogo.getId() == null) {
                JsfUtil.addErrorMessage("Error", "Debe tener un catálogo seleccionado");
                return;
            }
            CtlgItem itemGuardado = catalogoService.guardarItem(catalogo, item, itemHijo);
            if (itemGuardado != null) {
                this.item = itemGuardado;
                hijos(itemHijo);
                JsfUtil.addSuccessMessage("Éxito", "Item guardado correctamente");
            } else {
                JsfUtil.addErrorMessage("Error", "No se pudo guardar el item");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al guardar item: " + e.getMessage());
        }
    }

    public void eliminarItemHijos(CtlgItem delete) {
        try {
            if (delete != null && delete.getId() != null) {
                catalogoService.eliminarItem(delete.getId());
                if (items != null) {
                    items.remove(delete);
                }
                JsfUtil.addSuccessMessage("Éxito", "Item eliminado correctamente");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al eliminar item: " + e.getMessage());
        }
    }

    private void cargarCatalogoCompleto() {
        if (catalogo != null && catalogo.getId() != null) {
            this.catalogo = catalogoService.obtenerCatalogoCompleto(catalogo.getId());
        }
    }

    public LazyModel<CtlgCatalogo> getCatalogos() {
        return catalogos;
    }

    public void setCatalogos(LazyModel<CtlgCatalogo> catalogos) {
        this.catalogos = catalogos;
    }

    public CtlgCatalogo getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(CtlgCatalogo catalogo) {
        this.catalogo = catalogo;
    }

    public CtlgItem getItem() {
        return item;
    }

    public void setItem(CtlgItem item) {
        this.item = item;
    }

    public CtlgItem getItemHijo() {
        return itemHijo;
    }

    public void setItemHijo(CtlgItem itemHijo) {
        this.itemHijo = itemHijo;
    }

    public List<CtlgItem> getItems() {
        return items;
    }

    public void setItems(List<CtlgItem> items) {
        this.items = items;
    }
}

