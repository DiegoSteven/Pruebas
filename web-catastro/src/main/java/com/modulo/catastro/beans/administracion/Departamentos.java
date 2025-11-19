package com.modulo.catastro.beans.administracion;

import com.modulo.catastro.entities.GeDepartamento;
import com.modulo.catastro.services.administracion.DepartamentoAdministracionService;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Messages;
import com.modulo.catastro.lazy.LazyModel;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named
@ViewScoped
public class Departamentos implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(Departamentos.class.getName());

    @Inject
    private DepartamentoAdministracionService departamentoService;

    private LazyModel<GeDepartamento> departamentosLazy;
    private List<GeDepartamento> listDep = new ArrayList<>();
    private GeDepartamento departamento;
    private GeDepartamento padre;
    private Boolean nuevo = true;

    public void doPreRenderView() {
        if (!JsfUtil.isAjaxRequest()) {
            iniView();
        }
    }

    protected void iniView() {
        departamento = crearDepartamentoNuevo();
        padre = null;
        departamentosLazy = departamentoService.crearLazyDepartamentos();
        cargarDepartamentosActivos();
    }

    public void showDlgNewDep() {
        nuevo = true;
        departamento = crearDepartamentoNuevo();
        padre = null;
        JsfUtil.update("formNewDep");
        JsfUtil.executeJS("PF('dlgNDep').show();");
    }

    public void showDlgEditDep(GeDepartamento dep) {
        nuevo = false;
        departamento = dep;
        padre = null;
        if (dep != null && dep.getPadre() != null) {
            try {
                Long padreId = dep.getPadre().longValue();
                padre = departamentoService.obtener(padreId);
            } catch (Exception e) {
                LOG.log(Level.SEVERE, "No se pudo cargar el departamento padre", e);
            }
        }
        JsfUtil.update("formNewDep");
        JsfUtil.executeJS("PF('dlgNDep').show();");
    }

    public void guardarDepartamento() {
        try {
            if (departamento.getNombre() != null && !departamento.getNombre().trim().isEmpty()) {
                if (departamento.getDireccion() == null) {
                    departamento.setDireccion(Boolean.FALSE);
                }
                if (departamento.getId() == null) {
                    departamento.setEstado(true);
                }
                BigInteger padreId = (padre == null || padre.getId() == null) ? null : new BigInteger(padre.getId().toString());
                GeDepartamento depGuardado = departamentoService.guardar(departamento, padreId);
                if (depGuardado != null && depGuardado.getId() != null) {
                    departamento = depGuardado;
                    cargarDepartamentosActivos();
                    JsfUtil.redirectFaces("/admin/users/departamentosList.xhtml");
                } else {
                    JsfUtil.addErrorMessage(Messages.problemaConexion, "");
                }
            } else {
                JsfUtil.addErrorMessage(Messages.faltanCampos, "");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    private void cargarDepartamentosActivos() {
        listDep = departamentoService.listarActivos();
    }

    private GeDepartamento crearDepartamentoNuevo() {
        GeDepartamento dep = new GeDepartamento();
        dep.setEstado(true);
        dep.setDireccion(Boolean.TRUE);
        return dep;
    }

    public Boolean getNuevo() {
        return nuevo;
    }

    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    public GeDepartamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(GeDepartamento departamento) {
        this.departamento = departamento;
    }

    public GeDepartamento getPadre() {
        return padre;
    }

    public void setPadre(GeDepartamento padre) {
        this.padre = padre;
    }

    public LazyModel<GeDepartamento> getDepartamentosLazy() {
        return departamentosLazy;
    }

    public void setDepartamentosLazy(LazyModel<GeDepartamento> departamentosLazy) {
        this.departamentosLazy = departamentosLazy;
    }

    public List<GeDepartamento> getListDep() {
        return listDep;
    }

    public void setListDep(List<GeDepartamento> listDep) {
        this.listDep = listDep;
    }
}

