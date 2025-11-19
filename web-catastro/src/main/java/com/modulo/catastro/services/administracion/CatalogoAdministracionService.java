package com.modulo.catastro.services.administracion;

import com.modulo.catastro.entities.CtlgCatalogo;
import com.modulo.catastro.entities.CtlgItem;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@ApplicationScoped
public class CatalogoAdministracionService implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final String CATALOGOS_PATH = "catalogos";
    private static final String ITEMS_PATH = "catalogos/items";

    private RestService restService;

    public CatalogoAdministracionService() {
    }

    @Inject
    public CatalogoAdministracionService(RestService restService) {
        this.restService = restService;
    }

    public LazyModel<CtlgCatalogo> crearLazyCatalogos() {
        LazyModel<CtlgCatalogo> lazy = new LazyModel<>(CtlgCatalogo.class, "nombre", "ASC");
        lazy.setDistinct(true);
        return lazy;
    }

    public void generarOrdenItems(Long catalogoId) {
        if (catalogoId == null) {
            return;
        }
        String url = getBaseUrl().concat(CATALOGOS_PATH).concat("/").concat(String.valueOf(catalogoId)).concat("/generar-orden");
        restService.methodPOST(null, url, Void.class);
    }

    public CtlgCatalogo obtenerCatalogo(Long catalogoId) {
        if (catalogoId == null) {
            return null;
        }
        String url = getBaseUrl().concat(CATALOGOS_PATH).concat("/").concat(String.valueOf(catalogoId));
        return (CtlgCatalogo) restService.methodGET(url, CtlgCatalogo.class);
    }

    public CtlgCatalogo obtenerCatalogoCompleto(Long catalogoId) {
        CtlgCatalogo catalogo = obtenerCatalogo(catalogoId);
        if (catalogo != null) {
            List<CtlgItem> items = listarItemsCatalogo(catalogoId);
            if (items != null) {
                catalogo.setCtlgItemCollection(new ArrayList<>(items));
            }
        }
        return catalogo;
    }

    public List<CtlgItem> listarItemsCatalogo(Long catalogoId) {
        if (catalogoId == null) {
            return new ArrayList<>();
        }
        String url = getBaseUrl().concat(CATALOGOS_PATH).concat("/").concat(String.valueOf(catalogoId)).concat("/items");
        List<CtlgItem> items = restService.methodListGET(url, CtlgItem[].class);
        return items != null ? items : new ArrayList<>();
    }

    public List<CtlgItem> listarItemsHijos(Long padreId) {
        if (padreId == null) {
            return new ArrayList<>();
        }
        String url = getBaseUrl().concat(ITEMS_PATH).concat("/").concat(String.valueOf(padreId)).concat("/hijos");
        List<CtlgItem> items = restService.methodListGET(url, CtlgItem[].class);
        return items != null ? items : new ArrayList<>();
    }

    public CtlgCatalogo guardarCatalogo(CtlgCatalogo catalogo) {
        if (catalogo == null) {
            return null;
        }
        Collection<CtlgItem> temp = catalogo.getCtlgItemCollection();
        catalogo.setCtlgItemCollection(null);
        String url = getBaseUrl().concat(CATALOGOS_PATH);
        CtlgCatalogo guardado = (CtlgCatalogo) restService.methodPOST(catalogo, url, CtlgCatalogo.class);
        catalogo.setCtlgItemCollection(temp);
        if (guardado != null && temp != null) {
            guardado.setCtlgItemCollection(new ArrayList<>(temp));
        }
        return guardado;
    }

    public CtlgItem guardarItem(CtlgCatalogo catalogo, CtlgItem item, CtlgItem padre) {
        if (item == null || catalogo == null || catalogo.getId() == null) {
            return null;
        }
        if (item.getCatalogo() == null) {
            item.setCatalogo(catalogo);
        }
        if (padre != null && padre.getId() != null && item.getPadre() == null) {
            item.setPadre(BigInteger.valueOf(padre.getId()));
        }
        String url = getBaseUrl().concat(ITEMS_PATH);
        return (CtlgItem) restService.methodPOST(item, url, CtlgItem.class);
    }

    public void eliminarItem(Long itemId) {
        if (itemId == null) {
            return;
        }
        String url = getBaseUrl().concat(ITEMS_PATH).concat("/").concat(String.valueOf(itemId)).concat("/delete");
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