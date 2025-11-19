/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.procesos;

import com.modulo.catastro.entities.AclUser;
import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.HistoricoTramiteDet;
import com.modulo.catastro.entities.Observaciones;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.entities.view.Tramites;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.models.OpcionBusqueda;
import com.modulo.catastro.models.bpm.HistoricTaskInstance;
import com.modulo.catastro.models.bpm.Task;
import com.modulo.catastro.services.interfaces.BpmBaseEngine;
import com.modulo.catastro.services.interfaces.ConfiguracionService;
import com.modulo.catastro.services.interfaces.FileUploadDoc;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.geotx.entity.GeoProcesoDivision;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.tramite.service.HistoricoTramiteService;
import com.origami.tramite.service.ObservacionesService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

import java.io.InputStream;
import java.io.Serializable;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Anyelo
 */
@Named
@ViewScoped
public class TareasAdminView implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(TareasAdminView.class.getName());

    @Inject
    private HistoricoTramiteService tramiteService;
    @Inject
    private ObservacionesService obsService;
    @Inject
    private ConfiguracionService usuarioService;
    @Inject
    private UserSession us;
    @Inject
    private BpmBaseEngine baseEngine;
    @Inject
    private FileUploadDoc fileSUploadDoc;
    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catastroServices;
    @Inject
    private ServiceDataBaseIb dataBaseIb;
    @Inject
    private String estadoFiltro;


    /**
     *
     */
    protected LazyModel<Tramites> lazy;
    private List<HistoricTaskInstance> tasks;
    private Tramites instTramite;
    private StreamedContent imageProcessInstance;
    private Integer prioridad = 50;
    private String deleteReason;
    private String reasondatemodif;
    private List<AclUser> usuarios;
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
        try {
            // Si no hay período seleccionado, no cargamos nada
            if (opcionBusqueda == null || opcionBusqueda.getAnio() == null) {
                lazy = null;
                return;
            }

            lazy = new LazyModel<>(Tramites.class);
            lazy.getSorteds().put("numTramite", "DESC");
            lazy.getFilterss().put("periodo", opcionBusqueda.getAnio());

            if (estadoFiltro != null && !estadoFiltro.trim().isEmpty()) {
                String est = estadoFiltro.trim().toUpperCase(Locale.ROOT);

                switch (est) {
                    case "FINALIZADO":
                        // FINALIZADO: endTime IS NOT NULL AND deleteReason IS NULL
                        lazy.addFilter(
                                "endTime",
                                new com.modulo.catastro.models.BusquedaModel.WhereCondition(
                                        "IS_NOT_NULL",
                                        java.util.Collections.singletonList((Object) null)
                                )
                        );
                        lazy.addFilter(
                                "deleteReason",
                                new com.modulo.catastro.models.BusquedaModel.WhereCondition(
                                        "IS_NULL",
                                        java.util.Collections.singletonList((Object) null)
                                )
                        );
                        break;

                    case "ACTIVO":
                        // ACTIVO: endTime IS NULL AND deleteReason IS NULL
                        lazy.addFilter(
                                "endTime",
                                new com.modulo.catastro.models.BusquedaModel.WhereCondition(
                                        "IS_NULL",
                                        java.util.Collections.singletonList((Object) null)
                                )
                        );
                        lazy.addFilter(
                                "deleteReason",
                                new com.modulo.catastro.models.BusquedaModel.WhereCondition(
                                        "IS_NULL",
                                        java.util.Collections.singletonList((Object) null)
                                )
                        );
                        break;

                    case "INACTIVO":
                        // INACTIVO: deleteReason IS NOT NULL
                        lazy.addFilter(
                                "deleteReason",
                                new com.modulo.catastro.models.BusquedaModel.WhereCondition(
                                        "IS_NOT_NULL",
                                        java.util.Collections.singletonList((Object) null)
                                )
                        );
                        break;

                    default:
                        break;
                }
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "actualizarTabla", e);
        }
    }



    /**
     * @param tramite Tramite a mostrar
     */
    public void viewProcess(Tramites tramite) {
        tasks = baseEngine.getTaskByProcessInstanceId(tramite.getProcInstId());
        this.instTramite = tramite;
        this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
        if (this.instTramite.getTramite() != null) {
            this.instTramite.getTramite().setNombreBeneficiario(tramiteService.findReferencia(tramite.getTramite()));
        }

        try (InputStream diagram = baseEngine.getProcessInstanceDiagram(tramite.getProcInstId())) {
            if (diagram != null) {
                try {
                    byte[] bytes = diagram.readAllBytes();
                    if (bytes != null && bytes.length > 0) {
                        imageProcessInstance = DefaultStreamedContent.builder()
                                .stream(() -> new java.io.ByteArrayInputStream(bytes))
                                .name(tramite.getNumTramite() + "")
                                .contentType("image/png")
                                .build();
                    } else {
                        imageProcessInstance = null;
                    }
                } catch (Exception ioEx) {
                    LOG.log(Level.WARNING, "No se pudo leer el diagrama del proceso", ioEx);
                    imageProcessInstance = null;
                }
            } else {
                imageProcessInstance = null;
            }
        } catch (Exception e) {
            LOG.log(Level.WARNING, "Error obteniendo el diagrama del proceso", e);
            imageProcessInstance = null;
        }
        JsfUtil.executeJS("PF('dlgTramite').show()");
        JsfUtil.update("frmDetalleTarea");
    }

    /**
     * @param event
     */
    public void handleFileUpload(FileUploadEvent event) {
        try {
            fileSUploadDoc.upload(instTramite.getTramite(), Arrays.asList(event.getFile()));
//            if (requisitosObjeto != null) {
//                TipoTramiteRequisitoHistorial objeto = new TipoTramiteRequisitoHistorial();
//                objeto.setTipoTramite(instTramite.getTramite().getTipoTramite());
//                objeto.setProcedimientoRequisito(requisitosObjeto.getRequisitos());
//                tramiteRequisitoHistorialService.create(objeto);
//                requisitosObjeto = null;
//            }
            JsfUtil.update("frmDetalleTarea:tbDetalletramite:docTramite:dtArchivosTramites");
            JsfUtil.addInformationMessage("Información", "El archvio se subió correctamente");
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Archivo", "Ocurrió un error al subir archivo.");
            LOG.log(Level.SEVERE, "Error al subir archivo", e);
        }
    }


    /**
     * @param tramite
     */
    public void reasignarProcess(Tramites tramite) {
        try {
            this.instTramite = tramite;
            this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
            usuarios = this.usuarioService.findAllOrderActivos();
            if (tramite.getCallProcInstId() != null) {
                tareas = this.baseEngine.allTaskDataByProcessID(tramite.getCallProcInstId());
            } else {
                tareas = this.baseEngine.allTaskDataByProcessID(tramite.getProcInstId());
            }
            if (Utils.isNotEmpty(tareas)) {
                if (tareas.size() == 0) {
                    tarea = tareas.get(0);
                    tareas = null;
                }
            }
            JsfUtil.update("reasignarTraDlg");
            JsfUtil.update("formReasignarTra");
            JsfUtil.executeJS("PF('reasignarTraDlg').show()");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param usuario
     */
    public void reasignar(AclUser usuario) {
        try {
            this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
            String obs = "TAREA: " + tarea.getName() + ", USUARIO ANTERIOR: " + tarea.getAssignee() + ", USUARIO ACTUAL: " + usuario.getUsuario();
            Observaciones observ = obsService.guardarObservaciones(this.instTramite.getTramite(), obs, "REASIGNACION DE USUARIO");
            if (observ != null) {
                if (baseEngine.setAssigneeTask(tarea.getId(), usuario.getUsuario())) {
                    Map<String, Object> v = this.baseEngine.getvariables(tarea.getProcessInstanceId());
                    v.entrySet().stream().filter((entrySet) -> (entrySet.getValue() != null && entrySet.getValue().equals(tarea.getAssignee()))).forEachOrdered((entrySet) -> {
                        baseEngine.setVariableProcessInstance(tarea.getProcessInstanceId(), entrySet.getKey(), usuario.getUsuario());
                    });
                }
                JsfUtil.update("taskVen");
                JsfUtil.executeJS("PF('reasignarTraDlg').hide()");
                JsfUtil.addSuccessMessage("Reasignación", "Se ha reasignado la tarea Correctamente");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "reasignar", e);
        }
    }

    /**
     * @param usuario
     * @param task
     */
    public void reasignar(AclUser usuario, Task task) {
        try {
            this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
            String obs = "TAREA: " + task.getName() + ", USUARIO ANTERIOR: " + task.getAssignee() + ", USUARIO ACTUAL: " + usuario.getUsuario();
            Observaciones observ = obsService.guardarObservaciones(this.instTramite.getTramite(), obs, "REASIGNACION DE USUARIO");
            if (observ != null) {
                if (baseEngine.setAssigneeTask(task.getId(), usuario.getUsuario())) {
                    Map<String, Object> v = this.baseEngine.getvariables(task.getProcessInstanceId());
                    v.entrySet().stream().filter((entrySet) -> (entrySet.getValue() != null && entrySet.getValue().equals(task.getAssignee()))).forEachOrdered((entrySet) -> {
                        baseEngine.setVariableProcessInstance(task.getProcessInstanceId(), entrySet.getKey(), usuario.getUsuario());
                    });
                }
                JsfUtil.update("taskVen");
                JsfUtil.executeJS("PF('reasignarTraDlg').hide()");
                JsfUtil.addSuccessMessage("Reasignación", "Se ha reasignado la tarea Correctamente");
            }
            this.usuario = null;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "reasignar", e);
        }
    }

    /**
     * @param tramite
     */
    public void deleteProcess(Tramites tramite) {
        try {
            this.instTramite = tramite;
            this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
            deleteReason = "";
            if (tramite.getTramite().getTipoTramiteNombre().equalsIgnoreCase("Fraccionamiento")
                    || tramite.getTramite().getTipoTramiteNombre().equalsIgnoreCase("AFECTACIONES")) {

                CatPredio p = catastroServices.getPredioNumPredio(tramite.getTramite().getNumTramite());
                Map<String, Object> param = new HashMap<>();
                param = new HashMap<>();
                param.put("codigo", p.getClaveCat());
                param.put("activo", true);
                GeoProcesoDivision div = this.manager.findObjectByParameter(GeoProcesoDivision.class, param);
                if (div != null) {
                    div.setActivo(Boolean.FALSE);
                    this.manager.update(div);
                }
            }
            try {
                // Eliminacion de Poligonos y poligonos y restaurar predio anterios
                List<PrediosTx> prediosGraf = new ArrayList<>();
                for (HistoricoTramiteDet d : this.instTramite.getTramite().getHistoricoTramiteDetCollection()) {
                    PrediosTx px = null;
                    if (d.getPredio() != null) {
                        px = new PrediosTx();
                        px.setCodigo(d.getPredio().getClaveCat());
                        px.setObservaciones(this.instTramite.getTramite().getId() + "-" + this.instTramite.getTramite().getIdProceso());
                        d.getPredio().setEstado(EstadosPredio.ACTIVO);
                        manager.update(d.getPredio());
                    }
                    if (px != null) {
                        prediosGraf.add(px);
                    }
                }
                dataBaseIb.restaurarPoligono(prediosGraf);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            JsfUtil.update("formEliminarTra");
            JsfUtil.executeJS("PF('eliminarTraDlg').show()");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "deleteProcess", e);
        }
    }

    /**
     *
     */
    public void delete() {
        try {
            if (deleteReason.length() == 0) {
                JsfUtil.addErrorMessage("Error", "Debe ingresar la razon porque elimina el tramite.");
                return;
            }
            this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
            Observaciones obs = obsService.guardarObservaciones(instTramite.getTramite(), deleteReason, "Eliminación");
            if (obs != null) {
                try {
                    baseEngine.deleteProcessInstance(instTramite.getProcInstId(), deleteReason);
                } catch (Exception e) {
                    System.out.println("Error al eliminar el proceso " + instTramite.getProcInstId() + " : " + e.getMessage());
                }
                this.instTramite.getTramite().setEstado("Eliminado");
                this.instTramite.getTramite().setUsuarioEliminacion(new AclUser(this.us.getUsuario().getId()));
                this.tramiteService.edit(this.instTramite.getTramite());
                JsfUtil.executeJS("PF('eliminarTraDlg').hide()");
                JsfUtil.update("frmDetalleTarea");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "delete", e);
            JsfUtil.addErrorMessage("Error", "Ocurrio un error al eliminar la instancia del procesos " + instTramite.getProcInstId());
        }
    }

    /**
     * @param tipo 1 Inactivo, 2 Activo, 3 Finalizado
     */
    public void filterByEstado(int tipo) {
        try {
            lazy = new LazyModel<>(Tramites.class);
            lazy.getSorteds().put("numTramite", "DESC");
            lazy.getFilterss().put("periodo", opcionBusqueda.getAnio());
            switch (tipo) {
                case 1:
                    // INACTIVO: deleteReason != NULL
                    lazy.addFilter("deleteReason", new com.modulo.catastro.models.BusquedaModel.WhereCondition("IS_NOT_NULL", java.util.Collections.emptyList()));
                    break;
                case 2:
                    // ACTIVO: endTime IS NULL and deleteReason IS NULL
                    lazy.addFilter("endTime", new com.modulo.catastro.models.BusquedaModel.WhereCondition("IS_NULL", java.util.Collections.emptyList()));
                    lazy.addFilter("deleteReason", new com.modulo.catastro.models.BusquedaModel.WhereCondition("IS_NULL", java.util.Collections.emptyList()));
                    break;
                case 3:
                    // FINALIZADO: endTime IS NOT NULL and deleteReason IS NULL
                    lazy.addFilter("endTime", new com.modulo.catastro.models.BusquedaModel.WhereCondition("IS_NOT_NULL", java.util.Collections.emptyList()));
                    lazy.addFilter("deleteReason", new com.modulo.catastro.models.BusquedaModel.WhereCondition("IS_NULL", java.util.Collections.emptyList()));
                    break;
            }
            JsfUtil.update("taskVen");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "finalizados", e);
        }
    }

    /**
     * Filtro por estado usando literales 'ACTIVO', 'INACTIVO', 'FINALIZADO' o null para TODOS.
     * Este método es invocado por los p:remoteCommand en la vista.
     */
    /**
     * Filtro por estado usando literales 'ACTIVO', 'INACTIVO', 'FINALIZADO'
     * o null para TODOS. Lo invocan los p:remoteCommand de la vista.
     */
    /**
     * Filtro por estado usando 'ACTIVO', 'INACTIVO', 'FINALIZADO' o null (TODOS).
     * Lo invocan los p:remoteCommand de la vista.
     */
    /**
     * Filtro por estado usando 'ACTIVO', 'INACTIVO', 'FINALIZADO' o null (TODOS).
     * Lo invocan los p:remoteCommand de la vista.
     */
    /**
     * Filtro por estado usando 'ACTIVO', 'INACTIVO', 'FINALIZADO' o null (TODOS).
     * Lo invocan los p:remoteCommand de la vista.
     */
    public void filterByEstado(String estado) {
        try {
            if (estado == null || estado.trim().isEmpty()) {
                estadoFiltro = null; // TODOS
            } else {
                estadoFiltro = estado.trim().toUpperCase(Locale.ROOT);
            }

            // Reconstruye el LazyModel con periodo + estado actual
            actualizarTabla();

            // No hacemos JsfUtil.update aquí; el <p:remoteCommand> ya actualiza taskVen
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "filterByEstado(String)", e);
        }
    }

    public void filterTodos() {
        // Delegamos en filterByEstado con null (aquí no hay ambigüedad)
        filterByEstado(null);
    }


    /**
     * @param tramite
     */
    public void changePriority(Tramites tramite) {
        try {
            this.instTramite = tramite;
            this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
            JsfUtil.executeJS("PF('editPrioridadTraDlg').show()");
            JsfUtil.update("formEditPrioridadTra");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "changePriority", e);
        }
    }

    /**
     *
     */
    public void actualizarPrioridad() {
        try {
            baseEngine.setVariableProcessInstance(instTramite.getProcInstId(), "prioridad", prioridad);
            List<Task> tareasActivas = baseEngine.getListTaskActiveByProcessInstance(instTramite.getProcInstId());
            if (tareasActivas != null) {
                for (Task task : tareasActivas) {
                    baseEngine.setTaskPriority(task.getId(), prioridad);
                }
            }
            JsfUtil.update("taskVen");
            JsfUtil.executeJS("PF('editPrioridadTraDlg').hide();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "actualizarPrioridad", e);
        }
    }

    /**
     *
     */
    public void editarFechaInicio() {
        JsfUtil.update("formModificarFecha");
        JsfUtil.executeJS("PF('modificarFechaDlg').show()");
    }

    /**
     *
     */
    public void modificarFecha() {
        try {
            if (reasondatemodif.length() == 0) {
                JsfUtil.addErrorMessage("Error", "Debe ingresar la razón del porque Modifica la Fecha del tramite.");
                return;
            }
            this.instTramite.setTramite(this.tramiteService.findByProcessId(this.instTramite.getProcInstId()));
            Observaciones obs = obsService.guardarObservaciones(instTramite.getTramite(), reasondatemodif, "Modificación Fecha Trámite");
            if (obs != null) {
                this.tramiteService.edit(this.instTramite.getTramite());
                JsfUtil.executeJS("PF('modificarFechaDlg').hide()");
                JsfUtil.update("dlgTramite");
                JsfUtil.update("frmDetalleTarea");
                reasondatemodif = "";
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Modificar fecha ", e);
        }
    }

    /**
     * @return
     */
    public LazyModel<Tramites> getLazy() {
        return lazy;
    }

    /**
     * @param lazy
     */
    public void setLazy(LazyModel<Tramites> lazy) {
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
    public Integer getPrioridad() {
        return prioridad;
    }

    /**
     * @param prioridad
     */
    public void setPrioridad(Integer prioridad) {
        this.prioridad = prioridad;
    }

    /**
     * @return
     */
    public String getDeleteReason() {
        return deleteReason;
    }

    /**
     * @param deleteReason
     */
    public void setDeleteReason(String deleteReason) {
        this.deleteReason = deleteReason;
    }

    /**
     * @return
     */
    public List<AclUser> getUsuarios() {
        return usuarios;
    }

    /**
     * @param usuarios
     */
    public void setUsuarios(List<AclUser> usuarios) {
        this.usuarios = usuarios;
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

    /**
     * @return
     */
    public String getReasondatemodif() {
        return reasondatemodif;
    }

    /**
     * @param reasondatemodif
     */
    public void setReasondatemodif(String reasondatemodif) {
        this.reasondatemodif = reasondatemodif;
    }

    public List<Integer> getListaPeriodo() {
        return listaPeriodo;
    }

    public void setListaPeriodo(List<Integer> listaPeriodo) {
        this.listaPeriodo = listaPeriodo;
    }

}
