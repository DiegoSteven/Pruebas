/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos.ventanilla.managedbeans.subprocesos;

import com.modulo.catastro.entities.*;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.entities.view.SolicitudServicio;
import com.modulo.catastro.models.bpm.Task;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.geotx.ActualizacionAreasLinderos;
import com.origami.catastro.extras.geotx.GeoProcesosException;
import com.origami.catastro.extras.geotx.GeoProcesosService;
import com.origami.catastro.extras.geotx.ModelPrediosTarea;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.database.Querys;
import com.origami.sgm.enums.TipoProceso;
import com.origami.sgm.events.ActAreasLindPost;
import com.origami.sgm.events.ValorarPredioPost;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador para la tarea Actualización de áreas y linderos, permite realizar
 * la modificación del área del predio y la agregación o modificación de bloque
 * en un predio normal.
 *
 * @author mfgarciag
 */
@Named(value = "updateLinderoAreaFlowSubproceso")
@ViewScoped
public class ActualizarLinderosAreasSubprocesoMB extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(ActualizarLinderosAreasSubprocesoMB.class.getName());
    public static final long serialVersionUID = 1l;

    @Inject
    private ServletSession ss;
    @Inject
    private GeoProcesosService geoProcesosService;
    @Inject
    private ActualizacionAreasLinderos serv;
    @Inject
    protected Event<ActAreasLindPost> event;
    @Inject
    protected Event<ModelPrediosTarea> eventVerificarMz;
    @Inject
    protected Event<ValorarPredioPost> eventValoracion;

    protected HistoricoTramites ht;
    protected List<CatPredio> predios;
    protected CatPredio predio;
    protected boolean renderCompletar;
    protected boolean finalizar = false;
    private Boolean edicionGrafica;
    private Task currentTask;
    private List<String> codigos;
    private String observacion;
    private List<Observaciones> observacionesGenerales;
    private SolicitudServicio solicitudServicio;
    private String detalle;


    @PostConstruct
    public void initView() {
        renderCompletar = false;
        observacionesGenerales = new LinkedList<>();
        codigos = new ArrayList<>();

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
                if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
                    edicionGrafica = Boolean.TRUE;
                } else if (currentTask.getTaskDefinitionKey().equals("editAlfanumerico")) {
                    edicionGrafica = Boolean.FALSE;

                    if ("EDICIÓN REALIZADA".equalsIgnoreCase(solicitudServicio.getComentario())) {
                        renderCompletar = true;
                    }
                } else {
                    edicionGrafica = Boolean.FALSE;

                    if (Utils.isNotEmptyString(solicitudServicio.getCaracteristica())) {
                        renderCompletar = true;
                    }
                }
            }

            codigos.add(predio.getClaveCat());

            if (!edicionGrafica) {
                List<CatEscritura> escs = this.manager.findAll(Querys.getEscriturasByPredioDesc, new String[]{"idPredio"}, new Object[]{predio.getId()});
                if (Utils.isNotEmpty(escs)) {
                    CatEscritura esc = escs.get(0);
                    if (predio.getCatPredioS6().getAreaSolar() == null) {
                        predio.getCatPredioS6().setAreaSolar(esc.getAreaSolar());
                    }
                    if (predio.getCatPredioS6().getAreaCons() == null) {
                        predio.getCatPredioS6().setAreaCons(esc.getAreaConstruccion());
                    }

                }
                this.areaExcedente();
            }
            this.jsInicialPredio(predio);

        } else {
            this.continuar();
        }
    }

    public void areaExcedente() {
        try {

            if (predio.getCatPredioS6().getAreaSolar() == null) {
                predio.getCatPredioS6().setAreaSolar(BigDecimal.ZERO);
            }
            if (predio.getCatPredioS6().getAreaCons() == null) {
                predio.getCatPredioS6().setAreaCons(BigDecimal.ZERO);
            }
            if (predio.getCatPredioS4().getAreaGraficaLote() == null) {
                predio.getCatPredioS4().setAreaGraficaLote(BigDecimal.ZERO);
            }
            // Área excedente
            predio.getCatPredioS4().setAreaMejora((predio.getCatPredioS4().getAreaGraficaLote().add(predio.getCatPredioS6().getAreaCons()))
                    .subtract(predio.getCatPredioS6().getAreaSolar()));
            // Porcentaje excedente
            try {
                predio.getCatPredioS4().setSuperfice((predio.getCatPredioS4().getAreaMejora().divide(predio.getCatPredioS6().getAreaSolar(), MathContext.DECIMAL32))
                        .multiply(BigDecimal.valueOf(100.00), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
            } catch (Exception e) {
                predio.getCatPredioS4().setSuperfice(BigDecimal.ZERO);
                System.out.println("Error al calcular porcentaje desmembración " + e.getMessage());
            }
            // Valor Terreno M2
            try {

                if (predio.getTipoPredio().equalsIgnoreCase("R")) {
                    predio.getCatPredioS6().setLindEscNorteCon((predio.getAvaluoSolar()
                            .divide(predio.getCatPredioS4().getAreaGraficaLote(), MathContext.DECIMAL32).divide(BigDecimal.valueOf(10000.00), MathContext.DECIMAL32)).setScale(2, RoundingMode.HALF_UP));
                } else {
                    predio.getCatPredioS6().setLindEscNorteCon((predio.getAvaluoSolar()
                            .divide(predio.getCatPredioS4().getAreaGraficaLote(), MathContext.DECIMAL32)).setScale(2, RoundingMode.HALF_UP));
                }
            } catch (Exception e) {
                predio.getCatPredioS4().setSuperfice(BigDecimal.ZERO);
                System.out.println("Error al calcular Valor M2 " + e.getMessage());
            }
            try {
                avaluoExcedente();
            } catch (Exception e) {
                System.out.println("Error al calcular Valor M2 " + e.getMessage());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, detalle, e);
        }
    }

    public void avaluoExcedente() {
        try {
            if (predio.getCatPredioS6().getLindEscNorteCon() == null) {
                predio.getCatPredioS6().setLindEscNorteCon(BigDecimal.ZERO);
            }
            // Avaluo Terreno
            predio.getCatPredioS6().setLindEscSurCon((predio.getCatPredioS4().getAreaGraficaLote()
                    .multiply(predio.getCatPredioS6().getLindEscNorteCon(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP)));
            // Avaluo terreno excedente
            try {
                if (predio.getTipoPredio().equalsIgnoreCase("R")) {
                    predio.getCatPredioS6().setLindEscEsteCon((predio.getCatPredioS4().getAreaMejora()
                            .multiply(predio.getCatPredioS6().getLindEscNorteCon(), MathContext.DECIMAL32).multiply(BigDecimal.valueOf(10000.00), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP)));
                } else {
                    predio.getCatPredioS6().setLindEscEsteCon((predio.getCatPredioS4().getAreaMejora()
                            .multiply(predio.getCatPredioS6().getLindEscNorteCon(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP)));
                }
            } catch (Exception e) {
                predio.getCatPredioS4().setSuperfice(BigDecimal.ZERO);
                System.out.println("Error al calcular porcentaje desmembración " + e.getMessage());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, detalle, e);
        }
    }

    public void editarPredio(CatPredio p) {
        if (p.getId() != null) {
            List<PrediosTx> result = serv.getTempFac().getPolygons(Arrays.asList(p.getClaveCat()));
            if (Utils.isEmpty(result)) {
                JsfUtil.addErrorMessage("Info", "No se encontraron polígonos dibujados " + p.getClaveCat());
                return;
            }
            ss.instanciarParametros();
            BigDecimal areaGraf = result.get(0).getArea();
            if (p.getTipoPredio().contains("U")) {
                p.setAreaSolar(areaGraf.setScale(2, RoundingMode.HALF_UP));
                p.getCatPredioS4().setAreaGraficaLote(areaGraf.setScale(2, RoundingMode.HALF_UP));
                manager.persist(p.getCatPredioS4());
                manager.update(p);
            } else {
                p.getCatPredioS4().setAreaGraficaLote(areaGraf.setScale(6, RoundingMode.HALF_UP).divide(BigDecimal.valueOf(10000.00)));
                p.setAreaSolar(areaGraf.divide(BigDecimal.valueOf(10000.00)).setScale(6, RoundingMode.HALF_UP));
                manager.persist(p.getCatPredioS4());
                manager.update(p);
            }
            manager.update(p);
            manager.update(p.getCatPredioS4());
            manager.update(p.getCatPredioS6());
            ss.agregarParametro("tareaSeleccionada", tareaSeleccionada);
            ss.agregarParametro("Poligno", result.get(0));
            ss.agregarParametro("idPrediosTx", result.get(0).getGid());
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("areaGrafica", result.get(0).getArea());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("edit", true);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("tramiteQuipux", this.ht.getCarpetaRep());
            ss.agregarParametro("esVentanilla", true);
            ss.agregarParametro("idTramite", this.ht.getId());

            if (currentTask != null) {
                ss.agregarParametro("formEdicion", currentTask.getFormKey());
                ss.agregarParametro("taskName", currentTask.getName());
            }

            ss.agregarParametro("proceso", TipoProceso.ACTIALIZAR_AREAS_LINDEROS);
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    public void revisarPredio(CatPredio p) {

        if (p.getId() != null) {
            List<PrediosTx> result = serv.getTempFac().getPolygons(Arrays.asList(p.getClaveCat()));
            if (Utils.isEmpty(result)) {
                JsfUtil.addErrorMessage("Info", "No se encontraron polígonos dibujados " + p.getClaveCat());
                return;
            }
            ss.instanciarParametros();
            ss.agregarParametro("tareaSeleccionada", tareaSeleccionada);
            ss.agregarParametro("Poligno", result.get(0));
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("areaGrafica", result.get(0).getArea());
            ss.agregarParametro("edit", false);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("tramiteQuipux", this.ht.getCarpetaRep());
            ss.agregarParametro("esVentanilla", true);
            ss.agregarParametro("idTramite", ht.getId());

            if (currentTask != null) {
                ss.agregarParametro("formRevision", currentTask.getFormKey());
                ss.agregarParametro("taskName", currentTask.getName());
            }

            ss.agregarParametro("proceso", TipoProceso.ACTIALIZAR_AREAS_LINDEROS);
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    public void completar() {
        if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
            try {
                predios = new LinkedList<>();
                if (Utils.isEmpty(codigos)) {
                    codigos = new LinkedList<>();
                }

                codigos.add(predio.getClaveCat());

                List<PrediosTx> result = serv.getPoligonosActualizados(codigos);
                if (Utils.isEmpty(result)) {
                    JsfUtil.addErrorMessage("Error", "No se encontraron polígonos.");
                    return;
                }

                for (PrediosTx poly : result) {
                    if (predio.getClaveCat().equals(poly.getCodigo())) {
                        CatPredioS4 s4 = catastroServices.getPredioS4ByPredio(predio);
                        PredioAllService pol = this.geoProcesosService.obtenerDatosGrafico(poly.getGid().intValue());
                        if (s4 == null) {
                            s4 = new CatPredioS4();
                            s4.setPredio(predio);
                            if (pol != null) {
                                s4.setFrente1(pol.getFrente());
                                calcularFondoRelativo(s4, predio);
                            }
                            s4 = manager.persist(s4);
                        }
                        if (predio.getTipoPredio().equalsIgnoreCase("U")) {
                            s4.setAreaGraficaLote(poly.getArea());
                            predio.setAreaSolar(poly.getArea());
                            try {
                                this.geoProcesosService.verificarEjeValorGidPredioTx(null, predio, poly.getGid().intValue(), null);
                            } catch (GeoProcesosException gpe) {
                                JsfUtil.addErrorMessage("Error.", gpe.getMessage());
                                return;
                            }
                        } else {
                            s4.setAreaGraficaLote(poly.getArea().divide(BigDecimal.valueOf(10000.00)));
                            predio.setAreaSolar(poly.getArea().divide(BigDecimal.valueOf(10000.00)));
                            // VALIDAMOS LAS CALIDADES DE SUELO
                            try {
                                this.geoProcesosService.validarClasesSuelo(poly);
                            } catch (Exception gpe) {
                                JsfUtil.addErrorMessage("Info", gpe.getMessage());
                                return;
                            }
                            try {
                                // INSERTAMOS LAS CLASES DE SUELO
                                this.geoProcesosService.verificarClasificacionsuelo(predio, poly.getGid().intValue(),
                                        predio.getCatPredioClasificRuralCollection());
                            } catch (Exception gpe) {
                                JsfUtil.addErrorMessage("Info", gpe.getMessage());
                                return;
                            }
                        }
                        manager.update(s4);
                        manager.persist(predio);
                        this.guardarHistoricoPredioTarea(predio, currentTask.getName());
                    }
                }

            } catch (GeoProcesosException ex) {
                JsfUtil.addErrorMessage("Info", ex.getMessage());
                return;
            }

        } else {
            manager.update(predio);
            manager.update(predio.getCatPredioS4());
            manager.update(predio.getCatPredioS6());
            this.guardarHistoricoPredioTarea(predio, currentTask.getName());
        }
        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        tareaSeleccionada.setObservacion(observacion);
        this.completeTask(session.getTaskID(), paramt);

        JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con éxito.");
        this.continuar();

    }

    public void completarRevision() {
        try {
            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            tareaSeleccionada.setObservacion(observacion);
            if (finalizar) {
                paramt.put("aprobado", 1);

                codigos = new LinkedList<>();

                for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                    d.getPredio().setEstado(EstadosPredio.ACTIVO);
                    manager.update(d.getPredio());
                    manager.persist(d.getPredio());
                    codigos.add(d.getPredio().getClaveCat());
                    eventValoracion.fire(new ValorarPredioPost(d.getPredio().getClaveCat(), d.getPredio().getPredialant(), 1, d.getPredio().getTipoPredio()));
                    eventValoracion.fire(new ValorarPredioPost(d.getPredio().getClaveCat(), d.getPredio().getPredialant(), 2, d.getPredio().getTipoPredio()));
                }
                if (this.esTramiteInterno()) {
                    ht.setEstado("Finalizado");
                    manager.persist(ht);
                }
                actualizarEstadoPredio();
                try {
                    ActAreasLindPost even = new ActAreasLindPost();
                    even.setCodigos(codigos);
                    event.fire(even);

                    // Verificar Predios Modificados
                    ModelPrediosTarea eventoVerif = new ModelPrediosTarea();
                    eventoVerif.setCodigos(codigos);
                    eventoVerif.setTecnico(this.getVariable(this.getTaskId(), "dibujante").toString());
                    eventVerificarMz.fire(eventoVerif);
                } catch (Exception e) {
                    return;
                }

            } else {
                paramt.put("aprobado", 0);
            }

            this.completeTask(session.getTaskID(), paramt);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "completarRevision", e);
        }
        JsfUtil.addInformationMessage("Info", "Tarea " + currentTask.getName() + " completada con éxito.");
        this.continuar();

    }

    public String mensajeConfirmarRevision() {
        if (finalizar) {
            return "El proceso de actualización finalizará porque el predio ha sido aprobado en la revisión.";
        } else {
            return "El proceso regresará a la etapa de edición porque el predio no fue aprobado en la revisión.";
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Getter and Setter">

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

    public List<CatPredio> getPredios() {
        return predios;
    }

    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    public boolean isRenderCompletar() {
        return renderCompletar;
    }

    public void setRenderCompletar(boolean renderCompletar) {
        this.renderCompletar = renderCompletar;
    }

    private void actualizarEstadoPredio() {
        predio.setEstado(EstadosPredio.ACTIVO);
        manager.update(predio);
    }

    public Boolean getEdicionGrafica() {
        return edicionGrafica;
    }

    public void setEdicionGrafica(Boolean edicionGrafica) {
        this.edicionGrafica = edicionGrafica;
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

    public SolicitudServicio getSolicitudServicio() {
        return solicitudServicio;
    }

    public void setSolicitudServicio(SolicitudServicio solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    // </editor-fold>

}
