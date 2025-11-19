/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.consultas;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.Observaciones;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.entitymanager.Entitymanager;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.activiti.engine.history.HistoricIdentityLink;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.task.Attachment;
import org.activiti.engine.task.IdentityLink;
import org.activiti.engine.task.Task;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;

/**
 *
 * @author origami-idea
 */
@Named
@ViewScoped
public class Consultas extends BpmManageBeanBaseRoot implements Serializable {

    private Integer tipoC = 2;
    private Boolean hayTramite = false;
    private Boolean selected = true;

    private String cedula = "";
    private String numeroTramite = "";
    private String claveCat = "";

    private List<Observaciones> obsList;
    private List<HistoricTaskInstance> tareas;
    private List<HistoricoTramites> hts;
    private CatEnte enteEncontrado;
    private List<CatEnte> enteList;

    private HistoricTaskInstance htinst;
    private HistoricoTramites hs;

    @jakarta.inject.Inject
    private Entitymanager services;
    @jakarta.inject.Inject
    private CatastroServices catastroServices;
    private StreamedContent imageProcessInstance;

    /**
     *
     */
    public void cambiarTipo1() {
        hayTramite = false;
        tareas = null;
    }

    /**
     *
     */
    @PostConstruct
    public void init() {
        hts = new ArrayList<>();
    }

