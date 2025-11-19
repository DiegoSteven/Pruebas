package com.modulo.catastro.services.administracion;

import com.modulo.catastro.entities.GeDepartamento;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.utils.SisVars;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class DepartamentoAdministracionService implements Serializable {

    private static final long serialVersionUID = 1L;

    private RestService restService;

    public DepartamentoAdministracionService() {
    }

    @Inject
    public DepartamentoAdministracionService(RestService restService) {
        this.restService = restService;
    }

    public LazyModel<GeDepartamento> crearLazyDepartamentos() {
        LazyModel<GeDepartamento> lazy = new LazyModel<>(GeDepartamento.class, "nombre", "ASC");
        lazy.setDistinct(true);
        return lazy;
    }

    public List<GeDepartamento> listarActivos() {
        try {
            String url = getBaseUrl().concat("departamentos/activos");
            List<GeDepartamento> activos = restService.methodListGET(url, GeDepartamento[].class);
            return activos != null ? activos : new ArrayList<>();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public GeDepartamento obtener(Long id) {
        if (id == null) {
            return null;
        }
        String url = getBaseUrl().concat("departamentos/").concat(String.valueOf(id));
        return (GeDepartamento) restService.methodGET(url, GeDepartamento.class);
    }

    public GeDepartamento guardar(GeDepartamento departamento, BigInteger padreId) {
        if (padreId == null) {
            departamento.setPadre(null);
        } else {
            departamento.setPadre(padreId);
        }
        String url = getBaseUrl().concat("departamentos");
        return (GeDepartamento) restService.methodPOST(departamento, url, GeDepartamento.class);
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

