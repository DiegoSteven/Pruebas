package com.modulo.catastro.services.administracion;

import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.io.Serializable;

@ApplicationScoped
public class CiudadanoService implements Serializable {

    private static final long serialVersionUID = 1L;

    private RestService restService;

    public CiudadanoService() {
    }

    @Inject
    public CiudadanoService(RestService restService) {
        this.restService = restService;
    }

    public org.primefaces.model.LazyDataModel<CiuCiudadano> crearLazyCiudadanos() {
        return new org.primefaces.model.LazyDataModel<CiuCiudadano>() {
            @Override
            public java.util.List<CiuCiudadano> load(int first, int pageSize, java.util.Map<String, org.primefaces.model.SortMeta> sortBy, java.util.Map<String, org.primefaces.model.FilterMeta> filterBy) {
                try {
                    String url = getBaseUrl() + "ciudadanos?page=" + (first / pageSize) + "&size=" + pageSize;

                    // Sorting
                    if (sortBy != null && !sortBy.isEmpty()) {
                        for (org.primefaces.model.SortMeta meta : sortBy.values()) {
                            url += "&sortBy=" + meta.getField() + "&sortDir=" + (meta.getOrder().isAscending() ? "ASC" : "DESC");
                            break; // Only support one sort field for now as per backend
                        }
                    }

                    // Filtering
                    if (filterBy != null) {
                        for (org.primefaces.model.FilterMeta meta : filterBy.values()) {
                            if (meta.getFilterValue() != null) {
                                url += "&" + meta.getField() + "=" + meta.getFilterValue().toString();
                            }
                        }
                    }

                    // Call API
                    java.util.Map<String, Object> response = (java.util.Map<String, Object>) restService.methodGET(url, java.util.Map.class);

                    if (response != null) {
                        if (response.containsKey("totalElements")) {
                            this.setRowCount(((Number) response.get("totalElements")).intValue());
                        }
                        if (response.containsKey("content")) {
                            String jsonContent = com.modulo.catastro.utils.Utils.toJsonObjectMapper(response.get("content"));
                            return com.modulo.catastro.utils.Utils.toList(jsonContent, CiuCiudadano.class);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return new java.util.ArrayList<>();
            }

            @Override
            public CiuCiudadano getRowData(String rowKey) {
                return (CiuCiudadano) restService.methodGET(getBaseUrl() + "ciudadanos/" + rowKey, CiuCiudadano.class);
            }

            @Override
            public String getRowKey(CiuCiudadano object) {
                return object.getCiuCedRuc();
            }

            @Override
            public int count(java.util.Map<String, org.primefaces.model.FilterMeta> filterBy) {
                return this.getRowCount();
            }
        };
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
