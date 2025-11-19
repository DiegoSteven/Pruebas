package com.modulo.catastro.beans.administracion;

import com.modulo.catastro.entities.CatEdfCategProp;
import com.modulo.catastro.entities.CatEdfProp;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.services.administracion.CategoriaConstruccionService;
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
public class CatEdfCategoriaMant implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private CategoriaConstruccionService categoriaService;

    private LazyModel<CatEdfCategProp> categorias;
    private CatEdfCategProp categoria;
    private CatEdfProp propiedad;

    @PostConstruct
    public void init() {
        categorias = categoriaService.crearLazyCategorias();
    }

    public void editar(CatEdfCategProp editar) {
        try {
            if (editar != null && editar.getId() != null) {
                this.categoria = categoriaService.obtenerCategoriaCompleta(editar.getId());
            } else {
                this.categoria = editar;
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al cargar categoría: " + e.getMessage());
        }
    }

    public void editarPropiedad(CatEdfProp editar) {
        this.propiedad = editar;
    }

    public void nuevo() {
        categoria = new CatEdfCategProp();
    }

    public void nuevoPropiedad() {
        if (categoria == null || categoria.getId() == null) {
            JsfUtil.addErrorMessage("Error", "Debe Ingresar Categoria");
            return;
        }
        propiedad = new CatEdfProp();
        JsfUtil.executeJS("PF('dlgGuardar').show()");
    }

    public void guardar() {
        try {
            Collection<CatEdfProp> propiedadesTemp = categoria.getCatEdfPropCollection();
            Object extrasTemp = categoria.getExtras();

            CatEdfCategProp categoriaGuardada = categoriaService.guardarCategoria(categoria);

            if (categoriaGuardada != null) {
                this.categoria = categoriaGuardada;
                if (propiedadesTemp != null) {
                    this.categoria.setCatEdfPropCollection(new ArrayList<>(propiedadesTemp));
                }
                if (extrasTemp != null) {
                    this.categoria.setExtras((com.origami.catastro.extras.entities.CatEdfCategPropExtras) extrasTemp);
                }
                JsfUtil.addSuccessMessage("Éxito", "Categoría guardada correctamente");
            } else {
                if (propiedadesTemp != null) {
                    categoria.setCatEdfPropCollection(new ArrayList<>(propiedadesTemp));
                }
                if (extrasTemp != null) {
                    categoria.setExtras((com.origami.catastro.extras.entities.CatEdfCategPropExtras) extrasTemp);
                }
                JsfUtil.addErrorMessage("Error", "No se pudo guardar la categoría");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al guardar categoría: " + e.getMessage());
        }
    }

    public void guardarPropiedad() {
        try {
            if (categoria == null || categoria.getId() == null) {
                JsfUtil.addErrorMessage("Error", "Debe guardar la categoría primero");
                return;
            }

            CatEdfProp propiedadGuardada = categoriaService.guardarPropiedad(categoria, propiedad);

            if (propiedadGuardada != null) {
                this.propiedad = propiedadGuardada;
                actualizarPropiedadesCategoria(propiedadGuardada);
                JsfUtil.addSuccessMessage("Éxito", "Propiedad guardada correctamente");
            } else {
                JsfUtil.addErrorMessage("Error", "No se pudo guardar la propiedad");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al guardar propiedad: " + e.getMessage());
        }
    }

    private void actualizarPropiedadesCategoria(CatEdfProp propiedadGuardada) {
        if (categoria.getCatEdfPropCollection() != null) {
            List<CatEdfProp> propiedadesList = new ArrayList<>(categoria.getCatEdfPropCollection());
            boolean encontrado = false;
            for (int i = 0; i < propiedadesList.size(); i++) {
                if (propiedadesList.get(i).getId() != null && propiedadesList.get(i).getId().equals(propiedadGuardada.getId())) {
                    propiedadesList.set(i, propiedadGuardada);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                propiedadesList.add(propiedadGuardada);
            }
            categoria.setCatEdfPropCollection(propiedadesList);
        } else {
            // Recargar si es necesario
            this.categoria = categoriaService.obtenerCategoriaCompleta(categoria.getId());
        }
    }

    public void eliminar(CatEdfCategProp delete) {
        try {
            if (delete != null && delete.getId() != null) {
                categoriaService.eliminarCategoria(delete.getId());
                JsfUtil.addSuccessMessage("Éxito", "Categoría eliminada correctamente");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al eliminar categoría: " + e.getMessage());
        }
    }

    public void eliminarPropiedad(CatEdfProp delete) {
        try {
            if (delete != null && delete.getId() != null) {
                categoriaService.eliminarPropiedad(delete.getId());
                if (categoria.getCatEdfPropCollection() != null) {
                    categoria.getCatEdfPropCollection().remove(delete);
                }
                JsfUtil.addSuccessMessage("Éxito", "Propiedad eliminada correctamente");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Error al eliminar propiedad: " + e.getMessage());
        }
    }

    public LazyModel<CatEdfCategProp> getCategorias() {
        return categorias;
    }

    public void setCategorias(LazyModel<CatEdfCategProp> categorias) {
        this.categorias = categorias;
    }

    public CatEdfCategProp getCategoria() {
        return categoria;
    }

    public void setCategoria(CatEdfCategProp categoria) {
        this.categoria = categoria;
    }

    public CatEdfProp getPropiedad() {
        return propiedad;
    }

    public void setPropiedad(CatEdfProp propiedad) {
        this.propiedad = propiedad;
    }
}
