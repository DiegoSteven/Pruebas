/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.cementerios;

import com.origami.catastro.services.impl.SeriveceOtrasBases;
import com.origami.common.util.JsfUtil;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.entities.AclRol;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.geotx.model.TransaccionDataCommand;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.activiti.engine.runtime.ProcessInstance;

/**
 *
 * @author eduar
 */
@Named
@ViewScoped
public class IniciarTramiteCementerio extends BpmManageBeanBaseRoot {

    private static final Logger LOG = Logger.getLogger(IniciarTramiteCementerio.class.getName());

    @Inject
    private CatastroServices cs;
    @Inject
    private SeriveceOtrasBases quipux;

    private GeDepartamento dptoDibujante;
    private AclRol rolDibujante;
    private AclUser dibujante;

    private GeDepartamento dptoRevisor;
    private AclRol rolRevisor;
    private AclUser revisor;

    private String mensaje;
    private String numTramite;
    private List<AclUser> revisores;
    private String transaccionSeleccionada;
    private List<TransaccionDataCommand> transacciones;
    private TransaccionDataCommand trasDataCommand;

    @PostConstruct
    public void initView() {
        try {
            this.initTransacciones();
            dptoDibujante = dptoRevisor = cs.getDptoByName("CATASTRO");
            rolRevisor = manager.find(AclRol.class, 217L);
            revisores = manager.findAll(com.origami.sgm.database.Querys.getListAclUserByRol,
                    new String[]{"idRol"}, new Object[]{217L});
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    private void initTransacciones() {
        transacciones = new java.util.ArrayList<>();
        transacciones.add(new TransaccionDataCommand("process_ingresarCementerio",
                "Ingreso de Registro en Cementerio", false, false,
                "Con este proceso se puede ingresar una bóveda, un nicho o un piso de un cementerio."));
    }

    public List<GeDepartamento> departamentosList() {
        return manager.findAllOrdered(GeDepartamento.class, new String[]{"nombre"}, new Boolean[]{true});
    }

    public List<AclRol> rolesDepartamentoListDibujante() {
        if (dptoDibujante != null) {
            return manager.findAll(com.origami.sgm.database.Querys.getListAclRolByDep,
                    new String[]{"departamento"}, new Object[]{dptoDibujante.getId()});
        } else {
            return null;
        }
    }

    public List<AclUser> userListDibujante() {
        if (rolDibujante != null) {
            return manager.findAll(com.origami.sgm.database.Querys.getListAclUserByRol,
                    new String[]{"idRol"}, new Object[]{rolDibujante.getId()});
        } else {
            return null;
        }
    }

    public List<AclRol> rolesDepartamentoListRevisor() {
        if (dptoRevisor != null) {
            return manager.findAll(com.origami.sgm.database.Querys.getListAclRolByDep,
                    new String[]{"departamento"}, new Object[]{dptoRevisor.getId()});
        } else {
            return null;
        }
    }

    public List<AclUser> userListRevisor() {
        if (rolRevisor != null) {
            return manager.findAll(com.origami.sgm.database.Querys.getListAclUserByRol,
                    new String[]{"idRol"}, new Object[]{216});
        } else {
            return null;
        }
    }

    public void iniciarTramite() {
        try {
            if (transaccionSeleccionada == null || transaccionSeleccionada.isEmpty()) {
                JsfUtil.addWarningMessage("Advertencia", "Debe seleccionar el tipo de trámite.");
                return;
            }
            if (dibujante == null || revisor == null) {
                JsfUtil.addWarningMessage("Advertencia", "Debe seleccionar un dibujante y un revisor.");
                return;
            }
            GeTipoTramite tipoTramite = this.getGeTipoTramiteByActivitiKey(transaccionSeleccionada);
            if (tipoTramite == null) {
                JsfUtil.addErrorMessage("Error", "Comuniquese con sistemas, proceso no disponible.");
                return;
            }

            if (com.origami.app.config.MainConfig.validarNumTramite) {
                if (!this.existeNumTramite()) {
                    JsfUtil.addErrorMessage("Error", "No existe trámite ingresado.");
                    return;
                }
            }

            HistoricoTramites ht;
            ht = this.registrarHistoricoTramites(tipoTramite, null, null, null, null, true);
            if (ht != null) {
                HashMap<String, Object> paramts = parameters(tipoTramite, ht);
                ProcessInstance pro = this.startProcessByDefinitionKey(tipoTramite.getActivitykey(), paramts);
                guardarObservaciones(ht, session.getNameUser(), "Inicio de Trámite", "Inicio");
                if (pro != null) {
                    LOG.log(Level.INFO, "Registrando tramite {0} numero de proceso activiti {1}", new Object[]{tipoTramite.getActivitykey(), pro.getId()});
                    ht.setCarpetaRep(numTramite);
                    ht.setIdProceso(pro.getId());
                    ht.setIdProcesoTemp(pro.getId());
                    this.actualizarHistoricoTramites(ht);
                    mensaje = "Trámite Número " + ht.getId() + " Iniciado Correctamete.";
                } else {
                    mensaje = "Proceso no iniciado.";
                }
            } else {
                mensaje = "Error al iniciar Tramites.";
            }
            JsfUtil.addInformationMessage("Info", mensaje);
            JsfUtil.redirectFaces("/vistaprocesos/cementerios/inventario.xhtml");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, mensaje, e);
        }
    }

    public boolean existeNumTramite() {
        if (numTramite == null || numTramite.trim().isEmpty()) {
            JsfUtil.addErrorMessage("Error", "Debe ingresar el número de trámite");
            return false;
        } else {
            try {
                com.origami.catastro.extras.models.Radicado find = quipux.getDataQuipux(numTramite);
                return find != null;
            } catch (Exception e) {
                JsfUtil.addErrorMessage("Error", "No se pudo verificar si existe el número de trámite");
                return true;
            }
        }
    }

    private HashMap<String, Object> parameters(GeTipoTramite tipoTramite, HistoricoTramites ht) {
        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put("descripcion", tipoTramite.getDescripcion());// NOMBRE DEL TRAMITE
        parametros.put("prioridad", 50);
        parametros.put("tramite", ht.getId());
        parametros.put("dibujante", dibujante.getUsuario());
        parametros.put("revisor", revisor.getUsuario());
        parametros.put("formEdicionGrafica", "/vistaprocesos/cementerios/edicionFlujo.xhtml");
        parametros.put("formEdicionAlfanumerica", "/vistaprocesos/cementerios/nuevoIngreso.xhtml");
        parametros.put("formRevision", "/vistaprocesos/cementerios/revisionFlujo.xhtml");
        return parametros;
    }

    public GeDepartamento getDptoDibujante() {
        return dptoDibujante;
    }

    public void setDptoDibujante(GeDepartamento dptoDibujante) {
        this.dptoDibujante = dptoDibujante;
    }

    public AclRol getRolDibujante() {
        return rolDibujante;
    }

    public void setRolDibujante(AclRol rolDibujante) {
        this.rolDibujante = rolDibujante;
    }

    public AclUser getDibujante() {
        return dibujante;
    }

    public void setDibujante(AclUser dibujante) {
        this.dibujante = dibujante;
    }

    public GeDepartamento getDptoRevisor() {
        return dptoRevisor;
    }

    public void setDptoRevisor(GeDepartamento dptoRevisor) {
        this.dptoRevisor = dptoRevisor;
    }

    public AclRol getRolRevisor() {
        return rolRevisor;
    }

    public void setRolRevisor(AclRol rolRevisor) {
        this.rolRevisor = rolRevisor;
    }

    public AclUser getRevisor() {
        return revisor;
    }

    public void setRevisor(AclUser revisor) {
        this.revisor = revisor;
    }

    public String getNumTramite() {
        return numTramite;
    }

    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    public List<AclUser> getRevisores() {
        return revisores;
    }

    public void setRevisores(List<AclUser> revisores) {
        this.revisores = revisores;
    }

    public String getTransaccionSeleccionada() {
        return transaccionSeleccionada;
    }

    public void setTransaccionSeleccionada(String transaccionSeleccionada) {
        this.transaccionSeleccionada = transaccionSeleccionada;
    }

    public List<TransaccionDataCommand> getTransacciones() {
        return transacciones;
    }

    public void setTransacciones(List<TransaccionDataCommand> transacciones) {
        this.transacciones = transacciones;
    }

    public TransaccionDataCommand getTrasDataCommand() {
        return trasDataCommand;
    }

    public void setTrasDataCommand(TransaccionDataCommand trasDataCommand) {
        this.trasDataCommand = trasDataCommand;
    }

}
