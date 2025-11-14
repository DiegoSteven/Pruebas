/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.cementerios;

import com.modulo.catastro.entities.*;
import com.modulo.catastro.models.bpm.Task;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.geotx.model.CementeriosTx;
import com.origami.catastro.extras.services.ProcesoServices;
import com.origami.catastro.extras.util.ProcesoUtil;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author eduar
 */
@Named
@ViewScoped
public class NuevoIngresoFicha extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(NuevoIngresoFicha.class.getName());
    @Inject
    private ProcesoServices pro;
    @Inject
    private CatastroServices cat;
    @Inject
    private ServiceDataBaseIb dataBaseIb;

    private HistoricoTramites ht;
    private CemCatalogo catalogo;
    private CemInventario cementerio;
    private CementeriosTx poly;
    private Map<String, Object> map;
    private List<CemCatalogoItem> cementerios;
    private List<CemCatalogoItem> lugares;
    private List<CemCatalogoItem> sectores;
    private List<CemCatalogoItem> tipos;

    private Task currentTask;
    private String observacion;
    private Long numeroPredio;
    private List<Observaciones> observacionesGenerales;
    private List<Observaciones> observacionesCurrentTask;

    @PostConstruct
    protected void load() {
        try {
            cementerio = new CemInventario();
            if (session != null && session.getTaskID() != null) {

                this.cargarListas();

                ht = new HistoricoTramites();
                setTaskId(session.getTaskID());
                ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
                observacionesGenerales = ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), null);

                List<Task> tasks = engine.getTasksUserProcessId(session.getNameUser(), ht.getIdProceso());
                if (!tasks.isEmpty()) {
                    currentTask = tasks.get(0);
                    observacionesCurrentTask = ProcesoUtil.getObservacionesTask(ht.getObservacionesCollection(),
                            currentTask.getTaskDefinitionKey());
                }
                poly = dataBaseIb.getDatosGraficosCementerio(ht.getId().toString());
                if (poly != null) {
                    if (poly.getArea() != null) {
                        cementerio.setCem_superficie(poly.getArea().toPlainString());
                        cementerio.setCem_dimensiones(poly.getArea().toPlainString());
                    }
                }
            } else {
                this.continuar();
            }
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarListas() {
        try {
            map = new HashMap<>();
            map.put("codigo", "cem.cementerios");
            catalogo = manager.findObjectByParameter(CemCatalogo.class, map);
            map = new HashMap<>();
            map.put("catalogo", catalogo);
            cementerios = manager.findObjectByParameterList(CemCatalogoItem.class, map);

            map = new HashMap<>();
            map.put("codigo", "cem.lugar");
            catalogo = manager.findObjectByParameter(CemCatalogo.class, map);
            map = new HashMap<>();
            map.put("catalogo", catalogo);
            lugares = manager.findObjectByParameterList(CemCatalogoItem.class, map);

            map = new HashMap<>();
            map.put("codigo", "cem.sector");
            catalogo = manager.findObjectByParameter(CemCatalogo.class, map);
            map = new HashMap<>();
            map.put("catalogo", catalogo);
            sectores = manager.findObjectByParameterList(CemCatalogoItem.class, map);

            map = new HashMap<>();
            map.put("codigo", "cem.propiedad");
            catalogo = manager.findObjectByParameter(CemCatalogo.class, map);
            map = new HashMap<>();
            map.put("catalogo", catalogo);
            tipos = manager.findObjectByParameterList(CemCatalogoItem.class, map);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void redirecGeoportal(String clavePredial) {
        try {
            String url = "https://gisimi.ibarra.gob.ec/GsVisor.php/sfGuardAuth/IngresoExternoEmb?"
                    + "username=SISAC&password=SISAC&clave_catastral=" + clavePredial;
            JsfUtil.redirectNewTab(url);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public String completarCeros(Number n, Integer numCaracteres) {
        try {
            if (n != null) {
                return Utils.completarCadenaConCeros(n.toString(), numCaracteres);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Completar con ceros", e);
        }
        return "";
    }

    public void findByNumPredio() {
        try {
            if (numeroPredio != null) {
                CatPredio predio = cat.getPredioNumPredio(numeroPredio);
                if (predio != null) {
                    cementerio.setPredio(predio);
                    JsfUtil.addInformationMessage("Predio encontrado:", cementerio.getPredio().getClaveCat());
                } else {
                    JsfUtil.addWarningMessage("", "No se encontró predio con el número ingresado.");
                }
            } else {
                JsfUtil.addWarningMessage("", "Debe ingresar el numero de predio para la búsqueda.");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void guardar() {
        try {
            cementerio = (CemInventario) manager.persist(cementerio);
            this.ht.setNumPredio(BigInteger.valueOf(cementerio.getId()));
            this.manager.persist(this.ht);
            JsfUtil.addInformationMessage("", "Datos guardados con exito.");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void completar() {
        try {
            pro.guardarObservaciones(ht.getIdTramite(), session.getNameUser(),
                    observacion, currentTask.getName(), null);
            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            this.completeTask(session.getTaskID(), paramt);
            JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
            this.continuar();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public Long getNumeroPredio() {
        return numeroPredio;
    }

    public void setNumeroPredio(Long numeroPredio) {
        this.numeroPredio = numeroPredio;
    }

    public CemCatalogo getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(CemCatalogo catalogo) {
        this.catalogo = catalogo;
    }

    public CemInventario getCementerio() {
        return cementerio;
    }

    public void setCementerio(CemInventario cementerio) {
        this.cementerio = cementerio;
    }

    /*public LazyModel<CatPredio> getPredios() {
        return predios;
    }

    public void setPredios(LazyModel<CatPredio> predios) {
        this.predios = predios;
    }*/
    public List<CemCatalogoItem> getCementerios() {
        return cementerios;
    }

    public void setCementerios(List<CemCatalogoItem> cementerios) {
        this.cementerios = cementerios;
    }

    public List<CemCatalogoItem> getLugares() {
        return lugares;
    }

    public void setLugares(List<CemCatalogoItem> lugares) {
        this.lugares = lugares;
    }

    public List<CemCatalogoItem> getSectores() {
        return sectores;
    }

    public void setSectores(List<CemCatalogoItem> sectores) {
        this.sectores = sectores;
    }

    public List<CemCatalogoItem> getTipos() {
        return tipos;
    }

    public void setTipos(List<CemCatalogoItem> tipos) {
        this.tipos = tipos;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public HistoricoTramites getHt() {
        return ht;
    }

    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

    public Task getCurrentTask() {
        return currentTask;
    }

    public void setCurrentTask(Task currentTask) {
        this.currentTask = currentTask;
    }

    public List<Observaciones> getObservacionesGenerales() {
        return observacionesGenerales;
    }

    public void setObservacionesGenerales(List<Observaciones> observacionesGenerales) {
        this.observacionesGenerales = observacionesGenerales;
    }

    public List<Observaciones> getObservacionesCurrentTask() {
        return observacionesCurrentTask;
    }

    public void setObservacionesCurrentTask(List<Observaciones> observacionesCurrentTask) {
        this.observacionesCurrentTask = observacionesCurrentTask;
    }

}
