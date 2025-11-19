package com.origami.catastro.extras.procesos.ventanilla.managedbeans.subprocesos;

import com.origami.censocat.restful.JsonUtils;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.entities.view.SolicitudServicio;
import com.origami.sgm.enums.TipoProceso;
import com.origami.sgm.events.HistoricoPredioPost;
import com.origami.sgm.services.ejbs.SeqGenManEjb;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.geotx.CreacionServ;
import com.origami.catastro.extras.geotx.GeoProcesosException;
import com.origami.catastro.extras.geotx.GeoProcesosService;
import com.origami.catastro.extras.geotx.ModelPrediosTarea;
import com.origami.catastro.extras.geotx.model.ManzanaModel;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.catastro.extras.services.ProcesoServices;
import org.activiti.engine.task.Task;
import org.slf4j.LoggerFactory;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador para el proceso de crear predio.(Todos los predios que sean
 * creados a partir de una tarea estarán activos una vez se termine la misma, mientras
 * tanto se mantienen en estado 'P').
 *
 * @author mfgarciag
 */
@Named(value = "crearFlowSubproceso")
@ViewScoped
public class CrearSubprocesoMB extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(com.origami.catastro.extras.procesos.Crear.class.getName());
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(CrearSubprocesoMB.class);

    @Inject
    private ServletSession ss;
    @Inject
    private CatastroServices catastroService;
    @Inject
    private CreacionServ creacionServ;
    @Inject
    protected Event<HistoricoPredioPost> eventHistorico;
    @Inject
    protected ProcesoServices procesoServices;
    @Inject
    private GeoProcesosService geoProcesosService;
    @Inject
    protected Event<ModelPrediosTarea> eventVerificarMz;

    protected HistoricoTramites ht;
    protected CatPredio predio;
    protected boolean renderCompletar;
    protected boolean finalizar = false;
    protected List<CatPredio> predios;
    private Boolean edicionGrafica;
    private Task currentTask;
    private ManzanaModel manzanaModel;
    private JsonUtils jsonUtils;
    private short lastCode;
    private String observacion;
    List<Observaciones> observacionesGenerales;
    private PredioAllService poly;
    private SolicitudServicio solicitudServicio;

    @PostConstruct
    public void initView() {
        jsonUtils = new JsonUtils();
        observacionesGenerales = new LinkedList<>();
        renderCompletar = false;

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
                    if (solicitudServicio.getPredio() != null) {
                        predio = catastroServices.getPredioId(solicitudServicio.getPredio());
                        predios = new ArrayList<>();
                        predios.add(predio);
                    }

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
            manzanaModel = new ManzanaModel();
            manzanaModel.setCodProvincia(SisVars.PROVINCIA != null ? SisVars.PROVINCIA : 0);
            manzanaModel.setCodCanton(SisVars.CANTON != null ? SisVars.CANTON : 0);

            this.jsInicialPredio(predio);

            if (manzanaModel == null) {
                manzanaModel = new ManzanaModel();
            }

            if (!edicionGrafica) {
                poly = creacionServ.detectPoligono(ht.getId().toString());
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
            if (poly != null) {
                ss.agregarParametro("areaGrafica", poly.getArea());
                ss.agregarParametro("idPrediosTx", poly.getGid());
                ss.agregarParametro("Poligono", poly);
            }

            ss.agregarParametro("edit", true);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("idTramite", this.ht.getIdTramite());
            ss.agregarParametro("formEdicion", currentTask.getFormKey());
            ss.agregarParametro("taskName", currentTask.getName());
            ss.agregarParametro("proceso", TipoProceso.FUSIONAR_PREDIOS);
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    public void revisarPredio(CatPredio p) {
        if (p.getId() != null) {
            ss.instanciarParametros();
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            if (poly != null) {
                ss.agregarParametro("areaGrafica", poly.getArea());
                ss.agregarParametro("Poligono", poly);
            }
            ss.agregarParametro("edit", false);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("idTramite", this.ht.getIdTramite());
            ss.agregarParametro("formRevision", this.getVariable(this.getTaskId(), "formRevision"));
            ss.agregarParametro("taskName", currentTask.getName());
            ss.agregarParametro("proceso", TipoProceso.FUSIONAR_PREDIOS);
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }
    }

    /**
     * Completar tarea de edición gráfica y alfanumérica
     */
    public void completar() {
        if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
            boolean creado = false;

            if (solicitudServicio.getPredio() != null) {
                creado = true;
                this.guardarHistoricoPredioTarea(predio, currentTask.getName());
            }

            if (manzanaModel.getCodParroquia() == 0 || manzanaModel.getCodZona() == 0 ||
                manzanaModel.getCodSector() == 0 || manzanaModel.getCodManzana() == 0) {
                JsfUtil.addErrorMessage("Error", "Debe ingresar el código de la parroquia, zona, sector y manzana.");
                return;
            }

            if (!creado) {
                try {
//                    PredioAllService poly;
//                    try {
//                        poly = creacionServ.detectPoligono(ht.getId().toString());
//                    } catch (Exception e) {
//                        JsfUtil.addErrorMessage("No existe polígono creado", "Debe crear el polígono en la capa gráfica.");
//                        return;
//                    }
//                    if (poly == null) {
//                        JsfUtil.addErrorMessage("No existe polígono creado", "Debe crear el polígono en la capa gráfica.");
//                        return;
//                    }
//                    System.out.println("Tipo Predio " + poly.getTipo());
                    predio = new CatPredio();
                    predio.setProvincia(manzanaModel.getCodProvincia());
                    predio.setCanton(manzanaModel.getCodCanton());
                    predio.setParroquia(manzanaModel.getCodParroquia());
                    predio.setZona(manzanaModel.getCodZona());
                    predio.setSector(manzanaModel.getCodSector());
                    predio.setMz(manzanaModel.getCodManzana());
                    predio.setSolar(getLastCode());
                    try {
                        predio = registrarPredio(poly); // Guardar en BDD el predio
                    } catch (Exception e) {
                        return;
                    }
                } catch (GeoProcesosException ex) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Info", ex.getMessage());
                    return;
                }
            }
        }

        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        this.completeTask(session.getTaskID(), paramt);
        JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con éxito.");
        this.continuar();
    }

    public void completarRevision() {
        try {
            Map<String, Object> pm = new HashMap<>();
            pm.put("numPredio", ht.getNumPredio());
            CatPredio predioraiz = this.manager.findObjectByParameter(CatPredio.class, pm);

            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                if (d.getNumTasa().equals(BigInteger.valueOf(1))) {
                    finalizar = true;
                    break;
                } else {
                    finalizar = false;
                }
                predio = d.getPredio();
                this.guardarHistoricoPredioTareaRev(d.getPredio(), currentTask.getName());
            }
            if (finalizar) {
                poly.getPredio().setCodigo(predio.getClaveCat());
                poly.getPredio().setClaveAnte(predio.getPredialant());
                poly.getPredio().setNroPredio(predio.getNumPredio());
                ResultadoProceso result = creacionServ.updatePredioNuevo(poly.getPredio());
                if (result.getCodigoerror().equalsIgnoreCase("CRE002")) {
                    paramt.put("aprobado", 1);
                    ht.setEstado("Finalizado");
                    manager.persist(ht);
                    eventHistorico.fire(new HistoricoPredioPost(predioraiz));
                    actualizarEstadoPredio();
                    //Enviamos verificar la manzana que se afectó
                    ModelPrediosTarea eventoVerif = new ModelPrediosTarea();
                    eventoVerif.setCodigos(Arrays.asList(predio.getClaveCat()));
                    eventoVerif.setTecnico(this.getVariable(this.getTaskId(), "dibujante").toString());
                    eventVerificarMz.fire(eventoVerif);
                } else {
                    JsfUtil.addErrorMessage(result.getCodigoerror(), result.getMensajeerror());
                    return;
                }
            } else {
                paramt.put("aprobado", 0);
            }
            this.completeTask(session.getTaskID(), paramt);
            procesoServices.guardarObservaciones(ht.getIdTramite(), session.getNameUser(), observacion, currentTask.getName(), null);
            JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con éxito.");
            this.continuar();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "completarRevision", e);
        }

    }

    public CatPredio registrarPredio(PredioAllService poly) {
        if (estaDibujado()) {

            if (predio.getNombreEdificio() == null) {
                predio.setNombreEdificio("");
            }
            if (predio.getProvincia() > 0 && predio.getCanton() > 0 && predio.getParroquia() > 0
                    && predio.getZona() > 0 && predio.getSector() > 0 && predio.getMz() > 0
                    && predio.getSolar() > 0) {
                //predio.setUsuarioCreador();
                predio.setInstCreacion(new Date());
                predio.setEstado("P");
//                if (poly.getTipo() != null) {
//                    if (poly.getTipo().contains("URBANO") || poly.getTipo().equalsIgnoreCase("URBANO")
//                            || poly.getTipo().equalsIgnoreCase("URB")) {
//                        predio.setTipoPredio("U");
//                        predio.setAreaSolar(poly.getArea());
//                    } else {
//                        predio.setTipoPredio("R");
//                        predio.setAreaSolar(poly.getArea().divide(BigDecimal.valueOf(10000L)));
//                    }
//                } else {
//                    predio.setTipoPredio("U");
//                    predio.setAreaSolar(poly.getArea());
//                }
                predio.setLote(predio.getSolar());
                predio.setUsuarioCreador(new AclUser(this.session.getUserId()));
                predio.setMzdiv(Short.valueOf("0"));
                predio.setPropiedadHorizontal(false);

                predio = registrarPredio(predio);
//                if (predio.getTipoPredio().contains("U")) {
//                    this.geoProcesosService.verificarValoraManzana(predio.getClaveCat().subSequence(0, 13).toString(), null, poly);
//                    this.geoProcesosService.verificarEjeValorGidPredioTx(null, predio, poly.getGid().intValue(), poly);
//                } else {
//                    // VERIFICACIÓN DE CALIDAD DEL SUELO RURAL
//                    // REGISTRA LAS CALIDADES DE SUELO ENCONTRADAS EN EL PREDIO
//                    if (geoProcesosService.getActivarCalidadSueloRural()) {
//                        try {
//                            this.geoProcesosService.verificarClasificacionsuelo(predio, poly.getGid().intValue(), predio.getCatPredioClasificRuralCollection());
//                        } catch (GeoProcesosException gpe) {
//                            com.origami.common.util.JsfUtil.addErrorMessage("Error.", gpe.getMessage());
//                            return null;
//                        }
//                    }
//                }

                CatPredioS4 s4 = new CatPredioS4();
//                s4.setAreaGraficaLote(poly.getArea());
//                s4.setAreaCalculada(poly.getArea());
//                s4.setFrente1(poly.getFrente());
                calcularFondoRelativo(s4, predio);
                s4.setPredio(predio);
                manager.persist(s4);

                CatPredioS6 s6 = new CatPredioS6();
//                s6.setAreaSolar(poly.getArea());
                s6.setPredio(predio);
                manager.persist(s6);

                solicitudServicio.setPredio(predio.getId());
            } else {
                JsfUtil.addInformationMessage("Información", "Los datos marcados con (*) son obligatorios.");
            }
        } else {
            JsfUtil.addInformationMessage("No dibujado!", "El predio no se encuentra dibujado.");
        }
        return predio;
    }

    public CatPredio registrarPredio(CatPredio px) {
        CatPredio pred = null;
        try {
            if (px != null) {
                try {
                    px.setClaveCat(claveCatastral(px));
                    px.setNumPredio(generarNumPredio());
                } catch (Exception e) {
                }
                pred = (CatPredio) manager.persist(px);
            }
        } catch (Exception e) {

        }
        return pred;
    }

    public String claveCatastral(CatPredio px) {
        String clave = String.format(SisVars.formatoClaveAct,
                px.getProvincia(), px.getCanton(), px.getParroquia(), px.getZona(), px.getSector(),
                px.getMz(), px.getSolar(), px.getBloque(), px.getPiso(), px.getUnidad());

        return clave;
    }

    public BigInteger generarNumPredio() {
        try {

            Object sequence = manager.find(Querys.getMaxCatPredio);
            BigInteger l;
            if (sequence == null) {
                return new BigInteger("1");
            } else {
                l = (BigInteger) sequence;
                l = l.add(new BigInteger("1"));
                return l;
            }

        } catch (Exception e) {
            Logger.getLogger(SeqGenManEjb.class.getName()).log(Level.SEVERE, null, e);
        }
        return null;
    }

    public boolean estaDibujado() {
        return true;
    }

    public String mensajeConfirmarRevision() {
        if (finalizar) {
            return "El proceso de creación finalizará porque el predio ha sido aprobado en la revisión.";
        } else {
            return "El proceso regresará a la etapa de edición porque el predio no fue aprobado en la revisión.";
        }
    }

    public String getMensajeGrafico() {
        String mensaje = "El código asignado al nuevo LOTE es: " + getLastCode();
        if (predio != null) {
            mensaje = "El predio ya ha sido creado en la base alfanumérica.";
        }

        return mensaje;
    }

    private void actualizarEstadoPredio() {
        predio.setEstado(EstadosPredio.ACTIVO);
        manager.persist(predio);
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

    public ManzanaModel getManzanaModel() {
        return manzanaModel;
    }

    public void setManzanaModel(ManzanaModel manzanaModel) {
        this.manzanaModel = manzanaModel;
    }

    public short getLastCode() {
        String[] param = {"parroquia", "zona", "sector", "mz"};
        Object[] values = {manzanaModel.getCodParroquia(), manzanaModel.getCodZona(), manzanaModel.getCodSector(), manzanaModel.getCodManzana()};
        Short max = (Short) manager.find(Querys.getMaxCodeByManzana, param, values);
        lastCode = max != null ? ++max : (short) 1;
        return lastCode;
    }

    public void setLastCode(short lastCode) {
        this.lastCode = lastCode;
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

    public List<CatPredio> getPredios() {
        return predios;
    }

    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    //</editor-fold>

}

