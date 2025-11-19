package com.origami.sgm.bpm.managedbeans;

import com.origami.common.util.JsfUtil;
import com.origami.sgm.bpm.models.DetalleProceso;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.TareasAll;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.task.Task;
import org.primefaces.event.ToggleEvent;
import org.primefaces.model.LazyDataModel;

/**
 *
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class ProcessAdministration extends BpmManageBeanBaseRoot implements Serializable {

    /**
     *
     */
    public static final Long serialVerisonUID = 1L;

    private String process = null;
    private boolean showDetail = false;
    List<HistoricTaskInstance> listTareas;
    private int prioridad;
    private HistoricoTramites historicoTramites;
    private LazyDataModel<GeDepartamento> departamentosLazy;
    private LazyDataModel<TareasAll> tareasAlls;
    private LazyDataModel<TareasAll> tareasAllsFinalizadas;
    private LazyDataModel<TareasAll> tareasAllsEliminadas;
    private HistoricTaskInstance tareaSeleccionada;

    /**
     *
     */
    public void doPreRenderView() {
        if (!JsfUtil.isAjaxRequest()) {
            iniView();
        }
    }

    private void iniView() {
        try {
            process = new String();
            departamentosLazy = new BaseLazyDataModel<>(GeDepartamento.class, "nombre");
//            tareasAlls = new BaseLazyDataModel<>(TareasAll.class, new String[]{"estado"}, new Object[]{"Pendiente"}, "numeroSegimiento", "DESC");
//            tareasAllsFinalizadas = new BaseLazyDataModel<>(TareasAll.class, new String[]{"estado"}, new Object[]{"Finalizado"}, "numeroSegimiento", "DESC");
//            tareasAllsEliminadas = new BaseLazyDataModel<>(TareasAll.class, new String[]{"estado"}, new Object[]{"Eliminado"}, "numeroSegimiento", "DESC");
        } catch (Exception e) {
            Logger.getLogger(ProcessAdministration.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void load() {
        try {
            if (process != null) {
                showDetail = true;
            } else {
                showDetail = false;
            }
        } catch (Exception e) {
            Logger.getLogger(ProcessAdministration.class.getName()).log(Level.SEVERE, null, e);
        }
        JsfUtil.update("frmProcessAdmin:tdatos");
    }

    /**
     *
     * @param event
     */
    public void onRowToggle(ToggleEvent event) {
        try {
            if (event.getData() != null) {
                listTareas = ((DetalleProceso) event.getData()).getTasks();
            }
        } catch (Exception e) {
            Logger.getLogger(ProcessAdministration.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     * @param dp
     */
    public void listaTareas(TareasAll dp) {
        historicoTramites = dp.getIdTramite();
        listTareas = this.getTaskByProcessInstanceIdMain(historicoTramites.getIdProcesoTemp());
    }

    /**
     *
     * @param dp
     */
    public void listarVariables(DetalleProceso dp) {
        historicoTramites = (HistoricoTramites) manager.find(Querys.getHistoricoTramiteById, new String[]{"id"}, new Object[]{Long.valueOf(dp.getIdProceso())});
    }

    /**
     *
     * @param dp
     */
    public void selectPrioridad(TareasAll dp) {
        historicoTramites = dp.getIdTramite();
        prioridad = (int) this.getVariableByPorcessIntance(historicoTramites.getIdProceso(), "prioridad");
    }

    /**
     *
     */
    public void actualizarPrioridad() {
        try {
            List<String> listadoIdsProcessInstace = this.obtenerProcessInstanceByProcessInstaceIdMain(historicoTramites.getIdProceso());
            for (String listadoIdsProcessInstace1 : listadoIdsProcessInstace) {
                this.setVariableByProcessInstance(listadoIdsProcessInstace1, "prioridad", prioridad);
                List<Task> tareasActivas = this.obtenerTareasActivasProcessInstance(listadoIdsProcessInstace1);
                this.asignarTareaPriority(tareasActivas, prioridad);
            }
        } catch (Exception ex) {
            Logger.getLogger(ProcessAdministration.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     *
     * @param dp
     */
    public void selectObservaciones(TareasAll dp) {
        historicoTramites = dp.getIdTramite();
    }

    /**
     *
     * @param dp
     */
    public void selectDocumentos(TareasAll dp) {
        historicoTramites = dp.getIdTramite();
    }

    /**
     *
     * @param ta
     */
    public void seleccionarTareaReasignacion(HistoricTaskInstance ta) {
        tareaSeleccionada = ta;
    }

    /**
     *
     * @param usuario
     */
    public void reasignarTarea(AclUser usuario) {
        try {
            this.guardarObservaciones(historicoTramites, session.getNameUser(), "TAREA: " + tareaSeleccionada.getName() + "USUARIO ANTERIOR: " + tareaSeleccionada.getAssignee() + ". USUARIO ACTUAL: " + usuario.getUsuario(), "REASIGNACION DE USUARIO");
            this.reasignarTarea(tareaSeleccionada.getId(), usuario.getUsuario());
            Map<String, Object> v = this.engine.getvariables(tareaSeleccionada.getProcessInstanceId());
            for (Map.Entry<String, Object> entrySet : v.entrySet()) {
                if (entrySet.getValue() != null && entrySet.getValue().equals(tareaSeleccionada.getAssignee())) {
                    this.setVariableByProcessInstance(tareaSeleccionada.getProcessInstanceId(), entrySet.getKey(), usuario.getUsuario());
                    break;
                }
            }
            listTareas = this.getTaskByProcessInstanceIdMain(historicoTramites.getIdProcesoTemp());
        } catch (Exception ex) {
            Logger.getLogger(ProcessAdministration.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     *
     * @return
     */
    public String getProcess() {
        return process;
    }

    /**
     *
     * @param process
     */
    public void setProcess(String process) {
        this.process = process;
    }

    /**
     *
     * @return
     */
    public boolean getShowDetail() {
        return showDetail;
    }

    /**
     *
     * @param showDetail
     */
    public void setShowDetail(boolean showDetail) {
        this.showDetail = showDetail;
    }

    /**
     *
     * @return
     */
    public List<HistoricTaskInstance> getListTareas() {
        return listTareas;
    }

    /**
     *
     * @param listTareas
     */
    public void setListTareas(List<HistoricTaskInstance> listTareas) {
        this.listTareas = listTareas;
    }

    /**
     *
     * @return
     */
    public int getPrioridad() {
        return prioridad;
    }

    /**
     *
     * @param prioridad
     */
    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }

    /**
     *
     * @return
     */
    public HistoricoTramites getHistoricoTramites() {
        return historicoTramites;
    }

    /**
     *
     * @param historicoTramites
     */
    public void setHistoricoTramites(HistoricoTramites historicoTramites) {
        this.historicoTramites = historicoTramites;
    }

    /**
     *
     * @return
     */
    public LazyDataModel<GeDepartamento> getDepartamentosLazy() {
        return departamentosLazy;
    }

    /**
     *
     * @param departamentosLazy
     */
    public void setDepartamentosLazy(LazyDataModel<GeDepartamento> departamentosLazy) {
        this.departamentosLazy = departamentosLazy;
    }

    /**
     *
     * @return
     */
    public HistoricTaskInstance getTareaSeleccionada() {
        return tareaSeleccionada;
    }

    /**
     *
     * @param tareaSeleccionada
     */
    public void setTareaSeleccionada(HistoricTaskInstance tareaSeleccionada) {
        this.tareaSeleccionada = tareaSeleccionada;
    }

    /**
     *
     * @return
     */
    public LazyDataModel<TareasAll> getTareasAlls() {
        return tareasAlls;
    }

    /**
     *
     * @param tareasAlls
     */
    public void setTareasAlls(LazyDataModel<TareasAll> tareasAlls) {
        this.tareasAlls = tareasAlls;
    }

    /**
     *
     * @return
     */
    public LazyDataModel<TareasAll> getTareasAllsFinalizadas() {
        return tareasAllsFinalizadas;
    }

    /**
     *
     * @param tareasAllsFinalizadas
     */
    public void setTareasAllsFinalizadas(LazyDataModel<TareasAll> tareasAllsFinalizadas) {
        this.tareasAllsFinalizadas = tareasAllsFinalizadas;
    }

    /**
     *
     * @return
     */
    public LazyDataModel<TareasAll> getTareasAllsEliminadas() {
        return tareasAllsEliminadas;
    }

    /**
     *
     * @param tareasAllsEliminadas
     */
    public void setTareasAllsEliminadas(LazyDataModel<TareasAll> tareasAllsEliminadas) {
        this.tareasAllsEliminadas = tareasAllsEliminadas;
    }

}
