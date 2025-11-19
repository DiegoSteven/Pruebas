package com.modulo.catastro.beans.administracion;

import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.services.administracion.CiudadanoService;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.SelectEvent;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named
@ViewScoped
public class Ciudadanos implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(Ciudadanos.class.getName());

    @Inject
    private CiudadanoService ciudadanoService;

    private CiuCiudadano ciudadano;
    private Boolean ver = false;
    private org.primefaces.model.LazyDataModel<CiuCiudadano> ciudadanosLazy;

    @PostConstruct
    public void load() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                ciudadanosLazy = ciudadanoService.crearLazyCiudadanos();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    public void nuevo(CiuCiudadano cd) {
        Map<String, List<String>> params = null;
        List<String> p = null;
        if (cd != null) {
            params = new HashMap<>();
            p = new ArrayList<>();
            p.add(cd.getCiuCedRuc());
            params.put("idCiudadano", p);
            if (ver) {
                p = new ArrayList<>();
                p.add(ver.toString());
                params.put("ver", p);
                ver = false;
            }
        }
        Utils.openDialog("/dlgs/mantCiudadano", params, "330", "60");
    }

    public void procesarCiudadano(SelectEvent event) {
        try {
            JsfUtil.update("frmResponsableDialog");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "procesar ciudadano", e);
        }
    }

    public void onItemSelect(CiuCiudadano ciudadano) {
        org.primefaces.PrimeFaces.current().dialog().closeDynamic(ciudadano);
    }

    public void cerrar() {
        org.primefaces.PrimeFaces.current().dialog().closeDynamic(null);
    }

    public CiuCiudadano getCiudadano() {
        return ciudadano;
    }

    public void setCiudadano(CiuCiudadano ciudadano) {
        this.ciudadano = ciudadano;
    }

    public org.primefaces.model.LazyDataModel<CiuCiudadano> getCiudadanosLazy() {
        return ciudadanosLazy;
    }

    public void setCiudadanosLazy(org.primefaces.model.LazyDataModel<CiuCiudadano> ciudadanosLazy) {
        this.ciudadanosLazy = ciudadanosLazy;
    }

    public Boolean getVer() {
        return ver;
    }

    public void setVer(Boolean ver) {
        this.ver = ver;
    }
}
