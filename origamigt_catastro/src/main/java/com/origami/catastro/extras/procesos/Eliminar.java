/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.enums.TipoProceso;
import com.origami.sgm.events.EliminacionPredioPost;
import com.origami.sgm.events.HistoricoPredioPost;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import com.origami.catastro.extras.geotx.EliminacionServ;
import com.origami.catastro.extras.geotx.GeoProcesosException;
import com.origami.catastro.extras.geotx.entity.GeoProcesoDivision;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.catastro.extras.services.ProcesoServices;
import com.origami.catastro.extras.util.ProcesoUtil;
import org.activiti.engine.task.Task;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador para el proceso de eliminacion de predio.
 *
 * @author dfcalderio
 */
@Named(value = "eliminarFlow")
@ViewScoped
public class Eliminar extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(Eliminar.class.getName());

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
    private EliminacionServ eliminacionServ;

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
    protected Event<EliminacionPredioPost> event;

    /**
     *
     */
    @Inject
    protected Event<HistoricoPredioPost> eventHistorico;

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

    @Inject
    private ProcesoServices procesoServices;

    private String observacion;

    private List<Observaciones> observaciones;

    private List<Observaciones> observacionesGenerales;

    /**
     *
     */
    protected FormatoReporte formato;

    /**
     *
     */
    protected String detalle;
    private List<PrediosTx> prediosGraf;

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
        observaciones = new LinkedList<>();
        observacionesGenerales = new LinkedList<>();
        boolean unificado = false;
        if (session != null && session.getTaskID() != null) {
            ht = new HistoricoTramites();
            setTaskId(session.getTaskID());
            ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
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
            for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                if (d.getPredio() != null) {
                    d.setObservaciones(ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), d.getPredio().getId()));
                    detallesTramite.add(d);
                    this.jsInicialPredio(d.getPredio());
                    if (d.getEstado().equals(Boolean.TRUE)) {
                        renderCompletar = true;
                    }
                }
            }
        } else {
            this.continuar();
        }
    }


    /**
     * @param p
     */
    public void verPoligino(CatPredio p) {
        this.predio = p;
        JsfUtil.executeJS("PF('dlgVerPoligono').show()");
        JsfUtil.update("frmGraf");
    }

    /**
     *
     */
    public void eliminarPoligino() {
        try {
            ResultadoProceso b = this.eliminacionServ.eliminarPoligonoGraf(this.predio, this.ht);
            if (b.getCodigoerror().equalsIgnoreCase("PRO-001")) {
                for (HistoricoTramiteDet d : detallesTramite) {
                    if (d.getPredio().equals(this.predio)) {
                        d.setNumPlanos(BigInteger.ZERO);
                        this.manager.update(d);
                    }
                }
                JsfUtil.addInformationMessage("Poligono", "Poligono fue eliminado correctamente.");
                JsfUtil.executeJS("PF('dlgVerPoligono').hide()");
            } else {
                JsfUtil.addErrorMessage("Poligono", "Ocurrio al eliminar poligono.");
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Poligono", "Ocurrio al eliminar poligono. " + e.getMessage());
            LOG.log(Level.SEVERE, "", e);
        }
    }

    /**
     * @param hd Detalle de tramite a eliminar
     */
    public void eliminar(HistoricoTramiteDet hd) {
        if (hd.getPredio() != null) {
            hd.getPredio().setEstado(EstadosPredio.INACTIVO);
            manager.update(hd.getPredio());
            hd.setNumTasa(BigInteger.valueOf(1));
            hd.setEstado(Boolean.TRUE);
            manager.update(hd);
            JsfUtil.addInformationMessage("Info", "Predio eliminado con exito");
            JsfUtil.update("registroPHForm");
        }
    }

    /**
     * @param p
     */
    public void revisarPredio(CatPredio p) {
        if (p.getId() != null) {
            ss.instanciarParametros();
            ss.agregarParametro("numPredio", p.getNumPredio());
            ss.agregarParametro("idPredio", p.getId());
            ss.agregarParametro("edit", false);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("idTramite", this.ht.getIdTramite());
            ss.agregarParametro("taskName", currentTask.getName());
            ss.agregarParametro("formRevision", this.getVariable(this.getTaskId(), "formRevision"));
            ss.agregarParametro("proceso", TipoProceso.FUSIONAR_PREDIOS);
            JsfUtil.redirectFaces("/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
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
                for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                    if (d.getPredio() != null) {
                        detallesTramite.add(d);
                        this.guardarHistoricoPredioTarea(d.getPredio(), currentTask.getName());
                        try {
                            eliminacionServ.checkPoligonoEliminado(d.getPredio().getClaveCat());
                        } catch (Exception e) {
                            com.origami.common.util.JsfUtil.addErrorMessage("Info", " Predio " + d.getPredio().getClaveCat() + " no ha sido eliminado en la capa grafica.");
                            return;
                        }
                    }
                }
            } catch (GeoProcesosException ex) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info", ex.getMessage());
                return;
            }

        }

        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        this.completeTask(session.getTaskID(), paramt);
        procesoServices.guardarObservaciones(ht.getIdTramite(), session.getNameUser(), observacion, currentTask.getName(), null);
        this.continuar();
    }

    /**
     *
     */
    public void completarRevision() {
        try {
            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            finalizar = true;
            for (HistoricoTramiteDet dt : detallesTramite) {
                if (dt.getNumTasa() == null) {
                    dt.setNumTasa(BigInteger.valueOf(1));
                }
                if (dt.getNumTasa().compareTo(new BigInteger("2")) == 0) {
                    finalizar = false;
                    break;
                }
            }
            System.out.println("Finalizar Tramite " + finalizar);
            if (finalizar) {
                paramt.put("aprobado", 1);
                ht.setEstado("Finalizado");
                codigos = new LinkedList<>();
                EliminacionPredioPost even = new EliminacionPredioPost();
                for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                    if (d.getPredio() != null) {
                        even.addPredio(d.getPredio().getId());
                        even.addCodigoPredio(d.getPredio().getClaveCat());
                        eventHistorico.fire(new HistoricoPredioPost(d.getPredio()));
                    }
                    this.guardarHistoricoPredioTareaRev(d.getPredio(), currentTask.getName());
                }
                manager.persist(ht);
                actualizarEstadoPredio();
                event.fire(even);
            } else {
                paramt.put("aprobado", 0);
                this.eliminacionServ.restaurarPoligonoGraf(prediosGraf);
                for (HistoricoTramiteDet d : ht.getHistoricoTramiteDetCollection()) {
                    if (d.getNumTasa() != null) {
                        if (d.getNumTasa().compareTo(new BigInteger("2")) == 0) {
                            if (d.getPredio() != null) {
                                d.getPredio().setEstado(EstadosPredio.ACTIVO);
                                manager.update(d.getPredio());
                            }
                        }
                    }
                }
            }
            procesoServices.guardarObservaciones(ht.getIdTramite(), session.getNameUser(), observacion, currentTask.getName(), null);
            this.completeTask(session.getTaskID(), paramt);
            JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
            this.continuar();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "completarRevision", e);
        }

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
                    if (prediosGraf == null) {
                        prediosGraf = new ArrayList<>();
                    }
                    PrediosTx px = new PrediosTx();
                    px.setCodigo(dt.getPredio().getClaveCat());
                    px.setObservaciones(ht.getId() + "-" + ht.getIdProceso());
                    prediosGraf.add(px);
                    if (cont == 0) {
                        claves += dt.getPredio().getClaveCat();
                    } else {
                        claves += ", " + dt.getPredio().getClaveCat();
                    }
                    volverEdicion = true;
                    if (!finalizar) {
                        finalizar = true;
                    }
                    dt.setNumPlanos(null);
                    manager.persist(dt);
                    cont++;
                }
            }
        }
        String messages;
        if (!volverEdicion) {
            messages = " El proceso se va a finalizar ya que todos los predios estan aprobados en la revisión. ";
        } else {
            messages = " El proceso volvera a la edición ya que " + (cont == 1 ? "el predio con clave " : "los predios con claves ") + claves + (cont == 1 ? " no fue aprobado en la revisión. " : " no fueron aprobados en la revisón. ");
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
                    propietario = get.getExtras().getNombresCompletos() + (get.getExtras().getOtros() != null ? " " + get.getExtras().getOtros() : "");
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
            hd.getPredio().setEstado(EstadosPredio.INACTIVO);
            return hd;
        }).forEachOrdered((hd) -> {
            manager.persist(hd.getPredio());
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
    public FormatoReporte getFormato() {
        return formato;
    }

    /**
     * @param formato
     */
    public void setFormato(FormatoReporte formato) {
        this.formato = formato;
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
//</editor-fold>

}