/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos;

import com.origami.catastro.services.impl.SeriveceOtrasBases;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.catastro.extras.entities.ibarra.Restricciones;
import com.origami.catastro.extras.entities.ibarra.RestricionPredio;
import com.origami.censocat.restful.JsonUtils;
import com.origami.common.util.Utils;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.entities.AclRol;
import com.origami.sgm.entities.AclUser;
import com.origami.sgm.entities.CatEscritura;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.entities.GeDepartamento;
import com.origami.sgm.entities.GeDocumentos;
import com.origami.sgm.entities.GeTipoTramite;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.lazymodels.CatPredioLazy;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.geotx.FusionServ;
import com.origami.catastro.extras.geotx.IntegracionParcelariaServ;
import com.origami.catastro.extras.geotx.model.ManzanaModel;
import com.origami.catastro.extras.geotx.model.TransaccionDataCommand;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FlowEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

/**
 * Controlador para iniciar las tareas. (Todos los predios que sean creados
 * apartir de una tarea seran activas una ves terminada la tarea mistran tanto
 * se mantienen en estado 'P')
 *
 * @author Dairon Freddy
 */
@Named(value = "iniciarTransaccionFlow")
@ViewScoped
public class IniciarTransaccion extends BpmManageBeanBaseRoot {

    private static final Logger LOG = Logger.getLogger(IniciarTransaccion.class.getName());

    @Inject
    private IntegracionParcelariaServ integracionParcelariaServ;

    @Inject
    private FusionServ fusionServ;

    @Inject
    private CatastroServices catastroServices;

    /**
     *
     */
    @jakarta.inject.Inject
    protected SeriveceOtrasBases quipux;
    @Inject
    private ServiceDataBaseIb dataBaseIb;

    private CatPredio predio;
    private List<CatPredio> prediosSeleccionados;
    private GeDepartamento dptoDibujante;
    private AclRol rolDibujante;
    private AclUser dibujante;

    private GeDepartamento dptoRevisor;
    private AclRol rolRevisor;
    private AclUser revisor;

    private String transaccionSeleccionada;

    /**
     *
     */
    protected CatPredioLazy prediosLazy;

    private ManzanaModel manzanaModel;

    /**
     *
     */
    protected String mensaje;

    /**
     *
     */
    protected String numTramite;

    private com.origami.censocat.restful.JsonUtils jsonUtils;

