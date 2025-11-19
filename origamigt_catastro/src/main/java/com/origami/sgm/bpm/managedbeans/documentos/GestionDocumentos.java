package com.origami.sgm.bpm.managedbeans.documentos;

import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

/**
 *
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class GestionDocumentos extends BpmManageBeanBaseRoot implements Serializable {

    @jakarta.inject.Inject
    private Entitymanager manager;
    private HistoricoTramites tramite;
    private Long numTramite = null;
    private boolean existe = false;
    private HashMap<String, Object> params;
    private String url, instance;
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @PostConstruct
    protected void load() {
        params = new HashMap<>();

    }

    /**
     *
     */
    public void buscar() {
        try {
            if (numTramite != null) {
                tramite = (HistoricoTramites) manager.find(Querys.getHistoricoTramiteById, new String[]{"id"}, new Object[]{numTramite});
                if (tramite == null) {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El tramite que desea buscar, no existe");
                    return;
                }
                if (tramite != null && !tramite.getEstado().equalsIgnoreCase("pendiente")) {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El tramite que desea buscar debe estar pendiente");
                } else {
                    existe = true;
                    if (tramite.getIdProcesoTemp() != null) {
                        instance = tramite.getIdProcesoTemp();
                    } else if (tramite.getIdProceso() != null) {
                        instance = tramite.getIdProceso();
                    } else {
                        instance = null;
                    }
                }
            } else {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "Debe ingresar un # Tramite valido");
            }

        } catch (Exception e) {
            Logger.getLogger(GestionDocumentos.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void cargarDocumento() {/*
        try {
            if (this.getFiles() != null && !this.getFiles().isEmpty()) {
                if (carpeta != null && instance != null) {
                    if (this.getCmis () != null) {
                        if (tramite.getTipoTramite().getDisparador() != null) {
                            folder = this.getCmis().getFolder(tramite.getTipoTramite().getDisparador().getCarpeta());
                        } else {
                            folder = this.getCmis().getFolder(tramite.getTipoTramite().getCarpeta());
                        }
                        if (subcarpeta) {
                            folder = this.getCmis().getFolder(tramite.getCarpetaRep());
//                            for (CmisObject c : folder.getChildren()) {
//                                if (c!=null && c.getType().getLocalName().equalsIgnoreCase("folder")) {
//                                    if (c.getName().equalsIgnoreCase(carpeta)) {
//                                        folder = this.getCmis().getFolderByID(c.getId());
//                                        break;
//                                    }
//                                }
//                            }
                        }
                        if (folder == null) {
                            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El tramite no tiene una carpeta asociada para la carga de documentos");
                            return;
                        }
                        for (Archivo f : this.getFiles()) {
                            data = this.leerArchivo(f.getRuta());
                            doc = this.getCmis().createDocument(folder, f.getNombre(), f.getTipo(), data);
                            f.setUrl(url + doc.getId());
                            if (f.getTipo() != null) {
                                this.getProcessEngine().getTaskService().createAttachment(f.getTipo(), null, instance, f.getNombre(), "Archivo Adjunto de tarea " + (new Date()).getTime() + "(" + instance + ")" + f.getNombre(), f.getUrl());
                            } else {
                                this.getProcessEngine().getTaskService().createAttachment("url", null, instance, f.getNombre(), "Archivo Adjunto de tarea " + (new Date()).getTime() + "(" + instance + ")" + f.getNombre(), f.getUrl());
                            }
                        }
                        existe = false;
                        com.origami.common.util.JsfUtil.addInformationMessage( "Nota", "Se asociaron " + this.getFiles().size() + " documentos al tramite #" + tramite.getId());
                    } else {
                        com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "No es posible cargar los documentos");
                    }
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El tramite no tiene una carpeta asociada para la carga de documentos");
                }
            } else {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "Debe ingresar un documento");
            }
        } catch (Exception e) {
            Logger.getLogger(GestionDocumentos.class.getName()).log(Level.SEVERE, null, e);
        }*/
    }

    /**
     *
     * @return
     */
    public HistoricoTramites getTramite() {
        return tramite;
    }

    /**
     *
     * @param tramite
     */
    public void setTramite(HistoricoTramites tramite) {
        this.tramite = tramite;
    }

    /**
     *
     * @return
     */
    public Long getNumTramite() {
        return numTramite;
    }

    /**
     *
     * @param numTramite
     */
    public void setNumTramite(Long numTramite) {
        this.numTramite = numTramite;
    }

    /**
     *
     * @return
     */
    public boolean getExiste() {
        return existe;
    }

    /**
     *
     * @param existe
     */
    public void setExiste(boolean existe) {
        this.existe = existe;
    }

}
