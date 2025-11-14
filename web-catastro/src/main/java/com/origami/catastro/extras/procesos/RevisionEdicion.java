/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos;

import com.google.gson.Gson;
import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.FormatoReporte;
import com.modulo.catastro.entities.HistoricoTramiteDet;
import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.models.bpm.Task;
import com.modulo.catastro.utils.JsfUtil;
import com.origami.catastro.extras.entities.ibarra.RestricionPredio;
import com.origami.catastro.extras.geotx.ModelPrediosTarea;
import com.origami.catastro.extras.geotx.entity.GeoProcesoDivision;
import com.origami.catastro.extras.geotx.model.BloquePredio;
import com.origami.catastro.extras.util.ProcesoUtil;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.database.Querys;
import com.origami.sgm.events.DivisionPrediosPost;
import com.origami.sgm.events.HistoricoPredioPost;
import com.origami.sgm.events.ValorarPredioPost;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/**
 * @author ORIGAMIEC
 */
@Named(value = "revisionEdicionFlow")
@ViewScoped
public class RevisionEdicion extends BpmManageBeanBaseRoot implements Serializable {

    /**
     *
     */
    @Inject
    protected FusionDivisionServices divisionServices;
    @Inject
    private CatastroServices catastroService;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;

    /**
     *
     */
    protected HistoricoTramites ht;

    /**
     *
     */
    protected List<CatPredio> predios;

    /**
     *
     */
    protected CatPredio predio;

    /**
     *
     */
    protected List<HistoricoTramiteDet> detallesTramite;

    /**
     *
     */
    protected boolean renderCompletar;

    /**
     *
     */
    protected boolean finalizar = true;

    /**
     *
     */
    protected boolean volverEdicion = false;

    /**
     *
     */
    @Inject
    protected Event<DivisionPrediosPost> eventDivision;

    /**
     *
     */
    @Inject
    protected Event<HistoricoPredioPost> eventHistorico;

    /**
     *
     */
    @Inject
    protected Event<ModelPrediosTarea> eventVerificarMz;

    /**
     *
     */
    @Inject
    protected Event<ValorarPredioPost> eventValoracion;

    private Task currentTask;

    /**
     *
     */
    protected List<CatPredio> prediosTemp;

    /**
     *
     */
    protected GeoProcesoDivision division;

    /**
     *
     */
    protected FormatoReporte formato;

    /**
     *
     */
    protected String detalle;
    protected CatPredio predioMatriz;
    protected List<CatPredio> prediosGenerados;
    Integer tipoRestriccion = 27;

