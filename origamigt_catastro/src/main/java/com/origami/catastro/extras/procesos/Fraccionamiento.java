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
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioS4;
import com.origami.sgm.entities.FormatoReporte;
import com.origami.sgm.entities.HistoricoTramiteDet;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.Observaciones;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.events.DivisionPrediosPost;
import com.origami.sgm.events.HistoricoPredioPost;
import com.origami.sgm.events.ValorarPredioPost;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import com.origami.catastro.extras.geotx.GeoProcesosService;
import com.origami.catastro.extras.geotx.ModelPrediosTarea;
import com.origami.catastro.extras.geotx.entity.GeoPrediosDivididos;
import com.origami.catastro.extras.geotx.entity.GeoProcesoDivision;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.catastro.extras.services.ProcesoServices;
import com.origami.catastro.extras.util.ProcesoUtil;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.activiti.engine.task.Task;

/**
 * Controlador para el proceso de Fraccionamiento este proceso deja la clave
 * fraccionada en historico y crea las nuevas claves. (seran activadas una vez
 * ternimada el proceso)
 *
 * @author dfcalderio
 */
@Named(value = "divisionFlow")
@ViewScoped
public class Fraccionamiento extends BpmManageBeanBaseRoot implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    private static final Logger LOG = Logger.getLogger(Fraccionamiento.class.getName());

    @Inject
    private ServletSession ss;

    @Inject
    private CatastroServices catastroService;

    /**
     *
     */
    @Inject
    protected FusionDivisionServices divisionServices;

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

    @Inject
    private GeoProcesosService procesosService;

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
    private List<Observaciones> observacionesGenerales;

    @Inject
    private ProcesoServices procesos;

    private String observacion;

    /**
     *
     */
    protected FormatoReporte formato;

    /**
     *
     */
    protected String detalle;
    private Boolean clickCompl = false;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        renderCompletar = true;
        predios = new LinkedList<>();
        prediosTemp = new LinkedList<>();
        detallesTramite = new LinkedList<>();
        if (session != null && session.getTaskID() != null) {
            ht = new HistoricoTramites();
            setTaskId(session.getTaskID());
            ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
            if (ht == null) {
                System.out.println("No se hayo tramite " + this.getVariable(session.getTaskID(), "tramite").toString());
                this.continuar();
            }
            if(ht.getNumPredio() == null){
                System.out.println("No existe predio " +ht.getIdProceso());
                this.continuar();
            }
            predio = catastroService.getPredioNumPredio(ht.getNumPredio().longValue());
            observacionesGenerales = ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), null);
            List<Task> tasks = engine.getTasksUserProcessId(session.getNameUser(), ht.getIdProceso());
            if (!tasks.isEmpty()) {
                currentTask = tasks.get(0);
                if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
                    edicionGrafica = Boolean.TRUE;
                } else {
                    edicionGrafica = Boolean.FALSE;
                }
            }
            if (!edicionGrafica) {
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
                    this.jsInicialPredio(d.getPredio());
                    prediosTemp.add(d.getPredio());
                });
            }
        } else {
            this.continuar();
        }
    }

    /**
     *
     * @param p
     */
    public void editarPredio(CatPredio p) {

        if (p.getId() != null) {
            ss.instanciarParametros();
            Map<String, Object> param = new HashMap<>();
            param = new HashMap<>();
            param.put("codigo", predio.getClaveCat());
            param.put("activo", true);
            GeoProcesoDivision div = this.manager.findObjectByParameter(GeoProcesoDivision.class, param);
            param = new HashMap<>();
            param.put("codigoNuevo", p.getClaveCat());
            param.put("procesoDiv", div);
            GeoPrediosDivididos geoPredio = manager.findObjectByParameter(GeoPrediosDivididos.class, param);
            if (geoPredio != null) {
                ss.agregarParametro("idPrediosTx", geoPredio.getGid());
                ss.agregarParametro("idPredioTx", geoPredio.getGid());
                if (geoPredio.getPredio() != null) {
                    geoPredio.setPredio(p.getId());
                    manager.update(geoPredio);
                }
            }
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("edit", true);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("taskName", currentTask.getName());
            ss.agregarParametro("idTramite", this.ht.getIdTramite());
            ss.agregarParametro("formEdicion", currentTask.getFormKey());
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    /**
     *
     * @param p
     */
    public void revisarPredio(CatPredio p) {
        if (p.getId() != null) {
            params = new HashMap<>();
            params.put("codigo", predio.getClaveCat());
            params.put("activo", true);
            GeoProcesoDivision div = this.manager.findObjectByParameter(GeoProcesoDivision.class, params);
            ss.instanciarParametros();
            params = new HashMap<>();
            params.put("codigoNuevo", p.getClaveCat());
            params.put("procesoDiv", div);
            GeoPrediosDivididos geoPredio = this.manager.findObjectByParameter(GeoPrediosDivididos.class, params);
            if (geoPredio != null) {
                ss.agregarParametro("idPrediosTx", geoPredio.getGid());
            }
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("edit", false);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("taskName", currentTask.getName());
            ss.agregarParametro("idTramite", this.ht.getIdTramite());
            ss.agregarParametro("formRevision", this.getVariable(this.getTaskId(), "formRevision"));
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    /**
     *
     */
    public void completar() {
        clickCompl = true;
        JsfUtil.update("registroPHForm");
        if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
            try {
                detallesTramite = new LinkedList<>();
                ht.getHistoricoTramiteDetCollection().stream().filter((d) -> (d.getPredio() != null)).map((d) -> {
                    if (d.getEstado() != null) {
                        if (d.getEstado().equals(Boolean.FALSE)) {
                            renderCompletar = false;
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
                    detallesTramite.add(d);
                });
                if (detallesTramite.isEmpty()) {
                    System.out.println("Creacion de predios en Fraccionamiento... " + this.predio.getClaveCat());
                    try {
                        this.division = this.procesosService.getProcesoDivisionData(this.predio.getClaveCat(), this.predio.getTipoPredio());
                    } catch (Exception e) {
                        JsfUtil.addErrorMessage("Cracion de Fraccionamiento", e.getMessage());
                        return;
                    }
                    prediosTemp = procesos.dividirPredios(predio, division.getPredios(), false);
                    if (Utils.isNotEmpty(prediosTemp)) {
                        prediosTemp.stream().map((p) -> {
                            HistoricoTramiteDet detalle1 = new HistoricoTramiteDet();
                            detalle1.setPredio(p);
                            this.guardarHistoricoPredioTarea(predio, currentTask.getName());
                            detalle1.setNumTasa(BigInteger.valueOf(2l));
                            return detalle1;
                        }).map((detalle2) -> {
                            detalle2.setTramite(ht);
                            return detalle2;
                        }).forEachOrdered((detalle3) -> {
                            detallesTramite.add(detalle3);
                        });
                        ht.setHistoricoTramiteDetCollection(detallesTramite);
                        manager.update(ht);
                        manager.update(division);
                    } else {
                        return;
                    }
                } else {
                    System.out.println("Ingreso rechazo de tarea ediciongráfica... " + this.predio.getClaveCat());
                    int index = 0;
                    //Realiza la consulta en los nuevos Polígonos y hace las validaciones de Numeración.
                    //Ademas registra en la tabla GeoProcesoDivision y el detalle.
                    try {
                        this.division = this.procesosService.getProcesoDivisionData(this.predio.getClaveCat(), this.predio.getTipoPredio());
                    } catch (Exception e) {
                        JsfUtil.addErrorMessage("Cracion de Fraccionamiento", e.getMessage());
                        return;
                    }
                    for (HistoricoTramiteDet hdt : detallesTramite) {
                        if (hdt.getPredio() != null) {
                            if (index < this.division.getPredios().size()) {
                                GeoPrediosDivididos predioDiv = this.division.getPredios().get(index);
                                if (hdt.getNumTasa().compareTo(BigInteger.valueOf(2)) == 0) {
                                    PredioAllService obtenerDatosGrafico = this.procesosService.obtenerDatosGrafico(predioDiv.getGid());
                                    CatPredioS4 s4 = catastroService.getPredioS4ByPredio(hdt.getPredio());
                                    s4.setAreaGraficaLote(predioDiv.getArea());
                                    if (obtenerDatosGrafico != null) {
                                        s4.setFrente1(obtenerDatosGrafico.getFrente());
                                        calcularFondoRelativo(s4, hdt.getPredio());
                                    }
                                    manager.update(s4);

                                    if (hdt.getPredio().getTipoPredio().equalsIgnoreCase("R") || hdt.getPredio().getTipoPredio().contains("R")) {
                                        hdt.getPredio().setAreaSolar(predioDiv.getArea().divide(BigDecimal.valueOf(10000L)));
                                    } else {
                                        hdt.getPredio().setAreaSolar(predioDiv.getArea());
                                    }
                                    this.manager.persist(hdt.getPredio());
                                    if (predioDiv != null) {
                                        predioDiv.setCodigoNuevo(hdt.getPredio().getClaveCat());
                                        this.manager.persist(predioDiv);
                                    }
                                } else if (predioDiv.getCodigoNuevo() == null || predioDiv.getCodigoNuevo().length() > 20) {
                                    predioDiv.setCodigoNuevo(hdt.getPredio().getClaveCat());
                                    this.manager.persist(predioDiv);
                                }
                            }
                            this.guardarHistoricoPredioTarea(hdt.getPredio(), currentTask.getName());
                        }
                        index++;
//                        this.procesosService.verificarEjeValor(predio, hdt.getPredio());
                    }
                }

            } catch (Exception e) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info.", "No se ha realizado la divisiongráfica del predio. " + e.getMessage());
                LOG.log(Level.SEVERE, "Dialog Division Predios", e);
                return;
            }

        } else {
            // FIN EDITAR GRAFICO
            if (Utils.isNotEmpty(detallesTramite)) {
                for (HistoricoTramiteDet d : detallesTramite) {
                    this.guardarHistoricoPredioTarea(d.getPredio(), currentTask.getName());
                }
            }
        }
        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        this.completeTask(session.getTaskID(), paramt);
        JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
        this.continuar();

    }

    /**
     *
     */
    public void completarRevision() {
        try {
            Map<String, Object> pm = new HashMap<>();
            pm.put("numPredio", ht.getNumPredio());
            CatPredio predioraiz = catastroService.getPredioNumPredio(ht.getNumPredio().longValue());
            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            if (Utils.isEmpty(ht.getHistoricoTramiteDetCollection())) {
                //paramt.put("aprobado", 0);
            } else {
                if (finalizar) {
                    DivisionPrediosPost divPos = new DivisionPrediosPost(predioraiz.getClaveCat());
                    List<String> codigos = new LinkedList<>();
                    Map<String, BigInteger> codigosf = new HashMap<>();
                    for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                        codigos.add(d.getPredio().getClaveCat());
                        codigosf.put(d.getPredio().getClaveCat(), d.getPredio().getNumPredio());
                        this.guardarHistoricoPredioTareaRev(d.getPredio(), currentTask.getName());
                    }

                    divPos.setCodPrediosFinales(codigos);
                    divPos.setCodigos(codigosf);
                    divPos.setTipo(predioraiz.getTipoPredio());
                    ResultadoProceso result = procesosService.updatePredioNuevo(divPos);
                    if (result.getCodigoerror().equalsIgnoreCase("CRE002")) {
                        paramt.put("aprobado", 1);
                        ht.setEstado("Finalizado");
                        manager.persist(ht);
                        eventHistorico.fire(new HistoricoPredioPost(predioraiz));
                        actualizarEstadoPredio();
                        // Verificar Predios Modificados
                        ModelPrediosTarea eventoVerif = new ModelPrediosTarea();
                        eventoVerif.setCodigos(codigos);
                        eventoVerif.setTecnico(this.getVariable(this.getTaskId(), "dibujante").toString());
                        eventVerificarMz.fire(eventoVerif);
                    } else {
                        JsfUtil.addErrorMessage(result.getCodigoerror(), result.getMensajeerror());
                        return;
                    }
                } else {
                    paramt.put("aprobado", 0);
                    for (HistoricoTramiteDet det : ht.getHistoricoTramiteDetCollection()) {
                        eventValoracion.fire(new ValorarPredioPost(det.getPredio().getClaveCat(), det.getPredio().getPredialant(), 3, det.getPredio().getTipoPredio()));
                    }
                }
            }
            procesos.guardarObservaciones(ht.getIdTramite(), session.getNameUser(), observacion, currentTask.getName(), null);
            this.completeTask(session.getTaskID(), paramt);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "completarRevision", e);
        }
        JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");

        this.continuar();

    }

    /**
     *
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
            messages = " El proceso volvera a la edición ya que " + (cont == 1 ? "el predio con clave " : "los predios con claves ") + claves + (cont == 1 ? "no fue aprobado en la revisión. " : " no fueron aprobados en la revisón. ");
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
     *
     * @return
     */
    public List<FormatoReporte> getInformes() {
        return catastroService.getFormatosInformes(Boolean.FALSE);
    }

    /**
     *
     */
    public void createInforme() {
        detalle = this.createInforme(detalle, ht, predio, formato);
    }

    /**
     *
     */
    public void generarInforme() {
        if (Utils.isEmpty(prediosTemp)) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error!", "No se encontron predio para generar el reporte.");
            return;
        }
        this.generarInforme(prediosTemp, detalle, formato, ss);
    }

    //<editor-fold defaultstate="collapsed" desc="Getter and Setter">
    /**
     *
     * @return
     */
    public List<Observaciones> getObservacionesGenerales() {
        return observacionesGenerales;
    }

    /**
     *
     * @param observacionesGenerales
     */
    public void setObservacionesGenerales(List<Observaciones> observacionesGenerales) {
        this.observacionesGenerales = observacionesGenerales;
    }

    /**
     *
     * @return
     */
    public HistoricoTramites getHt() {
        return ht;
    }

    /**
     *
     * @param ht
     */
    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

    /**
     *
     * @return
     */
    public ServletSession getSs() {
        return ss;
    }

    /**
     *
     * @param ss
     */
    public void setSs(ServletSession ss) {
        this.ss = ss;
    }

    /**
     *
     * @return
     */
    public List<CatPredio> getPredios() {
        return predios;
    }

    /**
     *
     * @param predios
     */
    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    /**
     *
     * @return
     */
    public boolean isRenderCompletar() {
        return renderCompletar;
    }

    /**
     *
     * @param renderCompletar
     */
    public void setRenderCompletar(boolean renderCompletar) {
        this.renderCompletar = renderCompletar;
    }

    /**
     *
     * @return
     */
    public List<HistoricoTramiteDet> getDetallesTramite() {
        return detallesTramite;
    }

    /**
     *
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
            manager.persist(hd.getPredio());
        });
    }

    /**
     *
     * @return
     */
    public boolean isVolverEdicion() {
        return volverEdicion;
    }

    /**
     *
     * @param volverEdicion
     */
    public void setVolverEdicion(boolean volverEdicion) {
        this.volverEdicion = volverEdicion;
    }

    /**
     *
     * @return
     */
    public Boolean getEdicionGrafica() {
        return edicionGrafica;
    }

    /**
     *
     * @param edicionGrafica
     */
    public void setEdicionGrafica(Boolean edicionGrafica) {
        this.edicionGrafica = edicionGrafica;
    }

    /**
     *
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     *
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     *
     * @return
     */
    public Task getCurrentTask() {
        return currentTask;
    }

    /**
     *
     * @param currentTask
     */
    public void setCurrentTask(Task currentTask) {
        this.currentTask = currentTask;
    }

    /**
     *
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     *
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     *
     * @return
     */
    public FormatoReporte getFormato() {
        return formato;
    }

    /**
     *
     * @param formato
     */
    public void setFormato(FormatoReporte formato) {
        this.formato = formato;
    }

    /**
     *
     * @return
     */
    public String getDetalle() {
        return detalle;
    }

    /**
     *
     * @param detalle
     */
    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Boolean getClickCompl() {
        return clickCompl;
    }

    public void setClickCompl(Boolean clickCompl) {
        this.clickCompl = clickCompl;
    }
//</editor-fold>

    /**
     *
     */
    public void update() {

    }

}
