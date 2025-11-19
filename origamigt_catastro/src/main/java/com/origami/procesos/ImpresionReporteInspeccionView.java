/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.procesos;

import com.origami.app.config.SisVars;
import com.origami.censocat.restful.JsonUtils;
import com.origami.censocat.service.ordenes.OrdenService;
import com.origami.common.lazy.LazyModel;
import com.origami.common.models.ReporteInspeccion;
import com.origami.common.service.interfaces.BpmBaseEngine;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.OpcionBusqueda;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.ordentrabajo.OrdenTrabajo;
import com.origami.sgm.entities.view.Tramites;
import com.origami.sgm.geo.GeodataService;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.tramite.service.HistoricoTramiteService;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.task.Task;
import org.primefaces.barcelona.domain.Document;
import org.primefaces.model.StreamedContent;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Anyelo
 */
@Named
@ViewScoped
public class ImpresionReporteInspeccionView implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(ImpresionReporteInspeccionView.class.getName());

    @Inject
    private HistoricoTramiteService tramiteService;
    @Inject
    private UserSession us;
    @Inject
    private ServletSession ss;
    @Inject
    private OrdenService OrdenService;
    @Inject
    private CatastroServices catastroServices;
    @Inject
    protected GeodataService geodataService;
    @jakarta.inject.Inject
    protected Entitymanager manager;
    @Inject
    protected OmegaUploader omegaUploader;
    @Inject
    protected BpmBaseEngine bpmBaseEngine;

    /**
     *
     */
    protected LazyModel<HistoricoTramiteDet> lazy;
    private List<HistoricTaskInstance> tasks;
    private Tramites instTramite;
    private StreamedContent imageProcessInstance;
    private Task tarea;
    private List<Task> tareas;
    private List<Integer> listaPeriodo;
    private AclUser usuario;
    private OpcionBusqueda opcionBusqueda;

    /**
     *
     */
    @PostConstruct
    protected void iniView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                usuario = (AclUser) manager.find(Querys.getAclUserByUser, new String[]{"user"}, new Object[]{us.getNameUser()});
                opcionBusqueda = new OpcionBusqueda();
                listaPeriodo = tramiteService.getAniosTramites();
                if (!JsfUtil.isAjaxRequest()) {
                    actualizarTabla();
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void actualizarTabla() {
        lazy = new LazyModel<>(HistoricoTramiteDet.class);
        lazy.setDistinct(false);
//        lazy.addFilter("tramite.estado", "Finalizado");
        lazy.getSorteds().put("tramite.id", "DESC");
    }

    /**
     * @param tramite
     */
    public void viewProcess(HistoricoTramiteDet tramite) {
        /*tasks = baseEngine.getTaskByProcessInstanceId(tramite.getProcInstId());
        this.instTramite = tramite;
        this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
        if (this.instTramite.getTramite() != null) {
            this.instTramite.getTramite().setNombreBeneficiario(tramiteService.findReferencia(tramite.getTramite()));
        }
        InputStream diagram = baseEngine.getProcessInstanceDiagram(tramite.getProcInstId());
        if (diagram != null) {
            imageProcessInstance = DefaultStreamedContent.builder().stream(() -> baseEngine.getProcessInstanceDiagram(tramite.getProcInstId()))
                    .name(tramite.getNumTramite() + "").contentType("image/png").build();
        } else {
            imageProcessInstance = new DefaultStreamedContent();
        }*/
        JsfUtil.executeJS("PF('dlgTramite').show()");
        JsfUtil.update("frmDetalleTarea");
    }

    public void generarInformeTecnico(HistoricoTramiteDet tramiteDet) {
        com.origami.sgm.entities.historic.Predio predioHistorico = this.catastroServices.buscarHistoricoTarea(tramiteDet);
        if (predioHistorico == null) {
            JsfUtil.addErrorMessage("", "No existe historico inicial.");
            return;
        }
        List<ReporteInspeccion> edificaciones = new LinkedList<>();
        if (!"Finalizado".equalsIgnoreCase(tramiteDet.getTramite().getEstado())
                || !"Eliminado".equalsIgnoreCase(tramiteDet.getTramite().getEstado())) {
            String jsPredioAct = generarJson(tramiteDet.getPredio());
            predioHistorico.setFichaAct(jsPredioAct);
            this.manager.update(predioHistorico);
        }
        if (tramiteDet.getDescripcion() == null) {
            Integer anio = Utils.getAnio(new Date());
            Long secuencia = catastroServices.getSecuencia(anio, "INSPECCION_SEQ", tramiteDet.getTramite().getTipoTramite());
            tramiteDet.setDescripcion("INSP-" + anio + "-" + Utils.completarCadenaConCeros(secuencia.toString(), 5));
            this.catastroServices.updateHistoricoTramiteDet(tramiteDet);
        }
        CatPredio predioAnterior = predioHistorico.getCatPredioAnt();
        CatPredio predioActual = predioHistorico.getCatPredio();
        predioActual.setCatParroquia(tramiteDet.getPredio().getCatParroquia());
        predioActual.setPropietarios(tramiteDet.getPredio().getNombrePropietarios());
        predioAnterior.setCatParroquia(tramiteDet.getPredio().getCatParroquia());
        
        OrdenTrabajo order = this.OrdenService.buscarOrder(tramiteDet.getTramite().getCarpetaRep(), predioActual.getId());
        ss.instanciarParametros();

        ss.setDataSource(Arrays.asList(order));

        ss.setNombreReporte("reporteOrdenTrabajoInformeTecnico");
        ss.setNombreSubCarpeta("/catastro/");
        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.logoReportes));
        ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
        ss.agregarParametro("LOGO_FOOTER", SisVars.getLogoFooter());
        ss.agregarParametro("nroFormulario", tramiteDet.getDescripcion());
        ss.agregarParametro("nroTramite", tramiteDet.getTramite().getCarpetaRep());
        ss.agregarParametro("USUARIO", us.getName_user());
        ss.agregarParametro("predioActual", predioActual);
        ss.agregarParametro("predioAnterior", predioAnterior);

        Object dibujante = bpmBaseEngine.getVariableByProcessInstance(tramiteDet.getTramite().getIdProceso(), "dibujante");
        AclUser respEdicion = (AclUser) manager.find(Querys.getAclUserByUser, new String[]{"user"}, new Object[]{dibujante});
        ss.agregarParametro("RESPONSABLE", respEdicion);
        Object revisor = bpmBaseEngine.getVariableByProcessInstance(tramiteDet.getTramite().getIdProceso(), "revisor");
        AclUser respRev = (AclUser) manager.find(Querys.getAclUserByUser, new String[]{"user"}, new Object[]{revisor});
        ss.agregarParametro("REVISOR", respRev);

        if (Utils.isNotEmpty(tramiteDet.getTramite().getObservacionesCollection())) {
            for (Observaciones obs : tramiteDet.getTramite().getObservacionesCollection()) {

                if (obs.getTarea().startsWith("Editar")) {
                    ss.agregarParametro("FECHA_ACTUAL", obs.getFecCre());
                }

                if (obs.getTarea().startsWith("Revisar")) {
                    ss.agregarParametro("FECHA_REVISION", obs.getFecCre());
                }
            }
        } else {
            ss.agregarParametro("FECHA_ACTUAL", new Date());
            ss.agregarParametro("FECHA_REVISION", new Date());
        }
        HashMap<String, String> imagenes = new HashMap<>();
        String url = geodataService.getUrlPredioImage(predioActual.getClaveCat(), predioActual.getPropiedadHorizontal());
        imagenes.put(predioActual.getClaveCat(), url.concat("/distancia/100"));
        ss.agregarParametro("HASH_IMAGEN", imagenes);
        List<FotoPredio> fotos = manager.findAll(Querys.getFotosIdPredio, new String[]{"predio"}, new Object[]{predioActual.getId()});
        int numFotos = 1;

        if (Utils.isNotEmpty(fotos)) {
            fotos = fotos.subList(0, (fotos.size() < 4 ? fotos.size() : 4));
            for (FotoPredio foto : fotos) {
                switch (numFotos) {
                    case 1:
                        ss.agregarParametro("FachadaFrontal", omegaUploader.streamFile(foto.getFileOid()));
                        break;
                    case 2:
                        ss.agregarParametro("FachadaIzquierda", omegaUploader.streamFile(foto.getFileOid()));
                        break;
                    case 3:
                        ss.agregarParametro("FachadaDerecha", omegaUploader.streamFile(foto.getFileOid()));
                        break;
                    case 4:
                        ss.agregarParametro("FachadaPosterior", omegaUploader.streamFile(foto.getFileOid()));
                        break;
                }
                numFotos++;
            }
        }
        if (Utils.isNotEmpty(predioAnterior.getCatPredioEdificacionCollection())
                || Utils.isNotEmpty(predioActual.getCatPredioEdificacionCollection())) {
            if (Utils.isEmpty(predioAnterior.getCatPredioEdificacionCollection())) {
                predioAnterior.setCatPredioEdificacionCollection(new ArrayList<>());
            }
            if (Utils.isEmpty(predioActual.getCatPredioEdificacionCollection())) {
                predioActual.setCatPredioEdificacionCollection(new ArrayList<>());
            }
            int sizeAnt = predioAnterior.getCatPredioEdificacionCollection().size();
            int sizeAct = predioActual.getCatPredioEdificacionCollection().size();
            boolean isAct = true;
            List<CatPredioEdificacion> catPredioEdificacionCollection = (List<CatPredioEdificacion>) predioActual.getCatPredioEdificacionCollection();
            if (sizeAnt > sizeAct) {
                isAct = false;
                catPredioEdificacionCollection = (List<CatPredioEdificacion>) predioAnterior.getCatPredioEdificacionCollection();
            }
            catPredioEdificacionCollection.sort((CatPredioEdificacion o1, CatPredioEdificacion o2) -> {
                return o1.getNoEdificacion().compareTo(o2.getNoEdificacion());
            });
            for (CatPredioEdificacion e : catPredioEdificacionCollection) {
                CatPredioEdificacion ec = null;
                ReporteInspeccion ed = new ReporteInspeccion();
                System.out.println("Busqueda por isAct " + isAct);
                if (isAct) {
                    ec = buscarEdf(e.getNoEdificacion(), predioAnterior.getCatPredioEdificacionCollection());
                    ed.setNoEdifi(new Document("NÚMERO DE BLOQUE", (ec.getNoEdificacion() == null ? "No tiene" : ec.getNoEdificacion() + ""), (e.getNoEdificacion() == null ? "No tiene" : e.getNoEdificacion() + "")));
                    ed.setAreaEdif(new Document("ÁREA DEL BLOQUE", (ec.getAreaBloque() == null ? "No tiene" : ec.getAreaBloque() + ""), (e.getAreaBloque() == null ? "No tiene" : e.getAreaBloque() + "")));
                    ed.setNoPisos(new Document("NRO. PISOS", (ec.getNumPisos() == null ? "No tiene" : ec.getNumPisos() + ""), (e.getNumPisos() == null ? "No tiene" : e.getNumPisos() + "")));
                    ed.setEstCons(new Document("ESTADO DE CONSERVACIÓN", (ec.getEstadoConservacion() == null ? "No tiene" : ec.getEstadoConservacion().getValor()), (e.getEstadoConservacion() == null ? "No tiene" : e.getEstadoConservacion().getValor())));
                    ed.setEdadCon(new Document("EDAD DE CONSERVACIÓN", (ec.getEdadConstruccion() == null ? "No tiene" : ec.getEdadConstruccion() + ""), (e.getEdadConstruccion() == null ? "No tiene" : e.getEdadConstruccion() + "")));
                    ed.setValEdif(new Document("VALOR BLOQUE", (ec.getExtras().getAvaluo() == null ? "No tiene" : ec.getExtras().getAvaluo() + ""), (e.getExtras().getAvaluo() == null ? "No tiene" : e.getExtras().getAvaluo() + "")));
                    ed.setProps(new LinkedList<>());
                    if (Utils.isNotEmpty(e.getCatPredioEdificacionPropCollection())) {
                        ArrayList<CatPredioEdificacionProp> list = new ArrayList<>(e.getCatPredioEdificacionPropCollection());
                        for (CatPredioEdificacionProp ep : list) {
                            if (Boolean.TRUE.equals(ep.getEstado())) {
                                ///System.out.println(ep.getId() + " Categoria: " + (ep.getProp().getCategoria().getNombre()) + " Propiedad " + (ep.getProp() != null? "" : ep.getProp().getNombre()));
                                CatPredioEdificacionProp epa = buscarEdfProp(ep.getProp().getCategoria().getId(), ep.getProp().getId(), ec.getCatPredioEdificacionPropCollection());
                                ed.getProps().add(new Document(ep.getProp().getCategoria().getNombre(), (epa.getProp() != null? epa.getProp().getNombre() : "No tiene"), ep.getProp().getNombre()));
                            }
                        }
                    }
                } else {
                    ec = buscarEdf(e.getNoEdificacion(), predioActual.getCatPredioEdificacionCollection());
                    ed.setNoEdifi(new Document("NÚMERO DE BLOQUE", (e.getNoEdificacion() == null ? "No tiene" : e.getNoEdificacion() + ""), (ec.getNoEdificacion() == null ? "No tiene" : ec.getNoEdificacion() + "")));
                    ed.setAreaEdif(new Document("ÁREA DEL BLOQUE", (e.getAreaBloque() == null ? "No tiene" : e.getAreaBloque() + ""), (ec.getAreaBloque() == null ? "No tiene" : ec.getAreaBloque() + "")));
                    ed.setNoPisos(new Document("NRO. PISOS", (e.getNumPisos() == null ? "No tiene" : e.getNumPisos() + ""), (ec.getNumPisos() == null ? "No tiene" : ec.getNumPisos() + "")));
                    ed.setEstCons(new Document("ESTADO DE CONSERVACIÓN", (e.getEstadoConservacion() == null ? "No tiene" : e.getEstadoConservacion().getValor()), (ec.getEstadoConservacion() == null ? "No tiene" : ec.getEstadoConservacion().getValor())));
                    ed.setEdadCon(new Document("EDAD DE CONSERVACIÓN", (e.getEdadConstruccion() == null ? "No tiene" : e.getEdadConstruccion() + ""), (ec.getEdadConstruccion() == null ? "No tiene" : ec.getEdadConstruccion() + "")));
                    ed.setValEdif(new Document("VALOR BLOQUE", (e.getExtras().getAvaluo() == null ? "No tiene" : e.getExtras().getAvaluo() + ""), (ec.getExtras().getAvaluo() == null ? "No tiene" : ec.getExtras().getAvaluo() + "")));
                    ed.setProps(new LinkedList<>());
                    if (Utils.isNotEmpty(e.getCatPredioEdificacionPropCollection())) {
                        for (CatPredioEdificacionProp ep : new ArrayList<>(e.getCatPredioEdificacionPropCollection())) {
                            if (Boolean.TRUE.equals(ep.getEstado())) {
                                CatPredioEdificacionProp epa = buscarEdfProp(ep.getProp().getCategoria().getId(), ep.getProp().getId(), ec.getCatPredioEdificacionPropCollection());
                                if(ep.getProp() != null) {
                                    String nombreCat = "No tiene";
                                    if (ep.getProp().getCategoria() != null){
                                        nombreCat = ep.getProp().getCategoria().getNombre();
                                    } else {
                                        System.out.println("Sin categoria " + ep);
                                    }
                                    ed.getProps().add(new Document(nombreCat, ep.getProp().getNombre(), (epa.getProp() != null? epa.getProp().getNombre() : "No tiene")));
                                }
                            }
                        }
                    }
                }
                edificaciones.add(ed);
            }
        }
        ss.agregarParametro("edificaciones", edificaciones);
        JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
    }

    private CatPredioEdificacion buscarEdf(Short noEdificacion, Collection<CatPredioEdificacion> catPredioEdificacionCollection) {
        if (Utils.isEmpty(catPredioEdificacionCollection)) {
            return new CatPredioEdificacion();
        }
        for (CatPredioEdificacion e : catPredioEdificacionCollection) {
            if (e.getNoEdificacion().equals(noEdificacion)) {
                return e;
            }
        }
        return new CatPredioEdificacion();
    }

    private CatPredioEdificacionProp buscarEdfProp(Long idCat, Long idProp, Collection<CatPredioEdificacionProp> edfProps) {
        if (Utils.isEmpty(edfProps)) {
            return new CatPredioEdificacionProp();
        }
        for (CatPredioEdificacionProp e : edfProps) {
            if (e.getProp().getCategoria().getId().equals(idCat) && e.getProp().getId().equals(idProp)) {
                return e;
            }
        }
        for (CatPredioEdificacionProp e : edfProps) {
            if (e.getProp().getCategoria().getId().equals(idCat)) {
                return e;
            }
        }
        return new CatPredioEdificacionProp();
    }

    public String generarJson(CatPredio p) {
        if (Utils.isNotEmpty(p.getCatPredioEdificacionCollection())) {
            for (CatPredioEdificacion ed : p.getCatPredioEdificacionCollection()) {
                if (Utils.isNotEmpty(ed.getCatPredioEdificacionPropCollection())) {
                }
            }
        }
        if (p.getCatEscrituraCollection() != null) {
            for (CatEscritura catEscritura : p.getCatEscrituraCollection()) {

            }
        }
        JsonUtils jsu = new JsonUtils();
        return jsu.generarJson(p);
    }

    /**
     * @return
     */
    public LazyModel<HistoricoTramiteDet> getLazy() {
        return lazy;
    }

    /**
     * @param lazy
     */
    public void setLazy(LazyModel<HistoricoTramiteDet> lazy) {
        this.lazy = lazy;
    }

    /**
     * @return
     */
    public List<HistoricTaskInstance> getTasks() {
        return tasks;
    }

    /**
     * @param tasks
     */
    public void setTasks(List<HistoricTaskInstance> tasks) {
        this.tasks = tasks;
    }

    /**
     * @return
     */
    public Tramites getInstTramite() {
        return instTramite;
    }

    /**
     * @param instTramite
     */
    public void setInstTramite(Tramites instTramite) {
        this.instTramite = instTramite;
    }

    /**
     * @return
     */
    public StreamedContent getImageProcessInstance() {
        return imageProcessInstance;
    }

    /**
     * @return
     */
    public Task getTarea() {
        return tarea;
    }

    /**
     * @param tarea
     */
    public void setTarea(Task tarea) {
        this.tarea = tarea;
    }

    /**
     * @return
     */
    public List<Task> getTareas() {
        return tareas;
    }

    /**
     * @param tareas
     */
    public void setTareas(List<Task> tareas) {
        this.tareas = tareas;
    }

    /**
     * @return
     */
    public AclUser getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(AclUser usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public OpcionBusqueda getOpcionBusqueda() {
        return opcionBusqueda;
    }

    /**
     * @param opcionBusqueda
     */
    public void setOpcionBusqueda(OpcionBusqueda opcionBusqueda) {
        this.opcionBusqueda = opcionBusqueda;
    }

    public List<Integer> getListaPeriodo() {
        return listaPeriodo;
    }

    public void setListaPeriodo(List<Integer> listaPeriodo) {
        this.listaPeriodo = listaPeriodo;
    }

}
