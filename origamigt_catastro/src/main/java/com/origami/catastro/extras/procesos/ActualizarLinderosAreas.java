/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.enums.TipoProceso;
import com.origami.sgm.events.ActAreasLindPost;
import com.origami.sgm.events.HistoricoPredioPost;
import com.origami.sgm.events.ValorarPredioPost;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.geotx.ActualizacionAreasLinderos;
import com.origami.catastro.extras.geotx.GeoProcesosException;
import com.origami.catastro.extras.geotx.GeoProcesosService;
import com.origami.catastro.extras.geotx.ModelPrediosTarea;
import com.origami.catastro.extras.geotx.entity.GeoProcesoDivision;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.services.ProcesoServices;
import com.origami.catastro.extras.util.ProcesoUtil;
import org.activiti.engine.task.Task;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador para la tarea Actualizacion de areas y linderos, permite realizar
 * la modificacion del area del predio y la agregacion o modificacion de bloque
 * En un predio normal.
 *
 * @author dfcalderio
 */
@Named(value = "updateLinderoAreaFlow")
@ViewScoped
public class ActualizarLinderosAreas extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(ActualizarLinderosAreas.class.getName());

    @Inject
    private ServletSession ss;

    @Inject
    private CatastroServices catastroService;
    @Inject
    private GeoProcesosService geoProcesosService;

    @Inject
    private ActualizacionAreasLinderos serv;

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
    protected boolean finalizar = false;

    /**
     *
     */
    protected boolean volverEdicion = false;

    /**
     *
     */
    @Inject
    protected Event<ActAreasLindPost> event;

    /**
     *
     */
    @Inject
    protected Event<ModelPrediosTarea> eventVerificarMz;

    /**
     *
     */
    @Inject
    protected Event<HistoricoPredioPost> eventHistorico;

    /**
     *
     */
    @Inject
    protected Event<ValorarPredioPost> eventValoracion;

    @Inject
    private ProcesoServices procesoServices;

    private Boolean edicionGrafica;

    private Task currentTask;

    /**
     *
     */
    protected List<CatPredio> prediosTemp;

    /**
     *
     */
    protected GeoProcesoDivision division;

    private List<String> codigos;

    private String observacion;

    private List<Observaciones> observaciones;

    private List<Observaciones> observacionesGenerales;

    /**
     *
     */
    protected String detalle;

    /**
     *
     */
    protected FormatoReporte formato;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        renderCompletar = false;
        observaciones = new LinkedList<>();
        observacionesGenerales = new LinkedList<>();
        codigos = new LinkedList<>();
        predios = new LinkedList<>();
        prediosTemp = new LinkedList<>();
        detallesTramite = new LinkedList<>();

        if (session != null && session.getTaskID() != null) {
            ht = new HistoricoTramites();
            setTaskId(session.getTaskID());
            ht = getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
            observacionesGenerales = ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), null);
            if (tareaSeleccionada != null) {
                predio = catastroService.getPredioId(tareaSeleccionada.getPredio());
                currentTask = tareaSeleccionada.getTask();
            } else {
                predio = catastroService.getPredioNumPredio(ht.getNumPredio().longValue());
                List<Task> tasks = engine.getTasksUserProcessId(session.getNameUser(), ht.getIdProceso());
                if (!tasks.isEmpty()) {
                    currentTask = tasks.get(0);
                }
            }

            if (currentTask != null) {
                if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
                    edicionGrafica = Boolean.TRUE;
                } else {
                    edicionGrafica = Boolean.FALSE;
                }
            }
            int cont = 0;
            for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                d.setObservaciones(ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), d.getPredio().getId()));
                detallesTramite.add(d);
                codigos.add(d.getPredio().getClaveCat());
                if (d.getEstado().equals(Boolean.TRUE)) {
                    cont++;
                }
                if (edicionGrafica == false) {
                    List<CatEscritura> escs = this.manager.findAll(Querys.getEscriturasByPredioDesc, new String[]{"idPredio"}, new Object[]{d.getPredio().getId()});
                    if (Utils.isNotEmpty(escs)) {
                        CatEscritura esc = escs.get(0);
                        if (d.getPredio().getCatPredioS6().getAreaSolar() == null) {
                            d.getPredio().getCatPredioS6().setAreaSolar(esc.getAreaSolar());
                        }
                        if (d.getPredio().getCatPredioS6().getAreaCons() == null) {
                            d.getPredio().getCatPredioS6().setAreaCons(esc.getAreaConstruccion());
                        }

                    }
                    this.areaExcedente(d);
                }
                this.jsInicialPredio(d.getPredio());
            }
            if (cont == detallesTramite.size()) {
                renderCompletar = true;
            }

        } else {
            this.continuar();
        }
    }

    public void areaExcedente(HistoricoTramiteDet hDet) {
        try {

            if (hDet.getPredio().getCatPredioS6().getAreaSolar() == null) {
                hDet.getPredio().getCatPredioS6().setAreaSolar(BigDecimal.ZERO);
            }
            if (hDet.getPredio().getCatPredioS6().getAreaCons() == null) {
                hDet.getPredio().getCatPredioS6().setAreaCons(BigDecimal.ZERO);
            }
            if (hDet.getPredio().getCatPredioS4().getAreaGraficaLote() == null) {
                hDet.getPredio().getCatPredioS4().setAreaGraficaLote(BigDecimal.ZERO);
            }
            // Area excedente
            hDet.getPredio().getCatPredioS4().setAreaMejora((hDet.getPredio().getCatPredioS4().getAreaGraficaLote().add(hDet.getPredio().getCatPredioS6().getAreaCons()))
                    .subtract(hDet.getPredio().getCatPredioS6().getAreaSolar()));
            // Porcentaje Excedente
            try {
                hDet.getPredio().getCatPredioS4().setSuperfice((hDet.getPredio().getCatPredioS4().getAreaMejora().divide(hDet.getPredio().getCatPredioS6().getAreaSolar(), MathContext.DECIMAL32))
                        .multiply(BigDecimal.valueOf(100.00), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
            } catch (Exception e) {
                hDet.getPredio().getCatPredioS4().setSuperfice(BigDecimal.ZERO);
                System.out.println("Error al calcular Porcentaje desmenbracion " + e.getMessage());
            }
            // Valor Terreno M2
            try {

                if (hDet.getPredio().getTipoPredio().equalsIgnoreCase("R")) {
                    hDet.getPredio().getCatPredioS6().setLindEscNorteCon((hDet.getPredio().getAvaluoSolar()
                            .divide(hDet.getPredio().getCatPredioS4().getAreaGraficaLote(), MathContext.DECIMAL32).divide(BigDecimal.valueOf(10000.00), MathContext.DECIMAL32)).setScale(2, RoundingMode.HALF_UP));
                } else {
                    hDet.getPredio().getCatPredioS6().setLindEscNorteCon((hDet.getPredio().getAvaluoSolar()
                            .divide(hDet.getPredio().getCatPredioS4().getAreaGraficaLote(), MathContext.DECIMAL32)).setScale(2, RoundingMode.HALF_UP));
                }
            } catch (Exception e) {
                hDet.getPredio().getCatPredioS4().setSuperfice(BigDecimal.ZERO);
                System.out.println("Error al calcular Valor M2 " + e.getMessage());
            }
            try {
                avaluoExcedente(hDet);
            } catch (Exception e) {
                System.out.println("Error al calcular Valor M2 " + e.getMessage());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, detalle, e);
        }
    }

    public void avaluoExcedente(HistoricoTramiteDet hDet) {
        try {
            if (hDet.getPredio().getCatPredioS6().getLindEscNorteCon() == null) {
                hDet.getPredio().getCatPredioS6().setLindEscNorteCon(BigDecimal.ZERO);
            }
            // Avaluo Terreno
            hDet.getPredio().getCatPredioS6().setLindEscSurCon((hDet.getPredio().getCatPredioS4().getAreaGraficaLote()
                    .multiply(hDet.getPredio().getCatPredioS6().getLindEscNorteCon(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP)));
            // Avaluo terreno excedente
            try {
                if (hDet.getPredio().getTipoPredio().equalsIgnoreCase("R")) {
                    hDet.getPredio().getCatPredioS6().setLindEscEsteCon((hDet.getPredio().getCatPredioS4().getAreaMejora()
                            .multiply(hDet.getPredio().getCatPredioS6().getLindEscNorteCon(), MathContext.DECIMAL32).multiply(BigDecimal.valueOf(10000.00), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP)));
                } else {
                    hDet.getPredio().getCatPredioS6().setLindEscEsteCon((hDet.getPredio().getCatPredioS4().getAreaMejora()
                            .multiply(hDet.getPredio().getCatPredioS6().getLindEscNorteCon(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP)));
                }
            } catch (Exception e) {
                hDet.getPredio().getCatPredioS4().setSuperfice(BigDecimal.ZERO);
                System.out.println("Error al calcular Porcentaje desmenbracion " + e.getMessage());
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, detalle, e);
        }
    }

    /**
     * @param p
     */
    public void editarPredio(CatPredio p) {
        if (p.getId() != null) {
            List<PrediosTx> result = serv.getTempFac().getPolygons(Arrays.asList(p.getClaveCat()));
            if (Utils.isEmpty(result)) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info", "No se encontro poligonos dibujado " + p.getClaveCat());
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
            if (tareaSeleccionada == null) {
                ss.agregarParametro("esVentanilla", false);
                ss.agregarParametro("idTramite", this.ht.getIdTramite());
            } else {
                ss.agregarParametro("esVentanilla", (tareaSeleccionada.getSolicitudServicio() != null));
                if (tareaSeleccionada.getSolicitudServicio() == null) {
                    ss.agregarParametro("idTramite", this.ht.getIdTramite());
                } else {
                    ss.agregarParametro("idTramite", ht.getId());
                }
            }
            if (currentTask != null) {
                ss.agregarParametro("formEdicion", currentTask.getFormKey());
                ss.agregarParametro("taskName", currentTask.getName());
            }
            ss.agregarParametro("proceso", TipoProceso.ACTIALIZAR_AREAS_LINDEROS);
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    /**
     * @param p
     */
    public void revisarPredio(CatPredio p) {

        if (p.getId() != null) {
            List<PrediosTx> result = serv.getTempFac().getPolygons(Arrays.asList(p.getClaveCat()));
            if (Utils.isEmpty(result)) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info", "No se encontro poligonos dibujado " + p.getClaveCat());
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
            if (tareaSeleccionada == null) {
                ss.agregarParametro("esVentanilla", false);
                ss.agregarParametro("idTramite", this.ht.getIdTramite());
            } else {
                ss.agregarParametro("esVentanilla", (tareaSeleccionada.getSolicitudServicio() != null));
                if (tareaSeleccionada.getSolicitudServicio() == null) {
                    ss.agregarParametro("idTramite", this.ht.getIdTramite());
                } else {
                    ss.agregarParametro("idTramite", ht.getId());
                }
            }

            ss.agregarParametro("taskName", currentTask.getName());
            ss.agregarParametro("formRevision", this.getVariable(this.getTaskId(), "formRevision"));
            ss.agregarParametro("proceso", TipoProceso.ACTIALIZAR_AREAS_LINDEROS);
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    /**
     *
     */
    public void completar() {
        if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
            try {
                detallesTramite = new LinkedList<>();
                predios = new LinkedList<>();
                if (Utils.isEmpty(codigos)) {
                    codigos = new LinkedList<>();
                }
                for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                    detallesTramite.add(d);
                    codigos.add(d.getPredio().getClaveCat());
                }
                List<PrediosTx> result = serv.getPoligonosActualizados(codigos);
                if (Utils.isEmpty(result)) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Info", "No se encontro poligonos.");
                    return;
                }
                for (HistoricoTramiteDet d : detallesTramite) {
                    for (PrediosTx poly : result) {
                        if (d.getPredio().getClaveCat().equals(poly.getCodigo())) {
                            CatPredioS4 s4 = catastroService.getPredioS4ByPredio(d.getPredio());
                            PredioAllService pol = this.geoProcesosService.obtenerDatosGrafico(poly.getGid().intValue());
                            if (s4 == null) {
                                s4 = new CatPredioS4();
                                s4.setPredio(d.getPredio());
                                if (pol != null) {
                                    s4.setFrente1(pol.getFrente());
                                    calcularFondoRelativo(s4, d.getPredio());
                                }
                                s4 = manager.persist(s4);
                            }
                            if (d.getPredio().getTipoPredio().equalsIgnoreCase("U")) {
                                s4.setAreaGraficaLote(poly.getArea());
                                d.getPredio().setAreaSolar(poly.getArea());
                                try {
                                    this.geoProcesosService.verificarEjeValorGidPredioTx(null, d.getPredio(), poly.getGid().intValue(), null);
                                } catch (GeoProcesosException gpe) {
                                    com.origami.common.util.JsfUtil.addErrorMessage("Error.", gpe.getMessage());
                                    return;
                                }
                            } else {
                                s4.setAreaGraficaLote(poly.getArea().divide(BigDecimal.valueOf(10000.00)));
                                d.getPredio().setAreaSolar(poly.getArea().divide(BigDecimal.valueOf(10000.00)));
                                // VALIDAMOS LAS CALIDADES DE SUELO
                                try {
                                    this.geoProcesosService.validarClasesSuelo(poly);
                                } catch (Exception gpe) {
                                    com.origami.common.util.JsfUtil.addErrorMessage("Info", gpe.getMessage());
                                    return;
                                }
                                try {
                                    // INSERTAMOS LAS CALSES DE SUELO
                                    this.geoProcesosService.verificarClasificacionsuelo(d.getPredio(), poly.getGid().intValue(),
                                            d.getPredio().getCatPredioClasificRuralCollection());
                                } catch (Exception gpe) {
                                    com.origami.common.util.JsfUtil.addErrorMessage("Info", gpe.getMessage());
                                    return;
                                }
                            }
                            manager.update(s4);
                            manager.persist(d.getPredio());
                            this.guardarHistoricoPredioTarea(d.getPredio(), currentTask.getName());
                        }
                    }
                }

            } catch (GeoProcesosException ex) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info", ex.getMessage());
                return;
            }

        } else {
            for (HistoricoTramiteDet d : detallesTramite) {
                manager.update(d.getPredio());
                manager.update(d.getPredio().getCatPredioS4());
                manager.update(d.getPredio().getCatPredioS6());
                this.guardarHistoricoPredioTarea(d.getPredio(), currentTask.getName());
            }
        }
        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        String ok = "";
        tareaSeleccionada.setObservacion(observacion);
        this.completeTask(session.getTaskID(), paramt);
        if (this.tareaSeleccionada == null) {
            procesoServices.guardarObservaciones(ht.getIdTramite(), session.getNameUser(), observacion,
                    currentTask.getName(), null);
        }

        JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
        this.continuar();

    }

    /**
     *
     */
    public void completarRevision() {
        System.out.println("Entro a completar la tarea de revision");
        try {
            finalizar = true;
            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                if (d.getEstado().equals(Boolean.TRUE)) {
                    if (d.getNumTasa().equals(BigInteger.valueOf(2))) {
                        finalizar = false;
                        break;
                    }
                }
            }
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

            System.out.println("Valor final de aprobado: " + paramt.get("aprobado"));
            this.completeTask(session.getTaskID(), paramt);
            if (esTramiteInterno()) {
                procesoServices.guardarObservaciones(ht.getIdTramite(), session.getNameUser(), observacion, currentTask.getName(), null);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "completarRevision", e);
        }
        JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
        this.continuar();

    }

    /**
     * @return
     */
    public String mensajeConfirmarRevision() {
        String claves = "";
        int cont = 0;
        for (HistoricoTramiteDet dt : detallesTramite) {
            if (dt.getNumTasa() != null) {
                if (dt.getNumTasa().compareTo(new BigInteger("2")) == 0) {
                    if (cont == 0) {
                        claves += dt.getPredio().getClaveCat();
                    } else {
                        claves += ", " + dt.getPredio().getClaveCat();
                    }
                    volverEdicion = true;
                    cont++;
                }
            }
        }
        String messages;
        if (!volverEdicion) {
            messages = " El proceso se va a finalizar ya que todos los predios estan aprobados en la revisión. ";
        } else {
            messages = " El proceso volvera a la edición ya que "
                    + (cont == 1 ? "el predio con clave " : "los predios con claves ") + claves
                    + (cont == 1 ? " no fue aprobado en la revisión. " : " no fueron aprobados en la revisón. ");
        }
        return messages;
    }

    /**
     *
     */
    public void rechazarEdicion() {
        this.continuar();

    }

    /**
     * @return
     */
    public List<FormatoReporte> getInformes() {
        return catastroService.getFormatosInformes(Boolean.FALSE);
    }

    /**
     *
     */
    public void createInforme() {
        this.detalle = this.createInforme(detalle, ht, predio, formato);
    }

    /**
     *
     */
    public void generarInforme() {
        if (Utils.isNotEmpty(detallesTramite)) {
            for (HistoricoTramiteDet det : detallesTramite) {
                if (det.getPredio() != null) {
                    prediosTemp.add(det.getPredio());
                }
            }
        }
        this.generarInforme(prediosTemp, detalle, formato, ss);
    }

    // <editor-fold defaultstate="collapsed" desc="Getter and Setter">

    /**
     * @return
     */
    public HistoricoTramites getHt() {
        return ht;
    }

    /**
     * @param ht
     */
    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

    /**
     * @return
     */
    public ServletSession getSs() {
        return ss;
    }

    /**
     * @param ss
     */
    public void setSs(ServletSession ss) {
        this.ss = ss;
    }

    /**
     * @return
     */
    public List<CatPredio> getPredios() {
        return predios;
    }

    /**
     * @param predios
     */
    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    /**
     * @return
     */
    public boolean isRenderCompletar() {
        return renderCompletar;
    }

    /**
     * @param renderCompletar
     */
    public void setRenderCompletar(boolean renderCompletar) {
        this.renderCompletar = renderCompletar;
    }

    /**
     * @return
     */
    public List<HistoricoTramiteDet> getDetallesTramite() {
        return detallesTramite;
    }

    /**
     * @param detallesTramite
     */
    public void setDetallesTramite(List<HistoricoTramiteDet> detallesTramite) {
        this.detallesTramite = detallesTramite;
    }

    private void actualizarEstadoPredio() {
        detallesTramite.stream().map((hd) -> {
            hd.getPredio().setEstado(EstadosPredio.ACTIVO);
            return hd;
        }).forEachOrdered((hd) -> {
            manager.update(hd.getPredio());
        });
    }

    /**
     * @return
     */
    public boolean isVolverEdicion() {
        return volverEdicion;
    }

    /**
     * @param volverEdicion
     */
    public void setVolverEdicion(boolean volverEdicion) {
        this.volverEdicion = volverEdicion;
    }

    /**
     * @return
     */
    public Boolean getEdicionGrafica() {
        return edicionGrafica;
    }

    /**
     * @param edicionGrafica
     */
    public void setEdicionGrafica(Boolean edicionGrafica) {
        this.edicionGrafica = edicionGrafica;
    }

    /**
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     * @return
     */
    public Task getCurrentTask() {
        return currentTask;
    }

    /**
     * @param currentTask
     */
    public void setCurrentTask(Task currentTask) {
        this.currentTask = currentTask;
    }

    /**
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     * @return
     */
    public List<Observaciones> getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(List<Observaciones> observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * @return
     */
    public List<Observaciones> getObservacionesGenerales() {
        return observacionesGenerales;
    }

    /**
     * @param observacionesGenerales
     */
    public void setObservacionesGenerales(List<Observaciones> observacionesGenerales) {
        this.observacionesGenerales = observacionesGenerales;
    }

    /**
     * @return
     */
    public String getDetalle() {
        return detalle;
    }

    /**
     * @param detalle
     */
    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    /**
     * @return
     */
    public FormatoReporte getFormato() {
        return formato;
    }

    /**
     * @param formato
     */
    public void setFormato(FormatoReporte formato) {
        this.formato = formato;
    }
    // </editor-fold>

}
