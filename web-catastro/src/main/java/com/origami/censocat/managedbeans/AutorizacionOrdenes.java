/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.censocat.managedbeans;

import com.modulo.catastro.entities.CatParroquia;
import com.modulo.catastro.entities.ordentrabajo.OrdenTrabajo;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.origami.app.AppConfig;
import com.origami.censocat.service.ordenes.OrdenService;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * @author MICHAEL-PC
 */
@Named
@ViewScoped
public class AutorizacionOrdenes implements Serializable {

    @Inject
    protected UserSession sess;
    @Inject
    protected AppConfig config;
    @Inject
    protected ServletSession ss;
    @Inject
    protected Entitymanager manager;
    @Inject
    protected OrdenService ots;

    protected List<CatParroquia> parroquias;
    protected BaseLazyDataModel<OrdenTrabajo> ordenes;
    protected BaseLazyDataModel<OrdenTrabajo> ordenesAutorizadas;
    protected OrdenTrabajo orden;
    private String horaSalida, horaRegreso;

    @PostConstruct
    protected void load() {
        if (!JsfUtil.isAjaxRequest()) {
            if (sess != null) {
                ordenes = new BaseLazyDataModel<>(OrdenTrabajo.class, "id", "DESC");
                ordenes.addFilter("estadoOt", "P");

                ordenesAutorizadas = new BaseLazyDataModel<>(OrdenTrabajo.class, "fecIni", "DESC");
                ordenesAutorizadas.addFilter("estadoOt", Arrays.asList("A", "F", "C"));
                parroquias = manager.findAll(CatParroquia.class);
                orden = new OrdenTrabajo();
            }
        }
    }

    public void ver(OrdenTrabajo ot) {
        if (ot != null) {
            orden = ot;
        }
    }

    public void autorizar(OrdenTrabajo ot) {
        ot.setFechaAutorizacion(new Date());
        ot.setEstadoOt("A"); // AUTORIZADO
        ot.setHoraSalida(new Date());
        OrdenTrabajo og = ots.guardarOrden(ot);
        if (og != null) {
            JsfUtil.addInformationMessage("Nota", "Orden # " + og.getNumOrden() + ", se ha autorizado correctamente con hora de salida de: " + new SimpleDateFormat("HH:mm").format(og.getHoraSalida()));
            JsfUtil.update("frmOrdenes");
        }
    }

    public void noAutorizar(OrdenTrabajo ot) {
        ot.setEstadoOt("NA"); // NO AUTORIZADO
        OrdenTrabajo og = ots.guardarOrden(ot);
        if (og != null) {
            JsfUtil.addInformationMessage("Nota", "Orden # " + og.getNumOrden() + ", no se ha autorizado");
            JsfUtil.update("frmOrdenes");
        }
    }

    public void cerrarOrdenTrabajo(OrdenTrabajo ot) {
        orden = ot;
        horaSalida = new SimpleDateFormat("HH:mm").format(orden.getHoraSalida());
        if (orden != null) {
            horaRegreso = new SimpleDateFormat("HH:mm").format(orden.getHoraRegreso());
        }
    }

    public void guardarCierreOrden() {
        try {
            SimpleDateFormat formato = new SimpleDateFormat("HH:mm");
            orden.setHoraSalida(formato.parse(horaSalida));
            orden.setHoraRegreso(formato.parse(horaRegreso));
            orden.setEstadoOt("C");
            OrdenTrabajo og = ots.guardarOrden(orden);
            if (og != null) {
                JsfUtil.addInformationMessage("Nota", "Orden # " + og.getNumOrden() + ", se completado y actualizado correctamente");
                JsfUtil.update("frmOrdenes");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isValid(String strHora) {
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        try {
            LocalTime.parse(strHora, timeFormatter);
        } catch (DateTimeParseException e) {
            return false;
        }
        return true;
    }

    public void validarHora(Boolean hSalida) {
        Boolean b;
        if (hSalida) {
            b = isValid(horaSalida);
        } else {
            b = isValid(horaRegreso);
        }
        if (!b) {
            if (hSalida) {
                horaSalida = null;
                if (orden.getHoraSalida() != null) {
                    horaSalida = new SimpleDateFormat("HH:mm").format(orden.getHoraSalida());
                }
            } else {
                horaRegreso = null;
            }
            JsfUtil.addWarningMessage("Advertencia", "Ingrese correctamente la hora solicitada");
            JsfUtil.update("frmCierreOrden");
        }
    }

    public List<CatParroquia> getParroquias() {
        return parroquias;
    }

    public void setParroquias(List<CatParroquia> parroquias) {
        this.parroquias = parroquias;
    }

    public BaseLazyDataModel<OrdenTrabajo> getOrdenes() {
        return ordenes;
    }

    public void setOrdenes(BaseLazyDataModel<OrdenTrabajo> ordenes) {
        this.ordenes = ordenes;
    }

    public OrdenTrabajo getOrden() {
        return orden;
    }

    public void setOrden(OrdenTrabajo orden) {
        this.orden = orden;
    }

    public BaseLazyDataModel<OrdenTrabajo> getOrdenesAutorizadas() {
        return ordenesAutorizadas;
    }

    public void setOrdenesAutorizadas(BaseLazyDataModel<OrdenTrabajo> ordenesAutorizadas) {
        this.ordenesAutorizadas = ordenesAutorizadas;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getHoraRegreso() {
        return horaRegreso;
    }

    public void setHoraRegreso(String horaRegreso) {
        this.horaRegreso = horaRegreso;
    }

}
