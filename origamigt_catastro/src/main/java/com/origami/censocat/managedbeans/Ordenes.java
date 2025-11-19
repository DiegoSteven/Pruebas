/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.managedbeans;

import com.origami.app.AppConfig;
import com.origami.app.config.SisVars;
import com.origami.censocat.querys.Querys;
import com.origami.censocat.restful.EstadoMovil;
import com.origami.censocat.restful.JsonUtils;
import com.origami.censocat.service.ordenes.OrdenService;
import com.origami.common.models.ReporteInspeccion;
import com.origami.common.util.BusquedaModel;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.common.util.Variables;
import com.origami.common.util.managedbeans.OtsUtil;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.ordentrabajo.OrdenDet;
import com.origami.sgm.entities.ordentrabajo.OrdenTrabajo;
import com.origami.sgm.geo.GeodataService;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.lazymodels.CatPredioLazy;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.barcelona.domain.Document;

import java.io.Serializable;
import java.math.BigInteger;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador que permite la seleccion de predios que seran agregados a la
 * orden de trabajo.
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class Ordenes extends OtsUtil implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *
     */
    protected static final Logger LOG = Logger.getLogger(Ordenes.class.getName());

    /**
     *
     */
    protected OrdenTrabajo orden;

    /**
     *
     */
    protected OrdenDet det;

    /**
     *
     */
    protected Collection<OrdenDet> dets,
            /**
             *
             */
            pendientes;

    /**
     *
     */
    protected CatPredioLazy predios;

    /**
     *
     */
    protected String zona,
            /**
             *
             */
            manzana,
            /**
             *
             */
            sector;

    /**
     *
     */
    @jakarta.inject.Inject
    protected Entitymanager manager;

    /**
     *
     */
    @jakarta.inject.Inject
    protected OrdenService ots;

    /**
     *
     */
    @jakarta.inject.Inject
    protected CatastroServices catas;

    /**
     *
     */
    protected BaseLazyDataModel<OrdenTrabajo> ordenes;

    /**
     *
     */
    protected List<CatCiudadela> urbanizaciones;

    /**
     *
     */
    protected List<CatParroquia> parroquias;

    /**
     *
     */
    protected List<String> ciudadelas;

    /**
     *
     */
    protected List<CatPredio> spredios = null;

    /**
     *
     */
    protected List<AclUser> usuarios;

    /**
     *
     */
    protected JsonUtils json;

    /**
     *
     */
    @Inject
    protected UserSession sess;

    /**
     *
     */
    @Inject
    protected AppConfig config;
    @Inject
    protected GeodataService geodataService;

    @Inject
    protected ServletSession ss;

    private Date fechaDesde1;
    private Date fechaHasta1;
    private Date fechaDesde2;
    private Date fechaHasta2;
    private Date fechaDesde3;
    private Date fechaHasta3;
    private AclUser responsable1;
    private AclUser responsable2;
    private AclUser responsable3;
    private String director;
    private String claveCatastral;
    private Integer distancia = 100;

    protected BaseLazyDataModel<OrdenTrabajo> ordenesPendientes;

    /**
     *
     */
    @PostConstruct
    protected void load() {
        if (sess != null) {
            ordenes = new BaseLazyDataModel<>(OrdenTrabajo.class, "numOrden", "DESC");
            ordenes.addFilter("estadoOt:notEqual", EstadoMovil.INACTIVO);
            ordenesPendientes = new BaseLazyDataModel<>(OrdenTrabajo.class, "id", "DESC");
            ordenesPendientes.addFilter("estadoOt", "P");
            usuarios = catas.getUser(new GeDepartamento(2L));
            parroquias = manager.findAll(CatParroquia.class);
            orden = new OrdenTrabajo();
            director = catas.nombreUsuarioByRol(Variables.DIRECTOR_CATASTRO);
        }
    }

    public void buscarClave() {
        if (claveCatastral != null) {
            if (claveCatastral.trim().length() > 0) {
                ordenes = new BaseLazyDataModel<>(OrdenTrabajo.class, "numOrden", "DESC");
                ordenes.addFilter("estadoOt:notEqual", EstadoMovil.INACTIVO);
                ordenes.addFilter("ordenDetCollection.predio.claveCat:contains", "%" + claveCatastral + "%");
            }
        }
    }

    /**
     *
     */
    public void buscar() {
        if (zona != null && !zona.isEmpty() && sector != null && !sector.isEmpty() && manzana != null && !manzana.isEmpty() && orden.getParroquia() != null) {
            try {
                predios = new CatPredioLazy();
                predios.addFilter("estado", "A");
                predios.addFilter("parroquia", orden.getParroquia().getCodNac());
                predios.addFilter("zona", Short.valueOf(zona));
                predios.addFilter("sector", Short.valueOf(sector));
                predios.addFilter("mz", Short.valueOf(manzana));
            } catch (NumberFormatException numberFormatException) {
                LOG.log(Level.SEVERE, "Buscar Predios", numberFormatException);
            }
        } else {
            JsfUtil.addErrorMessage("Error", "Debe seleccionar los datos de ubicacion respectivos");
            predios = new CatPredioLazy();
            predios.addFilter("estado", "A");
        }
    }

    /**
     *
     */
    public void reasignar() {
        try {
            if (orden.getResponsable() != null) {
                if (manager.persist(orden) != null) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Orden No. " + orden.getNumOrden() + ", reasignada a " + orden.getResponsable().getUsuario());
                }
            }
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error", "Ha ocurrido un error al reasignar la orden " + e.getMessage());
        }
    }

    /**
     *
     * @param ot
     */
    public void ver(OrdenTrabajo ot) {
        if (ot != null) {
            orden = ot;
            orden.setFecAct(new Date());
            zona = orden.getZona();
            sector = orden.getSector();
            manzana = orden.getMz();
        } else {
            zona = "0";
            sector = "0";
            manzana = "0";
            orden = new OrdenTrabajo();
            orden.setSector("0");
            orden.setMz("0");
            orden.setCdla("0");
            orden.setSolar("0");
            orden.setMzdiv("0");
            orden.setEstado(Boolean.TRUE);
            orden.setFecCre(new Date());
            det = new OrdenDet();
            det.setFecCre(new Date());
            det.setEstado(Boolean.TRUE);
            dets = new ArrayList<>();
        }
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

    /**
     *
     */
    public void selecPredios() {
        json = new JsonUtils();
        try {
            if (orden.getActividades() == null) {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "Debe Ingresar las actividades a realizar");
                return;
            }
            if (orden.getActividades().trim().length() <= 1) {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "Debe Ingresar las actividades a realizar");
                return;
            }
            if (Utils.isEmpty(spredios)) {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "Debe seleccionar los predios que seran parte de la Orden");
                return;
            }

            int cont = 0;
            AclUser sup = null;
            if (orden.getFecIni() != null && orden.getFecFin() != null && orden.getResponsable() != null && orden.getParroquia() != null) {
//                List<OrdenTrabajo> orders = (List<OrdenTrabajo>) manager.getEntityManager()
//                        .createQuery("SELECT ot FROM OrdenTrabajo ot WHERE ot.responsable.id = :user AND ot.fecIni >= :fec AND ot.estadoOt IN ('P','A')")
//                        .setParameter("user", orden.getResponsable().getId())
//                        .setParameter("fec", orden.getFecIni()).getResultList();

                BusquedaModel model = BusquedaModel.builder("OrdenTrabajo")
                        .where("responsable.id", orden.getResponsable().getId())
                        .where("fecIni", new BusquedaModel.WhereCondition(BusquedaModel.WhereCondition.ComparatorOp.GE.name(), Arrays.asList(orden.getFecIni())))
                        .where("estadoOt", Arrays.asList("P", "A"))
                        .build();
                List<OrdenTrabajo> orders = manager.findAll(model, OrdenTrabajo[].class);


//                Boolean puedeGenerar = Boolean.FALSE;
//                if (orders != null) {
//                    for (OrdenTrabajo ot : orders) {
//                        if (ot.getParroquia().getId().equals(orden.getParroquia().getId()) && ot.getFecIni().compareTo(orden.getFecIni()) >= 0
//                                && ot.getResponsable().getId().equals(orden.getId())) {
//                            puedeGenerar = Boolean.TRUE;
//                        }
//                    }
//                }
//                if (!puedeGenerar) {
//                    if (!puedeGenerarOrden(orden.getFecIni().toInstant().atZone(ZoneId.systemDefault()).toLocalDate())) {
//                        JsfUtil.addWarningMessage("Advertencia", "No se puede generar nueva Orden de Trabajo fuera del tiempo límite");
//                        return;
//                    }
//                }
                if (sess.getUserId() != null) {
                    sup = manager.find(AclUser.class,
                            sess.getUserId());
                    if (sup == null) {
                        com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El supervisor de la orden debe estar asociado");
                        return;
                    } else {
                        orden.setSupervisor(sup);
                    }
                    orden.setUsrCre(sess.getNameUser());
                    if (org.apache.commons.lang3.math.NumberUtils.isNumber(zona)) {
                        orden.setZona(zona);
                    }
                    if (org.apache.commons.lang3.math.NumberUtils.isNumber(sector)) {
                        orden.setSector(sector);
                    }
                    if (org.apache.commons.lang3.math.NumberUtils.isNumber(manzana)) {
                        orden.setMz(manzana);
                    }
                }
                orden.setEstadoOt(EstadoMovil.PENDIENTE);
                for (CatPredio p : spredios) {
                    if (existe(p)) {
                        cont++;
                        com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El predio " + p.getNumPredio() + ", esta asignado a una orden de trabajo");
                        return;
                    }
//                    if (p.getEscrituraLinderos() != null && p.getEscrituraLinderos().getCanton() != null) {
//                        p.getEscrituraLinderos().getCanton().setCatParroquiaCollection(null);// no cargar la collection y parroquias.
//                    }
                    if (p.getCatEscrituraCollection() != null) {
                        List<CatEscritura> escTemp = new ArrayList<>();
                        for (CatEscritura ce : p.getCatEscrituraCollection()) {
//                            if (ce.getCanton() != null && ce.getCanton().getCatParroquiaCollection() != null) {
//                                ce.getCanton().setCatParroquiaCollection(null);
//                            }
//                            if (ce.getExtras() != null) {
//                                if (ce.getExtras().getProvincia() != null) {
//                                    ce.getExtras().getProvincia().setCatCantonCollection(null);
//                                }
//                            }
                            escTemp.add(ce);
                        }
                        p.setCatEscrituraCollection(escTemp);// no cargar la collection y parroquias.
                    }
                    det = new OrdenDet();
                    det.setEstado(Boolean.TRUE);
                    det.setFecCre(new Date());
                    predioJs(p);
                    det.setDatoRef(json.generarJson(p));
                    det.setNumPredio(p.getNumPredio().longValue());
                    det.setPredio(p);
                    det.setEstadoDet(EstadoMovil.PENDIENTE);
                    dets.add(det);
                }
                OrdenTrabajo ot = ots.guardarOrden(orden, (List<OrdenDet>) dets);
                if (ot != null) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Nota", "Orden # " + ot.getNumOrden() + ", creada satisfactoriamente");
                    JsfUtil.update("frmOrdenes");
                    JsfUtil.executeJS("PF('dlgNuevo').hide()");
                    predios = null;
                }
            } else {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "Los campos marcados con * son obligatorios");

            }
        } catch (Exception e) {
            Logger.getLogger(Ordenes.class
                    .getName()).log(Level.SEVERE, null, e);
        }
    }

    private void predioJs(CatPredio p) {
        List<CatPredioPropietario> pps = new LinkedList<>();
        p.getCatPredioPropietarioCollection().stream().map((pp) -> {
            if (pp.getEnte() != null) {
                pp.setEnte(null);
            }
            return pp;
        }).forEachOrdered((pp) -> {
            pps.add(pp);
        });
        p.setCatPredioPropietarioCollection(pps);
        List<CatPredioEdificacion> edfs = new ArrayList<>();
        if (Utils.isNotEmpty(p.getCatPredioEdificacionCollection())) {
            p.getCatPredioEdificacionCollection().stream().map((pp) -> {
                if (Utils.isNotEmpty(pp.getCatPredioEdificacionPropCollection())) {
                    pp.getCatPredioEdificacionPropCollection().stream().filter((cpEdfp) -> (cpEdfp.getProp().getCategoria() != null)).forEachOrdered((cpEdfp) -> {
                        cpEdfp.setIdCategoria(cpEdfp.getProp().getCategoria().getId());
                    });
                }
                return pp;
            }).forEachOrdered((pp) -> {
                edfs.add(pp);
            });
        }
        p.setCatPredioEdificacionCollection(edfs);
        List<CatPredioCultivo> cults = new ArrayList<>();

        if (Utils.isNotEmpty(p.getCatPredioCultivoCollection())) {
            p.getCatPredioCultivoCollection().stream().filter((cc) -> (cc.getTipo() != null && cc.getTipo().getHijo() != null)).map((cc) -> {
                CtlgItem item = manager.find(CtlgItem.class,
                        cc.getTipo().getHijo().longValue());
                if (item != null) {
                    cc.getTipo().setPadre(BigInteger.valueOf(item.getId()));
                }
                return cc;
            }).forEachOrdered((cc) -> {
                cults.add(cc);
            });
        }
        p.setCatPredioCultivoCollection(cults);
    }

    /**
     *
     */
    public void verOrdenesInterviniente() {
        if (orden.getResponsable() != null) {
            pendientes = manager.findAll(Querys.getDetOrdenes("orden.responsable.usuario", ":usuario"), new String[]{"usuario"}, new Object[]{orden.getResponsable().getUsuario()});
        } else {
            pendientes = null;
        }
    }

    /**
     *
     * @param ot
     */
    public void eliminarOrden(OrdenTrabajo ot) {
        if (ot != null) {
            try {
                for (OrdenDet ordenDet : ot.getOrdenDetCollection()) {
                    ordenDet.setEstado(Boolean.FALSE);
                    ordenDet.setEstadoDet(EstadoMovil.INACTIVO);
                    ordenDet.setObservaciones("Order Eliminada.");
                    this.manager.persist(ordenDet);
                }
                ot.setEstado(Boolean.FALSE);
                ot.setEstadoOt(EstadoMovil.INACTIVO);
                this.manager.persist(ot);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Orden Nula");
        }
    }

    public void printReport(String tipo, String tipoArchivo) {
        try {
            if (tipo.equals("C")) {
                if (fechaDesde1 == null || fechaHasta1 == null) {
                    fechaDesde1 = new Date();
                    fechaHasta1 = new Date();
//                    JsfUtil.addWarningMessage("Advertencia", "Los campos de fecha son obligatorios para continuar");
//                    return;
                }
            } else if (tipo.equals("OT")) {
                if (fechaDesde2 == null || fechaHasta2 == null) {
                    fechaDesde2 = new Date();
                    fechaHasta2 = new Date();
//                    JsfUtil.addWarningMessage("Advertencia", "Los campos de fecha son obligatorios para continuar");
//                    return;
                }
            } else if (tipo.equals("OU")) {
                if (fechaDesde3 == null || fechaHasta3 == null) {
                    fechaDesde3 = new Date();
                    fechaHasta3 = new Date();
//                    JsfUtil.addWarningMessage("Advertencia", "Los campos de fecha son obligatorios para continuar");
//                    return;
                }
            }
            ss.borrarDatos();
            ss.instanciarParametros();
            ss.agregarParametro("DIRECTOR", this.director);
            if (tipo.equals("C")) {
                if (responsable1 != null) {
                    ss.agregarParametro("RESPONSABLE", responsable1.getId());
                }
                ss.agregarParametro("FECHA_DESDE", fechaDesde1);
                ss.agregarParametro("FECHA_HASTA", fechaHasta1);
                ss.setNombreReporte("reporteCronogramaOrdenesTrabajo");

            } else if (tipo.equals("OT")) {
                if (responsable2 != null) {
                    ss.agregarParametro("RESPONSABLE", responsable2.getId());
                }
                ss.agregarParametro("FECHA_DESDE", fechaDesde2);
                ss.agregarParametro("FECHA_HASTA", fechaHasta2);
                ss.setNombreReporte("reporteOrdenesTrabajo");
            } else if (tipo.equals("OU")) {
                List<OrdenTrabajo> ordenesTrab;
                BusquedaModel model =  new BusquedaModel();
                if (responsable3 != null) {
                    ss.agregarParametro("RESPONSABLE", responsable3.getId());
                   /* ordenesTrab = (List<OrdenTrabajo>) manager.getEntityManager()
                   .createQuery("SELECT ot FROM OrdenTrabajo ot WHERE ot.fecIni BETWEEN :f1 AND :f2 AND ot.responsable.id = :user AND ot.estadoOt = 'A' ORDER BY ot.fecIni")
                            .setParameter("f1", fechaDesde3)
                            .setParameter("f2", fechaHasta3)
                            .setParameter("user", responsable3.getId()).getResultList();*/
                    model = BusquedaModel.builder("OrdenTrabajo")
                            .where("responsable.id", orden.getResponsable().getId())
                            .where("fecIni", BusquedaModel.WhereCondition.between(fechaDesde3, fechaHasta3))
                            .where("estadoOt", Arrays.asList("A")).order("fecIni", "ASC")
                            .build();
                } else {
                    /*ordenesTrab = (List<OrdenTrabajo>) manager.getEntityManager()
                    .createQuery("SELECT ot FROM OrdenTrabajo ot WHERE ot.fecIni BETWEEN :f1 AND :f2 AND ot.estadoOt = 'A' ORDER BY ot.fecIni")
                            .setParameter("f1", fechaDesde3)
                            .setParameter("f2", fechaHasta3).getResultList();*/
                    model = BusquedaModel.builder("OrdenTrabajo")
                            .where("responsable.id", orden.getResponsable().getId())
                            .where("fecIni", BusquedaModel.WhereCondition.between(fechaDesde3, fechaHasta3))
                            .where("estadoOt", Arrays.asList("A"))
                            .order("fecIni", "ASC")
                            .build();
                }
                ordenesTrab = manager.findAll(model, OrdenTrabajo[].class);
                HashMap<String, String> imagenes = new HashMap<>();
                if (ordenesTrab != null) {
                    List edificaciones = new ArrayList();
                    for (OrdenTrabajo o : ordenesTrab) {
                        for (OrdenDet odt : o.getOrdenDetCollection()) {
                            CatPredio predioActual = odt.getPredio();
                            String url = geodataService.getUrlPredioImage(predioActual.getClaveCat(), predioActual.getPropiedadHorizontal());
                            imagenes.put(predioActual.getClaveCat(), url.concat("/distancia/100"));
                            CatPredio predioAnterior = new CatPredio();
                            if (Utils.isNotEmpty(predioAnterior.getCatPredioEdificacionCollection())
                                    || Utils.isNotEmpty(predioActual.getCatPredioEdificacionCollection())) {
                                if (Utils.isEmpty(predioAnterior.getCatPredioEdificacionCollection())) {
                                    predioAnterior.setCatPredioEdificacionCollection(new ArrayList<>());
                                }
                                if (Utils.isEmpty(predioActual.getCatPredioEdificacionCollection())) {
                                    predioActual.setCatPredioEdificacionCollection(new ArrayList<>());
                                }
                                int sizeAnt = predioAnterior.getCatPredioEdificacionCollection().size();
                                int sizeAct = predioActual.getCatPredioEdificacionCollection().size();
                                boolean isAct = true;
                                List<CatPredioEdificacion> catPredioEdificacionCollection = (List<CatPredioEdificacion>) predioActual.getCatPredioEdificacionCollection();
                                if (sizeAnt > sizeAct) {
                                    isAct = false;
                                    catPredioEdificacionCollection = (List<CatPredioEdificacion>) predioAnterior.getCatPredioEdificacionCollection();
                                }
                                catPredioEdificacionCollection.sort((CatPredioEdificacion o1, CatPredioEdificacion o2) -> {
                                    return o1.getNoEdificacion().compareTo(o2.getNoEdificacion());
                                });
                                for (CatPredioEdificacion e : catPredioEdificacionCollection) {
                                    CatPredioEdificacion ec = null;
                                    ReporteInspeccion ed = new ReporteInspeccion();
                                    if (isAct) {
                                        ec = buscarEdf(e.getNoEdificacion(), predioActual.getCatPredioEdificacionCollection());
                                        ed.setNoEdifi(new Document("Número de Bloque:", (ec.getNoEdificacion() == null ? "" : ec.getNoEdificacion() + ""), (e.getNoEdificacion() == null ? "" : e.getNoEdificacion() + "")));
                                        ed.setNoPisos(new Document("Nro. Pisos:", (ec.getNumPisos() == null ? "" : ec.getNumPisos() + ""), (e.getNumPisos() == null ? "" : e.getNumPisos() + "")));
                                        ed.setEstCons(new Document("Estado de Conservación:", (ec.getEstadoConservacion() == null ? "" : ec.getEstadoConservacion().getValor()), (e.getEstadoConservacion() == null ? "" : e.getEstadoConservacion().getValor())));
                                        ed.setEdadCon(new Document("Edad de Conservación:", (ec.getEdadConstruccion() == null ? "" : ec.getEdadConstruccion() + ""), (e.getEdadConstruccion() == null ? "" : e.getEdadConstruccion() + "")));
                                        ed.setValEdif(new Document("Valor Bloque:", (ec.getExtras().getAvaluo() == null ? "" : ec.getExtras().getAvaluo() + ""), (e.getExtras().getAvaluo() == null ? "" : e.getExtras().getAvaluo() + "")));
                                        ed.setProps(new LinkedList<>());
                                        if (Utils.isNotEmpty(e.getCatPredioEdificacionPropCollection())) {
                                            for (CatPredioEdificacionProp ep : new ArrayList<>(e.getCatPredioEdificacionPropCollection())) {
                                                if (Boolean.TRUE.equals(ep.getEstado())) {
                                                    CatPredioEdificacionProp epa = buscarEdfProp(ep.getProp().getCategoria().getId(), ep.getProp().getId(), ec.getCatPredioEdificacionPropCollection());
                                                    ed.getProps().add(new Document(ep.getProp().getCategoria().getNombre(), epa.getProp().getNombre(), ep.getProp().getNombre()));
                                                }
                                            }
                                        }
                                    } else {
                                        ec = buscarEdf(e.getNoEdificacion(), predioAnterior.getCatPredioEdificacionCollection());
                                        ed.setNoEdifi(new Document("Número de Bloque:", (e.getNoEdificacion() == null ? "" : e.getNoEdificacion() + ""), (ec.getNoEdificacion() == null ? "" : ec.getNoEdificacion() + "")));
                                        ed.setNoPisos(new Document("Nro. Pisos:", (e.getNumPisos() == null ? "" : e.getNumPisos() + ""), (ec.getNumPisos() == null ? "" : ec.getNumPisos() + "")));
                                        ed.setEstCons(new Document("Estado de Conservación:", (e.getEstadoConservacion() == null ? "" : e.getEstadoConservacion().getValor()), (ec.getEstadoConservacion() == null ? "" : ec.getEstadoConservacion().getValor())));
                                        ed.setEdadCon(new Document("Edad de Conservación:", (e.getEdadConstruccion() == null ? "" : e.getEdadConstruccion() + ""), (ec.getEdadConstruccion() == null ? "" : ec.getEdadConstruccion() + "")));
                                        ed.setValEdif(new Document("Valor Bloque:", (e.getExtras().getAvaluo() == null ? "" : e.getExtras().getAvaluo() + ""), (ec.getExtras().getAvaluo() == null ? "" : ec.getExtras().getAvaluo() + "")));
                                        ed.setProps(new LinkedList<>());
                                        if (Utils.isNotEmpty(e.getCatPredioEdificacionPropCollection())) {
                                            for (CatPredioEdificacionProp ep : new ArrayList<>(e.getCatPredioEdificacionPropCollection())) {
                                                if (Boolean.TRUE.equals(ep.getEstado())) {
                                                    CatPredioEdificacionProp epa = buscarEdfProp(ep.getProp().getCategoria().getId(), ep.getProp().getId(), ec.getCatPredioEdificacionPropCollection());
                                                    ed.getProps().add(new Document(ep.getProp().getCategoria().getNombre(), ep.getProp().getNombre(), epa.getProp().getNombre()));
                                                }
                                            }
                                        }
                                    }
                                    edificaciones.add(ed);
                                }
                            }
                        }
                    }
                }
                ss.agregarParametro("HASH_IMAGEN", imagenes);
                ss.agregarParametro("FECHA_DESDE", fechaDesde3);
                ss.agregarParametro("FECHA_HASTA", fechaHasta3);
                if (distancia == null) {
                    distancia = 100;
                }
                if (distancia <= 0) {
                    distancia = 100;
                }
                ss.agregarParametro("DISTANCIA", distancia);
                ss.agregarParametro("API_GEOSERVER", SisVars.getPathGeoApi());

                ss.setNombreReporte("reporteOrdenesTrabajoCroquis");
            }
            ss.setNombreSubCarpeta("catastro");
            if (sess.getUsuario() == null || sess.getUsuario().getEnte() == null) {
                AclUser u = manager.find(AclUser.class, sess.getUserId());
                CatEnte ente = u.getEnte();
                if (ente != null) {
                    u.setEnte(ente);
                }
                sess.setUsuario(u);
            }
            if (sess.getUsuario() == null) {
                ss.addParametro("PERSONA_PRINT", sess.getNombrePersonaLogeada());
            } else {
                if (sess.getUsuario().getEnte() == null) {
                    ss.addParametro("PERSONA_PRINT", sess.getNombrePersonaLogeada());
                } else {
                    ss.addParametro("PERSONA_PRINT", sess.getUsuario().getEnte().getNombreCompleto());
                }
            }

            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
            if (tipoArchivo.equals("pdf")) {
                ss.setContentType("pdf");
            } else {
                ss.setContentType("xlsx");
            }

            JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar reporte de usuario.", e);
        }

    }

    public void printOrdenTrabajo(String tipoArchivo, OrdenTrabajo orden) {
        try {
            ss.borrarDatos();
            ss.instanciarParametros();
            HashMap<String, String> imagenes = new HashMap<>();
            if (Utils.isNotEmpty(orden.getOrdenDetCollection())) {
                for (OrdenDet odt : orden.getOrdenDetCollection()) {
                    String url = geodataService.getUrlPredioImage(odt.getPredio().getClaveCat(), odt.getPredio().getPropiedadHorizontal());
                    imagenes.put(odt.getPredio().getClaveCat(), url.concat("/distancia/100"));
                }
            }
            ss.agregarParametro("HASH_IMAGEN", imagenes);
            ss.agregarParametro("ID_ORDEN", orden.getId());
            ss.setNombreReporte("reporteOrdenTrabajoDetalle");
            ss.setNombreSubCarpeta("catastro");
            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
//            ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
            if (tipoArchivo.equals("pdf")) {
                ss.setContentType("pdf");
            } else {
                ss.setContentType("xlsx");
            }
            JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar reporte de usuario.", e);
        }
    }

    private CatPredioEdificacion buscarEdf(Short noEdificacion, Collection<CatPredioEdificacion> catPredioEdificacionCollection) {
        if (Utils.isEmpty(catPredioEdificacionCollection)) {
            return new CatPredioEdificacion();
        }
        for (CatPredioEdificacion e : catPredioEdificacionCollection) {
            if (e.getNoEdificacion().equals(noEdificacion)) {
                return e;
            }
        }
        return new CatPredioEdificacion();
    }

    private CatPredioEdificacionProp buscarEdfProp(Long idCat, Long idProp, Collection<CatPredioEdificacionProp> edfProps) {
        if (Utils.isEmpty(edfProps)) {
            return new CatPredioEdificacionProp();
        }
        for (CatPredioEdificacionProp e : edfProps) {
            if (e.getProp().getCategoria().getId().equals(idCat)) {
                return e;
            }
        }
        return new CatPredioEdificacionProp();
    }

    /**
     *
     * @return
     */
    public OrdenTrabajo getOrden() {
        return orden;
    }

    /**
     *
     * @param orden
     */
    public void setOrden(OrdenTrabajo orden) {
        this.orden = orden;
    }

    /**
     *
     * @return
     */
    public OrdenDet getDet() {
        return det;
    }

    /**
     *
     * @param det
     */
    public void setDet(OrdenDet det) {
        this.det = det;
    }

    /**
     *
     * @return
     */
    public Collection<OrdenDet> getDets() {
        return dets;
    }

    /**
     *
     * @param dets
     */
    public void setDets(Collection<OrdenDet> dets) {
        this.dets = dets;
    }

    /**
     *
     * @return
     */
    public BaseLazyDataModel<OrdenTrabajo> getOrdenes() {
        return ordenes;
    }

    /**
     *
     * @param ordenes
     */
    public void setOrdenes(BaseLazyDataModel<OrdenTrabajo> ordenes) {
        this.ordenes = ordenes;
    }

    /**
     *
     * @return
     */
    public List<CatCiudadela> getUrbanizaciones() {
        return urbanizaciones;
    }

    /**
     *
     * @param urbanizaciones
     */
    public void setUrbanizaciones(List<CatCiudadela> urbanizaciones) {
        this.urbanizaciones = urbanizaciones;
    }

    /**
     *
     * @return
     */
    public CatPredioLazy getPredios() {
        return predios;
    }

    /**
     *
     * @param predios
     */
    public void setPredios(CatPredioLazy predios) {
        this.predios = predios;
    }

    /**
     *
     * @return
     */
    public List<String> getCiudadelas() {
        return ciudadelas;
    }

    /**
     *
     * @param ciudadelas
     */
    public void setCiudadelas(List<String> ciudadelas) {
        this.ciudadelas = ciudadelas;
    }

    /**
     *
     * @return
     */
    public List<CatPredio> getSpredios() {
        return spredios;
    }

    /**
     *
     * @param spredios
     */
    public void setSpredios(List<CatPredio> spredios) {
        this.spredios = spredios;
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

    /**
     *
     * @return
     */
    public Collection<OrdenDet> getPendientes() {
        return pendientes;
    }

    /**
     *
     * @param pendientes
     */
    public void setPendientes(Collection<OrdenDet> pendientes) {
        this.pendientes = pendientes;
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
    public String getZona() {
        return zona;
    }

    /**
     *
     * @param zona
     */
    public void setZona(String zona) {
        this.zona = zona;
    }

    /**
     *
     * @return
     */
    public String getManzana() {
        return manzana;
    }

    /**
     *
     * @param manzana
     */
    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    /**
     *
     * @return
     */
    public String getSector() {
        return sector;
    }

    /**
     *
     * @param sector
     */
    public void setSector(String sector) {
        this.sector = sector;
    }

    /**
     *
     * @return
     */
    public List<CatParroquia> getParroquias() {
        return parroquias;
    }

    /**
     *
     * @param parroquias
     */
    public void setParroquias(List<CatParroquia> parroquias) {
        this.parroquias = parroquias;
    }

    public Date getFechaDesde1() {
        return fechaDesde1;
    }

    public void setFechaDesde1(Date fechaDesde1) {
        this.fechaDesde1 = fechaDesde1;
    }

    public Date getFechaHasta1() {
        return fechaHasta1;
    }

    public void setFechaHasta1(Date fechaHasta1) {
        this.fechaHasta1 = fechaHasta1;
    }

    public Date getFechaDesde2() {
        return fechaDesde2;
    }

    public void setFechaDesde2(Date fechaDesde2) {
        this.fechaDesde2 = fechaDesde2;
    }

    public Date getFechaHasta2() {
        return fechaHasta2;
    }

    public void setFechaHasta2(Date fechaHasta2) {
        this.fechaHasta2 = fechaHasta2;
    }

    public BaseLazyDataModel<OrdenTrabajo> getOrdenesPendientes() {
        return ordenesPendientes;
    }

    public void setOrdenesPendientes(BaseLazyDataModel<OrdenTrabajo> ordenesPendientes) {
        this.ordenesPendientes = ordenesPendientes;
    }

    public Date getFechaDesde3() {
        return fechaDesde3;
    }

    public void setFechaDesde3(Date fechaDesde3) {
        this.fechaDesde3 = fechaDesde3;
    }

    public Date getFechaHasta3() {
        return fechaHasta3;
    }

    public void setFechaHasta3(Date fechaHasta3) {
        this.fechaHasta3 = fechaHasta3;
    }

    public AclUser getResponsable1() {
        return responsable1;
    }

    public void setResponsable1(AclUser responsable1) {
        this.responsable1 = responsable1;
    }

    public AclUser getResponsable2() {
        return responsable2;
    }

    public void setResponsable2(AclUser responsable2) {
        this.responsable2 = responsable2;
    }

    public AclUser getResponsable3() {
        return responsable3;
    }

    public void setResponsable3(AclUser responsable3) {
        this.responsable3 = responsable3;
    }

    public Integer getDistancia() {
        return distancia;
    }

    public void setDistancia(Integer distancia) {
        this.distancia = distancia;
    }

    public String getClaveCatastral() {
        return claveCatastral;
    }

    public void setClaveCatastral(String claveCatastral) {
        this.claveCatastral = claveCatastral;
    }

}
