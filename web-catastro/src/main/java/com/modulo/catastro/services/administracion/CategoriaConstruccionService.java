package com.modulo.catastro.services.administracion;

import com.modulo.catastro.entities.CatEdfCategProp;
import com.modulo.catastro.entities.CatEdfProp;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@ApplicationScoped
public class CategoriaConstruccionService implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final String CATEGORIAS_PATH = "categorias-construccion";
    private static final String PROPIEDADES_PATH = "categorias-construccion/propiedades";

    private RestService restService;

    public CategoriaConstruccionService() {
    }

    @Inject
    public CategoriaConstruccionService(RestService restService) {
        this.restService = restService;
    }

    public LazyModel<CatEdfCategProp> crearLazyCategorias() {
        LazyModel<CatEdfCategProp> lazy = new LazyModel<>(CatEdfCategProp.class, "nombre", "ASC");
        lazy.setDistinct(true);
        return lazy;
    }

    public CatEdfCategProp obtenerCategoria(Long id) {
        if (id == null) {
            return null;
        }
        String url = getBaseUrl().concat(CATEGORIAS_PATH).concat("/").concat(String.valueOf(id));
        return (CatEdfCategProp) restService.methodGET(url, CatEdfCategProp.class);
    }

    public CatEdfCategProp obtenerCategoriaCompleta(Long id) {
        CatEdfCategProp categoria = obtenerCategoria(id);
        if (categoria != null) {
            List<CatEdfProp> props = listarPropiedades(id);
            if (props != null) {
                categoria.setCatEdfPropCollection(new ArrayList<>(props));
            }
        }
        return categoria;
    }

    public List<CatEdfProp> listarPropiedades(Long categoriaId) {
        if (categoriaId == null) {
            return new ArrayList<>();
        }
        String url = getBaseUrl().concat(CATEGORIAS_PATH).concat("/").concat(String.valueOf(categoriaId)).concat("/propiedades");
        List<CatEdfProp> props = restService.methodListGET(url, CatEdfProp[].class);
        return props != null ? props : new ArrayList<>();
    }

    public CatEdfCategProp guardarCategoria(CatEdfCategProp categoria) {
        if (categoria == null) {
            return null;
        }
        Collection<CatEdfProp> temp = categoria.getCatEdfPropCollection();
        Object extras = categoria.getExtras();
        categoria.setCatEdfPropCollection(null);
        categoria.setExtras(null);

        String url = getBaseUrl().concat(CATEGORIAS_PATH);
        CatEdfCategProp guardado = (CatEdfCategProp) restService.methodPOST(categoria, url, CatEdfCategProp.class);

        categoria.setCatEdfPropCollection(temp);
        if (extras != null) {
            categoria.setExtras((com.origami.catastro.extras.entities.CatEdfCategPropExtras) extras);
        }

        if (guardado != null) {
            if (temp != null) guardado.setCatEdfPropCollection(new ArrayList<>(temp));
            // Extras handling might need specific casting or logic depending on implementation
        }
        return guardado;
    }

    public CatEdfProp guardarPropiedad(CatEdfCategProp categoria, CatEdfProp propiedad) {
        if (propiedad == null || categoria == null || categoria.getId() == null) {
            return null;
        }
        if (propiedad.getCategoria() == null) {
            propiedad.setCategoria(categoria);
        }
        String url = getBaseUrl().concat(PROPIEDADES_PATH);
        return (CatEdfProp) restService.methodPOST(propiedad, url, CatEdfProp.class);
    }

    public void eliminarCategoria(Long id) {
        if (id == null) return;
        String url = getBaseUrl().concat(CATEGORIAS_PATH).concat("/").concat(String.valueOf(id)).concat("/delete");
        restService.methodPOST(null, url, Void.class);
    }

    public void eliminarPropiedad(Long id) {
        if (id == null) return;
        String url = getBaseUrl().concat(PROPIEDADES_PATH).concat("/").concat(String.valueOf(id)).concat("/delete");
        restService.methodPOST(null, url, Void.class);
    }

    private String getBaseUrl() {
        String baseUrl = SisVars.ws;
        if (baseUrl == null) {
            baseUrl = "";
        }
        if (!baseUrl.endsWith("/")) {
            baseUrl += "/";
        }
        return baseUrl;
    }
}
