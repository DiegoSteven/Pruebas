/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.app.config.SisVars;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.censocat.restful.JsonUtils;
import com.origami.common.service.PersonaService;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.common.util.ValidField;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.events.GenerarHistoricoPredioPost;
import com.origami.sgm.lazymodels.BaseLazyDataModelIb;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIForm;
import jakarta.faces.component.UIInput;
import jakarta.faces.component.visit.VisitContext;
import jakarta.faces.component.visit.VisitHint;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ComponentSystemEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Permite realizar el proceso de transferecia de dominio en dos pasos el
 * primero imprime la ficha de actualizacion catastral y despues de realiza el
 * acentamiento de la informacion.
 *
 * @author dfcalderio
 * @override Angel Navarro
 */
@Named(value = "transferenciaView")
@ViewScoped
public class TransferenciaDominio implements Serializable {

    /**
     * Variables de session del usuario logeado
     */
    @Inject
    protected UserSession sess;
    /**
     * Ejb transaccional de catastro
     */
    @Inject
    protected CatastroServices catastroService;
    /**
     * Manager Transaccional de hibernate
     */
    @Inject
    protected Entitymanager manager;
    /**
     * Cdi de session para almacenar datos temporales
     */
    @Inject
    protected ServletSession ss;

    /**
     * Evento para generar el historico del cambio de propietario.
     */
    @Inject
    protected Event<GenerarHistoricoPredioPost> eventHistorico;

    /**
     *
     */
    protected List<CatPredioPropietario> propietarios;

    /**
     *
     */
    protected List<CatPredioPropietario> propietariosNuevos;

    /**
     *
     */
    protected CatEscritura escritura;

    /**
     *
     */
    protected List<CatCanton> cantones;

    /**
     *
     */
    protected List<CatEscrituraPropietario> propietariosEscrituras;

    /**
     *
     */
    protected List<CatEscritura> escrituras;

    /**
     *
     */
    protected boolean addEscritura;

    /**
     *
     */
    protected CatPredio predio;

    /**
     *
     */
    protected Long idPredio;

    /**
     *
     */
    protected CtlgItem formaAdquisicion;

    /**
     *
     */
    protected String codigo;

    /**
     *
     */
    protected Integer idFact = null;
    /**
     * VALRIABLE PARA IDENTIFICAR LAS TRANFERENCIAS QUE SOLO FUERON IMPRESAS
     */
    protected Boolean imprimir = false;

    /**
     *
     */
    protected Boolean accionesDerechos = false;

    /**
     * Variable para almacenar JSon del predia anterior
     */
    protected String predioAnterior;
    /**
     * Variable para almacenar JSon del predia actual
     */
    protected String predioActual;

    /**
     *
     */
    protected String observacion;
    // CLASE PERMITE GENERAR UN JSOON DE   EL PREDIO

    /**
     *
     */
    protected JsonUtils js;

    /**
     * Variable para seleccionar al propietario que realiza la venta de acciones
     */
    private CatPredioPropietario propietarioSeleccionado;

    /**
     * Variable para seleccionar los propietarios que van a realizar la venta de
     * acciones
     */
    private List<CatPredioPropietario> propietariosSeleccionados;

    /**
     * Variable para agregar un nuevo propietario
     */
    private CatPredioPropietario nuevoPropietario;

    private BaseLazyDataModelIb<CiuCiudadano> ciudadanosLazy;

    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    @Inject
    private PersonaService personaService;

    private BigDecimal porcentajePosecionPropietarios;
    private BigDecimal porcentajePosecionNuevosPropietarios;

