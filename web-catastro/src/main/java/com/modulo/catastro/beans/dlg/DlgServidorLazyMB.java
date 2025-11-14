/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.modulo.catastro.beans.dlg;

import com.modulo.catastro.entities.models.Usuario;
import com.modulo.catastro.lazy.LazyModelWS;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.models.RespuestaWs;
import com.modulo.catastro.models.configuracion.Servidor;
import com.modulo.catastro.models.session.Persona;
import com.modulo.catastro.models.session.ServidorDatos;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.procesos.ventanilla.models.Cargo;
import com.origami.catastro.extras.procesos.ventanilla.models.TareaVariable;
import com.origami.catastro.extras.procesos.ventanilla.services.AppServices;
import com.origami.catastro.extras.procesos.ventanilla.services.BpmnService;
import com.origami.catastro.extras.procesos.ventanilla.services.TalentoHumanoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.PrimeFaces;
import org.primefaces.event.RowEditEvent;
import org.primefaces.event.SelectEvent;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/**
 * @author Administrator
 */
@Named
@ViewScoped
public class DlgServidorLazyMB implements Serializable {

    private static final Logger LOG = Logger.getLogger(DlgServidorLazyMB.class.getName());

    public static final long serialVersionUID = 1l;

    @Inject
    private UserSession us;
    @Inject
    private ServletSession ss;
    @Inject
    private TalentoHumanoService talentoHumanoService;
    @Inject
    private BpmnService bpmnService;
    @Inject
    private AppServices appServices;

    private LazyModelWS<Cargo> lazyA;
    private List<ServidorDatos> servidoresDatos;
    private LazyModelWS<Servidor> lazy;
    private LazyModelWS<Persona> personas;

    private BusquedaModel filterLazy;
    private Servidor select;
    private Persona solicitante;

    private Boolean listaServidores;
    private Boolean consultarTareas;
    private String requiereCiudadanos;

