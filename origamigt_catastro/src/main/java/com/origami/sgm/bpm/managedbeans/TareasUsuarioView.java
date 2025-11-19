/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans;

import com.origami.common.service.interfaces.BpmBaseEngine;
import com.origami.common.util.JsfUtil;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.bpm.models.TaskUserModel;
import com.origami.sgm.bpm.models.TaskUserModelComparator;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.history.HistoricVariableInstance;
import org.activiti.engine.impl.HistoricTaskInstanceQueryImpl;

/**
 *
 * @author Joao Sanga, Angel Navarro
 */
@Named
@ViewScoped
public class TareasUsuarioView implements Serializable {

    /**
     *
     */
    public static final long serialVerisonUID = 1L;

    @Inject
    private UserSession uSession;

    /**
     *
     */
    @jakarta.inject.Inject
    protected BpmBaseEngine engine;

    /**
     *
     */
    @jakarta.inject.Inject
    protected CatastroServices cs;

    @jakarta.inject.Inject
    private Entitymanager services;

    @Inject
    private ServletSession ss;

    private Date fechaIn, fechaFin;
    private List<TaskUserModel> list;
    private List<AclUser> usuarios;
    private Boolean mostrarData = false;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        if (uSession.esLogueado()) {
            list = new ArrayList<>();
            GeDepartamento dptoByName = cs.getDptoByName("CATASTRO");
            usuarios = cs.getUser(dptoByName);
        }
    }

    /**
     *
     * @param usuario
     */
    public void reporteTareas(String usuario) {
        try {
            if (fechaFin != null && fechaIn != null) {
                if (!fechaIn.before(fechaFin)) {
                    JsfUtil.addInformationMessage("Info", "La fecha de inicio debe ser menor a la fecha de fin");
                    return;
                }
                if (usuario == null || usuario == "") {
                    usuario = uSession.getNameUser();
                }

                AclUser user = (AclUser) services.find(Querys.getAclUserByUser, new String[]{"user"},
                        new Object[]{usuario});

                ss.instanciarParametros();
                ss.setTieneDatasource(Boolean.FALSE);
                TaskUserModel t;
                HistoricVariableInstance var;
                HistoricTaskInstanceQueryImpl historic = (HistoricTaskInstanceQueryImpl) engine.getProcessEngine()
                        .getHistoryService().createHistoricTaskInstanceQuery().taskAssignee(usuario).finished();
                historic.taskCompletedBefore(fechaFin).taskCompletedAfter(fechaIn);
                for (HistoricTaskInstance temp : historic.list()) {
                    var = null;
                    t = new TaskUserModel();
                    t.setFechaFin(temp.getEndTime());
                    t.setNombreTramite(temp.getDescription());

                    if (temp.getProcessInstanceId() != null) {
                        var = engine.getProcessEngine().getHistoryService().createHistoricVariableInstanceQuery()
                                .processInstanceId(temp.getProcessInstanceId()).variableName("tramite").singleResult();
                    }

                    t.setNumTramite(var.getValue() == null ? null : Long.parseLong(var.getValue().toString()));

                    t.setNombreTarea(temp.getName());
                    if (t.getNumTramite() != null) {
                        t.setEstadoTramite(services.find(Querys.getEstadoHistoricoTramiteById, new String[]{"id"},
                                new Object[]{t.getNumTramite()}).toString());
                    }
                    list.add(t);
                }

                Collections.sort(list, new TaskUserModelComparator());
                ss.setDataSource(list);
                ss.agregarParametro("username", usuario);
                if (user.getEnte() != null) {
                    ss.agregarParametro("nombres", user.getEnte().getNombreCompleto());
                }
                ss.agregarParametro("roles", user.getRoles());
                ss.agregarParametro("departamento", user.getDepartamentos());
                ss.agregarParametro("desde", fechaIn);
                ss.agregarParametro("hasta", fechaFin);
                ss.agregarParametro("logo1", SisVars.sisLogo);
                ss.agregarParametro("logo2", SisVars.sisLogo1);
                ss.setNombreReporte("reporte_tareas_por_usuario");
                JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "Documento");
            } else {
                JsfUtil.addInformationMessage("Info", "Debe seleccionar el rango de fechas");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * @return
     */
    public UserSession getuSession() {
        return uSession;
    }

    /**
     *
     * @param uSession
     */
    public void setuSession(UserSession uSession) {
        this.uSession = uSession;
    }

    /**
     *
     * @return
     */
    public Date getFechaIn() {
        return fechaIn;
    }

    /**
     *
     * @param fechaIn
     */
    public void setFechaIn(Date fechaIn) {
        this.fechaIn = fechaIn;
    }

    /**
     *
     * @return
     */
    public Date getFechaFin() {
        return fechaFin;
    }

    /**
     *
     * @param fechaFin
     */
    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    /**
     *
     * @return
     */
    public List<TaskUserModel> getList() {
        return list;
    }

    /**
     *
     * @param list
     */
    public void setList(List<TaskUserModel> list) {
        this.list = list;
    }

    /**
     *
     * @return
     */
    public Boolean getMostrarData() {
        return mostrarData;
    }

    /**
     *
     * @param mostrarData
     */
    public void setMostrarData(Boolean mostrarData) {
        this.mostrarData = mostrarData;
    }

    /**
     *
     * @return
     */
    public List<AclUser> getUsuarios() {
        return usuarios;
    }

    /**
     *
     * @param usuarios
     */
    public void setUsuarios(List<AclUser> usuarios) {
        this.usuarios = usuarios;
    }

}
