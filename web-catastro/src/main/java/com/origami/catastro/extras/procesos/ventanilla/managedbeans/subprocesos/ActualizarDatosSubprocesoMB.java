/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos.ventanilla.managedbeans.subprocesos;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.entities.Observaciones;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.entities.view.SolicitudServicio;
import com.modulo.catastro.models.bpm.Task;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.services.ProcesoServices;
import com.origami.catastro.extras.util.DefineQuerys;
import com.origami.catastro.extras.util.ProcesoUtil;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.enums.TipoProceso;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador para la tarea de Actualización de datos, que permite ingresar los
 * Bloques en una Ph hija.
 *
 * @author mfgarciag
 */
@Named(value = "updateDataFlowSubproceso")
@ViewScoped
public class ActualizarDatosSubprocesoMB extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(ActualizarDatosSubprocesoMB.class.getName());
    public static final long serialVersionUID = 1l;

    @Inject
    private ServletSession ss;
    @Inject
    private ProcesoServices procesoServices;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;

    protected HistoricoTramites ht;
    protected CatPredio predio;
    protected boolean renderCompletar;
    protected boolean finalizar = false;
    private Task currentTask;
    protected List<CatPredio> predios;
    private String observacion;
    private List<Observaciones> observacionesGenerales;
    private PredioAllService poly;
    private SolicitudServicio solicitudServicio;


    @PostConstruct
    public void initView() {
        renderCompletar = false;
        observacionesGenerales = new LinkedList<>();
        if (session != null && session.getTaskID() != null) {
            ht = new HistoricoTramites();
            setTaskId(session.getTaskID());
            if (tareaSeleccionada.getTramite() != null) {
                ht = tareaSeleccionada.getTramite();
            }

            if (ht != null) {
                observacionesGenerales = bpmnService.buscarObservacionesTramite(ht.getId());
                solicitudServicio = bpmnService.cargarDatosSolicitudById(ht.getReferenciaId());
                if (solicitudServicio != null) {
                    predio = catastroServices.getPredioId(solicitudServicio.getPredio());
                    predios = new ArrayList<>();
                    predios.add(predio);

                    if ("EDICIÓN APROBADA".equalsIgnoreCase(solicitudServicio.getCaracteristica())) {
                        finalizar = true;
                    }
                }
            }

            currentTask = tareaSeleccionada.getTask();

            if (currentTask != null) {
                if (currentTask.getTaskDefinitionKey().equals("editAlfanumerico")) {
                    if ("EDICIÓN REALIZADA".equalsIgnoreCase(solicitudServicio.getComentario())) {
                        renderCompletar = true;
                    }
                } else {
                    if (Utils.isNotEmptyString(solicitudServicio.getCaracteristica())) {
                        renderCompletar = true;
                    }
                }
            }

        } else {
            this.continuar();
        }
    }

    public void editarPredio(CatPredio p) {
        if (p.getId() != null) {
            ss.instanciarParametros();
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("edit", true);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("idTramite", this.ht.getId());
            ss.agregarParametro("proceso", TipoProceso.ACTUALIZAR_DATOS);
            ss.agregarParametro("esVentanilla", true);
            ss.agregarParametro("tareaSeleccionada", tareaSeleccionada);

            if (currentTask != null) {
                ss.agregarParametro("formEdicion", currentTask.getFormKey());
                ss.agregarParametro("taskName", currentTask.getName());
            }
            poly = dataBaseIb.getDatosGraficosPredio(p, Arrays.asList("*"));
            if (poly != null) {
                ss.agregarParametro("Poligono", poly);
            }
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }
    }

    public void revisarPredio(CatPredio p) {
        if (p.getId() != null) {
            ss.instanciarParametros();
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("edit", false);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("idTramite", this.ht.getId());
            ss.agregarParametro("proceso", TipoProceso.ACTUALIZAR_DATOS);
            ss.agregarParametro("esVentanilla", true);
            ss.agregarParametro("tareaSeleccionada", tareaSeleccionada);

            if (currentTask != null) {
                ss.agregarParametro("formRevision", currentTask.getFormKey());
                ss.agregarParametro("taskName", currentTask.getName());
            }
            if (poly != null) {
                ss.agregarParametro("Poligono", poly);
            }
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }
    }

    public void completar() {
        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        tareaSeleccionada.setObservacion(observacion);
        this.completeTask(session.getTaskID(), paramt);
        JsfUtil.addInformationMessage("Info", "Tarea completada con éxito.");

        this.continuar();
    }

    public void completarRevision() {
        HashMap<String, Object> paramt = new HashMap<>();
        try {
            paramt.put("prioridad", 50);
            tareaSeleccionada.setObservacion(observacion);
            if (finalizar) {
                paramt.put("aprobado", true);
                CatPredio p = procesoServices.asentarCambiosData(predio, ProcesoUtil.getAllFilesRelationsShip(predio));
                // DEJAMOS ESTA VALIDACIÓN PARA LOS PROCESOS INICIADOS Y QUE AÚN ESTÁN PENDIENTES.
                System.out.println("Copia de predio " + p);
                if (p != null) {
                    procesoServices.prepararUsosPredio(predio);
                    manager.executeNativeQuery(DefineQuerys.deleteEscritura, new Object[]{predio.getId()});
                    manager.executeNativeQuery(DefineQuerys.deleteEscrituraPropietario, new Object[]{predio.getId()});
                    if (predio.getCatPredioS6() != null) {
                        manager.executeNativeQuery(DefineQuerys.deleteUsos, new Object[]{predio.getCatPredioS6()});
                    }
                    predio.setCatPredioEdificacionCollection(null);
                    predio.setCatPredioPropietarioCollection(null);
                    manager.executeNativeQuery(DefineQuerys.deletePredioProppietarios, new Object[]{predio.getId()});
                    if (predio.getCatPredioS4() != null) {
                        manager.executeNativeQuery(DefineQuerys.deletePredioS4, new Object[]{predio.getId()});
                        predio.setCatPredioS4(null);
                    }
                    if (predio.getCatPredioS6() != null) {
                        manager.executeNativeQuery(DefineQuerys.deletePredioS6, new Object[]{predio.getId()});
                        predio.setCatPredioS6(null);
                    }
                    p.setEstado(EstadosPredio.ACTIVO);
                    manager.update(p);
                    System.out.println("Actualizando estado de copia de predio " + p);
                    manager.delete(predio);
                    this.guardarHistoricoPredioTareaRev(predio, currentTask.getName());
                }
            } else {
                paramt.put("aprobado", false);
            }
            this.completeTask(session.getTaskID(), paramt);
            JsfUtil.addInformationMessage("Info", "Tarea completada con éxito.");
            this.continuar();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "completarRevision", e);
            JsfUtil.addErrorMessage("Error", "Error al procesar la información.");
        }

    }

    public String mensajeConfirmarRevision() {
        if (finalizar) {
            return "El proceso de actualización finalizará porque el predio ha sido aprobado en la revisión.";
        } else {
            return "El proceso regresará a la etapa de edición porque el predio no fue aprobado en la revisión.";
        }
    }

    public String claveCatastral(String clave) {
        String b = clave.replaceFirst("99", "10");
        return b;
    }

    //<editor-fold defaultstate="collapsed" desc="Getter and Setter">

    public HistoricoTramites getHt() {
        return ht;
    }

    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

    public ServletSession getSs() {
        return ss;
    }

    public void setSs(ServletSession ss) {
        this.ss = ss;
    }

    public boolean isRenderCompletar() {
        return renderCompletar;
    }

    public void setRenderCompletar(boolean renderCompletar) {
        this.renderCompletar = renderCompletar;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public Task getCurrentTask() {
        return currentTask;
    }

    public void setCurrentTask(Task currentTask) {
        this.currentTask = currentTask;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public List<Observaciones> getObservacionesGenerales() {
        return observacionesGenerales;
    }

    public void setObservacionesGenerales(List<Observaciones> observacionesGenerales) {
        this.observacionesGenerales = observacionesGenerales;
    }

    public String claveVerificada(CatPredio p) {
        return ProcesoUtil.claveCatastralCompleta(predio);
    }

    public SolicitudServicio getSolicitudServicio() {
        return solicitudServicio;
    }

    public void setSolicitudServicio(SolicitudServicio solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
    }

    public List<CatPredio> getPredios() {
        return predios;
    }

    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    //</editor-fold>

}