    /**
     * Inicializa las variables para realizar el proceso de transferecia de
     * dominio, si la variable 'imprimir' enviada por session es true quiere
     * decir que se va imprimir el formulario de actualizacion catastral, caso
     * contrario inicializa los datos para acentar la transferecnia.
     */
    @PostConstruct
    public void init() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                this.propietariosSeleccionados = new ArrayList<>();
                porcentajePosecionPropietarios = BigDecimal.ZERO;
                porcentajePosecionNuevosPropietarios = BigDecimal.ZERO;
                js = new JsonUtils();
                cantones = getCantones();
                ciudadanosLazy = new BaseLazyDataModelIb<>(CiuCiudadano.class, "ciuCedRuc");
                try {
                    if (sess != null) {
                        if (ss.getParametros() != null && ss.getParametros().get("idPredio") != null) {
                            idPredio = Long.parseLong(ss.getParametros().get("idPredio").toString());
                            if (idPredio == null) {
                                JsfUtil.redirectFaces("/vistaprocesos/catastro/predios.xhtml");
                            }
                            // CHEQUEMOS SI LA VARIABLE ES TRUE ENTONCES ES TEMPORAL Y
                            // RECIEN SE VA REALIZAR EL PROCESO DE CAMBIO
                            imprimir = Boolean.valueOf(ss.getParametros().get("imprimir") + "");
                            predio = new CatPredio();
                            predio = catastroService.getPredioId(idPredio);
                            nuevoPropietario = new CatPredioPropietario();

                            if (predio != null) {
                                predioAnterior = js.generarJson(predio);
                                propietarios = (List<CatPredioPropietario>) manager.findAll(Querys.getCatPropietariosByPredio, new String[]{"id"}, new Object[]{predio.getId()});
                                if (propietarios != null) {
                                    if (!imprimir) {
                                        propietarios.stream().filter(p -> (p.getEstaVendiendo())).forEachOrdered(p -> {
                                            if (!propietariosSeleccionados.contains(p)) {
                                                propietariosSeleccionados.add(p);
                                            }
                                        });
                                    } else {
                                        propietariosSeleccionados.addAll(propietarios);
                                    }
                                    actualizarPosecionATranferir();
                                }
                                if (Utils.isNotEmpty(propietariosSeleccionados)) {
                                    if (propietarios != null) {
                                        for (CatPredioPropietario cp : propietarios) {
                                            if (propietariosSeleccionados.contains(cp)) {
                                                propietariosSeleccionados.add(cp);
                                            }
                                        }
                                    }
                                }
                                propietariosNuevos = new LinkedList<>();
                                escritura = new CatEscritura();
                                escrituras = manager.findAll(Querys.getEscriturasByPredioDescId, new String[]{"idPredio"}, new Object[]{predio.getId()});
                                if (escrituras == null) {
                                    escrituras = new LinkedList<>();
                                }
                                if (!imprimir) {
                                    if (ss.tieneParametro("idTranferecnia")) {
                                        CatEscrituraPropietario escrituraPropietario = manager.find(CatEscrituraPropietario.class, ss.getParametro("idTranferecnia"));
                                        formaAdquisicion = escrituraPropietario.getFormaAdquisicion();
                                        observacion = escrituraPropietario.getObservaciones();
                                        escritura = escrituraPropietario.getEscritura();
                                        if (escritura != null) {
                                            escrituras.add(escritura);
                                        }
                                        propietariosNuevos = (List<CatPredioPropietario>) manager.findAll(Querys.getCatPropietarioByEscritura, new String[]{"idEscritura"}, new Object[]{escrituraPropietario.getEscritura().getIdEscritura()});
                                        // Busqueda propietarios que compran la misma acciones
                                        for (CatPredioPropietario propExistente : propietarios) {
                                            for (CatPredioPropietario nuevoProp : propietariosNuevos) {
                                                if (Objects.equals(nuevoProp.getCiuCedRuc(), propExistente.getCiuCedRuc())) {
                                                    nuevoProp.setPropeitarioAcciones(propExistente);
                                                }
                                            }
                                        }
                                    } else {
                                        propietariosNuevos = (List<CatPredioPropietario>) manager.findAll(Querys.getCatPropietariosByPredioTemp, new String[]{"id"}, new Object[]{predio.getId()});
                                        for (CatPredioPropietario pn : propietariosNuevos) {
                                            List<CatEscrituraPropietario> propietarioList = manager.findAll(Querys.getCatEscrituraPropietario, new String[]{"propietarioId"}, new Object[]{pn.getId()});
                                            pn.setCatEscrituraPropietarioList(propietarioList);
                                            if (Utils.isNotEmpty(pn.getCatEscrituraPropietarioList())) {
                                                formaAdquisicion = pn.getCatEscrituraPropietarioList().get(0).getFormaAdquisicion();
                                            }
                                        }
                                        List<CatEscritura> temp = manager.findFirstAndMaxResult(Querys.getEscriturasByPredioDescIdTemp, new String[]{"idPredio"}, new Object[]{predio.getId()}, 1, 1);
                                        if (Utils.isNotEmpty(temp)) {
                                            escritura = temp.get(0);
                                        }
                                    }
                                    this.updateCiudadanos();
                                    if (formaAdquisicion == null) {
                                        formaAdquisicion = predio.getFormaAdquisicion();
                                    }
                                    this.actualizarPosecionNuevo();
                                    this.validarTipoPropitario();
                                }
                            } else {
                                JsfUtil.redirectFaces("/vistaprocesos/catastro/predios.xhtml");
                            }
                        } else {
                            JsfUtil.redirectFaces("/vistaprocesos/catastro/predios.xhtml");
                        }
                    }

                } catch (NumberFormatException e) {
                    Logger.getLogger(TransferenciaDominio.class.getName()).log(Level.SEVERE, null, e);
                }
            }
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
    }

    private void validarTipoPropitario() {
        BigDecimal pp = BigDecimal.ZERO;
        for (CatPredioPropietario cp : propietarios) {
            pp = pp.add(cp.getPorcentajePosecion());
        }
        if (pp.compareTo(BigDecimal.valueOf(100L)) > 0) {
            pp = BigDecimal.valueOf(100L);
        }
        System.out.println(" this.porcentajePosecionNuevosPropietarios " + this.porcentajePosecionNuevosPropietarios + " suma acciones propitarios exisntes " + pp);
        CatPredioPropietario titular = null;
        Collections.sort(propietariosSeleccionados, (CatPredioPropietario p1, CatPredioPropietario p2) -> p1.getId().compareTo(p2.getId()));
        for (CatPredioPropietario cp : propietariosSeleccionados) {
            if (cp.getTipo().equals(new CtlgItem(60L))) {
                titular = cp;
                break;
            }
        }
    }

    /**
     * Procesa las acciones del nuevo propietario si las acciones son iguales al
     * del nuevo propietario entonces se inactivara al vendedor y se activa al
     * nuevo propietario, para el caso de acciones y derechos se raliza la resta
     * de las acciones compradas al propietario seleccionado para el caso que
     * haya mas de uno caso contrario toma al primero
     */
    public void transferenciaDominio() {
        try {
            predio.setFormaAdquisicion(formaAdquisicion);
            String cedulaAnterior = "";
            String propietarioAnterior = "";
            if (Utils.isEmpty(this.propietariosSeleccionados)) {
                JsfUtil.addWarningMessage("Advertencia!", "Debe selecciones por lo menos un propietario.");
                return;
            }
            // SI SOLO HAY UN PROPIETARIO DEJAMOS CORRER NORMAL Y VERIFICAMOS
            //EL PORCENTAJE DE ACCION QUE SE ESTA VENDIENDO PARA PROCESAR AL PROPIETARIO
            if (!this.chequearPorcentajesPosecionNuevosPropietarios()) {
                JsfUtil.addWarningMessage("Advertencia!", "Existen nuevos propietarios con porcentajes de posecion incorrectos. ");
                return;
            }
            if (this.porcentajePosecionPropietarios.compareTo(this.porcentajePosecionNuevosPropietarios) < 0) {
                JsfUtil.addWarningMessage("Advertencia!", "La suma de las nuevas acciones es mayor a la que se esta vendiendo.");
                return;
            }
            List<CatPredioPropietario> pstemp = new ArrayList(propietariosSeleccionados.size());
            // Se elimina registros repetidos si los hay
            for (CatPredioPropietario propExistente : propietariosSeleccionados) {
                if (!pstemp.contains(propExistente)) {
                    pstemp.add(propExistente);
                }
            }
            propietariosSeleccionados = pstemp;
            //Procesamos las acciones
            // Mayor a uno 
            System.out.println(predio.getClaveCat() + " Propietario seleccionado " + (this.propietariosSeleccionados.size()));
            int count = propietariosNuevos.size();
            // Recorrer los propietarios y ponerle en el transien y editar sobre ese registro
            if (count == 1) {
                // Cuando es un solo propietario
//<editor-fold defaultstate="collapsed" desc="Un solo Propietario Nuevo">
                CatPredioPropietario nuevoProp = propietariosNuevos.get(0);
                if (propietariosSeleccionados.size() == 1) {
                    // Un solo propietario seleccionado
                    CatPredioPropietario vendedor = propietariosSeleccionados.get(0);
                    vendedor.setPorcentajePosecion(vendedor.getPorcentajePosecion().subtract(nuevoProp.getPorcentajePosecion()));
                    System.out.println("propietariosSeleccionados.size() || vendedor.getPorcentajePosecion() " + vendedor.getPorcentajePosecion());
                    if (vendedor.getPorcentajePosecion().doubleValue() <= 0) {
                        vendedor.setEstado(EstadosPredio.INACTIVO);
                        vendedor.setObservaciones(vendedor.getObservaciones() == null ? "" : vendedor.getObservaciones() + " Venta de acciones en transferencia " + escritura.getIdEscritura() + "");
                        cedulaAnterior = nuevoProp.getCiuCedRuc();
                        propietarioAnterior = nuevoProp.getExtras().getNombresCompletos();
                    }
                    manager.update(vendedor);
                } else {
                    BigDecimal porcentajePosNue = BigDecimal.ZERO;
                    int idx = 0;
                    for (CatPredioPropietario propExist : propietariosSeleccionados) {
                        // Verificamos que porcentaje de posecion de los propietarios seleccionados no sea mayor al que nuevo
                        // En el primer recorrido validamos si el propietario queda porcentaje pendiente para continuar restando
                        if (idx > 0 && porcentajePosNue.doubleValue() > 0) {
                            if (propExist.getPorcentajePosecion().doubleValue() >= porcentajePosNue.doubleValue()) {
                                propExist.setPorcentajePosecion(propExist.getPorcentajePosecion().subtract(porcentajePosNue));
                            } else {
                                porcentajePosNue = porcentajePosNue.subtract(propExist.getPorcentajePosecion());
                                propExist.setPorcentajePosecion(BigDecimal.ZERO);
                            }
                        } else {
                            if (propExist.getPorcentajePosecion().doubleValue() >= nuevoProp.getPorcentajePosecion().doubleValue()) {
                                propExist.setPorcentajePosecion(propExist.getPorcentajePosecion().subtract(nuevoProp.getPorcentajePosecion()));
                            } else {
                                porcentajePosNue = nuevoProp.getPorcentajePosecion().subtract(propExist.getPorcentajePosecion());
                                propExist.setPorcentajePosecion(BigDecimal.ZERO);
                            }
                        }
                        idx++;
                        // Si el procentaje de propietario seleccionado esta en cero lo inactivamos
                        if (propExist.getPorcentajePosecion().doubleValue() <= 0) {
                            propExist.setEstado(EstadosPredio.INACTIVO);
                            cedulaAnterior = (cedulaAnterior.equals("") ? "" : cedulaAnterior + ", " + nuevoProp.getCiuCedRuc());
                            propietarioAnterior = propietarioAnterior.equals("") ? "" : propietarioAnterior + ", " + nuevoProp.getExtras().getNombresCompletos();
                        }
                        propExist.setObservaciones(propExist.getObservaciones() == null ? "" : propExist.getObservaciones() + " Venta de acciones en transferencia " + escritura.getIdEscritura() + "");
                        propExist.setEstaVendiendo(false);
                        manager.update(propExist);
                    }
                }
                propietarioExistente(nuevoProp);
                manager.update(nuevoProp);
//</editor-fold>
                // Finaliza un solo propietario
            } else {
                // Varios Propietarios
//<editor-fold defaultstate="collapsed" desc="Varios Propietarios Nuevos">
                for (CatPredioPropietario pn : propietariosNuevos) {
                    if (propietariosSeleccionados.size() == 1) {
                        CatPredioPropietario vendedor = propietariosSeleccionados.get(0);
                        vendedor.setPorcentajePosecion(vendedor.getPorcentajePosecion().subtract(pn.getPorcentajePosecion()));
                        if (vendedor.getPorcentajePosecion().doubleValue() == 0) {
                            vendedor.setEstado(EstadosPredio.INACTIVO);
                            vendedor.setObservaciones(vendedor.getObservaciones() == null ? "" : vendedor.getObservaciones() + " Venta de acciones en transferencia " + escritura.getIdEscritura() + "");
                            cedulaAnterior = pn.getCiuCedRuc();
                            propietarioAnterior = pn.getExtras().getNombresCompletos();
                        }
                        vendedor.setEstaVendiendo(false);
                        manager.update(vendedor);
                    } else {
                        BigDecimal porPosNue = pn.getPorcentajePosecion();
                        for (CatPredioPropietario ps : propietariosSeleccionados) {
                            if (pn.getPorcentajeTemp().doubleValue() == 0) {
                                continue;
                            }
                            porPosNue = ps.getPorcentajePosecion().subtract((pn.getPorcentajePosecion()));
                            ps.setPorcentajePosecion(porPosNue);
                            if (ps.getPorcentajePosecion().doubleValue() < 0) {
                                ps.setPorcentajePosecion(BigDecimal.ZERO);
                                pn.setPorcentajeTemp(porPosNue.abs());
                            }
                            if (ps.getPorcentajePosecion().doubleValue() == 0) {
                                ps.setEstado(EstadosPredio.INACTIVO);
                                cedulaAnterior = (cedulaAnterior.equals("") ? "" : cedulaAnterior + ", " + pn.getCiuCedRuc());
                                propietarioAnterior = propietarioAnterior.equals("") ? "" : propietarioAnterior + ", " + pn.getExtras().getNombresCompletos();
                            }
                            ps.setObservaciones(ps.getObservaciones() == null ? "" : ps.getObservaciones() + " Venta de acciones en transferencia " + escritura.getIdEscritura() + "");
                            ps.setEstaVendiendo(false);
                            manager.update(ps);
                        }
                    }
                    propietarioExistente(pn);
                    manager.update(pn);
                }
//</editor-fold>
                // FInaliza Varios Propietarios
            }
            actualizarAcritura();
            //Actualizamos el estado del propietario que compra
            List<CatPredioPropietario> name = (List<CatPredioPropietario>) manager.findAll(Querys.getCatPropietariosByPredio, new String[]{"id"}, new Object[]{predio.getId()});
            CatPredioPropietario propietarioTitular = null;
            Boolean existett = false;
            for (CatPredioPropietario pp : name) {
                if (propietarioTitular == null) {
                    propietarioTitular = pp;
                } else {
                    if (pp.getPorcentajePosecion().doubleValue() > propietarioTitular.getPorcentajePosecion().doubleValue()) {
                        propietarioTitular = pp;
                    }
                }
                if (pp.getTipo().getOrden() == 1) {
                    existett = true;
                }
            }
            if (propietarioTitular != null) {
                if (Boolean.FALSE.equals(existett)) {
                    propietarioTitular.setTipo(catastroService.getItemByCatalagoOrder("predio.propietario.tipo", new BigInteger("1")));
                    manager.update(propietarioTitular);
                }
            }
            actualizarPredio(cedulaAnterior, propietarioAnterior);
            //Generamos el historico del predio
            eventHistorico.fire(new GenerarHistoricoPredioPost(predioAnterior, Utils.generarJson(predio), "Tranferencia de dominio", sess.getNameUser(), predio));
            ss.borrarParametros();
            revisarTenencia();
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/predios.xhtml");
        } catch (Exception e) {
            Logger.getLogger(TransferenciaDominio.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    private void revisarTenencia() {

        boolean tienePropietarioPublico = propietariosNuevos.stream()
                .anyMatch(p -> Utils.verificarSectorPublico(p.getCiuCedRuc()));

        if (predio.getPropiedad() == null) {
            Long tipoId = tienePropietarioPublico ? 1L : 2L;
            CatPropiedadItem item = buscarTipoPropiedad(tipoId);
            predio.setPropiedad(item);
            manager.persist(predio);
            JsfUtil.addInformationMessage("Info", "Transferencia exitosa. El tipo de tenencia del predio pasó a ser " + item.getNombre());
            return;
        }

        Long idActual = predio.getPropiedad().getId();

        if (tienePropietarioPublico && Long.valueOf(2).equals(idActual)) {
            predio.setPropiedad(buscarTipoPropiedad(1L));
            manager.persist(predio);
            JsfUtil.addInformationMessage("Info", "Transferencia exitosa. El tipo de tenencia del predio pasó a ser PÚBLICO.");
        } else if (!tienePropietarioPublico && Long.valueOf(1).equals(idActual)) {
            predio.setPropiedad(buscarTipoPropiedad(2L));
            manager.persist(predio);
            JsfUtil.addInformationMessage("Info", "Transferencia exitosa. El tipo de tenencia del predio pasó a ser PRIVADO.");
        } else {
            JsfUtil.addInformationMessage("Info", "Transferencia de dominio realizada con éxito.");
        }
    }

    private CatPropiedadItem buscarTipoPropiedad(Long id) {
        return getTiposPropiedad().stream()
                .filter(tp -> id.equals(tp.getId()))
                .findFirst()
                .orElse(null);
    }

    public List<CatPropiedadItem> getTiposPropiedad() {
        return manager.findAllEntCopy(CatPropiedadItem.class);
    }

    private void actualizarAcritura() {
        int numeroEscrituras = escrituras.size();
        // Actualizamos el estado del
        escrituras.stream().map((e) -> {
            if (e.getEstado().equalsIgnoreCase(EstadosPredio.TEMPORAL)) {
                e.setEstado(EstadosPredio.ACTIVO);
            } else {
                if (numeroEscrituras > 1) {
                    if (!accionesDerechos) {
                        e.setEstado(EstadosPredio.HISTORICO);
                    }
                }
            }
            return e;
        }).forEachOrdered((e) -> {
            manager.persist(e);
        });
    }

    private void actualizarPredio(String cedulaAnterior, String propietarioAnterior) {
        // Aqui incluir condicion de tipo de domino: Maly
        if (Utils.isNotEmpty(predio.getCatPredioPropietarioCollection())) {
            for (CatPredioPropietario propietarioAct : predio.getCatPredioPropietarioCollection()) {
                if ("1001".equals(propietarioAct.getCiuCedRuc())) {
                    predio.setPropiedad(new CatPropiedadItem(2l));
                }
            }
        }
        predio.setCedulaPropAnterior(cedulaAnterior);
        predio.setPropAnteriorPredio(propietarioAnterior);
        //Actualizamos el predio
        predio.setCatPredioPropietarioCollection(null);
        if (predio.getPropAnteriorPredio() != null) {
            if (predio.getPropAnteriorPredio().length() > 255) {
                predio.setPropAnteriorPredio(predio.getPropAnteriorPredio().substring(0, 240).concat("... y otros"));
            }
        }
        if (predio.getCedulaPropAnterior() != null) {
            if (predio.getCedulaPropAnterior().length() > 255) {
                predio.setCedulaPropAnterior(predio.getCedulaPropAnterior().substring(0, 240).concat("... y otros"));
            }
        }
        manager.persist(predio);
    }

    /**
     * Se verifica que si existe el propietario y solo quedaria el anterior
     *
     * @param nuevoProp
     */
    private void propietarioExistente(CatPredioPropietario nuevoProp) {
        System.out.println(" Prop nuevo " + nuevoProp.getId() + " || Prop Ant:: " + nuevoProp.getPropeitarioAcciones());
        if (nuevoProp.getPropeitarioAcciones() != null) {
            CatPredioPropietario propExi = nuevoProp.getPropeitarioAcciones();
            propExi.setPorcentajePosecion(nuevoProp.getPorcentajePosecion().add(propExi.getPorcentajePosecion()));
            if (Objects.equals(propExi.getCiuCedRuc(), nuevoProp.getCiuCedRuc()) && nuevoProp.getPorcentajePosecion().doubleValue() >= 90.00) {
                nuevoProp.setEstado(EstadosPredio.ACTIVO);
            } else {
                nuevoProp.setEstado(EstadosPredio.INACTIVO);
            }
            nuevoProp.setObservaciones(escritura.getIdEscritura() + "");
            manager.update(propExi);
        } else {
            nuevoProp.setEstado(EstadosPredio.ACTIVO);
        }
    }

    /**
     * Crea los registro de los y los pasa a un estado Temporal 'X'
     */
    public void transferenciaDominioImprimir() {
        try {
            if (this.getIdFact() == false) {
                if (!sess.getRoles().contains(220L)) {
                    JsfUtil.addInformationMessage("Error", "No tine factura disponible");
                    return;
                }
            }
            if (propietariosNuevos.isEmpty()) {
                JsfUtil.addWarningMessage("Advertencia!", "No ha ingresado los propietarios");
                return;
            }
            if (formaAdquisicion == null) {
                JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Forma de adquisición");
                return;
            }
            if (escritura.getIdEscritura() == null) {
                JsfUtil.addWarningMessage("Advertencia!", "No ha registrado la escritura");
                return;
            }
            if (!chequearPorcentajesPosecionNuevosPropietarios()) {
                JsfUtil.addWarningMessage("Advertencia!", "Uno de los propietarios no tiene porcentaje de acciones.");
                return;
            }
            if (porcentajePosecionNuevosPropietarios.compareTo(porcentajePosecionPropietarios) > 0) {
                JsfUtil.addInformationMessage("Info!", "La suma de las nuevas acciones es mayor al de los propietarios seleccionados," + " Suma Porcentaje de propietarios seleccionados: " + porcentajePosecionPropietarios + " Nuevos propietarios: " + porcentajePosecionNuevosPropietarios);
                return;
            }
//            if (porcentajePosecionNuevosPropietarios.doubleValue() == porcentajePosecionPropietarios.doubleValue()) {
//                if(propietariosNuevos.size() == 1){
//                CatPredioPropietario get = propietariosNuevos.get(0);
//                    get.getTipo()
//                }
//            }

            escrituras.remove(escritura);
            escritura.setPredio(predio);
            escritura.setIdEscritura(null);
            escritura.setEstado(EstadosPredio.TEMPORAL);
            escritura = (CatEscritura) manager.persist(escritura);
            escritura.setPredio(predio);
            // INICIAMOS EL MAPA DE PARAMETROS PARA EL REPORTE
            ss.instanciarParametros();
            //datos del reporte
            ss.setNombreDocumento("actualizacionCatastral" + escritura.getExtras().getNumeroActualizacion());
            ss.setNombreSubCarpeta("/catastro/certificados/");
            ss.setNombreReporte("certificadoActualizacionCatastral");
            // parametros del reporte
            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.logoReportes));
            ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
            String footer = SisVars.sisLogo1.substring(0, SisVars.sisLogo1.length() - 6) + "-footer.png";
            ss.agregarParametro("LOGO_FOOTER", JsfUtil.getRealPath(footer));
            ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);

            String OTORGADO_POR = "";
            int count = 0;
            // actualizar propietarios que estan vendiendo
            Map<String, String> tem = new HashMap<>(propietariosNuevos.size());
            for (CatPredioPropietario pt : propietariosSeleccionados) {
                if (!tem.containsKey(pt.getCiuCedRuc())) {
                    if (count == 0) {
                        OTORGADO_POR = pt.getExtras().getNombresCompletos();
                    } else {
                        OTORGADO_POR += " - " + pt.getExtras().getNombresCompletos();
                    }
                }
                pt.setEstaVendiendo(true);
                pt.setObservaciones(escritura.getIdEscritura() + "");
                manager.update(pt);
            }
            CatEscrituraPropietario ep = null;
            String aFavor = "";
            escritura.setPredio(predio);
            tem = new HashMap<>(propietariosNuevos.size());
            for (CatPredioPropietario pt : propietariosNuevos) {
                pt.setEstado(EstadosPredio.TEMPORAL);
                pt.setPredio(predio);
                pt.setId(null);
                pt.setEstaVendiendo(false);
                pt = (CatPredioPropietario) manager.persist(pt);
                // Creamos Un nuevo registro de CatEscrituraPropietario
                ep = new CatEscrituraPropietario();
                ep.setEnte(pt.getEnte());
                ep.setEscritura(escritura);
                ep.setPropietario(pt);
                ep.setUsuario(sess.getNameUser());
                ep.setFecha(new Date());
                ep.setFormaAdquisicion(formaAdquisicion);
                ep.setObservaciones(observacion);
                if (pt.getCopropietario()) {
                    ep.setCopropietario(Boolean.TRUE);
                    ep.setPorcentajePosecion(pt.getPorcentajePosecion());
                }
                if (!tem.containsKey(pt.getCiuCedRuc())) {
                    if (aFavor.isEmpty()) {
                        aFavor = pt.getExtras().getNombresCompletos();
                    } else {
                        aFavor = aFavor.concat(" Y ").concat(pt.getExtras().getNombresCompletos());
                    }
                }
                ep.setEscritura(escritura);
                manager.persist(ep);
            }
            ss.agregarParametro("A_FAVOR", aFavor);
            ss.agregarParametro("OTORGADO_POR", (OTORGADO_POR == null ? OTORGADO_POR : OTORGADO_POR.trim()));

            // Descomentar para cambiar el estado de la factura en renta
            this.cambiarEstadoFacturaRentas(predio.getClaveCat(), escritura.getExtras().getNumeroActualizacion());
            eventHistorico.fire(new GenerarHistoricoPredioPost(predioAnterior, js.generarJson(predio), "Tranferencia de dominio", sess.getNameUser(), predio));
            JsfUtil.addInformationMessage("Nota!", "Impresion de Transferencia de dominio realizada con exito.");
            ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
            ss.agregarParametro("NOMBRE_CERTIFICADO", "CERTIFICADO DE ACTUALIZACION CATASTRAL");
            ss.agregarParametro("FUNCIONARIO", sess.getNombrePersonaLogeada());
            ss.setTieneDatasource(Boolean.FALSE);
            ss.setDataSource(Arrays.asList(ep));
            JsfUtil.redirectFacesNewTab("/Documento");
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/transferenciaDominio/transferenciasDominios.xhtml");
        } catch (Exception e) {
            Logger.getLogger(TransferenciaDominio.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * Envia los datos al formulario de propietarios para realizar la edicion o
     * ingreso nuevo
     *
     * @param propietario Nulo si es nuevo
     * @param editar      Opcion para indicar si va realizar una edicion sobre el
     *                    propietario
     */
    public void propietario(CatPredioPropietario propietario, Boolean editar) {

        if (ss.estaVacio()) {
            ss.instanciarParametros();
        }
        ss.agregarParametro("DatosTemp", true);
        ss.agregarParametro("propietarios", this.propietariosNuevos);
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (propietario != null && propietario.getId() != null) {
            p.add(propietario.getId().toString());
        }
        params.put("idCatPredioPro", p);
        p = new ArrayList<>();
        if (propietario == null) {
            p.add("true");
        } else {
            p.add("false");
        }
        params.put("nuevo", p);
        p = new ArrayList<>();
        if (propietario == null) {
            p.add("true");
        } else {
            p.add("false");
        }
        p = new ArrayList<>();
        p.add(editar.toString());
        params.put("editar", p);
        JsfUtil.openDialog("/resources/dialog/propietarios_1", params, "550", "300");
    }

    /**
     * Recive el evento de propietario que se edito o ingreso en la formulario
     * de propietarios
     *
     * @param event
     */
    public void procesarPropietario(SelectEvent event) {
        CatPredioPropietario propietario = (CatPredioPropietario) event.getObject();
        Long currentId = ((long) (propietariosNuevos.size() + 1) * -1);

        if (propietario != null) {
            if (propietario.getTipo().getOrden() == 1 && this.checkTitularRegistrado()) {
                JsfUtil.addInformationMessage("Nota!", "Solo debe resgistrar un titular");

            } else {
                propietario.setId(currentId);
                if (!propietariosNuevos.contains(propietario)) {
                    propietariosNuevos.add(propietario);
                } else {
                    propietariosNuevos.set(propietariosNuevos.indexOf(propietario), propietario);
                }
                imprimir = Boolean.valueOf(ss.getParametros().get("imprimir").toString());
//            this.setFichaEdifAnt(this.getFichaEdifAct());
//            catast.guardarHistoricoPredio(predio.getNumPredio().longValue(), this.getPredioAnt(), gson2.toJson(predio), sess.getNameUser(), "Actualizacion Informacion de propietarios ", getFichaEdifAnt(), getFichaEdifAct(), getFichaModelAnt(), getFichaModelAct(), getDocumento());
                com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Propietarios actualizados satisfactoriamente");
            }
        }
    }

    private boolean checkTitularRegistrado() {
        if (!propietariosNuevos.isEmpty()) {
            for (CatPredioPropietario pp : propietariosNuevos) {
                if (pp.getTipo().getOrden() != null && pp.getTipo().getOrden() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Inactiva el propietario
     *
     * @param propietario CatPredioPropietario a inactivar
     */
    public void eliminarPropietario(CatPredioPropietario propietario) {
        propietario.setEstado(EstadosPredio.INACTIVO);
        propietario.setModificado(sess.getNameUser());
        //propietario = catastroService.guardarPropietario(propietario, sess.getNameUser());

        propietariosNuevos.remove(propietario);
        this.actualizarPosecionNuevo();
        JsfUtil.addInformationMessage("Propietario", "Propietario eliminado.");
    }

    /**
     * Inicializa la lista de cantones
     */
    public void saveEscrituraControl() {
        cantones = manager.findAllEntCopy(CatCanton.class);
    }

    /**
     * Agrega a la lista de escrituras, e inactivas las otras
     */
    public void saveEscritura() {
        String msg = "adicionada";
        if (escrituras.contains(escritura)) {
            escrituras.remove(escritura);
            msg = "editada";
        }
        escritura.setIdEscritura(0l);
        escritura.setFecCre(new Date());
        escritura.setEstado(EstadosPredio.ACTIVO);
        escrituras.forEach((e) -> {
            e.setEstado(EstadosPredio.INACTIVO);
        });
        escrituras.add(0, escritura);

        JsfUtil.addInformationMessage("Info !", "Escritura " + msg + " satisfactoriamente.");
        JsfUtil.executeJS("PF('dlgEscritura').hide()");
        try {

            //this.predio.setCatEscrituraCollection(escriturasConsulta);
//                if (saveHistoric(predio, "ACTUALIZACION DE ESCRITURAS", getFichaEdifAnt(), getFichaEdifAct(), getFichaModelAnt(), getFichaModelAct())) {
//                    JsfUtil.addInformationMessage( "Exito", "Datos grabados Satisfactoriamente");
//                } else {
//                    JsfUtil.addInformationMessage( "Exito", "Datos grabados Satisfactoriamente");
//                }
        } catch (Exception e) {
            JsfUtil.addInformationMessage("Error al Guardar", "");
        }
    }

    /**
     * Habre el dialogFramework de las escrituras para ingresar o editar las
     * escrituras
     *
     * @param propietario
     */
    public void saveEscrituraControl(CatEscritura propietario) {
        if (ss.estaVacio()) {
            ss.instanciarParametros();
        }
        ss.agregarParametro("imprimir", imprimir);
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (propietario != null && propietario.getIdEscritura() != null) {
            p.add(propietario.getIdEscritura().toString());
        }
        ss.getParametros().remove("DatosTemp");
        params.put("idEscritura", p);
        p = new ArrayList<>();
        if (propietario == null) {
            p.add("true");
            ss.agregarParametro("DatosTemp", true);
        } else {
            p.add("false");
        }
        params.put("nuevo", p);
        p = new ArrayList<>();
        if (propietario == null) {
            p.add("true");
        } else {
            p.add("false");
        }
        p = new ArrayList<>();
        params.put("editar", p);
        Utils.openDialog("/resources/dialog/escritura", params, "350", "50");
    }

    /**
     * Obtiene los datos enviados por el dialogFramework de escrituras
     *
     * @param event
     */
    public void procesarEscritura(SelectEvent event) {
        if (ss.tieneParametro("imprimir")) {
            Object imprimir1 = ss.getParametros().get("imprimir");
            imprimir = Boolean.valueOf(imprimir1 == null ? "false" : imprimir1.toString());
        } else {
            imprimir = false;
        }
        escritura = (CatEscritura) event.getObject();
        int index = escrituras.indexOf(escritura);
        if (index >= 0) {
            escrituras.set(index, escritura);
        } else {
            escrituras.add(0, escritura);
        }
//        if (escritura.getEstado().equalsIgnoreCase(EstadosPredio.TEMPORAL)
//                && (escritura.getIdEscritura() != null && escritura.getIdEscritura() > 0)) {
//            imprimir = true;
//        }
    }

    /**
     * Pasa los datos al dialogo para realizar la edicion de la escritura.
     *
     * @param e Escritura a editar
     */
    public void editEscritura(CatEscritura e) {
        escritura = e;

        try {

        } catch (Exception ex) {
            JsfUtil.addInformationMessage("Error al Guardar", "");
        }
    }

    /**
     * Quita la escritura de la lista
     *
     * @param e
     */
    public void deleteEscritura(CatEscritura e) {
        escrituras.remove(e);
        escritura = new CatEscritura();

        try {

        } catch (Exception ex) {
            JsfUtil.addInformationMessage("Error al Guardar", "");
        }
    }

    /**
     * obtiene la lista por el tipo de catalogo que se le pase
     *
     * @param argumento Nombre del catalogo a obtener
     * @return Lista de CtlgItem.
     */
//    public List<CtlgItem> getListado(String argumento) {
//
//        List<CtlgItem> ctlgItem = (List<CtlgItem>) manager.findAllEntCopy(Querys.getCtlgItemaASC, new String[]{"catalogo"}, new Object[]{argumento});
//        return ctlgItem;
//    }

    /**
     * Consulta todas los tipo de transferecia de domino que hay
     *
     * @return Lista de CatTiposDominio
     */
    public List<CatTiposDominio> getDominios() {
        return manager.findAllObjectOrder(CatTiposDominio.class, new String[]{"nombre"}, true);
    }

    /**
     * Validacion de campos del formulario
     *
     * @param event
     */
    public void validarFormulario(ComponentSystemEvent event) {

        FacesContext fc = FacesContext.getCurrentInstance();

        UIComponent components = event.getComponent();
        UIForm form = (UIForm) components.findComponent("frmDlgEscr");

        Set<VisitHint> hints = EnumSet.of(VisitHint.SKIP_UNRENDERED);
        ValidField visitor = new ValidField();

        form.visitTree(VisitContext.createVisitContext(fc, null, hints), visitor);

        int errores = 0;

        UIInput uiCanton = (UIInput) components.findComponent("cmbCanton");
        String canton = uiCanton.getLocalValue() == null ? "" : uiCanton.getLocalValue().toString();

        UIInput uiTipoPro = (UIInput) components.findComponent("tipoProtclz");
        String tipoPro = uiTipoPro.getLocalValue() == null ? "" : uiTipoPro.getLocalValue().toString();

        if (canton.equals("")) {
            errores++;
            uiCanton.setValid(false);
        }
        if (tipoPro.equals("")) {
            errores++;
            uiTipoPro.setValid(false);
        }

        errores += visitor.getInvalidFields();

        if (errores != 0) {
            FacesMessage msg = new FacesMessage();
            msg.setSeverity(FacesMessage.SEVERITY_ERROR);
            msg.setDetail("Existen errores en el formulario");
            fc.addMessage(null, msg);
        }

        fc.renderResponse();
    }

    /**
     * Verifica si la escritura debe ser deshabilitada
     *
     * @param e CatEscritura a verificar
     * @return true si se debe desahabilitar caso contrario false
     */
    public Boolean disabledAdd(CatEscritura e) {
        return (e.getIdEscritura() != 0 || e.getEstado().equalsIgnoreCase(EstadosPredio.ACTIVO));
    }

    /**
     * Verifica si solo se va imprimir la tranferencia o se la va acentar en la
     * base
     *
     * @return
     */
    public Boolean disabledBtnTransferencia() {
        return !(escritura.getIdEscritura() != null && !propietariosNuevos.isEmpty()) && !imprimir;
    }

    //<editor-fold defaultstate="collapsed" desc="GETTER AND SETTER">

    /**
     * Obtiene los propietarios cargados en inicio
     *
     * @return
     */
    public List<CatPredioPropietario> getPropietarios() {
        return propietarios;
    }

    /**
     * Permite sobreescribir los propietarios cargados en el inicio
     *
     * @param propietarios Lista de nuevos propietarios
     */
    public void setPropietarios(List<CatPredioPropietario> propietarios) {
        this.propietarios = propietarios;
    }

    /**
     * Datos de la escritura nueva
     *
     * @return
     */
    public CatEscritura getEscritura() {
        return escritura;
    }

    /**
     * @param escritura
     */
    public void setEscritura(CatEscritura escritura) {
        this.escritura = escritura;
    }

    /**
     * @return
     */
    public List<CatEscrituraPropietario> getPropietariosEscrituras() {
        return propietariosEscrituras;
    }

    /**
     * @param propietariosEscrituras
     */
    public void setPropietariosEscrituras(List<CatEscrituraPropietario> propietariosEscrituras) {
        this.propietariosEscrituras = propietariosEscrituras;
    }

    /**
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     * @return
     */
    public Long getIdPredio() {
        return idPredio;
    }

    /**
     * @param idPredio
     */
    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
    }

    /**
     * @return
     */
    public List<CatEscritura> getEscrituras() {
        return escrituras;
    }

    /**
     * @param escrituras
     */
    public void setEscrituras(List<CatEscritura> escrituras) {
        this.escrituras = escrituras;
    }

    /**
     * @return
     */
    public boolean isAddEscritura() {
        return addEscritura;
    }

    /**
     * @param addEscritura
     */
    public void setAddEscritura(boolean addEscritura) {
        this.addEscritura = addEscritura;
    }

    /**
     * @return
     */
    public List<CatPredioPropietario> getPropietariosNuevos() {
        return propietariosNuevos;
    }

    /**
     * @param propietariosNuevos
     */
    public void setPropietariosNuevos(List<CatPredioPropietario> propietariosNuevos) {
        this.propietariosNuevos = propietariosNuevos;
    }

    /**
     * @return
     */
    public List<CatCanton> getCantones() {
        return cantones;
    }

    /**
     * @param cantones
     */
    public void setCantones(List<CatCanton> cantones) {
        this.cantones = cantones;
    }

    /**
     * @return
     */
    public String getPredioAnterior() {
        return predioAnterior;
    }

    /**
     * @param predioAnterior
     */
    public void setPredioAnterior(String predioAnterior) {
        this.predioAnterior = predioAnterior;
    }

    /**
     * @return
     */
    public String getPredioActual() {
        return predioActual;
    }

    /**
     * @param predioActual
     */
    public void setPredioActual(String predioActual) {
        this.predioActual = predioActual;
    }

    /**
     * @return
     */
    public CtlgItem getFormaAdquisicion() {
        return formaAdquisicion;
    }

    /**
     * @param formaAdquisicion
     */
    public void setFormaAdquisicion(CtlgItem formaAdquisicion) {
        this.formaAdquisicion = formaAdquisicion;
    }

    /**
     * @return
     */
    public String getObservacion() {
        return observacion;
    }

    /**
     * @param observacion
     */
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    /**
     * @return
     */
    public Boolean getImprimir() {
        return imprimir;
    }

    /**
     * @param imprimir
     */
    public void setImprimir(Boolean imprimir) {
        this.imprimir = imprimir;
    }

    /**
     * @return
     */
    public CatPredioPropietario getPropietarioSeleccionado() {
        return propietarioSeleccionado;
    }

    /**
     * @param propietarioSeleccionado
     */
    public void setPropietarioSeleccionado(CatPredioPropietario propietarioSeleccionado) {
        this.propietarioSeleccionado = propietarioSeleccionado;
    }

    //</editor-fold>
    private boolean getIdFact() {
        String sqlGetId = "SELECT be_id as id FROM rentas.ren_bandeja_especies " + "WHERE (be_contribuyente_facrtua= '%s' OR be_factura= '%s') AND " + "(be_estado='F' OR be_estado='X') AND be_especie=8 LIMIT 1";
        Integer id = (Integer) manager.getNativeQuery(String.format(sqlGetId, codigo, codigo));
        if (id != null) {
            idFact = id;
            return true;
        } else {
            System.out.println("No se puedo obtener el id de la especie usuario " + this.sess.getNameUser());
        }
        return false;
    }

    private Boolean cambiarEstadoFacturaRentas(String claveCat, BigInteger numCert) {
        System.out.println("Cambiar estado Factura" + idFact);
        if (idFact != null) {
            System.out.println("Actualizando fac" + idFact);
            String update = "UPDATE rentas.ren_bandeja_especies SET be_estado = 'I', " + "be_contribuyente = ?, be_clave_catastral = ?, " + "be_usuario_imprime = ?, be_numero_copia = ?,be_fecha_imprime=? " + "WHERE be_id = " + idFact;
            try {
                AclUser user = manager.find(AclUser.class, sess.getUserId());
                return manager.executeNativeQuery(update, new Object[]{propietarios.get(0).getCiuCedRuc(), claveCat, (user.getUsuarioSigm() == null ? sess.getNameUser() : user.getUsuarioSigm()), numCert, new Date()});
            } catch (Exception e) {
                System.out.println("Error el actualizar factura cambiarEstadoFacturaRentas: " + e.getMessage());
            }
            //idFact = null;
            this.getIdFact();
            System.out.println("Siguiente Fact: " + idFact);
        } else {
            System.out.println("No se puedo cambiar el estado de la factura del certificado... cambiarEstadoFacturaRentas");
        }
        return false;
    }

    /**
     * @return
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    private boolean existeTitular() {
        if (Utils.isNotEmpty(propietariosNuevos)) {
            boolean existe = false;
            for (CatPredioPropietario p : propietariosNuevos) {
                if ((p.getTipo() != null)) {
                    if (Integer.valueOf("1").equals(p.getTipo().getOrden())) {
                        existe = true;
                    }
                }
            }
            return existe;
        }

        return false;
    }

    private boolean titularEstaVendiendo() {
        if (Utils.isNotEmpty(propietariosSeleccionados)) {
            if (this.propietariosSeleccionados.stream().filter(p -> (p.getTipo() != null)).anyMatch(p -> (Integer.valueOf("1").equals(p.getTipo().getOrden())))) {
                return true;
            }
        }

        return false;
    }

    /*
     * Dairon code
     */
    public void onShowAddPropietario(CatPredioPropietario prop) {
        if (this.propietariosSeleccionados.isEmpty()) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar los propietarios a realizar la venta de acciones");
            return;
        }
        if (prop != null) {
            this.nuevoPropietario = prop;
        } else {
            this.nuevoPropietario = new CatPredioPropietario();
            this.nuevoPropietario.getExtras().setCiudadano(new CiuCiudadano());
        }
        this.nuevoPropietario.setEsResidente(Boolean.TRUE);
        if (this.titularEstaVendiendo()) {
            this.nuevoPropietario.setTipo(this.catastroService.getItemByCatalagoOrder("predio.propietario.tipo", new BigInteger("1")));
        } else {
            this.nuevoPropietario.setTipo(this.catastroService.getItemByCatalagoOrder("predio.propietario.tipo", new BigInteger("2")));
        }
        JsfUtil.executeJS("PF('dlgAddPropietario').show()");
        JsfUtil.update("newProps");
    }

    /**
     * Agrega un nuevo propietario para la transferencia
     */
    public void addNewPropietario() {

        if (nuevoPropietario.getCiuCedRuc() == null || nuevoPropietario.getCiuCedRuc().isEmpty()) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar un ciudadado");
            return;
        }

        if (nuevoPropietario.getPorcentajePosecion() == null || nuevoPropietario.getPorcentajePosecion().doubleValue() <= 0) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe Ingresar el porcentaje de Posesión");
            return;
        }

        if (this.titularEstaVendiendo()) {
            Boolean existTit = false;
            CatPredioPropietario titu = null;
            if (Utils.isNotEmpty(propietarios)) {
                for (CatPredioPropietario pp : propietarios) {
                    if (pp.getTipo().getOrden() == 1) {
                        titu = pp;
                        existTit = true;
                        break;
                    }
                }
            }
            System.out.println("///////Suma de acciones Select: " + this.porcentajePosecionPropietarios + "  Nuevos" + this.porcentajePosecionNuevosPropietarios);
            if (porcentajePosecionPropietarios.doubleValue() == this.porcentajePosecionNuevosPropietarios.doubleValue()) {
                nuevoPropietario.setTipo(this.catastroService.getItemByCatalagoOrder("predio.propietario.tipo", new BigInteger("1")));
            }
            if (nuevoPropietario.getTipo().getOrden() == 2 && existTit == false) {
                JsfUtil.addWarningMessage("Advertencia!", "Debe registrar primero el titular");
                return;
            }
            if (this.existeTitular() && nuevoPropietario.getTipo().getOrden() == 1 && nuevoPropietario.getId() == null) {
                if (titu != null) {
                    if (!(titu.getPorcentajePosecion().compareTo(nuevoPropietario.getPorcentajePosecion()) == 0)) {
                        JsfUtil.addWarningMessage("Advertencia!", "Ya existe un Tutilar Registrado");
                        return;
                    }
                }
            }

        } else {
            CatPredioPropietario titu = null;
            if (Utils.isNotEmpty(propietarios)) {
                for (CatPredioPropietario pp : propietarios) {
                    if (pp.getTipo().getOrden() == 1) {
                        titu = pp;
                        break;
                    }
                }
            }
            if (nuevoPropietario.getTipo().getOrden() == 1) {
                if (titu != null) {
                    if (!(titu.getPorcentajePosecion().compareTo(nuevoPropietario.getPorcentajePosecion()) == 0)) {
                        JsfUtil.addWarningMessage("Advertencia!", "Las acciones a vender del titular deben ser iguales");
                        return;
                    }
                } else {
                    JsfUtil.addWarningMessage("Advertencia!", "Solo debe agregar accionistas");
                    return;
                }
            }
        }

        if (nuevoPropietario.getPorcentajePosecion() != null) {
            if (nuevoPropietario.getPorcentajePosecion().compareTo(BigDecimal.ZERO) < 0) {
                JsfUtil.addWarningMessage("Advertencia!", "El valor de posecion no puede ser negativo");
                return;
            }
        }

        if (nuevoPropietario.getPorcentajePosecion() == null) {
            nuevoPropietario.setPorcentajePosecion(BigDecimal.ZERO);
        }

        if (nuevoPropietario.getId() == null) {
            nuevoPropietario.setEstado(EstadosPredio.TEMPORAL);
            nuevoPropietario.setId(getTemporalId());
            nuevoPropietario.setCiuCedRuc(nuevoPropietario.getExtras().getCiudadano().getCiuCedRuc());
            String nombres = nuevoPropietario.getExtras().getCiudadano().getCiuNombreCompleto() + (nuevoPropietario.getExtras().getOtros() == null ? "" : " " + nuevoPropietario.getExtras().getOtros());
            nuevoPropietario.getExtras().setNombresCompletos(nombres);
            nuevoPropietario.setFecha(new Date());
        }
        if (nuevoPropietario.getTipo().getOrden() == 2) {
            nuevoPropietario.setCopropietario(true);
        }

        if (!propietariosNuevos.contains(nuevoPropietario)) {
            propietariosNuevos.add(nuevoPropietario);
        } else {
            propietariosNuevos.set(propietariosNuevos.indexOf(nuevoPropietario), nuevoPropietario);
        }
        imprimir = Boolean.valueOf(ss.getParametros().getOrDefault("imprimir", true).toString());

        this.actualizarPosecionNuevo();

        if (this.porcentajePosecionPropietarios.compareTo(this.porcentajePosecionNuevosPropietarios) < 0) {
            JsfUtil.addWarningMessage("Advertencia!", "la suma actual del % de posecion es mayor al de la transferencia");
            JsfUtil.executeJS("PF('dlgAddPropietario').hide()");

        } else {
            JsfUtil.addInformationMessage("Nota!", "Propietarios actualizados satisfactoriamente");
            JsfUtil.executeJS("PF('dlgAddPropietario').hide()");
        }

    }

    public void onShowCiudadanos() {

        boolean find = false;
        boolean fallecido = false;
        try {
            Persona persona = personaService.personaDinardap(new Persona(nuevoPropietario.getCiuCedRuc()));
            if (persona != null) {
                if ("FALLECIDO".equalsIgnoreCase(persona.getCondicionCiudadano())) {
                    fallecido = true;
                    JsfUtil.addErrorMessage("La persona se encuentra fallecida", "");
                    return;
                }
            }
            CiuCiudadano ciudadanoEnte = dataBaseIb.getCiudadano(nuevoPropietario.getCiuCedRuc());
            if (ciudadanoEnte != null) {
                if (Utils.isNotEmpty(this.propietariosNuevos)) {
                    for (CatPredioPropietario p : this.propietariosNuevos) {
                        if (p.getCiuCedRuc().compareTo(ciudadanoEnte.getCiuCedRuc()) == 0) {
                            JsfUtil.addErrorMessage("Cliente ya fue agregado al predio", "");
                            return;
                        }
                    }
                }

                nuevoPropietario.getExtras().setCiudadano(ciudadanoEnte);
                find = true;
            } else {
                nuevoPropietario.getExtras().setCiudadano(new CiuCiudadano());
                JsfUtil.update("selectCiudadano");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (!fallecido) {
                if (!find) {
                    JsfUtil.update("selectCiudadano");
                    JsfUtil.executeJS("PF('dlgCliente').show()");
                } else {
                    JsfUtil.update("frmNuevoProp");
                    JsfUtil.addInformationMessage("Info", "Cliente seleccionado correctamente");
                }
            }
        }
    }

    public void seleccionarCiudadano(CiuCiudadano ciudadano) {
        nuevoPropietario.getExtras().setCiudadano(ciudadano);
        nuevoPropietario.setCiuCedRuc(ciudadano.getCiuCedRuc());
        String nombres = ciudadano.getCiuNombreCompleto();
        nuevoPropietario.getExtras().setNombresCompletos(nombres);
        JsfUtil.addInformationMessage("Info", "Cliente seleccionado correctamente");
        JsfUtil.executeJS("PF('dlgCliente').hide()");
    }

    public void actualizarPosecionATranferir() {
        porcentajePosecionPropietarios = BigDecimal.ZERO;

        this.propietariosSeleccionados.forEach(p -> {
            p.setEstaVendiendo(true);
            this.porcentajePosecionPropietarios = this.porcentajePosecionPropietarios.add(p.getPorcentajePosecion().setScale(2, RoundingMode.HALF_UP));
        });
    }

    public void actualizarPosecionNuevo() {
        porcentajePosecionNuevosPropietarios = BigDecimal.ZERO;
        this.propietariosNuevos.forEach(p -> {
            this.porcentajePosecionNuevosPropietarios = this.porcentajePosecionNuevosPropietarios.add(p.getPorcentajePosecion() != null ? p.getPorcentajePosecion().setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO);
        });
    }

    public void onRowSelectOldPropietario(SelectEvent<CatPredioPropietario> event) {

        this.actualizarPosecionATranferir();
    }

    public void onRowUnselectOldPropietario(UnselectEvent<CatPredioPropietario> event) {
        this.actualizarPosecionATranferir();
    }

    private Long getTemporalId() {
        return Long.valueOf(this.propietariosNuevos.size() + 1) * -1;
    }

    private void updateCiudadanos() {
        this.propietariosNuevos.forEach(p -> {
            CiuCiudadano ciudadano = (CiuCiudadano) dataBaseIb.getCiudadano(p.getCiuCedRuc());
            if (ciudadano != null) {
                p.getExtras().setCiudadano(ciudadano);
            } else {
                p.getExtras().setCiudadano(new CiuCiudadano());
            }
        });

        this.propietarios.forEach(p -> {
            CiuCiudadano ciudadano = (CiuCiudadano) dataBaseIb.getCiudadano(p.getCiuCedRuc());
            if (ciudadano != null) {
                p.getExtras().setCiudadano(ciudadano);
            } else {
                p.getExtras().setCiudadano(new CiuCiudadano());
            }
        });
    }

    private boolean chequearPorcentajesPosecionNuevosPropietarios() {

        for (CatPredioPropietario p : this.propietariosNuevos) {
            if (p.getPorcentajePosecion() == null) {
                return false;
            }
            if (p.getPorcentajePosecion().compareTo(BigDecimal.ZERO) <= 0) {
                return false;
            }
        }

        return true;
    }

    public CatPredioPropietario getNuevoPropietario() {
        return nuevoPropietario;
    }

    public void setNuevoPropietario(CatPredioPropietario nuevoPropietario) {
        this.nuevoPropietario = nuevoPropietario;
    }

    public BaseLazyDataModelIb<CiuCiudadano> getCiudadanosLazy() {
        return ciudadanosLazy;
    }

    public void setCiudadanosLazy(BaseLazyDataModelIb<CiuCiudadano> ciudadanosLazy) {
        this.ciudadanosLazy = ciudadanosLazy;
    }

    public List<CatPredioPropietario> getPropietariosSeleccionados() {
        return propietariosSeleccionados;
    }

    public void setPropietariosSeleccionados(List<CatPredioPropietario> propietariosSeleccionados) {
        this.propietariosSeleccionados = propietariosSeleccionados;
    }

    public BigDecimal getPorcentajePosecionPropietarios() {
        return porcentajePosecionPropietarios;
    }

    public void setPorcentajePosecionPropietarios(BigDecimal porcentajePosecionPropietarios) {
        this.porcentajePosecionPropietarios = porcentajePosecionPropietarios;
    }

    public BigDecimal getPorcentajePosecionNuevosPropietarios() {
        return porcentajePosecionNuevosPropietarios;
    }

    public void setPorcentajePosecionNuevosPropietarios(BigDecimal porcentajePosecionNuevosPropietarios) {
        this.porcentajePosecionNuevosPropietarios = porcentajePosecionNuevosPropietarios;
    }

    /*
     * Dairon code end
     */
}
