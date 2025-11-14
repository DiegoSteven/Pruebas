/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.cementerios;

import com.modulo.catastro.entities.CemInventario;
import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.entities.Observaciones;
import com.modulo.catastro.models.bpm.Task;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.JsfUtil;
import com.origami.catastro.extras.geotx.CreacionServ;
import com.origami.catastro.extras.geotx.GeoProcesosException;
import com.origami.catastro.extras.geotx.model.CementeriosTx;
import com.origami.catastro.extras.services.ProcesoServices;
import com.origami.catastro.extras.util.ProcesoUtil;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.censocat.restful.JsonUtils;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.services.ejbs.arriendo.CementerioService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author eduar
 */
@Named
@ViewScoped
public class EdicionFlujoCementerios extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(EdicionFlujoCementerios.class.getName());

    @Inject
    private ServletSession ss;
    @Inject
    private CreacionServ crea;
    @Inject
    private ProcesoServices pro;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    @Inject
    private CementerioService cementerioService;

    private JsonUtils jsonUtils;
    private Boolean edicionGrafica;
    private Task currentTask;
    private HistoricoTramites ht;
    private CementeriosTx poly;
    private CemInventario cementerio;
    private String observacion;
    List<Observaciones> observaciones;
    List<Observaciones> observacionesGenerales;
    List<Observaciones> observacionesCurrentTask;

    protected boolean renderCompletar;
    private List<String> codigos;
    private Integer aprobado;

    @PostConstruct
    public void initView() {
        try {
            aprobado = 1;
            jsonUtils = new JsonUtils();
            observaciones = new LinkedList<>();
            observacionesGenerales = new LinkedList<>();
            observacionesCurrentTask = new LinkedList<>();
            renderCompletar = false;
            codigos = new LinkedList<>();
            boolean unificado = false;
            if (session != null && session.getTaskID() != null) {
                ht = new HistoricoTramites();
                setTaskId(session.getTaskID());
                ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
                observacionesGenerales = ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), null);
                List<Task> tasks = engine.getTasksUserProcessId(session.getNameUser(), ht.getIdProceso());
                if (!tasks.isEmpty()) {
                    currentTask = tasks.get(0);
                    System.out.println("tarea " + currentTask.getTaskDefinitionKey());
                    observacionesCurrentTask = ProcesoUtil.getObservacionesTask(ht.getObservacionesCollection(), currentTask.getTaskDefinitionKey());
                    if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
                        edicionGrafica = Boolean.TRUE;
                    } else {
                        edicionGrafica = Boolean.FALSE;
                    }
                }
                if (!edicionGrafica) {
                    poly = dataBaseIb.getDatosGraficosCementerio(ht.getId().toString());
                    System.out.println("// poligono:" + poly);
                }
//                if(){
                cementerio = cementerioService.find(this.ht.getNumPredio());
//                }
            } else {
                this.continuar();
            }
        } catch (GeoProcesosException | NumberFormatException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void completar() {
        if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
            try {
                try {
                    poly = dataBaseIb.getDatosGraficosCementerio(ht.getId().toString());
                } catch (Exception e) {
                    JsfUtil.addErrorMessage("No existe Polígono creado", "Debe crear el polígono "
                            + "en la capa gráfica que corresponde.");
                    return;
                }
                System.out.println("// poligono:" + poly);
                if (poly == null) {
                    JsfUtil.addErrorMessage("No existe Polígono creado", "Debe crear el polígono "
                            + "en la capa gráfica que corresponde.");
                    return;
                }
            } catch (GeoProcesosException ex) {
                JsfUtil.addErrorMessage("Info", ex.getMessage());
                return;
            }
        }

        try {
            pro.guardarObservaciones(ht.getIdTramite(), session.getNameUser(),
                    observacion, currentTask.getName(), null);
            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            paramt.put("aprobado", aprobado);
            this.completeTask(session.getTaskID(), paramt);
            JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
            this.continuar();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
            JsfUtil.addErrorMessage("Info", e.getMessage());
        }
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

    public Boolean getEdicionGrafica() {
        return edicionGrafica;
    }

    public void setEdicionGrafica(Boolean edicionGrafica) {
        this.edicionGrafica = edicionGrafica;
    }

    public boolean isRenderCompletar() {
        return renderCompletar;
    }

    public void setRenderCompletar(boolean renderCompletar) {
        this.renderCompletar = renderCompletar;
    }

    public List<Observaciones> getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(List<Observaciones> observaciones) {
        this.observaciones = observaciones;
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

    public CemInventario getCementerio() {
        return cementerio;
    }

    public void setCementerio(CemInventario cementerio) {
        this.cementerio = cementerio;
    }

    public List<String> getCodigos() {
        return codigos;
    }

    public void setCodigos(List<String> codigos) {
        this.codigos = codigos;
    }

    public Integer getAprobado() {
        return aprobado;
    }

    public void setAprobado(Integer aprobado) {
        this.aprobado = aprobado;
    }

}
