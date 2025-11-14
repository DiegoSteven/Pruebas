/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.procesos;

import com.modulo.catastro.entities.GeTipoTramite;
import com.modulo.catastro.entities.view.SolicitudServicio;
import com.modulo.catastro.entities.view.TareasActivas;
import com.modulo.catastro.lazy.LazyModelWS;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.OpcionBusqueda;
import com.modulo.catastro.models.bpm.HistoricTaskInstance;
import com.modulo.catastro.services.interfaces.BpmBaseEngine;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.origami.catastro.extras.procesos.ventanilla.services.BpmnService;
import com.origami.tramite.service.HistoricoTramiteService;
import com.origami.tramite.service.ObservacionesService;
import com.origami.tramite.service.TipoTramiteService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Anyelo
 */
@Named
@ViewScoped
public class TareasPendientes implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private UserSession us;
    @Inject
    private ServletSession ss;
    @Inject
    private BpmBaseEngine baseEngine;
    @Inject
    private TipoTramiteService tipotramiteService;
    @Inject
    private ObservacionesService obsService;
    @Inject
    private HistoricoTramiteService tramiteService;
    @Inject
    private BpmnService bpmnService;

    private LazyModelWS<TareasActivas> tareasVentanilla;

    /**
     *
     */
    protected String usuario;

    /**
     *
     */
    protected Integer cantidad = 0;

    /**
     *
     */
    protected StringBuilder queryCount = null;
    private List<HistoricTaskInstance> tasks;
    private TareasActivas tarea;
    private StreamedContent imageProcessInstance;
    private List<GeTipoTramite> tipoTramites;
    private OpcionBusqueda opcionBusqueda;
    private int tiempoFaltante;
    private List<Integer> listaPeriodo;

    /**
     *
     */
    @PostConstruct
    protected void iniView() {
        try {
            opcionBusqueda = new OpcionBusqueda();
            this.listaPeriodo = tramiteService.getAniosTramites();
            tipoTramites = tipotramiteService.findByUnidad(null);
            updateTaskUser();
            openDlgMensaje();
//            }
        } catch (Exception e) {
            Logger.getLogger(TareasPendientes.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * Actualiza las tareas del usuario en session para el usuario admin
     * actualiza la bandeja dependiendo del usuario que ingrese
     */
    public void updateTaskUser() {
        try {
            if (usuario == null) {
                usuario = us.getNameUser();
            }
            if (usuario != null && usuario.trim().isEmpty()) {
                usuario = us.getNameUser();
            }
            System.out.println("Usuario " + usuario);
            if (opcionBusqueda.getAnio() != null) {
                actualizarContadorTareas();
            } else {
                cantidad = 0;
            }
            BusquedaModel model = BusquedaModel.builder("TareasActivas").build();
            tareasVentanilla = new LazyModelWS<>(TareasActivas[].class, model, us);

            tareasVentanilla.setLoadFunction((t) -> {
                Long idSolicitud = t.getTramite().getReferenciaId();
                if (idSolicitud != null) {
                    try {
                        SolicitudServicio solicitudServicio = bpmnService.cargarDatosSolicitudById(idSolicitud);
                        if (solicitudServicio != null) {
                            t.setSolicitudServicio(solicitudServicio);
                        }
                    } catch (Exception e) {
                        System.out.println("Error al cargar datos solicitud " + e.getMessage());
                    }
                } else {
                    System.out.println("Referencia id es null del tramite: " + t.getTramite().getTramite());
                }
                return null;
            });
        } catch (Exception e) {
            Logger.getLogger(TareasPendientes.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    private void openDlgMensaje() {

    }

    private void actualizarContadorTareas() {
        if (usuario != null) {
//            queryCount = new StringBuilder("SELECT CAST(COUNT(*) AS INTEGER) FROM sgm_app.tareas_activas "
//                    + "WHERE (assignee = ? OR candidate ~ ?) AND EXTRACT(YEAR FROM fecha_ingreso) = ?");
//            cantidad = (Integer) ems.getNativeQuery(queryCount.toString(), new Object[]{usuario, usuario, opcionBusqueda.getAnio().intValue()});
            System.out.println("Implementar conteo de tareas");
        }
    }

    /**
     * @param task
     */
    public void sendTask(TareasActivas task) {
        System.out.println("send form " + task.getFormKey() + " task.getIdTramite() " + task.getIdTramite());
        if (task.getIdTramite() == null) {
            task.setSolicitudServicio(this.bpmnService.cargarDatosSolicitudById(task.getTramite().getReferenciaId()));
        }
        us.setTaskID(task.getTaskId());
        us.setVarTemp(task);
        JsfUtil.redirectFaces(task.getFormKey());
    }

    /**
     * @param task
     */
    public void viewProcess(TareasActivas task) {
        tasks = baseEngine.getTaskByProcessInstanceId(task.getProcInstId());
        tarea = task;
        if (this.tarea.getTramite() != null) {
            this.tarea.getTramite().setNombreBeneficiario(tramiteService.findReferencia(tarea.getTramite()));
            this.tarea.getTramite().setObservacionesCollection(obsService.findAllTramite(this.tarea.getTramite()));
        } else {
            this.tarea.setTramite(tramiteService.findByProcessId(this.tarea.getProcInstId()));
        }
        InputStream stream = baseEngine.getProcessInstanceDiagram(task.getProcInstId());
        imageProcessInstance = DefaultStreamedContent.builder().name(task.getName())
                .contentType("image/png").stream(() -> stream).build();
        JsfUtil.executeJS("PF('dlgTarea').show()");
        JsfUtil.update("frmDetalleTarea");
    }

    /**
     * @param task
     */
    public void viewProcessVen(TareasActivas task) {
        tarea = task;
        JsfUtil.executeJS("PF('dlgTareaVen').show()");
    }

    public List<Integer> getListaPeriodo() {
        return listaPeriodo;
    }

    public void setListaPeriodo(List<Integer> listaPeriodo) {
        this.listaPeriodo = listaPeriodo;
    }
//<editor-fold defaultstate="collapsed" desc="Setter and Getter">

    /**
     * @return
     */
    public int getTiempoFaltante() {
        return tiempoFaltante;
    }

    /**
     * @param tiempoFaltante
     */
    public void setTiempoFaltante(int tiempoFaltante) {
        this.tiempoFaltante = tiempoFaltante;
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

    /**
     * @return
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * @param usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * @return
     */
    public Integer getCantidad() {
        return cantidad;
    }

    /**
     * @param cantidad
     */
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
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
    public TareasActivas getTarea() {
        return tarea;
    }

    /**
     * @param tarea
     */
    public void setTarea(TareasActivas tarea) {
        this.tarea = tarea;
    }

    /**
     * @return
     */
    public StreamedContent getImageProcessInstance() {
        if (imageProcessInstance == null) {
            return createEmptyStreamedContent();
        }
        return imageProcessInstance;
    }

    /**
     * @param imageProcessInstance
     */
    public void setImageProcessInstance(StreamedContent imageProcessInstance) {
        this.imageProcessInstance = imageProcessInstance;
    }

    /**
     * @return
     */
    public List<GeTipoTramite> getTipoTramites() {
        return tipoTramites;
    }

    /**
     * @param tipoTramites
     */
    public void setTipoTramites(List<GeTipoTramite> tipoTramites) {
        this.tipoTramites = tipoTramites;
    }

    public LazyModelWS<TareasActivas> getTareasVentanilla() {
        return tareasVentanilla;
    }

    public void setTareasVentanilla(LazyModelWS<TareasActivas> tareasVentanilla) {
        this.tareasVentanilla = tareasVentanilla;
    }

    //</editor-fold>

    private StreamedContent createEmptyStreamedContent() {
        InputStream emptyStream = new ByteArrayInputStream(new byte[0]);
        return DefaultStreamedContent.builder()
                .stream(() -> emptyStream)
                .contentType("application/octet-stream")
                .name("empty.pdf")
                .build();

    }

}
