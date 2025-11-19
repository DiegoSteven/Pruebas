/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.lazymodels.MisTramitesLazy;
import java.io.InputStream;
import java.io.Serializable;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.activiti.engine.history.HistoricTaskInstance;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class MisTramites extends BpmManageBeanBaseRoot implements Serializable {

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    private MisTramitesLazy tramitesLazy;
    private HistoricoTramites ht;
    private List<HistoricTaskInstance> task;
    private StreamedContent imageProcessInstance;
    @Inject
    private UserSession sess;

    /**
     *
     */
    @PostConstruct
    protected void load() {
        if (sess != null) {
            tramitesLazy = new MisTramitesLazy(sess.getName_user());
        }
    }

    /**
     *
     * @param h
     */
    public void visualizarDatos(HistoricoTramites h) {
        ht = h;
        if (ht != null && (ht.getIdProceso() != null || ht.getIdProcesoTemp() != null)) {
            if (ht.getIdProcesoTemp() != null) {
                task = this.getTaskByProcessInstanceIdMain(ht.getIdProcesoTemp());
            } else {
                task = this.getTaskByProcessInstanceIdMain(ht.getIdProceso());
            }
        } else {
            task = null;
        }
        InputStream stream = this.engine.getProcessInstanceDiagram(ht.getIdProceso());
        imageProcessInstance = DefaultStreamedContent.builder().name(ht.getTipoTramiteNombre())
                .contentType("image/png").stream(() -> stream).build();
        JsfUtil.update("formTramite");
        JsfUtil.executeJS("PF('datosTramite').show();");
    }

    public void filtrar(Integer tipo) {
        switch (tipo) {
            case 1:
                tramitesLazy.addFilter("estado", "Finalizado");
                break;
            case 2:
                tramitesLazy.addFilter("estado", "Eliminado");
                break;
            case 3:
                tramitesLazy.addFilter("estado", "Pendiente");
                break;
            default:
                tramitesLazy.getFilterss().remove("estado");
        }
    }

    /**
     *
     * @return
     */
    public MisTramitesLazy getTramitesLazy() {
        return tramitesLazy;
    }

    /**
     *
     * @param tramitesLazy
     */
    public void setTramitesLazy(MisTramitesLazy tramitesLazy) {
        this.tramitesLazy = tramitesLazy;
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
    public List<HistoricTaskInstance> getTask() {
        return task;
    }

    /**
     *
     * @param task
     */
    public void setTask(List<HistoricTaskInstance> task) {
        this.task = task;
    }

    public StreamedContent getImageProcessInstance() {
        return imageProcessInstance;
    }

    public void setImageProcessInstance(StreamedContent imageProcessInstance) {
        this.imageProcessInstance = imageProcessInstance;
    }

}