    /**
     *
     */
    public void buscarTramite() {
        hts = null;
        enteEncontrado = null;
        enteList = null;

        if (null != tipoC) switch (tipoC) {
            case 1:
                if (cedula != null) {
                    if (cedula.length() == 10 || cedula.length() == 13) {
                        enteEncontrado = (CatEnte) services.find(Querys.getEnteByIdent, new String[]{"ciRuc"}, new Object[]{cedula});
                        if (enteEncontrado != null) {
                            hts = (List<HistoricoTramites>) services.findAll(Querys.getHistoricoTramitesByEnte, new String[]{"persona"}, new Object[]{enteEncontrado});
                            if (hts != null) {
                                hayTramite = true;
                                enteList = new ArrayList<>();
                                enteList.add(enteEncontrado);
                            }
                        } else {
                            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se ha encontrado ningún ente. Vuelva a intentarlo");
                        }
                    } else {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "El número de dígitos es incorrecto.");
                    }
                } else {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "No ha ingresado ningún número.");
                }   break;
            case 2:
                if (numeroTramite != null) {
                    try {
                        hts = new ArrayList<>();
                        HistoricoTramites htTemp = this.getHistoricoTramiteById(Long.parseLong(numeroTramite));
                        if (htTemp == null) {
                            hts = null;
                            tareas = null;
                            com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontró ningún trámite, intente otro número.");
                            return;
                        }
                        hts.add(htTemp);
                        if (hts != null) {
                            hayTramite = true;
                        }
                    } catch (Exception e) {
                        Logger.getLogger(Consultas.class.getName()).log(Level.SEVERE, null, e);
                    }
                }   break;
            case 3:
                CatPredio predio = catastroServices.getPredioByClaveCat(claveCat);
                if (java.util.Objects.nonNull(predio)) {
                    hts = catastroServices.getTramitesPredio(predio);
                    if (Utils.isEmpty(hts)) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error",
                                "No se encontró ningún trámite, intente con otro Clave Catastral.");
                    } else {
                        hayTramite = true;
                    }
                } else {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontró ningún trámite, intente con otro Clave Catastral.");
                }   break;
            default:
                break;
        }
    }

    /**
     *
     * @param htr
     */
    public void setearTareas(HistoricoTramites htr) {
        hs = htr;
        try {
            System.out.println("Historico tramites " +hs.getIdProceso());
            if (hs.getIdProcesoTemp() != null || hs.getIdProceso() != null) {
                if (hs.getIdProcesoTemp() != null) {
                    tareas = this.getTaskByProcessInstanceIdMain(htr.getIdProcesoTemp());
                } else {
                    tareas = this.getTaskByProcessInstanceIdMain(htr.getIdProceso());
                }
            }

            InputStream stream = this.engine.getProcessInstanceDiagram(hs.getIdProceso());
            imageProcessInstance = DefaultStreamedContent.builder().name(htr.getTipoTramiteNombre())
                    .contentType("image/png").stream(() -> stream).build();
            Utils.isNotEmpty(htr.getObservacionesCollection());
            Utils.isNotEmpty(htr.getHistoricoTramiteDetCollection());
            obsList = (List<Observaciones>) htr.getObservacionesCollection();
            hs.setHistoricoTramiteDetCollection(htr.getHistoricoTramiteDetCollection());
            JsfUtil.executeJS("PF('tareas').show()");
        } catch (Exception e) {
            tareas = null;
        }
    }

    /**
     *
     * @param htr
     */
    public void verificarDoc(HistoricoTramites htr) {
        hs = htr;
        JsfUtil.executeJS("PF('docAsoc').show()");
        JsfUtil.update("formDoc");

    }

    /**
     *
     * @return
     */
    public List<Attachment> getAttachments() {
        if (hs != null) {
        }
        return null;
    }

    /**
     *
     * @param idTask
     * @return
     */
    public String usuariosCandidatos(String idTask) {
        String candidatosAsignados = "";
        try {
            Task t = this.getTaskDataByTaskID(idTask);
            if (t != null) {
                if (t.getAssignee() == null) {
                    List<IdentityLink> listIdentityLinks = this.obtenerIdentityLinkByIdTask(idTask);
                    if (!listIdentityLinks.isEmpty()) {
                        for (IdentityLink identityLink : listIdentityLinks) {
                            if (identityLink.getType().equalsIgnoreCase("candidate")) {
                                candidatosAsignados = candidatosAsignados + identityLink.getUserId() + ", ";
                            }
                        }
                    }
                }
            } else {
                if (!hs.getEstado().equalsIgnoreCase("Finalizado")) {
                    for (HistoricIdentityLink identityLink : this.obtenerHistoricIdentityLinkByIdTask(idTask)) {
                        candidatosAsignados = candidatosAsignados + identityLink.getUserId() + ", ";
                    }
                }
            }
        } catch (Exception e) {
            Logger.getLogger(Consultas.class.getName()).log(Level.SEVERE, null, e);
        }
        if (candidatosAsignados.length() > 2) {
            return candidatosAsignados.substring(0, candidatosAsignados.length() - 2);
        } else {
            return null;
        }

    }

    /**
     *
     * @return
     */
    public Boolean getSelected() {
        return selected;
    }

    /**
     *
     * @param selected
     */
    public void setSelected(Boolean selected) {
        this.selected = selected;
    }

    /**
     *
     * @return
     */
    public Boolean getHayTramite() {
        return hayTramite;
    }

    /**
     *
     * @param hayTramite
     */
    public void setHayTramite(Boolean hayTramite) {
        this.hayTramite = hayTramite;
    }

    /**
     *
     * @return
     */
    public String getCedula() {
        return cedula;
    }

    /**
     *
     * @param cedula
     */
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    /**
     *
     * @return
     */
    public String getNumeroTramite() {
        return numeroTramite;
    }

    /**
     *
     * @param numeroTramite
     */
    public void setNumeroTramite(String numeroTramite) {
        this.numeroTramite = numeroTramite;
    }

    /**
     *
     * @return
     */
    public List<HistoricTaskInstance> getTareas() {
        return tareas;
    }

    /**
     *
     * @param tareas
     */
    public void setTareas(List<HistoricTaskInstance> tareas) {
        this.tareas = tareas;
    }

    /**
     *
     * @return
     */
    public List<Observaciones> getObsList() {
        return obsList;
    }

    /**
     *
     * @param obsList
     */
    public void setObsList(List<Observaciones> obsList) {
        this.obsList = obsList;
    }

    /**
     *
     * @return
     */
    public HistoricTaskInstance getHtinst() {
        return htinst;
    }

    /**
     *
     * @param htinst
     */
    public void setHtinst(HistoricTaskInstance htinst) {
        this.htinst = htinst;
    }

    /**
     *
     * @return
     */
    public List<HistoricoTramites> getHts() {
        return hts;
    }

    /**
     *
     * @param hts
     */
    public void setHts(List<HistoricoTramites> hts) {
        this.hts = hts;
    }

    /**
     *
     * @return
     */
    public HistoricoTramites getHs() {
        return hs;
    }

    /**
     *
     * @param hs
     */
    public void setHs(HistoricoTramites hs) {
        this.hs = hs;
    }

    /**
     *
     * @return
     */
    public CatEnte getEnteEncontrado() {
        return enteEncontrado;
    }

    /**
     *
     * @param enteEncontrado
     */
    public void setEnteEncontrado(CatEnte enteEncontrado) {
        this.enteEncontrado = enteEncontrado;
    }

    /**
     *
     * @return
     */
    public List<CatEnte> getEnteList() {
        return enteList;
    }

    /**
     *
     * @param enteList
     */
    public void setEnteList(List<CatEnte> enteList) {
        this.enteList = enteList;
    }

    /**
     *
     * @return
     */
    public String getClaveCat() {
        return claveCat;
    }

    /**
     *
     * @param claveCat
     */
    public void setClaveCat(String claveCat) {
        this.claveCat = claveCat;
    }

    public Integer getTipoC() {
        return tipoC;
    }

    public void setTipoC(Integer tipoC) {
        this.tipoC = tipoC;
    }

    public StreamedContent getImageProcessInstance() {
        return imageProcessInstance;
    }

    public void setImageProcessInstance(StreamedContent imageProcessInstance) {
        this.imageProcessInstance = imageProcessInstance;
    }

}
