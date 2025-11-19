package com.origami.censocat.managedbeans;

import com.origami.censocat.restful.EstadoMovil;
import com.origami.censocat.service.catastro.PredioEjb;
import com.origami.censocat.service.ordenes.OrdenService;
import com.origami.common.util.BusquedaModel;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.common.util.managedbeans.OtsUtil;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatParroquia;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.ordentrabajo.OrdenDet;
import com.origami.sgm.entities.ordentrabajo.OrdenTrabajo;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

/**
 *
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class RevisionOts extends OtsUtil implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private PredioEjb preds;
    @Inject
    private UserSession sess;
    private Map<String, Object> params;
    @Inject
    private ServletSession ss;
    @Inject
    private Entitymanager manager;
    @Inject
    private OrdenService ots;
    @Inject
    private CatastroServices catas;

    private List<CatParroquia> parroquias;
    private List<AclUser> usuarios;
    private BaseLazyDataModel<OrdenDet> ordenes;
    private BaseLazyDataModel<OrdenTrabajo> ordenesUsuario;
    private OrdenTrabajo orden, ordenReprogramada;
    private String horaSalida, horaRegreso;

    /**
     *
     */
    @PostConstruct
    protected void load() {
        if (sess != null) {
            orden = new OrdenTrabajo();
            ordenes = new BaseLazyDataModel<>(OrdenDet.class, "id", "DESC");
            ordenesUsuario = new BaseLazyDataModel<>(OrdenTrabajo.class, "fecIni", "DESC");
            ordenesUsuario.addFilter("responsable.usuario:Equal", sess.getName_user());
            parroquias = manager.findAll(CatParroquia.class);
            usuarios = catas.getUser(new GeDepartamento(2L));
//                ordenes.addFilter("numOrden", Long.parseLong((String) sess.getVarTemp()));
        }
    }

    /**
     *
     * @param dt
     */
    public void editar(OrdenDet dt) {
        if (dt.getPredio() != null) {
            params = new HashMap();
            params.put("numPredio", dt.getPredio().getNumPredio());
            params.put("idPredio", dt.getPredio().getId());
            params.put("edit", true);
            ss.setParametros(params);
            com.origami.common.util.JsfUtil.redirect("/faces/vistaprocesos/catastro/fichaPredial.xhtml");
        } else {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El detalle de la orden debe ser procesada, para poder revisarla");
        }
    }

    /**
     *
     * @param dt
     */
    public void revisar(OrdenDet dt) {
        try {
            if (!dt.getEstadoDet().equals(EstadoMovil.CENSADA)) {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "La orden no ha sido realizada por el investigador.");
                return;
            }
            if (!dt.getEstado()) {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El detalle de la orden esta inactiva.");
                return;
            }
            params = new HashMap<>();
            params.put("idDetOrden", dt.getId());
            ss.setParametros(params);
            com.origami.common.util.JsfUtil.redirect("/faces/vistaprocesos/catastro/ordenes/revisionPredio.xhtml");
        } catch (Exception e) {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El detalle de la orden debe ser procesada, para poder revisarla");
        }
    }

    public void ver(OrdenTrabajo ot) {
        if (ot != null) {
            orden = ot;
        }
    }

    public void registrarRegreso(OrdenTrabajo ot) {
        if (ot != null) {
            orden = ot;
            orden.setHoraRegreso(new Date());
            horaSalida = new SimpleDateFormat("HH:mm").format(orden.getHoraSalida());
            horaRegreso = new SimpleDateFormat("HH:mm").format(orden.getHoraRegreso());
            JsfUtil.update("frmRegistroHora");
        }
    }

    public void guardarRegistroRegreso() {
        if (horaSalida == null || horaRegreso == null) {
            JsfUtil.addInformationMessage("Advertencia", "Debe registrar las horas para continuar");
            return;
        }
        try {
            SimpleDateFormat formato = new SimpleDateFormat("HH:mm");
            orden.setHoraSalida(formato.parse(horaSalida));
            orden.setHoraRegreso(formato.parse(horaRegreso));
            orden.setEstadoOt("C");
            OrdenTrabajo og = ots.guardarOrden(orden);
            if (og != null) {
                JsfUtil.addInformationMessage("Nota", "Orden # " + og.getNumOrden() + ", se ha actualizado correctamente con hora de regreso de : " + new SimpleDateFormat("HH:mm").format(og.getHoraRegreso()));
            }
        } catch (Exception e) {
            e.printStackTrace();
            JsfUtil.addErrorMessage("Error", "Error del Sistema");
        }
    }

    public void reprogramarOrden(OrdenTrabajo ot) {
        ordenReprogramada = ot;
        ordenReprogramada.setEstadoOt("RP");
        orden = new OrdenTrabajo();
        orden = Utils.clone(ot);
        orden.setId(null);
        orden.setFecIni(null);
        orden.setFecFin(null);
        orden.setEstadoOt("P");
        Collection<OrdenDet> temp = Utils.clone(ot.getOrdenDetCollection());
        if (Utils.isNotEmpty(temp)) {
            for (OrdenDet o : temp) {
                o.setId(null);
            }
        }
        orden.setOrdenDetCollection(temp);
    }

    public Boolean puedeGenerarOrden(LocalDate fechaDeseada) {
        LocalDate hoy = LocalDate.now();
        LocalDate proximoDomingo = hoy.with(TemporalAdjusters.next(DayOfWeek.SUNDAY));
        LocalDate proximoDomingoSemanaSiguiente = proximoDomingo.plusWeeks(1);
        if (hoy.getDayOfWeek().getValue() > DayOfWeek.THURSDAY.getValue()) {
            return false;
        } else if (hoy.getDayOfWeek().getValue() >= DayOfWeek.MONDAY.getValue() && hoy.getDayOfWeek().getValue() <= DayOfWeek.THURSDAY.getValue() && fechaDeseada.isAfter(proximoDomingo)) {
            return true;
        } else if (hoy.getDayOfWeek().getValue() == DayOfWeek.FRIDAY.getValue() && fechaDeseada.isAfter(proximoDomingoSemanaSiguiente)) {
            return true;
        } else {
            return false;
        }
    }

    public void guardarOrdenReprogramada() {
        if (orden.getFecIni() == null || orden.getFecFin() == null) {
            JsfUtil.addWarningMessage("Advertencia", "Debe establecer la fecha de inicio y fin");
            return;
        }
        if (orden.getFecIni().compareTo(ordenReprogramada.getFecIni()) <= 0) {
            JsfUtil.addWarningMessage("Advertencia", "La fecha de inicio debe ser mayor a la Orden a reprogramar");
            return;
        }

        BusquedaModel model = BusquedaModel.builder("OrdenTrabajo")
                .where("responsable.id", orden.getResponsable().getId())
                .where("fecIni", BusquedaModel.WhereCondition.gte(orden.getFecIni()))
                .where("estadoOt", BusquedaModel.WhereCondition.in(Arrays.asList("P", "A")))
                .build();
        List<OrdenTrabajo> orders = manager.findAll(model, OrdenTrabajo[].class);

        Boolean puedeGenerar = Boolean.FALSE;
        if (orders != null) {
            for (OrdenTrabajo ot : orders) {
                if (ot.getParroquia().getId().equals(orden.getParroquia().getId()) && ot.getFecIni().compareTo(orden.getFecIni()) >= 0
                        && ot.getResponsable().getId().equals(orden.getId())) {
                    puedeGenerar = Boolean.TRUE;
                }
            }
        }
        if (!puedeGenerar) {
            if (!puedeGenerarOrden(orden.getFecIni().toInstant().atZone(ZoneId.systemDefault()).toLocalDate())) {
                JsfUtil.addWarningMessage("Advertencia", "No se puede generar nueva Orden de Trabajo fuera del tiempo límite");
                return;

            }
        }
        ots.guardarOrden(ordenReprogramada);
        OrdenTrabajo og = ots.guardarOrden(orden, (List<OrdenDet>) orden.getOrdenDetCollection());
        if (og != null) {
            com.origami.common.util.JsfUtil.addInformationMessage("Nota", "Orden # " + og.getNumOrden() + ", creada satisfactoriamente");
            JsfUtil.update("frmOrdenes");
            JsfUtil.executeJS("PF('dlgNuevo').hide()");
        }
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
            JsfUtil.update("frmRegistroHora");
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

    /**
     *
     */
    public void reprocesarPropietarios() {
        preds.reprocesarPropietarios();
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<OrdenDet> getOrdenes() {
        return ordenes;
    }

    /**
     *
     * @param ordenes
     */
    public void setOrdenes(BaseLazyDataModel<OrdenDet> ordenes) {
        this.ordenes = ordenes;
    }

    /**
     *
     * @return
     */
    public UserSession getSess() {
        return sess;
    }

    /**
     *
     * @param sess
     */
    public void setSess(UserSession sess) {
        this.sess = sess;
    }

    /**
     *
     * @return
     */
    public ServletSession getSs() {
        return ss;
    }

    /**
     *
     * @param ss
     */
    public void setSs(ServletSession ss) {
        this.ss = ss;
    }

    public BaseLazyDataModel<OrdenTrabajo> getOrdenesUsuario() {
        return ordenesUsuario;
    }

    public void setOrdenesUsuario(BaseLazyDataModel<OrdenTrabajo> ordenesUsuario) {
        this.ordenesUsuario = ordenesUsuario;
    }

    public OrdenTrabajo getOrden() {
        return orden;
    }

    public void setOrden(OrdenTrabajo orden) {
        this.orden = orden;
    }

    public List<CatParroquia> getParroquias() {
        return parroquias;
    }

    public void setParroquias(List<CatParroquia> parroquias) {
        this.parroquias = parroquias;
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

    public OrdenTrabajo getOrdenReprogramada() {
        return ordenReprogramada;
    }

    public void setOrdenReprogramada(OrdenTrabajo ordenReprogramada) {
        this.ordenReprogramada = ordenReprogramada;
    }

    public List<AclUser> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<AclUser> usuarios) {
        this.usuarios = usuarios;
    }

}
