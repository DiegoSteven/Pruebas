/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.FormatoReporte;
import com.origami.sgm.entities.HistoricoTramiteDet;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.Observaciones;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.geotx.model.BloquePredio;
import com.origami.catastro.extras.geotx.model.Bloques;
import com.origami.catastro.extras.geotx.model.ModelPhs;
import com.origami.catastro.extras.util.ProcesoUtil;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.activiti.engine.task.Task;

/**
 *
 * @author ORIGAMIEC
 */
@Named(value = "gestionPhFlow")
@ViewScoped
public class GestionPh extends BpmManageBeanBaseRoot implements Serializable {

    @Inject
    private CatastroServices catastroService;
    @Inject
    private ServletSession ss;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;

    protected HistoricoTramites ht;
    protected CatPredio predio;
    private List<Observaciones> observacionesGenerales;
    private Task currentTask;
    private Boolean edicionGrafica;
    protected boolean renderCompletar;
    protected boolean finalizar = true;
    protected List<HistoricoTramiteDet> detallesTramite;
    protected List<CatPredio> prediosTemp;
    protected String detalle;
    protected FormatoReporte formato;
    protected Map<Short, ModelPhs> count;
    private Boolean clickCompl = false;
    private List<BloquePredio> bloqueGis;

    @PostConstruct
    public void initView() {
        if (session != null && session.getTaskID() != null) {
            bloqueGis = new ArrayList<>();
            System.out.println("ENTRA AL TRAMITE");
            ht = new HistoricoTramites();
            setTaskId(session.getTaskID());
            ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
            if (ht == null) {
                System.out.println("No se hayo tramite " + this.getVariable(session.getTaskID(), "tramite").toString());
                this.continuar();
            }
            predio = catastroService.getPredioNumPredio(ht.getNumPredio().longValue());
            observacionesGenerales = ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), null);
            List<Task> tasks = engine.getTasksUserProcessId(session.getNameUser(), ht.getIdProceso());
            if (!tasks.isEmpty()) {
                currentTask = tasks.get(0);
                System.out.println("getTaskDefinitionKey: " + currentTask.getTaskDefinitionKey());
                if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
                    edicionGrafica = Boolean.TRUE;
                } else {
                    edicionGrafica = Boolean.FALSE;
                }
            }
            if (edicionGrafica) {
                System.out.println("edicionGrafica: falso");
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
            } else {
                System.out.println("edicionGrafica: true");
                this.continuar();
            }

        }
    }

    public void createInforme() {
        detalle = this.createInforme(detalle, ht, predio, formato);
    }

    public void completar() {
        System.out.println("PROCESANDO");
        if (count == null) {
            count = new HashMap<Short, ModelPhs>();
        }
        System.out.println("PREDIO---> CALVE: " + predio.getClaveCat());
        bloqueGis = dataBaseIb.getBloques(predio.getClaveCat());
        System.out.println("bloqueGis: " + bloqueGis);
        if (!Utils.isEmpty(bloqueGis)) {
            for (BloquePredio dg : bloqueGis) {
                for (Bloques nvb : dg.getNiveles()) {
                    System.out.println("nvb.getNumeracion(): " + nvb.getNumeracion());
                    if (nvb.getNumeracion() == null) {
                        nvb.setNumeracion(new Short("0"));
                    }
                    ModelPhs get = count.get(nvb.getNumeracion());
                    if (get == null) {
                        count.put(nvb.getNumeracion(), new ModelPhs(nvb.getPiso(), nvb.getNumeracion(), nvb.getNum()));
                    }
                }
            }
        }
        System.out.println("count " + count.size());
        if (count.size() > 1) {
            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            this.completeTask(session.getTaskID(), paramt);
            JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
            this.continuar();
        } else {
            JsfUtil.addInformationMessage("", "No se han creado las phs hijas en la tabla de bloque grafico");
        }
    }

    public List<FormatoReporte> getInformes() {
        return catastroService.getFormatosInformes(Boolean.FALSE);
    }

    public void generarInforme() {
        if (Utils.isEmpty(prediosTemp)) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error!", "No se encontron predio para generar el reporte.");
            return;
        }
        this.generarInforme(prediosTemp, detalle, formato, ss);
    }

    public HistoricoTramites getHt() {
        return ht;
    }

    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

    public List<Observaciones> getObservacionesGenerales() {
        return observacionesGenerales;
    }

    public void setObservacionesGenerales(List<Observaciones> observacionesGenerales) {
        this.observacionesGenerales = observacionesGenerales;
    }

    public Task getCurrentTask() {
        return currentTask;
    }

    public void setCurrentTask(Task currentTask) {
        this.currentTask = currentTask;
    }

    public Boolean getEdicionGrafica() {
        return edicionGrafica;
    }

    public void setEdicionGrafica(Boolean edicionGrafica) {
        this.edicionGrafica = edicionGrafica;
    }

    public boolean isFinalizar() {
        return finalizar;
    }

    public void setFinalizar(boolean finalizar) {
        this.finalizar = finalizar;
    }

    public List<HistoricoTramiteDet> getDetallesTramite() {
        return detallesTramite;
    }

    public void setDetallesTramite(List<HistoricoTramiteDet> detallesTramite) {
        this.detallesTramite = detallesTramite;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public boolean isRenderCompletar() {
        return renderCompletar;
    }

    public void setRenderCompletar(boolean renderCompletar) {
        this.renderCompletar = renderCompletar;
    }

    public List<CatPredio> getPrediosTemp() {
        return prediosTemp;
    }

    public void setPrediosTemp(List<CatPredio> prediosTemp) {
        this.prediosTemp = prediosTemp;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public FormatoReporte getFormato() {
        return formato;
    }

    public void setFormato(FormatoReporte formato) {
        this.formato = formato;
    }

    public Boolean getClickCompl() {
        return clickCompl;
    }

    public void setClickCompl(Boolean clickCompl) {
        this.clickCompl = clickCompl;
    }

}
