/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.entities.CatParroquia;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioPropietario;
import com.origami.sgm.entities.FormatoReporte;
import com.origami.sgm.entities.HistoricoTramiteDet;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.enums.TipoProceso;
import com.origami.sgm.events.HistoricoPredioPost;
import com.origami.sgm.events.IntegracionParcelariaPost;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import com.origami.catastro.extras.geotx.GeoProcesosException;
import com.origami.catastro.extras.geotx.GeoProcesosService;
import com.origami.catastro.extras.geotx.IntegracionParcelariaServ;
import com.origami.catastro.extras.geotx.ModelPrediosTarea;
import com.origami.catastro.extras.geotx.entity.GeoProcesoDivision;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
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
 * Controlador para el proceso de integracion parcelria, este proceso mantiene
 * una de las clave y la otra la pasa a histirco.
 *
 * @author dfcalderio
 */
@Named(value = "integracionParcelariaFlow")
@ViewScoped
public class IntegracionParcelaria extends BpmManageBeanBaseRoot implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    private static final Logger LOG = Logger.getLogger(IntegracionParcelaria.class.getName());

    @Inject
    private ServletSession ss;

    @Inject
    private CatastroServices catastroService;

    /**
     *
     */
    @Inject
    protected FusionDivisionServices divisionServices;

    @Inject
    private IntegracionParcelariaServ serv;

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
    protected Event<IntegracionParcelariaPost> event;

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

    @Inject
    private GeoProcesosService procesosService;

    @Inject
    private ServiceDataBaseIb serviceDataBaseIb;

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

    /**
     *
     */
    protected FormatoReporte formato;

    /**
     *
     */
    protected String detalle;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        renderCompletar = false;
        codigos = new LinkedList<>();
        predios = new LinkedList<>();
        prediosTemp = new LinkedList<>();
        detallesTramite = new LinkedList<>();
        if (session != null && session.getTaskID() != null) {
            ht = new HistoricoTramites();
            setTaskId(session.getTaskID());
            ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
            predio = catastroService.getPredioNumPredio(ht.getNumPredio().longValue());
            List<Task> tasks = engine.getTasksUserProcessId(session.getNameUser(), ht.getIdProceso());
            if (!tasks.isEmpty()) {
                currentTask = tasks.get(0);
                System.out.println("Current tas form: " + currentTask.getFormKey());
                if (currentTask.getTaskDefinitionKey().equals("editGrafica")) {
                    edicionGrafica = Boolean.TRUE;
                } else {
                    edicionGrafica = Boolean.FALSE;
                }
            }
            int cont = 0;
            for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                detallesTramite.add(d);
                if (d.getEstado().equals(Boolean.TRUE)) {
                    cont++;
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

    /**
     *
     * @param p
     */
    public void editarPredio(CatPredio p) {

        if (p.getId() != null) {
            ss.instanciarParametros();
            PredioAllService poly = this.serviceDataBaseIb.getDatosGraficosPredio(p, null);
            if (poly != null) {
                ss.agregarParametro("idPrediosTx", poly.getGid());
                ss.agregarParametro("Poligno", poly);
            }
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("edit", true);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("taskName", currentTask.getName());
            ss.agregarParametro("idTramite", this.ht.getIdTramite());
            ss.agregarParametro("formEdicion", currentTask.getFormKey());
            ss.agregarParametro("proceso", TipoProceso.FUSIONAR_PREDIOS);
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    /**
     *
     * @param p
     */
    public void revisarPredio(CatPredio p) {

        if (p.getId() != null) {
            ss.instanciarParametros();
            PredioAllService poly = this.serviceDataBaseIb.getDatosGraficosPredio(p, null);
            if (poly != null) {
                ss.agregarParametro("idPrediosTx", poly.getGid());
                ss.agregarParametro("Poligno", poly);
            }
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("edit", false);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("idTramite", this.ht.getIdTramite());
            ss.agregarParametro("taskName", currentTask.getName());
            ss.agregarParametro("formRevision", this.getVariable(this.getTaskId(), "formRevision"));
            ss.agregarParametro("proceso", TipoProceso.FUSIONAR_PREDIOS);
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
                codigos = new LinkedList<>();
                for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                    detallesTramite.add(d);
                    codigos.add(d.getPredio().getClaveCat());
                }
                List<PrediosTx> result = serv.detectPoligonos(codigos);
                detallesTramite.forEach((d) -> {
                    result.stream().filter((p) -> (d.getPredio().getClaveCat().equals(p.getCodigo()))).map((p) -> {
                        d.getPredio().getCatPredioS4().setAreaGraficaLote(p.getArea());
                        if (d.getPredio().getTipoPredio().equalsIgnoreCase("U")
                                || d.getPredio().getTipoPredio().contains("U")) {
                            d.getPredio().setAreaSolar(p.getArea());
                            System.out.println("Arreglar");
                            try {
                                this.procesosService.verificarEjeValorGidPredioTx(null, predio, p.getGid().intValue(), null);
                            } catch (GeoProcesosException gpe) {
                                com.origami.common.util.JsfUtil.addErrorMessage("Error.", gpe.getMessage());
                                return null;
                            }
                        } else {
                            d.getPredio().setAreaSolar(p.getArea().divide(BigDecimal.valueOf(10000.00)));
                            try {
                                this.procesosService.verificarClasificacionsuelo(d.getPredio(), p.getGid().intValue(), d.getPredio().getCatPredioClasificRuralCollection());
                            } catch (GeoProcesosException gpe) {
                                com.origami.common.util.JsfUtil.addErrorMessage("Error.", gpe.getMessage());
                                return null;
                            }
                        }

                        return p;
                    }).forEachOrdered((_item) -> {
                        manager.update(d.getPredio().getCatPredioS4());
                        manager.update(d.getPredio());
                        this.guardarHistoricoPredioTareaRev(d.getPredio(), currentTask.getName());

                    });
                });

            } catch (GeoProcesosException ex) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info", ex.getMessage());
                return;
            }

        } else {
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
            CatPredio predioraiz = this.manager.findObjectByParameter(CatPredio.class, pm);

            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                if (d.getEstado().equals(Boolean.TRUE)) {
                    if (d.getNumTasa().equals(BigInteger.valueOf(1))) {
                        finalizar = true;
                        break;
                    } else {
                        finalizar = false;
                    }
                }
            }
            if (finalizar) {
                paramt.put("aprobado", 1);
                ht.setEstado("Finalizado");
                codigos = new LinkedList<>();
                String nuevaClave = null;
                for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                    if (d.getPredio().getNumPredio().longValue() == ht.getNumPredio().longValue()) {
                        codigos.add(d.getPredio().getClaveCat());
                    }
                    this.guardarHistoricoPredioTareaRev(d.getPredio(), currentTask.getName());
                }
                manager.persist(ht);
                eventHistorico.fire(new HistoricoPredioPost(predioraiz));
                actualizarEstadoPredio();

                IntegracionParcelariaPost even = new IntegracionParcelariaPost();
                even.setCodigos(codigos);
                event.fire(even);

                // Verificar Predios Modificados
                ModelPrediosTarea eventoVerif = new ModelPrediosTarea();
                eventoVerif.setCodigos(codigos);
                eventoVerif.setTecnico(this.getVariable(this.getTaskId(), "dibujante").toString());
                eventVerificarMz.fire(eventoVerif);
            } else {
                paramt.put("aprobado", 0);
            }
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
        try {
            Map<String, Object> pm = new HashMap<>();
            pm.put("codigo", this.ht.getTipoTramite().getDescripcionTramite().trim().toUpperCase());
            if (formato == null) {
                formato = this.manager.findObjectByParameter(FormatoReporte.class, pm);
            }
            if (formato != null) {
                String tramiteQuipux = this.ht.getCarpetaRep();
                String propietario = "";
                String cedula = "";
                String claveCat = "";
                String ubicacion = "";
                String parroquia = "";
                String canton = "";
                CatPredio predio = null;
                if (Utils.isNotEmpty(this.detallesTramite)) {
                    if (this.detallesTramite.get(0).getPredio() != null) {
                        predio = this.detallesTramite.get(0).getPredio();
                    }
                }
                if (predio != null) {
                    claveCat = predio.getClaveCat();
                    ubicacion = Utils.isEmpty(predio.getCalle()) + " y " + Utils.isEmpty(predio.getCalleS());
                    CatParroquia cpq = catastroService.getCatParroquia(predio.getParroquia());
                    canton = cpq.getIdCanton().getNombre();
                    parroquia = cpq == null ? "" : cpq.getDescripcion();
                    ubicacion.concat(", ").concat(parroquia);
                    CatPredioPropietario get = Utils.get(predio.getCatPredioPropietarioCollection(), 0);
                    if(get.getExtras() != null) {
                        propietario = get.getExtras().getNombresCompletos()
                                + (get.getExtras().getOtros() != null ? " " + get.getExtras().getOtros() : "");
                    }
                    cedula = get.getCiuCedRuc();
                }
                detalle = formato.getFormato();
                if (detalle.contains(":predioPropietario")) {
                    detalle = detalle.replace(":predioPropietario", propietario);
                }
                if (detalle.contains(":propietarioPredio")) {
                    detalle = detalle.replace(":propietarioPredio", propietario);
                }
                if (detalle.contains(":numTramite")) {
                    detalle = detalle.replace(":numTramite", tramiteQuipux);
                }
                if (detalle.contains(":solicitante")) {
                    detalle = detalle.replace(":solicitante", propietario);
                }
                if (detalle.contains(":cedula")) {
                    detalle = detalle.replace(":cedula", cedula);
                }
                if (detalle.contains(":claveCat")) {
                    detalle = detalle.replace(":claveCat", claveCat);
                }
                if (detalle.contains(":bienio1")) {
                    detalle = detalle.replace(":bienio1", "");
                }
                if (detalle.contains(":bienio2")) {
                    detalle = detalle.replace(":bienio2", "");
                }
                if (detalle.contains(":anioValorizacion")) {
                    detalle = detalle.replace(":anioValorizacion", "");
                }
                if (detalle.contains(":ubicacion")) {
                    detalle = detalle.replace(":ubicacion", ubicacion);
                }
                if (detalle.contains(":canton")) {
                    detalle = detalle.replace(":canton", canton);
                }
            } else {
                com.origami.common.util.JsfUtil.addErrorMessage("Error!", "No se encontro el formato para generar el reporte.");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "completarRevision", e);
        }
    }

    /**
     *
     */
    public void generarInforme() {
        // Inicio de parametros de informe
        System.out.println("Empezando a generar reporte en Word. (generarInforme())");
        try {
            byte[] bytes = detalle.getBytes();
            detalle = new String(bytes, "UTF-8");
            System.out.println("Detalle >> " + detalle);
            ss.instanciarParametros();
            ss.setTieneDatasource(false);
            ss.setNombreSubCarpeta("catastro/informesProcesos");
            ss.setNombreReporte(formato.getReporte());
            ss.agregarParametro("DETALLE", detalle);
            ss.agregarParametro("TITULO", "");
            ss.agregarParametro("NOMBRE_CERTIFICADO", formato.getCodigo());
            List<CatPredio> dataSource = new ArrayList<>();
            dataSource.add(predio);
            ss.setDataSource(dataSource);
            // Fin de parametro de informe
            JsfUtil.redirectNewTab(SisVars.urlbase + "DocumentoWord"); // Generador de Reporte

        } catch (UnsupportedEncodingException e) {
            LOG.log(Level.SEVERE, "generarInforme", e);
        }
    }

    //<editor-fold defaultstate="collapsed" desc="Getter and Setter">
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
            if (hd.getPredio().getNumPredio().longValue() == ht.getNumPredio().longValue()) {
                hd.getPredio().setEstado(EstadosPredio.ACTIVO);
            } else {
                hd.getPredio().setEstado(EstadosPredio.ACTIVO);
            }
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
//</editor-fold>

}