    private List<TransaccionDataCommand> transacciones;
    private TransaccionDataCommand trasDataCommand;
    private boolean disabledIniciar;
    private boolean renderListado;
    private List<AclUser> revisores;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        renderListado = false;
        prediosLazy = new CatPredioLazy();
        prediosLazy.setEstado("A");
        jsonUtils = new com.origami.censocat.restful.JsonUtils();
        prediosSeleccionados = new java.util.LinkedList<>();
        manzanaModel = new ManzanaModel();
        manzanaModel.setCodProvincia(com.origami.app.config.SisVars.PROVINCIA != null ? com.origami.app.config.SisVars.PROVINCIA : 0);
        manzanaModel.setCodCanton(com.origami.app.config.SisVars.CANTON != null ? com.origami.app.config.SisVars.CANTON : 0);
        initTransacciones();
        trasDataCommand = new TransaccionDataCommand();
        disabledIniciar = true;
        dptoDibujante = dptoRevisor = catastroServices.getDptoByName("CATASTRO");
        rolRevisor = manager.find(AclRol.class, 217L);
        revisores = manager.findAll(com.origami.sgm.database.Querys.getListAclUserByRol, new String[]{"idRol"}, new Object[]{217L});

    }

    /**
     *
     */
    public void iniciarTramite() {
        try {
            GeTipoTramite tipoTramite = this.getGeTipoTramiteByActivitiKey(transaccionSeleccionada);
            if (tipoTramite == null) {
                System.out.println("transaccionSeleccionada " + transaccionSeleccionada);
                com.origami.common.util.JsfUtil.addInformationMessage("Error", "Comuniquese con sistemas, proceso no disponible. " + transaccionSeleccionada);
                return;
            }
            if ("process_phs".equalsIgnoreCase(tipoTramite.getActivitykey())) {
                if (predio.getPropiedadHorizontal()) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Error", "Predio seleccionado es una Ph hija.");
                    return;
                }
            }
            if (com.origami.app.config.MainConfig.validarNumTramite) {
                if (!this.existeNumTramite()) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Error", "No existe trámite ingresado.");
                    return;
                }
            }
            List<String> codigos = new java.util.LinkedList<>();
            prediosSeleccionados.forEach((p) -> {
                if (this.existePredioEnRestriccion(p)) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Error", "Dibujar Clases de Suelo, Predio Restrigido: " + p.getClaveCat());
                    return;
                }
                if (this.existePredioEnTramite(p)) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Error", "Existe un trámite ingresado con el predio seleccionado: " + p.getClaveCat());
                    return;
                }
                codigos.add(p.getClaveCat());
            });
            if (predio != null) {
                if (this.existePredioEnTramite(predio)) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Error", "Existe un trámite ingresado con el predio seleccionado: " + predio.getClaveCat());
                    return;
                }
                if (this.existePredioEnRestriccion(predio)) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Error", "Dibujar Clases de Suelo, Predio Restrigido: " + predio.getClaveCat());
                    return;
                }
                if (!codigos.contains(predio.getClaveCat())) {
                    codigos.add(predio.getClaveCat());
                }
            }
            if (checkColindantes(codigos)) {
                HistoricoTramites ht = createHistorico(tipoTramite, mensaje, prediosSeleccionados, predio);
                if (ht != null) {
                    HashMap<String, Object> paramts = parameters(tipoTramite, ht);
                    org.activiti.engine.runtime.ProcessInstance pro = this.startProcessByDefinitionKey(tipoTramite.getActivitykey(), paramts);
                    guardarObservaciones(ht, session.getNameUser(), "Inicio de Trámite", "Inicio");
                    if (pro != null) {
                        LOG.log(java.util.logging.Level.INFO, "Registrando tramite {0} numero de proceso activiti {1}", new Object[]{tipoTramite.getActivitykey(), pro.getId()});
                        ht.setCarpetaRep(numTramite);
                        ht.setIdProceso(pro.getId());
                        ht.setIdProcesoTemp(pro.getId());
                        if (predio != null) {
                            ht.setNumPredio(predio.getNumPredio());
                        }
                        this.actualizarHistoricoTramites(ht);
                        try {
                            dataBaseIb.logPoligono(codigos, ht);
                        } catch (Exception e) {
                            System.out.println("Error " + e);
                        }
                        mensaje = "Trámite Número " + ht.getId() + " Iniciado Correctamete.";
                    } else {
                        mensaje = "Proceso no iniciado.";
                    }
                } else {
                    mensaje = "Error al iniciar Tramites.";
                }
                com.origami.common.util.JsfUtil.addInformationMessage("Info", mensaje);
                com.origami.common.util.JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/predios");
            }
        } catch (Exception e) {
            LOG.log(java.util.logging.Level.SEVERE, mensaje, e);
        }

    }

    private void initTransacciones() {
        transacciones = new java.util.ArrayList<>();
        transacciones.add(new TransaccionDataCommand("process_crearPredio", "Creación de Predio", false, false,
                "Permite realizar la creacion de un predio nuevo y los datos de la ficha deben de ser ingresados desde cero."));
        transacciones.add(new TransaccionDataCommand("process_updateDatos", "Actualización de Datos", false, true,
                "Permite realizar la edicion de la informacion alfanumerica. Solo en phs hijas permite el ingreso de bloques."));
        transacciones.add(new TransaccionDataCommand("process_divisionPredio", "Fraccionamiento", true, false,
                "Permite realizar el fracionamiento de un predio y pasa al historico la ficha."));
        transacciones.add(new TransaccionDataCommand("process_integracionParcelaria", "Integración Parcelaria", true, true,
                "Integración Parcelaria."));
        transacciones.add(new TransaccionDataCommand("process_fusionarPredios", "Unificación Predial", true, true,
                "Permite realizar la unificacion predial de dos fichas y pasa al historico la ficha unificadas y crea una nueva del resulyado de la unificacion."));
        transacciones.add(new TransaccionDataCommand("process_actualizarLinderosAreas", "Actualización de areas y linderos(exedentes y diferencias)", false, true,
                "Permite realizar la edicion del area de los bloques desde la basegráfica, y el ingreso de nuevos bloques ademas la modificacion del area del predio desde la basegráfica"));
        transacciones.add(new TransaccionDataCommand("process_afectaciones", "Afectaciones", true, false,
                "Mantiene la clave afectada activa y crea una nueva para la parte afectada."));
        transacciones.add(new TransaccionDataCommand("process_eliminarPredio", "Eliminación Predial", false, true,
                "Permite eliminar el poligono de la basegráfica e inactiva la ficha."));
        transacciones.add(new TransaccionDataCommand("process_obrasInternas", "Obras Internas", false, true,
                "Permite agregar obras internas sobre una ficha."));
        transacciones.add(new TransaccionDataCommand("process_phs", "Ingreso de Propiedades Horizontales", true, false,
                "Permite agregar las Propiedades Horizontales de un predio que tiene contrucciones ingresadas."));
    }

    /**
     *
     */
    public void selectTransaccionCommand() {
        boolean esta = false;
        prediosSeleccionados.clear();
        predio = null;
        for (TransaccionDataCommand t : transacciones) {
            if (t.getTransaccionCode().equals(transaccionSeleccionada)) {
                trasDataCommand = t;
                esta = true;
                break;
            }
        }

        if (!esta) {
            trasDataCommand = new TransaccionDataCommand();
        }

        disabledIniciar = deshabilitarIniciarTramite();

    }

    private HistoricoTramites createHistorico(GeTipoTramite tipoTramite, String message, List<CatPredio> predios, CatPredio predio) {
        HistoricoTramites ht = null;

        switch (transaccionSeleccionada) {
            case "process_crearPredio": {
                ht = this.registrarHistoricoTramites(tipoTramite, message, message, null, null, true);
                String jsonManzana = jsonUtils.generarJsonStaticModel(manzanaModel);
                registrarDetalle(ht, null, jsonManzana);
                break;
            }
            case "process_eliminarPredio":
            case "process_fusionarPredios":
            case "process_integracionParcelaria":
            case "process_afectaciones": {
                if (predio != null && predio.getId() != null) {
                    if (!predios.contains(predio)) {
                        predios.add(predio);
                    }
                }
                ht = this.registrarHistoricoTramites(tipoTramite, message, message, null, predios);
                for (CatPredio cp : predios) {
                    if (cp != null) {
                        String js = generarJson(cp);
                        this.catastroServices.guardarHistoricoPredio(cp.getNumPredio().longValue(), js, null, this.session.getName_user(),
                                (tipoTramite.getDescripcion() + " No. Seguimiento: " + ht.getId()), (GeDocumentos) null);
                    }
                }
                this.actualizarEstadoPrediosSeleccionados();
                break;
            }
            case "process_phs":
            case "process_divisionPredio":
            case "process_editarConstruccion": {
                ht = this.registrarHistoricoTramites(tipoTramite, message, message, null, predio, true);
                System.out.println("EL HT: " + ht);
                String js = generarJson(predio);
                this.catastroServices.guardarHistoricoPredio(predio.getNumPredio().longValue(), js, null, this.session.getName_user(),
                        (tipoTramite.getDescripcion() + " No. Seguimiento: " + ht.getId()), (GeDocumentos) null);
                break;
            }
            case "process_actualizarLinderosAreas":
            case "process_updateDatos":
            case "process_obrasInternas": {
                ht = this.registrarHistoricoTramites(tipoTramite, message, message, null, predios);
                for (CatPredio cp : predios) {
                    if (cp != null) {
                        String js = generarJson(cp);
                        this.catastroServices.guardarHistoricoPredio(cp.getNumPredio().longValue(), js, null, this.session.getName_user(),
                                (tipoTramite.getDescripcion() + " No. Seguimiento: " + ht.getId()), (GeDocumentos) null);
                    }
                }
                this.actualizarEstadoPrediosSeleccionados();
                // Se quito la clonacion del predio debido a la confusion y eliminacion de datos de las ficha original
                // CatPredio clon = procesoServices.clonarPredio(predio, Short.valueOf("99"), ProcesoUtil.getAllFilesRelationsShip(predio));
                // registramos el predio sin realizar la clonacion de datos.
                break;
            }
            case "process_updateConstruccion": {
                ht = this.registrarHistoricoTramites(tipoTramite, message, message, null, predio, false);
                String js = generarJson(predio);
                this.catastroServices.guardarHistoricoPredio(predio.getNumPredio().longValue(), js, null, this.session.getName_user(),
                        (tipoTramite.getDescripcion() + " No. Seguimiento: " + ht.getId()), (GeDocumentos) null);
                break;
            }
        }
        return ht;
    }

    public String generarJson(CatPredio p) {
        if (p == null) {
            return null;
        }

        if (Utils.isNotEmpty(p.getCatPredioEdificacionCollection())) {
            for (CatPredioEdificacion ed : p.getCatPredioEdificacionCollection()) {
                if (Utils.isNotEmpty(ed.getCatPredioEdificacionPropCollection())) {

                }
            }
        }
        if (p.getCatEscrituraCollection() != null) {
            for (CatEscritura catEscritura : p.getCatEscrituraCollection()) {
                
            }
        }
        JsonUtils jsu = new JsonUtils();
        return jsu.generarJson(p);
    }

    private void actualizarEstadoPrediosSeleccionados() {
        try {
            if (Utils.isNotEmpty(prediosSeleccionados)) {
                for (CatPredio x : prediosSeleccionados) {
                    x.setEstado(EstadosPredio.PENDIENTE);
                    manager.update(x);
                }
            }
            if (predio != null) {
                if (predio.getId() != null) {
                    predio.setEstado(EstadosPredio.PENDIENTE);
                    manager.update(predio);
                }
            }
        } catch (Exception c) {

        }
    }

    private HashMap<String, Object> parameters(GeTipoTramite tipoTramite, HistoricoTramites ht) {
        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put("descripcion", tipoTramite.getDescripcion());// NOMBRE DEL TRAMITE
        parametros.put("prioridad", 50);
        parametros.put("tramite", ht.getId());
        parametros.put("dibujante", dibujante.getUsuario());
        parametros.put("revisor", revisor.getUsuario());

        String folder = "";
        switch (transaccionSeleccionada) {

            case "process_crearPredio": {
                folder = "crear";
                break;
            }
            case "process_fusionarPredios": {
                folder = "fusion";
                break;
            }
            case "process_divisionPredio": {
                folder = "division";
                break;
            }
            case "process_eliminarPredio": {
                folder = "eliminar";
                break;
            }
            case "process_integracionParcelaria": {
                folder = "integracionParcelaria";
                break;
            }
            case "process_afectaciones": {
                folder = "afectaciones";
                break;
            }
            case "process_actualizarLinderosAreas": {
                folder = "actualizarAreasLinderos";
                break;
            }
            case "process_updateConstruccion": {
                folder = "actualizarConstrucciones";
                break;
            }
            case "process_updateDatos": {
                folder = "actualizarDatos";
                break;
            }
            case "process_editarConstruccion": {
                folder = "edit-construccion";
                break;
            }
            case "process_obrasInternas": {
                folder = "obrasInternas";
                break;
            }
            case "process_phs": {
                folder = "phs";
                break;
            }

        }
        if (!transaccionSeleccionada.equals("process_updateDatos")) {
            parametros.put("formEdicionGrafica", "/vistaprocesos/catastro/bpm/" + folder + "/edicionFlujo.xhtml");
        }
        if (transaccionSeleccionada.equals("process_phs")) {
            System.out.println("SE ENVIÌA");
            parametros.put("formPh", "/vistaprocesos/catastro/bpm/" + folder + "/editarAlfaNumerico.xhtml");
        }
        parametros.put("formEdicionAlfanumerica", "/vistaprocesos/catastro/bpm/" + folder + "/edicionFlujo.xhtml");
        parametros.put("formRevision", "/vistaprocesos/catastro/bpm/" + folder + "/revisionFlujo.xhtml");
        return parametros;
    }

    /**
     * @param event
     * @return
     */
    public String onFlowProcessWizard(FlowEvent event) {
        if (transaccionSeleccionada != null && predio != null) {
            if (transaccionSeleccionada.contains("process_divisionPredio") && predio.getPropiedadHorizontal()) {
                com.origami.common.util.JsfUtil.addErrorMessage("Predio esta marcado como Propiedad Horizontal", "");
                return event.getOldStep();
            }
        }
        if (transaccionSeleccionada.contains("process_phs")) {
            prediosLazy = new CatPredioLazy();
            prediosLazy.setEstado("A");
            prediosLazy.setEsPropiedadHorizontal(false);
        }
        return event.getNewStep();
    }

    /**
     * @return
     */
    public List<GeDepartamento> departamentosList() {
        return manager.findAllOrdered(GeDepartamento.class, new String[]{"nombre"}, new Boolean[]{true});
    }

    /**
     * @return
     */
    public List<AclRol> rolesDepartamentoListDibujante() {
        if (dptoDibujante != null) {
            return manager.findAll(com.origami.sgm.database.Querys.getListAclRolByDep, new String[]{"departamento"}, new Object[]{dptoDibujante.getId()});
        } else {
            return null;
        }
    }

    /**
     * @return
     */
    public List<AclUser> userListDibujante() {
        if (rolDibujante != null) {
            return manager.findAll(com.origami.sgm.database.Querys.getListAclUserByRol, new String[]{"idRol"}, new Object[]{rolDibujante.getId()});
        } else {
            return null;
        }
    }

    /**
     * @return
     */
    public List<AclRol> rolesDepartamentoListRevisor() {
        if (dptoRevisor != null) {
            return manager.findAll(com.origami.sgm.database.Querys.getListAclRolByDep, new String[]{"departamento"}, new Object[]{dptoRevisor.getId()});
        } else {
            return null;
        }
    }

    /**
     * @return
     */
    public List<AclUser> userListRevisor() {
        if (rolRevisor != null) {
            // return manager.findAll(Querys.getListAclUserByRol, new String[]{"idRol"}, new Object[]{rolRevisor.getId()});
            return manager.findAll(com.origami.sgm.database.Querys.getListAclUserByRol, new String[]{"idRol"}, new Object[]{216});
        } else {
            return null;
        }
    }

    /**
     * @param event
     */
    public void onRowSelectPredio(SelectEvent event) {
        CatPredio p = (CatPredio) event.getObject();

        Utils.isNotEmpty(p.getCatPredioEdificacionCollection());
        Utils.isNotEmpty(p.getCatPredioPropietarioCollection());
        if (transaccionSeleccionada != null && p != null) {
            if (transaccionSeleccionada.contains("process_divisionPredio") && p.getPropiedadHorizontal()) {
                com.origami.common.util.JsfUtil.addErrorMessage("Predio esta marcado como Propiedad Horizontal", "");
                return;
            }
        }
        if (this.existePredioEnTramite(p)) {
            com.origami.common.util.JsfUtil.addInformationMessage("Error", "Existe un trámite ingresado con el predio seleccionado: " + p.getClaveCat());
            return;
        }

        if (this.existePredioEnRestriccion(p)) {
            com.origami.common.util.JsfUtil.addInformationMessage("Error", "Dibujar Clases de Suelo, Predio Restrigido: " + predio.getClaveCat());
            return;
        }
        predio = p;
        if (trasDataCommand.isRequierePredio()) {
            com.origami.common.util.JsfUtil.addInformationMessage("Info", "Predio " + predio.getClaveCat() + " seleccionado como principal.");
        } else {
            if (trasDataCommand.isRequiereLista()) {
                com.origami.common.util.JsfUtil.addWarningMessage("Info", "El proceso " + trasDataCommand.getTipoTransaccion() + " solo requiere agregar predios.");
                predio = null;
            }
        }

        disabledIniciar = deshabilitarIniciarTramite();
    }

    /**
     * @param event
     */
    public void onRowuNSelectPredio(UnselectEvent event) {
        predio = null;
    }

    /**
     * @param p
     */
    public void addPredio(CatPredio p) {
        if (this.existePredioEnTramite(p)) {
            com.origami.common.util.JsfUtil.addInformationMessage("Error", "Existe un trámite ingresado con el predio seleccionado: " + p.getClaveCat());
            return;
        }

        if (this.existePredioEnRestriccion(p)) {
            com.origami.common.util.JsfUtil.addInformationMessage("Error", "Dibujar Clases de Suelo, Predio Restrigido: " + p.getClaveCat());
            return;
        }
        if (trasDataCommand.getTransaccionCode().equals("process_integracionParcelaria")) {
            if (prediosSeleccionados.size() == 1) {
                com.origami.common.util.JsfUtil.addWarningMessage("Info", "Para este proceso solo puede adicionar 1 predio.");
                return;
            }
        }
        if (predio != null) {
            if (!java.util.Objects.equals(p.getId(), predio.getId())) {
                if (!prediosSeleccionados.contains(p)) {
                    prediosSeleccionados.add(p);
                    com.origami.common.util.JsfUtil.addInformationMessage("Info", "Predio adicionado con exito.");
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Info", "Predio ya se encuentra adicionado.");
                }
            }
        } else {
            if (!prediosSeleccionados.contains(p)) {
                Utils.isNotEmpty(p.getCatPredioEdificacionCollection());
                Utils.isNotEmpty(p.getCatPredioPropietarioCollection());

                if (Utils.isNotEmpty(p.getCatPredioEdificacionCollection())) {
                    for (CatPredioEdificacion ed : p.getCatPredioEdificacionCollection()) {
                        if (Utils.isNotEmpty(ed.getCatPredioEdificacionPropCollection())) {

                        }
                    }
                }
                prediosSeleccionados.add(p);
                com.origami.common.util.JsfUtil.addInformationMessage("Info", "Predio adicionado con exito.");
            } else {
                com.origami.common.util.JsfUtil.addWarningMessage("Info", "Predio ya se encuentra adicionado.");
            }
        }
        disabledIniciar = deshabilitarIniciarTramite();
    }

    /**
     * @param p
     */
    public void deletePredio(CatPredio p) {
        if (prediosSeleccionados.contains(p)) {
            prediosSeleccionados.remove(p);
            com.origami.common.util.JsfUtil.addInformationMessage("Info", "Predio eliminado con exito.");
        }
        disabledIniciar = deshabilitarIniciarTramite();
    }

    private boolean checkColindantes(List<String> codigos) {
        try {
            if (trasDataCommand.getTransaccionCode().equals("process_integracionParcelaria")) {
                if (!codigos.contains(predio.getClaveCat())) {
                    codigos.add(predio.getClaveCat());
                }
                integracionParcelariaServ.checkValidPolygons(codigos);
            }
            if (trasDataCommand.getTransaccionCode().equals("process_fusionarPredios")) {
                if (!codigos.contains(predio.getClaveCat())) {
                    codigos.add(predio.getClaveCat());
                }
                fusionServ.checkValidPolygons(codigos);
            }
            return true;
        } catch (Exception e) {
            com.origami.common.util.JsfUtil.addErrorMessage("Info.", "Los predios seleccionados no son colindantes");
            return false;
        }
    }

    /**
     * @return
     */
    public boolean deshabilitarIniciarTramite() {
        boolean requierePredio = false, requiereListado = false;
        if (trasDataCommand.isRequierePredio()) {
            requierePredio = predio != null;
        }
        if (trasDataCommand.isRequiereLista()) {
            requiereListado = !prediosSeleccionados.isEmpty();
        }
        return !((requierePredio == trasDataCommand.isRequierePredio()) && (requiereListado == trasDataCommand.isRequiereLista()));
    }

    /**
     * return true si existe.
     *
     * @return
     */
    public boolean existeNumTramite() {
        if (numTramite == null || numTramite.trim().isEmpty()) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe ingresar el número de trámite");
            return false;
        } else {
            try {
                com.origami.catastro.extras.models.Radicado find = quipux.getDataQuipux(numTramite);
                return find != null;
//                    return true;
            } catch (Exception e) {
                com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se pudo verificar si existe el número de trámite");
                return true;
            }
        }
    }

    private boolean existePredioEnRestriccion(CatPredio p) {
        if (Objects.nonNull(p)) {
            java.util.Map<String, Object> pm = new HashMap<>();
            pm.put("predio", new BigInteger(p.getId().toString()));
            pm.put("restricciones", new Restricciones(25));
            pm.put("estado", "A");
            List<RestricionPredio> rest = manager.findObjectByParameterList(RestricionPredio.class, pm);
            return Utils.isNotEmpty(rest);
        } else {
            return false;
        }
    }