    @PostConstruct
    public void init() {

        String filtro_inactivos = "";
        solicitante = new Persona();
        lazyA = new LazyModelWS<>(Cargo[].class, new BusquedaModel("Cargo"), us.getToken(), us.getName_user());

        if (ss.getParametros() != null && ss.getParametros().get("UNIDAD") != null) {
            filtro_inactivos = String.valueOf(ss.getParametros().get("filtro_inactivos"));//1 true 0false
        }
        listaServidores = Boolean.FALSE;
        if (ss.getParametros() != null && ss.getParametros().get("TODOS") != null) {
            listaServidores = Boolean.TRUE;//1 true 0false
        }
        if (ss.getParametros() != null && ss.getParametros().get("consultarTareas") != null) {
            consultarTareas = Boolean.TRUE;
        } else {
            consultarTareas = Boolean.FALSE;
        }
        consultarTareas = Boolean.FALSE; // se agrega porque demora muchísimo

        filterLazy = new BusquedaModel("Servidor");
        filterLazy.setDistinct(Boolean.FALSE);
        lazy = new LazyModelWS<>(Servidor[].class, filterLazy, us.getToken(), us.getName_user(), SisVars.wsAdministrativo);
        if (!filtro_inactivos.equals("SI")) {
            lazy.addFilter("estado", SisVars.estadoActivo);
        }
        if (listaServidores) {
            lazy = new LazyModelWS<>(Servidor[].class, filterLazy, us.getToken(), us.getName_user());
            lazyA = new LazyModelWS<>(Cargo[].class, filterLazy, us.getToken(), us.getName_user());
        }

        lazy.setLoadFunction(item -> {

            item.setCargo(talentoHumanoService.buscarAccionPersonalServidor(item.getId()));
            if (consultarTareas) {
                Usuario u = appServices.consultarUsuarioXpersona(item.getPersona().getId());
                if (u != null) {
                    item.setTareaAsignada(bpmnService.tareasXusuario(new TareaVariable(u.getUsuario())));
                }
            }
            return item;
        });

        lazy.addOrder("persona.nombreCompleto", "ASC");
        ss.agregarParametro("filtro_inactivos", "NO");

        try {
            if (us.getServidor().getUnidadAdministrativaID() != null) {
                servidoresDatos = talentoHumanoService.servidoresXunidad(us.getServidor().getUnidadAdministrativaID());
                if (consultarTareas) {
                    if (Utils.isNotEmpty(servidoresDatos)) {
                        for (ServidorDatos sd : servidoresDatos) {
                            Usuario u = appServices.consultarUsuarioXpersona(sd.getPersonaID());
                            if (u != null) {
                                sd.setTareaAsignada(bpmnService.tareasXusuario(new TareaVariable(u.getUsuario())));
                            }
                        }
                    }

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        personas = new LazyModelWS<>(Persona[].class, BusquedaModel.builder("Persona").distinct(Boolean.FALSE).order("id", "ASC").build(), us.getToken(), us.getName_user(), SisVars.wsAdministrativo);
        personas.addFilter("estado", true);

        String[] listaRequiereCiudadanos = FacesContext.getCurrentInstance()
                .getExternalContext().getRequestParameterValuesMap().get("ciudadanos");

        List<String> reqCiudadano = Arrays.asList(listaRequiereCiudadanos);
        requiereCiudadanos = reqCiudadano.get(0);
    }

    public void closeSer(Servidor s) {
        PrimeFaces.current().dialog().closeDynamic(s);
    }

    public void closeServidorDatos(ServidorDatos sd) {
        Servidor s = new Servidor();
        s.setId(sd.getId());
        s.setPersona(new Persona(sd.getPersonaID(), sd.getIdentificacion(), sd.getNombres(), sd.getApellidos()));
        PrimeFaces.current().dialog().closeDynamic(s);
    }

    public void closePersona(Persona p) {
        Servidor s = new Servidor();

        s.setPersona(p);
        PrimeFaces.current().dialog().closeDynamic(s);
    }

    public void buscarSolicitante() {
        try {
            if (Utils.isNotEmptyString(solicitante.getNumIdentificacion())) {
                if (solicitante.getNumIdentificacion().length() > 9) {
                    solicitante = appServices.buscarPersona(new Persona(solicitante.getNumIdentificacion()));
                    if (solicitante != null) {
                        JsfUtil.messageInfo(null, "Se ha consultado a la persona", "");
                    } else {
                        solicitante = new Persona();
                        JsfUtil.messageError(null, "No se encontró información de la identificación ingresada", "");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Exception " + e.getMessage());
        }
    }

    public void selectSolicitante(SelectEvent event) {
        Persona persona = (Persona) event.getObject();
        solicitante = persona;
    }

    public List<ServidorDatos> getServidoresDatos() {
        return servidoresDatos;
    }

    public void guardarSolicitante() {
        try {

            if (Utils.isEmptyString(solicitante.getNumIdentificacion()) || Utils.isEmptyString(solicitante.getNombreCompleto())) {
                JsfUtil.addErrorMessage("Error", "Debe llenar el número de cédula y buscar a la persona.");
                return;
            }

            if (Utils.isEmptyString(solicitante.getCorreo())) {
                JsfUtil.addErrorMessage("Error", "Debe llenar todos los campos obligatorios que contienen *.");
                return;
            }

            guardar(solicitante, SisVars.wsAdministrativo);
            Servidor s = new Servidor();
            s.setPersona(solicitante);
            solicitante = new Persona();
            PrimeFaces.current().dialog().closeDynamic(s);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected Long guardar(Object obj, String url) {
        RespuestaWs rw = appServices.guardarEntity(obj, url);
        if (rw != null && rw.getId() != null) {
            return rw.getId();
        } else {
            JsfUtil.addErrorMessage("Servicio", "Intente nuevamente");
        }
        return null;
    }

    public void onRowEdit(RowEditEvent<Persona> event) {
        try {
            Persona st = event.getObject();
            appServices.guardarEntity(st, SisVars.wsAdministrativo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onRowCancel(RowEditEvent<Persona> event) {
    }

    public void setServidoresDatos(List<ServidorDatos> servidoresDatos) {
        this.servidoresDatos = servidoresDatos;
    }

    public LazyModelWS<Cargo> getLazyA() {
        return lazyA;
    }

    public void setLazyA(LazyModelWS<Cargo> lazyA) {
        this.lazyA = lazyA;
    }

    public LazyModelWS<Servidor> getLazy() {
        return lazy;
    }

    public void setLazy(LazyModelWS<Servidor> lazy) {
        this.lazy = lazy;
    }

    public LazyModelWS<Persona> getPersonas() {
        return personas;
    }

    public void setPersonas(LazyModelWS<Persona> personas) {
        this.personas = personas;
    }

    public BusquedaModel getFilterLazy() {
        return filterLazy;
    }

    public void setFilterLazy(BusquedaModel filterLazy) {
        this.filterLazy = filterLazy;
    }

    public Servidor getSelect() {
        return select;
    }

    public void setSelect(Servidor select) {
        this.select = select;
    }

    public Persona getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Persona solicitante) {
        this.solicitante = solicitante;
    }

    public Boolean getListaServidores() {
        return listaServidores;
    }

    public void setListaServidores(Boolean listaServidores) {
        this.listaServidores = listaServidores;
    }

    public Boolean getConsultarTareas() {
        return consultarTareas;
    }

    public void setConsultarTareas(Boolean consultarTareas) {
        this.consultarTareas = consultarTareas;
    }

    public String getRequiereCiudadanos() {
        return requiereCiudadanos;
    }

    public void setRequiereCiudadanos(String requiereCiudadanos) {
        this.requiereCiudadanos = requiereCiudadanos;
    }
}
