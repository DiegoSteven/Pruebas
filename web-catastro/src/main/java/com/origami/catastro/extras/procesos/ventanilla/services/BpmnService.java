/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos.ventanilla.services;

import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.entities.Observaciones;
import com.modulo.catastro.entities.view.*;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.models.TareaVariable;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/**
 * @author anava
 */

@Stateless
@Dependent
public class BpmnService implements Serializable {
    private static final long serialVersionUID = 1L;

    @Inject
    private RestService service;
    @Inject
    private UserSession session;

    public HistoricoTramites findHistoricoTramite(Long idTramite) {
        try {
            HistoricoTramites ac = (HistoricoTramites) service.methodPOST(null, SisVars.wsBpmn.concat("bpmn/consulta/tramite/" + idTramite), HistoricoTramites.class);
            return ac;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Observaciones> buscarObservacionesTramite(Long idTramite) {
        try {
            HistoricoTramites ht = new HistoricoTramites(idTramite);
            ht.setId(idTramite);
            List<Observaciones> ac = (List<Observaciones>) service.methodListPOST(ht, SisVars.wsBpmn.concat("process/admin/observaciones"), Observaciones[].class);
            System.out.println("Observaciones id Tramite: " + idTramite + " Existe observaciones " + (ac != null ? ac.size() : 0));
            return ac;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Persona buscarPersonaSol(Long idPersona) {
        if (idPersona == null) {
            return null;
        }
        Persona persona = new Persona(idPersona);
        return (Persona) service.methodPOST(persona, SisVars.wsAdministrativo.concat("cliente/consultar"), Persona.class);
    }

    public SolicitudServicioDto buscarSolictud(Long referenciaId) {
        try {
            SolicitudServicioDto s = new SolicitudServicioDto();
            s.setId(referenciaId);
            SolicitudServicioDto ac = (SolicitudServicioDto) service.methodPOST(s, SisVars.wsInterna.concat("solicitudServicio/listar-id"), SolicitudServicioDto.class);
            if (ac != null) {
                ac.setPersonaSolicitante(this.buscarPersonaSol(ac.getSolicitante()));
                ac.setDetalles(buscarSolicitudDetalles(ac));
                System.out.println(ac.getDetalles());
            }
            return ac;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public SolicitudServicio cargarDatosSolicitudById(Long id) {
        try {

            BusquedaModel busqueda =  BusquedaModel.builder("SolicitudServicio")
                    .where("id", id).unicoResultado(Boolean.TRUE).build();

            SolicitudServicio solicitudServicio = (SolicitudServicio) this.service.methodPOST(busqueda,
                    SisVars.wsInterna.concat("busquedas/findBy"), SolicitudServicio.class);
            return solicitudServicio;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private List<SolicitudDetalle> buscarSolicitudDetalles(SolicitudServicioDto solicitud) {
        try {
            BusquedaModel filterLazy = BusquedaModel.builder("SolicitudDetalle")
                    .where("solicitud.id", solicitud.getId()).where("estado", "ACTIVO").where("tipo", "COMUNICACION")
                    .ignoreFiled("servicio").ignoreFiled("solicitud")
                    .gson(true).unicoResultado(false).build();
            filterLazy.setDistinct(Boolean.FALSE);
            List<SolicitudDetalle> detalle = (List<SolicitudDetalle>) service.methodListPOST(filterLazy, SisVars.wsInterna.concat("busquedas/findBy"), SolicitudDetalle[].class);
            return detalle;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }


    public String completarTarea(Tarea tarea) {
        try {
            tarea.getTramite().setObservacionesCollection(null);
            tarea.getTramite().setHistoricoTramiteDetCollection(null);
            String ac = (String) service.methodPOST(tarea, SisVars.wsBpmn.concat("process/completar/tarea"), String.class);
            System.out.println("Respuesta de completar tarea " + ac);
            if ("COMPLETE TASK FAILURE".equals(ac)) {
                return "Tarea no fue completada con exito";
            } else {
                return "Tarea fue completada con exito";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Observaciones guardarObservacion(TareasActivas tareaSeleccionada) {
        try {
            Tarea tarea = new Tarea();
            tarea.setFechaFin(null);
            tarea.setFechaInicio(null);
            HistoricoTramites h = new HistoricoTramites();
            h.setIdProceso(tareaSeleccionada.getTramite().getIdProceso());
            h.setTramite(tareaSeleccionada.getSolicitudServicio().getTramite());
            h.setId(tareaSeleccionada.getId());
            tarea.setTramite(h);
            tarea.getTramite().setHistoricoTramiteDetCollection(null);
            tarea.getTramite().setObservacionesCollection(null);
            tarea.getTramite().setSolicitante(null);
            tarea.setObservacionUsuario(this.session.getNameUser());
            tarea.setObservacion(tareaSeleccionada.getObservacion());
            tarea.setTaskDefinitionKey(tareaSeleccionada.getTaskDefKey());
            tarea.setProcessInstanceID(tareaSeleccionada.getProcInstId());
            tarea.setTaskId(tareaSeleccionada.getTaskId());
            tarea.setTaskName(tareaSeleccionada.getName());
            HashMap ac = (HashMap) service.methodPOST(tarea, SisVars.wsBpmn.concat("process/historicoTramite/guardarObservacion"), HashMap.class);
            System.out.println("Observacion " + ac);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Object getVariable(TareasActivas tareaSeleccionada, String varName) {
        try {
            Object ac = service.methodGET(SisVars.wsBpmn.concat("process/admin/variable/tramite/" + tareaSeleccionada.getProcInstId() + "/" + varName), Object.class);
            System.out.println("Tarea " + tareaSeleccionada.getProcInstId() + " Variable " + varName + " value " + ac);
            return ac;
        } catch (Exception e) {
            return null;
        }
    }

    public TareaVariable tareasXusuario(TareaVariable tareaVariable) {
        return (TareaVariable) service.methodPOST(tareaVariable, SisVars.wsBpmn + "process/tareasXusuario", TareaVariable.class);
    }


}