//<editor-fold defaultstate="collapsed" desc="Getter and Setter">
    /**
     * @return
     */
    public boolean isRenderListado() {
        renderListado = trasDataCommand.getTransaccionCode().equals("process_fusionarPredios")
                || trasDataCommand.getTransaccionCode().equals("process_integracionParcelaria")
                || trasDataCommand.getTransaccionCode().equals("process_actualizarLinderosAreas");
        return renderListado;
    }

    /**
     * @param renderListado
     */
    public void setRenderListado(boolean renderListado) {
        this.renderListado = renderListado;
    }

    /**
     * @return
     */
    public boolean isDisabledIniciar() {

        return disabledIniciar;
    }

    /**
     * @param disabledIniciar
     */
    public void setDisabledIniciar(boolean disabledIniciar) {
        this.disabledIniciar = disabledIniciar;
    }

    /**
     * @return
     */
    public TransaccionDataCommand getTrasDataCommand() {
        return trasDataCommand;
    }

    /**
     * @param trasDataCommand
     */
    public void setTrasDataCommand(TransaccionDataCommand trasDataCommand) {
        this.trasDataCommand = trasDataCommand;
    }

    /**
     * @return
     */
    public List<TransaccionDataCommand> getTransacciones() {
        return transacciones;
    }

    /**
     * @param transacciones
     */
    public void setTransacciones(List<TransaccionDataCommand> transacciones) {
        this.transacciones = transacciones;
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
    public List<CatPredio> getPrediosSeleccionados() {
        return prediosSeleccionados;
    }

    /**
     * @param prediosSeleccionados
     */
    public void setPrediosSeleccionados(List<CatPredio> prediosSeleccionados) {
        this.prediosSeleccionados = prediosSeleccionados;
    }

    /**
     * @return
     */
    public GeDepartamento getDptoDibujante() {
        return dptoDibujante;
    }

    /**
     * @param dptoDibujante
     */
    public void setDptoDibujante(GeDepartamento dptoDibujante) {
        this.dptoDibujante = dptoDibujante;
    }

    /**
     * @return
     */
    public AclRol getRolDibujante() {
        return rolDibujante;
    }

    /**
     * @param rolDibujante
     */
    public void setRolDibujante(AclRol rolDibujante) {
        this.rolDibujante = rolDibujante;
    }

    /**
     * @return
     */
    public AclUser getDibujante() {
        return dibujante;
    }

    /**
     * @param dibujante
     */
    public void setDibujante(AclUser dibujante) {
        this.dibujante = dibujante;
    }

    /**
     * @return
     */
    public GeDepartamento getDptoRevisor() {
        return dptoRevisor;
    }

    /**
     * @param dptoRevisor
     */
    public void setDptoRevisor(GeDepartamento dptoRevisor) {
        this.dptoRevisor = dptoRevisor;
    }

    /**
     * @return
     */
    public AclRol getRolRevisor() {
        return rolRevisor;
    }

    /**
     * @param rolRevisor
     */
    public void setRolRevisor(AclRol rolRevisor) {
        this.rolRevisor = rolRevisor;
    }

    /**
     * @return
     */
    public AclUser getRevisor() {
        return revisor;
    }

    /**
     * @param revisor
     */
    public void setRevisor(AclUser revisor) {
        this.revisor = revisor;
    }

    /**
     * @return
     */
    public String getTransaccionSeleccionada() {
        return transaccionSeleccionada;
    }

    /**
     * @param transaccionSeleccionada
     */
    public void setTransaccionSeleccionada(String transaccionSeleccionada) {
        this.transaccionSeleccionada = transaccionSeleccionada;
    }

    /**
     * @return
     */
    public CatPredioLazy getPrediosLazy() {
        return prediosLazy;
    }

    /**
     * @param prediosLazy
     */
    public void setPrediosLazy(CatPredioLazy prediosLazy) {
        this.prediosLazy = prediosLazy;
    }

    /**
     * @return
     */
    public ManzanaModel getManzanaModel() {
        return manzanaModel;
    }

    /**
     * @param manzanaModel
     */
    public void setManzanaModel(ManzanaModel manzanaModel) {
        this.manzanaModel = manzanaModel;
    }

    /**
     * @return
     */
    public String getNumTramite() {
        return numTramite;
    }

    /**
     * @param numTramite
     */
    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }
//</editor-fold>

    private boolean existePredioEnTramite(CatPredio predio) {
        if (java.util.Objects.nonNull(predio)) {
            java.util.Map<String, Object> pm = new HashMap<>();
            pm.put("numPredio", predio.getNumPredio());
            pm.put("estado", "Pendiente");
            List<HistoricoTramites> hts = manager.findObjectByParameterList(HistoricoTramites.class, pm);
            if (com.origami.common.util.Utils.isNotEmpty(hts)) {
                return true;
            } else {
                pm = new HashMap<>();
                pm.put("predio", predio);
                List<com.origami.sgm.entities.HistoricoTramiteDet> dets = manager.findObjectByParameterList(com.origami.sgm.entities.HistoricoTramiteDet.class, pm);
                for (com.origami.sgm.entities.HistoricoTramiteDet det : dets) {
                    if (det.getTramite().getEstado().trim().contains("Pendiente")) {
                        return true;
                    }
                }
            }
        } else {
            return false;
        }
        return false;
    }

    /**
     * @return
     */
    public List<AclUser> getRevisores() {
        return revisores;
    }

    /**
     * @param revisores
     */
    public void setRevisores(List<AclUser> revisores) {
        this.revisores = revisores;
    }

}
