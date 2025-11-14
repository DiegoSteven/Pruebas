/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.modulo.catastro.entities.FichaMercado;
import com.modulo.catastro.entities.Mercado;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.sgm.services.ejbs.arriendo.FichaMercadoService;
import com.origami.sgm.services.ejbs.arriendo.MercadoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/**
 * @author ORIGAMI
 */
@Named
@ViewScoped
public class ReportesArriendoMB implements Serializable {

    private static final Logger LOG = Logger.getLogger(FichaMercadoMB.class.getName());
    private int tipoReporte = 1;
    private String claveCatastral = "";
    private List<Mercado> mercados;
    private Mercado mercado;
    private List<FichaMercado> fichasMercado;

    @Inject
    protected ServletSession ss;
    @Inject
    private MercadoService mercadoService;
    @Inject
    private FichaMercadoService fichaMercadoService;

    @PostConstruct
    protected void load() {
        System.out.println("INICIO REPORTE");
        fichasMercado = new ArrayList<>();
        mercados = new ArrayList<>();
        mercados = mercadoService.getMercadosActivos();
    }

    public void generarReporte() {
        ss.instanciarParametros();
        if (tipoReporte == 1) {
            System.out.println("REPORTE FICHA POR CLAVE CATASTRAL");
            ss.setNombreSubCarpeta("/arriendo/");
            ss.setNombreReporte("ficha_mercado");
            ss.agregarParametro("clave_catastral", claveCatastral);
            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
            ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
            ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
            ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
            ss.setImprimir(true);
        }
        if (tipoReporte == 2) {
            System.out.println("REPORTE FICHA POR mercado");
            fichasMercado = fichaMercadoService.fichasMercado(mercado);
            int contador = 0;
            Map<String, Object> temp = new HashMap<>();
            Map<String, Object> reporteadd = new HashMap<>();
            for (FichaMercado item : fichasMercado) {
                if (contador == 0) {
                    System.out.println("PRIMER REPORTE");
                    ss.setAgregarReporte(true);
                    ss.setNombreSubCarpeta("/arriendo/");
                    ss.setNombreReporte("ficha_mercado");
                    ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                    ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
                    ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
                    ss.agregarParametro("clave_catastral", item.getPredio().getClaveCat());
                    ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
                    temp.putAll(ss.getParametros());
                } else {
                    System.out.println("segundo REPORTE");
                    reporteadd = new HashMap<>();
                    reporteadd.putAll(temp);
                    reporteadd.put("nombreSubCarpeta", "/arriendo/");
                    reporteadd.put("nombreReporte", "ficha_mercado");
                    reporteadd.put("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                    reporteadd.put("TITULO", SisVars.NOMBREMUNICIPIO);
                    reporteadd.put("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
                    reporteadd.put("clave_catastral", item.getPredio().getClaveCat());
                    reporteadd.put("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
                    ss.addParametrosReportes(reporteadd);
                }
                contador = contador + 1;
            }
            if (Utils.isNotEmpty(ss.getReportes())) {
                ss.setAgregarReporte(true);
            }
        }
        JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
    }

    public int getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(int tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public String getClaveCatastral() {
        return claveCatastral;
    }

    public void setClaveCatastral(String claveCatastral) {
        this.claveCatastral = claveCatastral;
    }

    public List<Mercado> getMercados() {
        return mercados;
    }

    public void setMercados(List<Mercado> mercados) {
        this.mercados = mercados;
    }

    public Mercado getMercado() {
        return mercado;
    }

    public void setMercado(Mercado mercado) {
        this.mercado = mercado;
    }

}
