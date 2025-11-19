/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.tramite.beans;

import com.origami.common.lazy.LazyModel;
import com.origami.common.service.interfaces.BpmBaseEngine;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.tramite.service.TipoTramiteService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.activiti.engine.repository.ProcessDefinition;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class TramitesConfView implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(TramitesConfView.class.getName());

    @Inject
    private TipoTramiteService tramiteService;
    @Inject
    private BpmBaseEngine engine;
    private String nameProcess;
    private StreamedContent stream;
    private LazyModel<GeTipoTramite> tipoTramiteLazy;
    private GeTipoTramite tipoTramite;
    private List<String> rolCategoria;

    /**
     *
     */
    @PostConstruct
    protected void iniView() {
        try {
            tipoTramiteLazy = new LazyModel<>(GeTipoTramite.class);
            this.tipoTramite = new GeTipoTramite();
        } catch (Exception e) {
            Logger.getLogger(TramitesConfView.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     * @param tipoTramite
     */
    public void agregarProceso(GeTipoTramite tipoTramite) {
        rolCategoria = new ArrayList<>();
        if (tipoTramite != null) {
            this.tipoTramite = tipoTramite;
        } else {
            this.tipoTramite = new GeTipoTramite();
        }
        JsfUtil.update("frmProceso");
        JsfUtil.executeJS("PF('dlgProceso').show();");
    }

    /**
     *
     * @param tipoTramite
     */
    public void duplicarProceso(GeTipoTramite tipoTramite) {
        if (tipoTramite != null) {
            this.tipoTramite = Utils.clone(tipoTramite);
            this.tipoTramite.setId(null);
        }
        JsfUtil.update("frmProceso");
        JsfUtil.executeJS("PF('dlgProceso').show();");
    }

    /**
     *
     */
    public void buscarUnidad() {
        Utils.openDialog("/facelet/talentoHumano/unidadAdministrativa/dialogUnidadAdministrativa", "550", "400");
    }

    /**
     *
     * @param evt
     */
    public void selectUnidad(SelectEvent evt) {
        try {
            tipoTramite.setUnidadAdministrativa((GeDepartamento) evt.getObject());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Cliente Select", e);
        }
    }

    /**
     *
     */
    public void guardarProceso() {
//        if (tipoTramite.getUnidadAdministrativa() == null) {
//            JsfUtil.addErrorMessage("Unidad Administrativa", "Falta seleccionar campo");
//            return;
//        }
        if (tipoTramite.getDescripcion() == null) {
            JsfUtil.addErrorMessage("Descripción", "Falta Ingresar campo");
            return;
        }
        if (tipoTramite.getActivitykey() == null) {
            JsfUtil.addErrorMessage("Activiti Key", "Falta Ingresar campo");
            return;
        }
        if (tipoTramite.getArchivoBpmn() == null) {
            JsfUtil.addErrorMessage("Archivo", "Falta Ingresar campo");
            return;
        }
        if (Utils.isNotEmpty(rolCategoria)) {
            StringBuffer sb = new StringBuffer();
            for (String string : rolCategoria) {
                sb.append(":").append(string);
            }
//            tipoTramite.setRolesAcceso(sb.toString());
        }
        tipoTramite = tramiteService.save(tipoTramite);
        if (tipoTramite != null) {
            JsfUtil.addInformationMessage("Proceso", "Información guardada con éxito.");
            JsfUtil.update("formMain");
            JsfUtil.executeJS("PF('dlgProceso').hide();");
        } else {
            JsfUtil.addErrorMessage("Proceso", "Ocurrio un error al guardar la información.");
        }
    }

    /**
     *
     * @param id
     * @param name
     */
    public void showDlgDiagram(String id, String name) {
        try {
            stream = imagenProceso(id, name);
            JsfUtil.update("frmDiagrama");
            JsfUtil.executeJS("PF('dlgDiagrama').show();");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    private StreamedContent imagenProceso(String id, String name) {
        try {
            return DefaultStreamedContent.builder().contentType("image/png").name(name).stream(() -> engine.getProcessDiagram(id, name)).build();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
            return null;
        }
    }

    /**
     *
     * @param tipoTramite
     */
    public void startProcess(GeTipoTramite tipoTramite) {
        if (tipoTramite == null) {
            engine.loadSingleProcessByClassPath(nameProcess);
            JsfUtil.addInformationMessage(nameProcess, "Proceso desplegado con éxito");
        } else {
            engine.loadSingleProcessByClassPath(tipoTramite.getArchivoBpmn());
            JsfUtil.addInformationMessage(tipoTramite.getActivitykey(), "Proceso desplegado con éxito");
        }
    }

    //<editor-fold defaultstate="collapsed" desc="LISTAR PROCESOS">
    /**
     *
     * @return
     */
    public List<ProcessDefinition> getProcesosDesplegados() {
        return engine.getProcessDesployedList();
    }

    /**
     *
     * @param process
     * @return
     */
    public long countStartProcess(String process) {
        return engine.getProcessDesployedLatestVersion().deploymentId(process).count();
    }

    /**
     *
     * @return
     */
    public List<ProcessDefinition> getHistorialProcesosDesplegados() {
        return engine.getAllProcessDesployedList();
    }
//</editor-fold>

    //<editor-fold defaultstate="collapsed" desc="GETTER AND SETTER">
    /**
     *
     * @return
     */
    public String getNameProcess() {
        return nameProcess;
    }

    /**
     *
     * @param nameProcess
     */
    public void setNameProcess(String nameProcess) {
        this.nameProcess = nameProcess;
    }

    /**
     *
     * @return
     */
    public StreamedContent getStream() {
        return stream;
    }

    /**
     *
     * @param stream
     */
    public void setStream(StreamedContent stream) {
        this.stream = stream;
    }

    /**
     *
     * @return
     */
    public LazyModel<GeTipoTramite> getGeTipoTramiteLazy() {
        return tipoTramiteLazy;
    }

    /**
     *
     * @param tipoTramiteLazy
     */
    public void setGeTipoTramiteLazy(LazyModel<GeTipoTramite> tipoTramiteLazy) {
        this.tipoTramiteLazy = tipoTramiteLazy;
    }

    /**
     *
     * @return
     */
    public GeTipoTramite getTipoTramite() {
        return tipoTramite;
    }

    /**
     *
     * @param tipoTramite
     */
    public void setTipoTramite(GeTipoTramite tipoTramite) {
        this.tipoTramite = tipoTramite;
    }

    /**
     *
     * @return
     */
    public List<String> getRolCategoria() {
        return rolCategoria;
    }

    /**
     *
     * @param rolCategoria
     */
    public void setRolCategoria(List<String> rolCategoria) {
        this.rolCategoria = rolCategoria;
    }

//</editor-fold>
}