    @PostConstruct
    public void initView() {
        if (session != null && session.getTaskID() != null) {
            detallesTramite = new LinkedList<>();
            System.out.println("ENTRA AL TRAMITE FINAL");
            ht = new HistoricoTramites();
            setTaskId(session.getTaskID());
            ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
            if (ht == null) {
                System.out.println("No se hayo tramite " + this.getVariable(session.getTaskID(), "tramite").toString());
                this.continuar();
            }
            List<Task> tasks = engine.getTasksUserProcessId(session.getNameUser(), ht.getIdProceso());
            if (!tasks.isEmpty()) {
                currentTask = tasks.get(0);
                System.out.println("getTaskDefinitionKey: " + currentTask.getTaskDefinitionKey());
                if (currentTask.getTaskDefinitionKey().equals("revisar")) {
                    ht.getHistoricoTramiteDetCollection().stream().filter((d) -> (d.getPredio() != null)).map((d) -> {
                        if (d.getEstado() != null) {
                            if (d.getEstado().equals(Boolean.FALSE)) {
                                renderCompletar = false;
                            } else {
                                renderCompletar = true;
                            }
                        } else {
                            d.setEstado(Boolean.FALSE);
                            renderCompletar = false;
                        }

                        return d;
                    }).map((d) -> {
                        if (d.getNumTasa() == null) {
                            d.setNumTasa(new BigInteger("2"));
                        }
                        return d;
                    }).map((d) -> {
                        if (d.getNumTasa().intValue() == 2) {
                            finalizar = false;
                        }
                        return d;
                    }).forEachOrdered((d) -> {
                        d.setObservaciones(ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), d.getPredio().getId()));
                        detallesTramite.add(d);
                        prediosTemp.add(d.getPredio());
                    });
                }
            }
            System.out.println("Num Predio " + ht.getNumPredio());
            if (ht.getNumPredio() != null) {
                predioMatriz = catastroService.getPredioNumPredio(ht.getNumPredio().longValue());
            } else {
                if (prediosTemp != null) {
                    CatPredio ph1 = prediosTemp.get(0);
                    predioMatriz = catastroService.getPredioId(ph1.getPredioRaiz().longValue());
                }
            }
            if (predioMatriz != null) {
                String[] params = {"predioRaiz", "estado"};
                Object[] vals = {BigInteger.valueOf(predioMatriz.getId()), "P"};
                prediosGenerados = manager.findAll(Querys.getPHsByMatriz, params, vals);
                for (CatPredio ph : prediosGenerados) {
                    ph.getTransients().put("tieneRestriccion", verificarRestriccion(ph));
                    System.out.println("--> " + ph.getTransients().get("tieneRestriccion"));
                }
            }
        }
    }

    public Boolean verificarRestriccion(CatPredio ph) {
        RestricionPredio rest = dataBaseIb.findRestricciones(ph.getClaveCat(), tipoRestriccion);
        if (rest != null) {
            return "A".equalsIgnoreCase(rest.getEstado());
        } else {
            return false;
        }
    }

    public void completarTramite() {
        List<BloquePredio> phsGeneradas = new ArrayList<>();
        Gson gson = new Gson();
        BloquePredio[] bloques = gson.fromJson(ht.getTelefonos(), BloquePredio[].class);
        for (int i = 0; i < bloques.length; i++) {
            phsGeneradas.add(bloques[i]);
        }
        this.dataBaseIb.crearBloqueGisPhs(phsGeneradas);
        if ("revisar".equalsIgnoreCase(currentTask.getTaskDefinitionKey())) {
            for (CatPredio phg : prediosGenerados) {
                phg.setEstado("A");
                manager.update(phg);
            }
        }
        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        paramt.put("aprobado", 1);
        this.completeTask(session.getTaskID(), paramt);
        if (esTramiteInterno()) {
            ht.setEstado("Finalizado");
            manager.update(ht);
        }

        JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
        this.continuar();
    }

    public void rechazarTramite() {
        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        paramt.put("aprobado", 0);
        this.completeTask(session.getTaskID(), paramt);
        JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " rechazado.");
        this.continuar();
    }

    public FusionDivisionServices getDivisionServices() {
        return divisionServices;
    }

    public void setDivisionServices(FusionDivisionServices divisionServices) {
        this.divisionServices = divisionServices;
    }

    public HistoricoTramites getHt() {
        return ht;
    }

    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

    public List<CatPredio> getPredios() {
        return predios;
    }

    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public List<HistoricoTramiteDet> getDetallesTramite() {
        return detallesTramite;
    }

    public void setDetallesTramite(List<HistoricoTramiteDet> detallesTramite) {
        this.detallesTramite = detallesTramite;
    }

    public boolean isRenderCompletar() {
        return renderCompletar;
    }

    public void setRenderCompletar(boolean renderCompletar) {
        this.renderCompletar = renderCompletar;
    }

    public boolean isVolverEdicion() {
        return volverEdicion;
    }

    public void setVolverEdicion(boolean volverEdicion) {
        this.volverEdicion = volverEdicion;
    }

    public Task getCurrentTask() {
        return currentTask;
    }

    public void setCurrentTask(Task currentTask) {
        this.currentTask = currentTask;
    }

    public List<CatPredio> getPrediosTemp() {
        return prediosTemp;
    }

    public void setPrediosTemp(List<CatPredio> prediosTemp) {
        this.prediosTemp = prediosTemp;
    }

    public GeoProcesoDivision getDivision() {
        return division;
    }

    public void setDivision(GeoProcesoDivision division) {
        this.division = division;
    }

    public FormatoReporte getFormato() {
        return formato;
    }

    public void setFormato(FormatoReporte formato) {
        this.formato = formato;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public CatPredio getPredioMatriz() {
        return predioMatriz;
    }

    public void setPredioMatriz(CatPredio predioMatriz) {
        this.predioMatriz = predioMatriz;
    }

    public List<CatPredio> getPrediosGenerados() {
        return prediosGenerados;
    }

    public void setPrediosGenerados(List<CatPredio> prediosGenerados) {
        this.prediosGenerados = prediosGenerados;
    }

}
