/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.cementerios;

import com.modulo.catastro.entities.CemInventario;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.origami.entitymanager.Entitymanager;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Origami
 */
@Named
@ViewScoped
public class InventarioBovedas implements Serializable {

    private static final Logger LOG = Logger.getLogger(InventarioBovedas.class.getName());

    @Inject
    private UserSession us;
    @Inject
    private ServletSession ss;
    @Inject
    protected Entitymanager em;

    private Integer filtro1 = 0;
    private Integer filtro2 = 0;
    private String cadena = "";
    private CemInventario ficha;
    private LazyModel<CemInventario> bovedas;

    @PostConstruct
    protected void load() {
        try {
            bovedas = new LazyModel<>(CemInventario.class);
            bovedas.addSorted("id", "DESC");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void updateEstado() {
        try {
            bovedas = new LazyModel<>(CemInventario.class);
            switch (filtro1) {
                case 1:
                    bovedas.getFilterss().put("estado", true);
                    break;
                case 2:
                    bovedas.getFilterss().put("estado", false);
                    break;
            }
            bovedas.addSorted("id", "DESC");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void busqueda() {
        try {
            if (cadena == null || cadena.isEmpty()) {
                JsfUtil.addWarningMessage("", "Debe ingresar el valor para la consulta.");
                return;
            }

            bovedas = new LazyModel<>(CemInventario.class);
            switch (filtro2) {
                case 0:
                    bovedas.getFilterss().put("predio.numPredio", cadena);
                    break;
                case 1:
                    bovedas.getFilterss().put("predio.claveCat", cadena);
                    break;
                case 2:
                    bovedas.getFilterss().put("id", cadena);
                    break;
            }
            bovedas.addSorted("id", "DESC");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void clean() {
        try {
            filtro1 = 0;
            filtro2 = 0;
            cadena = "";
            this.load();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void editarBoveda(CemInventario inv) {
        try {
            ss.agregarParametro("ficha", inv.getId());
            JsfUtil.redirectFaces("/vistaprocesos/cementerios/fichaCementerio.xhtml");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void editFicha(boolean flag) {
        ss.instanciarParametros();
        ss.agregarParametro("editar", flag);
        ss.agregarParametro("ficha", ficha.getId());
        JsfUtil.redirectFaces("/vistaprocesos/cementerios/fichaCementerio.xhtml");
    }

    public void fichaReducida() {
        try {
            ss.instanciarParametros();
            //ss.agregarParametro("IMAGEN_PREDIO", geodataService.getUrlPredioImage(predio.getClaveCat()));
            ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath("reportes/catastro/Ibarra/"));
            ss.agregarParametro("SUBREPORT_DIR_TITLE", JsfUtil.getRealPath("reportes/"));
            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
            ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
            ss.agregarParametro("USUARIO", us.getNameUser());
            ss.agregarParametro("NOMBRES_USUARIOS", us.getNombrePersonaLogeada());
            ss.agregarParametro("REPORT_CONNECTION", em.getConnection());
            ss.setNombreSubCarpeta("catastro/Ibarra");
            ss.setTieneDatasource(false);
            ss.setNombreReporte("fichaReducida");
            ss.setNombreDocumento("fichaReducida");
            ss.setDataSource(Arrays.asList(ficha));
            JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }

    public Integer getFiltro1() {
        return filtro1;
    }

    public void setFiltro1(Integer filtro1) {
        this.filtro1 = filtro1;
    }

    public Integer getFiltro2() {
        return filtro2;
    }

    public void setFiltro2(Integer filtro2) {
        this.filtro2 = filtro2;
    }

    public CemInventario getFicha() {
        return ficha;
    }

    public void setFicha(CemInventario ficha) {
        this.ficha = ficha;
    }

    public LazyModel<CemInventario> getBovedas() {
        return bovedas;
    }

    public void setBovedas(LazyModel<CemInventario> bovedas) {
        this.bovedas = bovedas;
    }

}
