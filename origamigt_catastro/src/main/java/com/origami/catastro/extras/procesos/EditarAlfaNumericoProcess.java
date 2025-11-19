/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.catastro.extras.procesos;

import com.google.gson.Gson;
import com.origami.app.config.SisVars;
import com.origami.catastro.extras.entities.ibarra.RestricionPredio;
import com.origami.catastro.extras.geotx.model.BloquePredio;
import com.origami.catastro.extras.geotx.model.ModelPhs;
import com.origami.catastro.extras.util.ProcesoUtil;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.censocat.restful.JsonUtils;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.bpm.managedbeans.catastro.RegistrarCuadroAlicuotas;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.events.ValorarPredioPost;
import com.origami.sgm.lazymodels.CatPredioLazy;
import com.origami.sgm.models.NivelModel;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.ejbs.censocat.UploadDocumento;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import com.origami.tramite.service.HistoricoTramiteService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.activiti.engine.task.Task;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.FlowEvent;
import org.primefaces.event.SelectEvent;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeansException;

import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ORIGAMIEC
 */
@Named(value = "editarAlfaNumericoProcess")
@ViewScoped
public class EditarAlfaNumericoProcess extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(EditarAlfaNumericoProcess.class.getName());

    @Inject
    private CatastroServices catastroService;
    @Inject
    private ServletSession ss;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    @Inject
    protected FusionDivisionServices fusionDivisionEjb;
    @Inject
    protected UploadDocumento documentoBean;
    @Inject
    protected OmegaUploader fserv;
    @Inject
    private UserSession sess;
    protected HistoricoTramites ht;
    protected CatPredio predioMatriz;
    private Long idDoc;
    protected Map<Short, ModelPhs> count;
    private final String keyGeoBloque = "geoBloque";
    @Inject
    protected Event<ValorarPredioPost> eventValoracion;
    @Inject
    private HistoricoTramiteService historicoTramiteService;
    /**
     *
     */
    protected CatPredioLazy predios;

    /**
     *
     */
    protected CatPredio predioSeleccionado;

    /**
     *
     */
    protected List<CatCiudadela> ciudadelas;

    /**
     *
     */
    protected Collection<CatPredioEdificacion> edificaciones;

    /**
     *
     */
    protected CatEscritura escritura;

    /**
     *
     */
    protected List<NivelModel> niveles;

    /**
     *
     */
    protected List<CatPredio> prediosGenerados;

    /**
     *
     */
    protected List<CatPredio> prediosGeneradosFiltrados;

    /**
     *
     */
    protected Boolean fichaMatriz;

    /**
     *
     */
    protected BigDecimal totalAlicuotasComunal;

    /**
     *
     */
    protected CatPredioPropietario propietarioSeleccionado;

    /**
     *
     */
    protected int index;

    /**
     *
     */
    protected CatPredioPropietario prop;

    /**
     *
     */
    protected CatPredioAlicuotaComponente componenteSeleccionado;

    /**
     *
     */
    protected List<CatPredioAlicuotaComponente> componenteEliminar;

    /**
     *
     */
    protected List<CatCanton> cantones;

    /**
     *
     */
    protected boolean tieneEscritura;

    /**
     *
     */
    protected boolean skipGenerarPh = true;

    private List<BloquePredio> bloqueGis;
    private List<BloquePredio> bloqueGisMod;
    private BloquePredio geoBloqueSeleccionado;
    private List<BloquePredio> bloqueGisFinal;
    private List<BloquePredio> phsGeneradas;
    private Task currentTask;
    private Boolean editAlfanumerica = Boolean.FALSE;
    protected boolean renderCompletar;
    protected boolean finalizar = true;
    protected List<HistoricoTramiteDet> detallesTramite;
    protected List<CatPredio> prediosTemp;
    private String JSON = "";
    private Boolean existeAreaComunal = false;
    private String observacionEliminacion;
    private CatPredioEdificacion edificacion;
    private final Integer tipoRestriccion = 27;
    private Boolean habilitarCompletar = false;

    @PostConstruct
    public void initView() {
        try {
            if (session != null && session.getTaskID() != null) {
                ht = new HistoricoTramites();
                setTaskId(session.getTaskID());
                ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
                if (ht == null) {
                    System.out.println("No se hayo tramite " + this.getVariable(session.getTaskID(), "tramite").toString());
                    this.continuar();
                }
                List<Task> tasks = engine.getTasksUserProcessId(session.getNameUser(), ht.getIdProceso());
                if (!tasks.isEmpty()) {
                    currentTask = tasks.get(0);
                    if (currentTask.getTaskDefinitionKey().equals("editAlfanumerica")) {
                        editAlfanumerica = Boolean.TRUE;
                    } else {
                        editAlfanumerica = Boolean.FALSE;
                    }
                }
                if (editAlfanumerica) {
                    ht.getHistoricoTramiteDetCollection().stream().filter((d) -> (d.getPredio() != null)).map((d) -> {
                        if (d.getEstado() != null) {
                            if (d.getEstado().equals(Boolean.FALSE)) {
                                renderCompletar = false;
                            } else {
                                renderCompletar = true;
                            }
                        } else {
                            d.setEstado(Boolean.FALSE);
                            renderCompletar = false;
                        }

                        return d;
                    }).map((d) -> {
                        if (d.getNumTasa() == null) {
                            d.setNumTasa(new BigInteger("2"));
                        }
                        return d;
                    }).map((d) -> {
                        if (d.getNumTasa().intValue() == 2) {
                            finalizar = false;
                        }
                        return d;
                    }).forEachOrdered((d) -> {
                        d.setObservaciones(ProcesoUtil.getObservacionesDetalle(ht.getObservacionesCollection(), d.getPredio().getId()));
                        detallesTramite.add(d);
                        this.jsInicialPredio(d.getPredio());
                        prediosTemp.add(d.getPredio());
                    });
                } else {
                    this.continuar();
                }
                escritura = new CatEscritura();
                escritura.setTipoPh(1);
                escritura.setCantAlicuotas(0);
                escritura.setCantBloques(0);
                niveles = new ArrayList<>();
                predioSeleccionado = new CatPredio();
                totalAlicuotasComunal = BigDecimal.ZERO;
                prediosTemp = new ArrayList<>();
                componenteSeleccionado = new CatPredioAlicuotaComponente();
                propietarioSeleccionado = new CatPredioPropietario();
                componenteEliminar = new ArrayList<>();
                prediosGenerados = new ArrayList<>();
                //AQUI EN ADELANTE CARGAR PREDETERMINADO
                cargarDatps(catastroService.getPredioNumPredio(ht.getNumPredio().longValue()));
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }

    }

    public void completar() {
        if (!"".equals(JSON)) {
            for (CatPredio p : prediosGenerados) {
                p.setEstado("P");
                manager.persist(p);
            }
            predioMatriz.setPropiedadHorizontal(Boolean.FALSE);
            predioMatriz.setFichaMadre(Boolean.TRUE);
            manager.persist(predioMatriz);

            HashMap<String, Object> paramt = new HashMap<>();
            paramt.put("prioridad", 50);
            this.completeTask(session.getTaskID(), paramt);
            JsfUtil.addInformationMessage("Info!", "Tarea " + currentTask.getName() + " completada con exito.");
            this.continuar();
        } else {
            JsfUtil.addInformationMessage("", "Debe Generar las alicuotas");
        }
    }

    public void cargarDatps(CatPredio p) {
        predioSeleccionado = p;
        escritura.setCantBloques(cantidadEdificaciones(predioSeleccionado));
        edificaciones = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{predioSeleccionado.getId()});
        predioMatriz = manager.find(CatPredio.class, predioSeleccionado.getId());
        // Para los casos que el area de construcción se encuentre en cero
        // Verifica las construcciones las suma y se actualiza la de la ficha matriz
        if (predioMatriz.getAreaDeclaradaConst() == null) {
            predioMatriz.setAreaDeclaradaConst(BigDecimal.ZERO);
        }
        if (predioMatriz.getAreaDeclaradaConst().doubleValue() == 0) {
            predioMatriz.setAreaDeclaradaConst(sumarAreaConst());
            manager.update(predioMatriz);
        }
        predioSeleccionado = new CatPredio();
        String[] params = {"predioRaiz", "estado"};
        Object[] vals = {BigInteger.valueOf(predioMatriz.getId()), Arrays.asList("A", "P")};
        prediosGenerados = manager.findAll(Querys.getPHsByMatriz, params, vals);
        if (!prediosGenerados.isEmpty()) {
            String[] param = {"idPredio"};
            Object[] val = new Object[1];

            for (int i = 0; i < prediosGenerados.size(); i++) {
                val[0] = prediosGenerados.get(i).getId();
                prediosGenerados.get(i).setEscritura(new CatEscritura());
                if (prediosGenerados.get(i).getTieneEscritura() != null) {
                    if (Objects.equals(prediosGenerados.get(i).getTieneEscritura(), Boolean.TRUE)) {
                        CatEscritura e = (CatEscritura) manager.find(Querys.getEscriturasByPredioDesc, param, val);
                        if (e != null) {
                            prediosGenerados.get(i).setEscritura(e);
                        }
                    }
                }
                Collection<CatPredioPropietario> propietarios = (Collection<CatPredioPropietario>) manager.findAll(Querys.getCatPropietariosByPredio, new String[]{"id"}, new Object[]{prediosGenerados.get(i).getId()});
                if (propietarios == null) {
                    propietarios = new ArrayList<>();
                }
                prediosGenerados.get(i).setCatPredioPropietarioCollection(propietarios);
            }
            fichaMatriz = Boolean.TRUE;
            sumaAlicuotasComunal();
        }
        //PRIMER TAB
        if (Utils.isNotEmpty(prediosGenerados)) {
            if (!this.buscarPhsHijas2()) {
                JsfUtil.addWarningMessage("No se encontraron Phs hijas en la capa bloques", "");
            }
            sumaAlicuotasComunal();
        }
        if (cantidadEdificaciones(predioMatriz) == 0) {
            JsfUtil.addWarningMessage("Debe ingresar Phs hijas en la capa bloques", "");
            if (!this.buscarPhsHijas2()) {
                JsfUtil.addWarningMessage("No se encontraron Phs hijas en la capa bloques", "");
            }
            JsfUtil.update("growl");
        } else {
            this.buscarPhsHijas2();
        }

        errorMensajeTotalAlicuotaComunal();

    }

    public Boolean buscarPhsHijas2() {
        bloqueGisFinal = null;
        bloqueGis = dataBaseIb.getBloques(this.predioMatriz.getClaveCat());
        if (bloqueGisFinal == null) {
            bloqueGisFinal = new ArrayList<>();
        }
        if (Utils.isNotEmpty(bloqueGis)) {
            bloqueGisFinal.addAll(bloqueGis);
            this.countPhsHijas();
            for (BloquePredio bp : bloqueGis) {
                bp.setNiveles(bp.getOrderNiveles());
            }
            bloqueGisFinal.addAll(bloqueGis);
            for (int i = 0; i < bloqueGisFinal.size(); i++) {
                BloquePredio get = bloqueGisFinal.get(i);
                if (get.getEdificacion() != null) {
                    bloqueGis.remove(get);
                }
            }
            if (Utils.isNotEmpty(bloqueGis)) {
                JsfUtil.addInformationMessage("Info.", "Se encontraron " + bloqueGis.size() + " Bloque.");
            }
            return true;
        } else {
            return false;
        }
    }

    public void grabarCuadroAlicuotas() {
        try {
            Gson gson = new Gson();
            BigDecimal alicuotas = BigDecimal.ZERO;
            for (CatPredio pg : prediosGenerados) {
                if (pg.getAlicuotaUtil() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Hay un phs hijas no tiene alicuota.");
                    return;
                }
                if (pg.getAlicuotaUtil().doubleValue() == 0) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Hay un phs hijas que tiene alicuota 0.");
                    return;
                }
                alicuotas = alicuotas.add(pg.getAlicuotaUtil());
                if (pg.getTransients() != null) {
                    Boolean tieneRestriccion = (Boolean) pg.getTransients().getOrDefault("tieneRestriccion", false);
                    if (tieneRestriccion && pg.getTransients().getOrDefault("comentarioRestriccion", "").toString().trim().length() <= 0) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe ingresar el comentario de la restricción.");
                        return;
                    }
                }
            }

            if (alicuotas.compareTo(BigDecimal.valueOf(90)) < 0) {
                JsfUtil.addErrorMessage("Error", "La suma de alícuotas es inferior al 90%.");
                return;
            }

            if (alicuotas.compareTo(BigDecimal.valueOf(100)) > 0) {
                JsfUtil.addErrorMessage("Error", "La suma de alícuotas es mayor al 100%.");
                return;
            }

            if (validarSumaAlicuotas()) {
                componenteEliminar.forEach((cpc) -> {
                    manager.delete(cpc);
                });
                if (Boolean.FALSE.equals(fichaMatriz)) {
                    if (tieneEscritura) {
                        String[] param = {"idPredio"};
                        Object[] val = {predioMatriz.getId()};
                        List<CatEscritura> escs = manager.findAll(Querys.getEscriturasByPredioDesc, param, val);
                        if (!escs.isEmpty()) {
                            escs.stream().map((e) -> {
                                e.setEstado("I");
                                return e;
                            }).forEachOrdered((e) -> {
                                manager.persist(e);
                            });
                        }
                        escritura.setAreaSolar(predioMatriz.getAreaSolar());
                        escritura.setPredio(predioMatriz);
                        escritura.setEstado("A");
                        escritura.setFecCre(new Date());
                        escritura = (CatEscritura) manager.persist(escritura);
                    }

                    predioMatriz.setFichaMadre(Boolean.TRUE);
                    predioMatriz.setPropiedadHorizontal(Boolean.FALSE);
                    predioMatriz.setCantAlicuotas(escritura.getCantAlicuotas());
                    predioMatriz = (CatPredio) manager.persist(predioMatriz);

                }
                try {
                    if (prediosGenerados != null) {
                        prediosGenerados.forEach((p) -> {
                            try {
                                if (p.getTransients().containsKey("tieneRestriccion")) {
                                    Boolean tieneRest = (Boolean) p.getTransients().get("tieneRestriccion");

                                    RestricionPredio restricionPredio = dataBaseIb.findRestricciones(p.getClaveCat(), tipoRestriccion);
                                    if (restricionPredio != null) {

                                        if ("A".equalsIgnoreCase(restricionPredio.getEstado()) && Boolean.FALSE.equals(tieneRest)) {
                                            restricionPredio.setEstado("I");
                                        }

                                        if ("I".equalsIgnoreCase(restricionPredio.getEstado()) && Boolean.TRUE.equals(tieneRest)) {
                                            restricionPredio.setEstado("A");
                                            restricionPredio.setUsuarioInac(null);
                                            restricionPredio.setFechaInac(null);
                                            restricionPredio.setFechaIngreso(new Date());
                                            restricionPredio.setUsuarioIngreso(session.getNameUser());
                                        }

                                        dataBaseIb.saveUpdateRestriccionPredio(restricionPredio);
                                    }

                                }
                            } catch (Exception e) {
                                e.printStackTrace();
                            }

                            if (p.getEscritura() != null) {
                                if (p.getEscritura().getIdEscritura() != null) {
                                    p.setTieneEscritura(true);
                                }
                            }
                        });
                        fusionDivisionEjb.registrarPredios(prediosGenerados, predioMatriz);
                        try {
                            // Convertir a js y guardar en historico tramites y el la ultima tarea llamr a este metodo
                            JSON = gson.toJson(phsGeneradas);
                            //guardo en el historico tramite
                            ht.setTelefonos(JSON);
                            if (Utils.isNotEmpty(ht.getHistoricoTramiteDetCollection())) {
                                for (HistoricoTramiteDet hd : ht.getHistoricoTramiteDetCollection()) {
                                    hd.getPredio().setEstado("P");
                                    manager.persist(hd);
                                }
                            }
                            historicoTramiteService.edit(ht);

                        } catch (Exception e) {
                            System.out.println(e);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("EROR: " + e.getMessage());
                    LOG.log(Level.SEVERE, "", e);
                }
                JsfUtil.addInformationMessage("Info", "Cuadro de alícuotas guardado correctamente.");
                habilitarCompletar = true;
            } else {
                JsfUtil.addWarningMessage("Suma de alícuotas es mayor a 100%, rectificar la asignación.", "");
                JsfUtil.update("growl");
                habilitarCompletar = false;
            }
            JsfUtil.update("registroPHForm");
            JsfUtil.update("pngBotones");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
            com.origami.common.util.JsfUtil.addErrorMessage("Error", " Hubo un error al procesar la inforamción. " + e.getMessage());
            JsfUtil.update("growl");
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/gestionarPH/gestionarPH.xhtml");
        }
    }

    /**
     * @return
     */
    public List<CatTiposDominio> getDominios() {
        return manager.findAllObjectOrder(CatTiposDominio.class, new String[]{"nombre"}, true);
    }

    /**
     * @param p
     * @return
     */
    public Integer cantidadEdificaciones(CatPredio p) {
        Collection<CatPredioEdificacion> eds = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{p.getId()});
        return eds != null ? eds.size() : 0;
    }

    /**
     * @param event
     * @return
     */
    public String onFlowProcess(FlowEvent event) {
        System.out.println("OldStep " + event.getOldStep() + " NewStep " + event.getNewStep() + ", skipGenerarPh " + skipGenerarPh);

        if (isBackNavigation(event.getOldStep(), event.getNewStep())) {
            return event.getNewStep();
        }

        if (event.getNewStep().equals("escritura_ficha_madre")) {
            if (Utils.isNotEmpty(bloqueGis)) {
                JsfUtil.addWarningMessage("Advertencia", "Debe ingresar todos los bloques.");
            } else {
                if (count == null) {
                    count = new HashMap<>();
                }
                if (this.bloqueGisFinal == null) {
                    JsfUtil.addErrorMessage("Bloque", "No se encontrarón bloques dibujados");
                    return null;
                }
                if (Utils.isEmpty(bloqueGis)) {
                    bloqueGis = dataBaseIb.getBloques(this.predioMatriz.getClaveCat());
                }
                predioMatriz.setAreaCubiertaConstrComunal(BigDecimal.ZERO);
                this.bloqueGis.forEach((dg) -> {
                    dg.getNiveles().forEach((nvb) -> {
                        if (nvb.getNumeracion().equals(Short.valueOf("0"))) {
                            existeAreaComunal = true;
                            System.out.println("nvb.getAreaPiso() " + nvb.getAreaPiso() + " nvb.getArea_piso() " + nvb.getArea_piso());
                            predioMatriz.setAreaCubiertaConstrComunal(predioMatriz.getAreaCubiertaConstrComunal().add(nvb.getArea_piso()));
                        }
                        ModelPhs get = count.get(nvb.getNumeracion());
                        if (get == null) {
                            count.put(nvb.getNumeracion(), new ModelPhs(nvb.getPiso(), nvb.getNumeracion(), nvb.getNum()));
                        }
                    });
                });
                manager.persist(predioMatriz);
                System.out.println(count + " >>> " + predioMatriz + " existe area comunal " + existeAreaComunal);
                if (existeAreaComunal) {
                    escritura.setCantAlicuotas(count.size() - 1);
                } else {
                    escritura.setCantAlicuotas(count.size());
                }
                predioMatriz = this.catastroService.getPredioId(predioMatriz.getId());
            }
        }
        if (event.getNewStep().equals("predios_generados")) {
            if (!prediosGenerados.isEmpty()) {
                System.out.println("Verificar cuadro de alicuotas esta comentado");
                if (escritura.getCantAlicuotas() != (existeAreaComunal ? count.size() - 1 : count.size())) {
                    JsfUtil.addWarningMessage("Advertencia", "No coincide cantidad de alicutas ingresadas con phs hijas de la basegráfica");
                    return event.getOldStep();
                }
                this.generarAlicuotas();
                for (CatPredio phg : prediosGenerados) {
                    Boolean restriccion = verificarRestriccion(phg);
                    phg.add("tieneRestriccion", restriccion);
                    System.out.println("phd tieneRestriccion " + phg.get("tieneRestriccion"));
                    phg.setEstado("P");
                    manager.persist(phg);
                }
                return "predios_generados";
            }
            if (!validarAlicuotasPorNivel()) {
                return event.getOldStep();
            } else {
                generarAlicuotas();
            }
        }
        if (event.getOldStep().equals("predios_generados")) {
            niveles.clear();
            prediosGenerados.clear();
            predioSeleccionado = new CatPredio();
            predioMatriz = null;
            return "ficha_madre";
        } else if (event.getOldStep().equals("generar_phs")) {
            if (skipGenerarPh) {
                return "escritura_ficha_madre";
            }
        }
        System.out.println("areaTerrenoComunal " + predioMatriz.getAreaTerrenoComunal() + "areaCubiertaConstrComunal" + predioMatriz.getAreaCubiertaConstrComunal());
        predioMatriz = manager.persist(predioMatriz);
        return event.getNewStep();
    }

    private boolean isBackNavigation(String oldStep, String newStep) {
        List<String> order = Arrays.asList("registro_bloques", "escritura_ficha_madre", "predios_generados");
        return order.indexOf(newStep) < order.indexOf(oldStep);
    }

    private void countPhsHijas() {
        if (count == null) {
            count = new HashMap<>();
        }
        if (bloqueGisFinal != null) {
            this.bloqueGisFinal.forEach((dg) -> {
                dg.getNiveles().forEach((nvb) -> {
                    if (nvb.getNumeracion().equals(Short.valueOf("0"))) {
                        existeAreaComunal = true;
                    }
                    ModelPhs get = count.get(nvb.getNumeracion());
                    if (get == null) {
                        count.put(nvb.getNumeracion(), new ModelPhs(nvb.getPiso(), nvb.getNumeracion(), nvb.getNum()));
                    }
                });
            });
        }
        if (existeAreaComunal) {
            escritura.setCantAlicuotas(count.size() - 1);
        } else {
            escritura.setCantAlicuotas(count.size());
        }
    }

    /**
     * Realiza la verificacion del predio
     */
    private BigDecimal sumarAreaConst() {
        try {
            if (Utils.isEmpty(edificaciones)) {
                return BigDecimal.ZERO;
            }
            BigDecimal areaConst = BigDecimal.ZERO;
            for (CatPredioEdificacion b : edificaciones) {
                if (b.getNoEdificacion() <= Short.valueOf("0")) {
                    continue;
                }
                if (b.getAreaBloque() == null) {
                    b.setAreaBloque(BigDecimal.ZERO);
                }
                areaConst = areaConst.add(b.getAreaBloque());
            }
            return areaConst;
        } catch (Exception e) {
            System.out.println("ERROR : " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * @return
     */
    protected boolean validarAlicuotasPorNivel() {
        for (CatPredioEdificacion ed : edificaciones) {
            int totalAlicuotasPorNivel = 0;
            totalAlicuotasPorNivel = niveles.stream().filter((n) -> (Objects.equals(n.getNoEdificacion(), ed.getNoEdificacion()))).map((n) -> (n.getCantDpto() + n.getCantBodegas() + n.getCantParqueos())).reduce(totalAlicuotasPorNivel, Integer::sum);
            if (totalAlicuotasPorNivel != ed.getCantAlicuotas()) {
                JsfUtil.addWarningMessage("El Bloque " + ed.getNoEdificacion() + " tiene " + ed.getCantAlicuotas() + " hijas y la suma de alicuotas de los niveles da " + totalAlicuotasPorNivel, ", no coinciden.");
                JsfUtil.update("growl");
                return false;
            }
        }
        return true;
    }


    /**
     * Genera el cuadro de alicuotas ingresadas.
     */
    public void generarAlicuotas() {
        BigInteger numP = fusionDivisionEjb.generarNumPredio();
        System.out.println("skipGenerarPh " + skipGenerarPh);
        if (!skipGenerarPh) {
            for (NivelModel n : niveles) {
                short unidad = this.buscarUltimaUnidadBloquePiso(n.getNoEdificacion(), (short) n.getNroNivel());
                for (int i = 0; i < n.getCantDpto(); i++) {
                    unidad++;
                    CatPredio copyPredio = copyPredio(0, n.getNoEdificacion(), (short) n.getNroNivel(), unidad, numP, n.getHijas().get(i));
                    if (copyPredio != null) {
                        prediosGenerados.add(copyPredio);
                        numP = numP.add(new BigInteger("1"));
                    }
                }
                for (int i = 0; i < n.getCantBodegas(); i++) {
                    prediosGenerados.add(copyPredio(1, n.getNoEdificacion(), (short) n.getNroNivel(), unidad++, numP));
                    numP = numP.add(new BigInteger("1"));
                }
                for (int i = 0; i < n.getCantParqueos(); i++) {
                    prediosGenerados.add(copyPredio(2, n.getNoEdificacion(), (short) n.getNroNivel(), unidad++, numP));
                    numP = numP.add(new BigInteger("1"));
                }
            }
        } else { //  Cuando skipGenerarPh =  true
            switch (this.escritura.getTipoPh()) {
                //  Siempre ingresa aqui (PHH)
                case 1: // PHH
                    for (int i = 0; i < escritura.getCantAlicuotas(); i++) {
                        Short piso = Short.valueOf("" + (i + 1));
                        System.out.println("Generando Predio " + piso);
                        CatPredio copyPredio = copyPredio(1, piso, Short.valueOf("0"), Short.valueOf("0"), numP, null);
                        if (copyPredio != null) {
                            if (copyPredio.getTransients() == null) {
                                copyPredio.setTransients(new HashMap<>());
                            }
                            copyPredio.getTransients().put("tempBloque", count.get(i));
                            prediosGenerados.add(copyPredio);
                            try {
                                this.manager.getNativeQuery("SELECT sgm_app.copy_data_predio(" + predioMatriz.getId() + ", " + copyPredio.getId() + ")", null);
                                this.dataBaseIb.actualizarCodigoTempBloque(copyPredio, count.get(i), predioMatriz);
                            } catch (Exception e) {
                                System.out.println("Error al copiar usos " + e.getMessage());
                            }
                        }
                        numP = numP.add(new BigInteger("1"));
                    }
                    break;
                default: //PHV O (PHV Y PHH)
                    for (NivelModel n : niveles) {
                        short unidad = this.buscarUltimaUnidadBloquePiso(n.getNoEdificacion(), (short) n.getNroNivel());
                        for (int i = 0; i < n.getCantDpto(); i++) {
                            unidad++;
                            CatPredio copyPredio = copyPredio(0, n.getNoEdificacion(), (short) n.getNroNivel(), unidad, numP, n.getHijas().get(i));
                            if (copyPredio != null) {
                                prediosGenerados.add(copyPredio);
                                numP = numP.add(new BigInteger("1"));
                            }
                        }
                        for (int i = 0; i < n.getCantBodegas(); i++) {
                            unidad++;
                            prediosGenerados.add(copyPredio(1, n.getNoEdificacion(), (short) n.getNroNivel(), unidad, numP));
                            numP = numP.add(new BigInteger("1"));
                        }
                        for (int i = 0; i < n.getCantParqueos(); i++) {
                            unidad++;
                            prediosGenerados.add(copyPredio(2, n.getNoEdificacion(), (short) n.getNroNivel(), unidad, numP));
                            numP = numP.add(new BigInteger("1"));
                        }
                    }
                    break;
            }
        }
        if (Utils.isNotEmpty(prediosGenerados)) {
            for (CatPredio ph : prediosGenerados) {
                if (Boolean.TRUE.equals(ph.getPropiedadHorizontal()) && ph.getAlicuotaUtil() == null) {
                    ph.setAlicuotaUtil(BigDecimal.ZERO);
                    ph.setAlicuotaConst(BigDecimal.ZERO);
                    ph.setAlicuotaTerreno(BigDecimal.ZERO);
                    ph.setAreaSolar(BigDecimal.ZERO);
                    ph.setAreaDeclaradaConst(BigDecimal.ZERO);
                    ph.setAreaCultivos(BigDecimal.ZERO);
                    ph.setAvaluoSolar(BigDecimal.ZERO);
                    ph.setAvaluoCultivos(BigDecimal.ZERO);
                    ph.setAvaluoObraComplement(BigDecimal.ZERO);
                    ph.setAvaluoConstruccion(BigDecimal.ZERO);
                    ph.setAvaluoMunicipal(BigDecimal.ZERO);
                    ph.setBaseImponible(BigDecimal.ZERO);
                    manager.persist(ph);
                }
            }
        }
        System.out.println("PREDIOS GENERADOS : " + prediosGenerados.size());
    }

    /**
     * @param noEdificacion
     * @param piso
     * @return
     */
    protected Short buscarUltimaUnidadBloquePiso(Short noEdificacion, Short piso) {
        Short ultimaUnidad = 0;
        for (CatPredio pg : prediosGenerados) {
            if (Objects.equals(pg.getBloque(), noEdificacion) && Objects.equals(pg.getPiso(), piso)) {
                if (ultimaUnidad < pg.getUnidad()) {
                    ultimaUnidad = pg.getUnidad();
                }
            }
        }
        return ultimaUnidad;
    }

    /**
     * @param tipo
     * @param bloque
     * @param piso
     * @param unidad
     * @param numP
     * @return
     */
    protected CatPredio copyPredio(int tipo, Short bloque, Short piso, Short unidad, BigInteger numP) {
        try {
            CatPredio ph = new CatPredio();
            BeanUtils.copyProperties(predioMatriz, ph);
            ph.setId(null);
            ph.setInstCreacion(new Date());
            ph.setBloque(bloque);
            ph.setPiso(piso);
            ph.setUnidad(unidad);
            ph.setPredioRaiz(new BigInteger(predioMatriz.getId().toString()));
            ph.setPropiedadHorizontal(Boolean.TRUE);
            ph.setEscritura(new CatEscritura());
            ph.setNumDepartamento(tipo == 0 ? (unidad + 100) + "" : null);
            ph.setAreaDeclaradaConst(null);
            ph.setCatPredioPropietarioCollection(new ArrayList<>());
            ph.setAlicuotaComponentes(new ArrayList<>());
            ph.setNumPredio(numP);
            ph.setNumeroFicha(numP);
            ph.setObservaciones(null);
            ph = fusionDivisionEjb.registrarPredio(ph);
            return ph;
        } catch (BeansException ex) {
            Logger.getLogger(RegistrarCuadroAlicuotas.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    /**
     * @param tipo
     * @param bloque
     * @param piso
     * @param unidad
     * @param numP
     * @param numeracion
     * @return
     */
    protected CatPredio copyPredio(int tipo, Short bloque, Short piso, Short unidad, BigInteger numP, Short numeracion) {
        try {
            CatPredio ph = Utils.clone(predioMatriz);
            ph.setId(null);
            ph.setInstCreacion(new Date());
            ph.setBloque(bloque);
            ph.setPiso(piso);
            ph.setUnidad(unidad);
            ph.setPredioRaiz(new BigInteger(predioMatriz.getId().toString()));
            ph.setPropiedadHorizontal(Boolean.TRUE);
            ph.setEscritura(new CatEscritura());
            ph.setNumDepartamento(tipo == 0 ? (unidad + 100) + "" : null);
            ph.setAreaDeclaradaConst(null);
            ph.setAlicuotaComponentes(new ArrayList<>());
            ph.setNumPredio(numP);
            ph.setNumeroFicha(numP);
            ph.setObservaciones(null);
            ph.setCatPredioS6(null);
            ph.setCatPredioS4(null);
            ph.setFichaMadre(false);
            ph.setCatPredioPropietarioCollection(null);

            ph.setAlicuotaUtil(BigDecimal.ZERO);
            ph.setAlicuotaConst(BigDecimal.ZERO);
            ph.setAlicuotaTerreno(BigDecimal.ZERO);
            ph.setAreaSolar(BigDecimal.ZERO);
            ph.setAreaDeclaradaConst(BigDecimal.ZERO);
            ph.setAreaCultivos(BigDecimal.ZERO);
            ph.setAvaluoSolar(BigDecimal.ZERO);
            ph.setAvaluoCultivos(BigDecimal.ZERO);
            ph.setAvaluoObraComplement(BigDecimal.ZERO);
            ph.setAvaluoConstruccion(BigDecimal.ZERO);
            ph.setAvaluoMunicipal(BigDecimal.ZERO);
            ph.setBaseImponible(BigDecimal.ZERO);
            ph.setEstado("P");

            // generamos la clave anterior
            ph.setPredialant(Utils.claveCatastral(ph));
            // Creamos la lista de las phs hijas generadas
            BloquePredio bloqueGeoData = new BloquePredio();
            if (phsGeneradas == null) {
                phsGeneradas = new ArrayList<>();
            }

            bloqueGeoData.setBloCod(predioMatriz.getClaveCat());
            bloqueGeoData.setCodigoPh(ph.getCodigoPredial());
            if (numeracion == null) {
                bloqueGeoData.setNumeracion(bloque.intValue());
            } else {
                bloqueGeoData.setNumeracion(numeracion.intValue());
            }
            // verificamos que no exista la clave ingresada para el caso de modificatoria
            boolean existe = this.catastroService.existePredio(ph);
            if (!existe) {
                for (CatPredio pg : prediosGenerados) {
                    if (pg.getClaveCat().contains(ph.getCodigoPredial())) {
                        existe = true;
                        break;
                    }
                }
            } else {

            }
            System.out.println("Existe Ph " + ph.getCodigoPredial() + " " + existe);
            if (ph.getTransients() == null) {
                ph.setTransients(new HashMap<>());
            }
            if (existe) {
                phsGeneradas.add(bloqueGeoData);
                Boolean tieneRest = verificarRestriccion(ph);
                ph.getTransients().put("tieneRestriccion", tieneRest);
            } else {
                phsGeneradas.add(bloqueGeoData);
                ph = fusionDivisionEjb.registrarPredio(ph);
                ph.getTransients().put("tieneRestriccion", false);
                ph.getTransients().put("comentarioRestriccion", "");
                return ph;
            }
        } catch (BeansException beansException) {
            System.out.println("ERROR : " + beansException);
        } catch (Exception ex) {
            System.out.println("ERROR : " + ex);
        }
        return null;
    }

    public Boolean verificarRestriccion(CatPredio ph) {
        RestricionPredio rest = dataBaseIb.findRestricciones(ph.getClaveCat(), tipoRestriccion);
        if (rest != null) {
            boolean aCase = "A".equalsIgnoreCase(rest.getEstado());
            if (aCase) {
                if (rest.getComentario() == null) {
                    ph.add("comentarioRestriccion", "BE NO EDIFICADO");
                } else {
                    ph.add("comentarioRestriccion", rest.getComentario());
                }
            } else {
                ph.add("comentarioRestriccion", "");
            }
            return aCase;
        } else {
            return false;
        }
    }

    /**
     * @return
     */
    protected boolean validarSumaAlicuotas() {
        return totalAlicuotasComunal.compareTo(new BigDecimal("100")) < 1;
    }

    /**
     *
     */
    public void sumaAlicuotasComunal() {
        totalAlicuotasComunal = BigDecimal.ZERO;
        prediosGenerados.stream().filter((p) -> (p.getAlicuotaConst() != null)).forEachOrdered((p) -> {
            totalAlicuotasComunal = totalAlicuotasComunal.add(p.getAlicuotaConst());
        });
    }

    /**
     * @param pos
     */
    public void addComponenteAlicuotas(int pos) {
        index = pos;

        componenteSeleccionado.setPredio(prediosGenerados.get(index));
        componenteSeleccionado = (CatPredioAlicuotaComponente) manager.persist(componenteSeleccionado);
        prediosGenerados.get(index).getAlicuotaComponentes().add(componenteSeleccionado);

        List<CatPredioAlicuotaComponente> comps = prediosGenerados.get(index).getAlicuotaComponentes();
        BigDecimal areaConstruccion = BigDecimal.ZERO;
        BigDecimal areaDeclarada = BigDecimal.ZERO;
        BigDecimal alicuotaUtil = BigDecimal.ZERO;
        BigDecimal alicuotaComunal = BigDecimal.ZERO;

        for (CatPredioAlicuotaComponente c : comps) {
            if (c.getAlicuotaComunal() != null) {
                alicuotaComunal = alicuotaComunal.add(c.getAlicuotaComunal());
            }
            if (c.getAlicuotaUtil() != null) {
                alicuotaUtil = alicuotaUtil.add(c.getAlicuotaUtil());
            }
            if (c.getAreaConstruccion() != null) {
                areaConstruccion = areaConstruccion.add(c.getAreaConstruccion());
            }
            if (c.getAreaDeclarada() != null) {
                areaDeclarada = areaDeclarada.add(c.getAreaDeclarada());
            }
        }
        prediosGenerados.get(index).setAlicuotaConst(alicuotaComunal.equals(BigDecimal.ZERO) ? null : alicuotaComunal);
        prediosGenerados.get(index).setAlicuotaUtil(alicuotaUtil.equals(BigDecimal.ZERO) ? null : alicuotaUtil);
        prediosGenerados.get(index).setAreaConstPh(areaConstruccion.equals(BigDecimal.ZERO) ? null : areaConstruccion);
        prediosGenerados.get(index).setAreaDeclaradaConst(areaDeclarada.equals(BigDecimal.ZERO) ? null : areaDeclarada);

        componenteSeleccionado = new CatPredioAlicuotaComponente();

        sumaAlicuotasComunal();

        errorMensajeTotalAlicuotaComunal();
    }

    /**
     * @param pos
     */
    public void updatePH(int pos) {
        index = pos;

        List<CatPredioAlicuotaComponente> comps = prediosGenerados.get(index).getAlicuotaComponentes();
        BigDecimal areaConstruccion = BigDecimal.ZERO;
        BigDecimal areaDeclarada = BigDecimal.ZERO;
        BigDecimal alicuotaUtil = BigDecimal.ZERO;
        BigDecimal alicuotaComunal = BigDecimal.ZERO;

        for (CatPredioAlicuotaComponente c : comps) {
            if (c.getAlicuotaComunal() != null) {
                alicuotaComunal = alicuotaComunal.add(c.getAlicuotaComunal());
            }
            if (c.getAlicuotaUtil() != null) {
                alicuotaUtil = alicuotaUtil.add(c.getAlicuotaUtil());
            }
            if (c.getAreaConstruccion() != null) {
                areaConstruccion = areaConstruccion.add(c.getAreaConstruccion());
            }
            if (c.getAreaDeclarada() != null) {
                areaDeclarada = areaDeclarada.add(c.getAreaDeclarada());
            }
        }
        prediosGenerados.get(index).setAlicuotaConst(alicuotaComunal.equals(BigDecimal.ZERO) ? null : alicuotaComunal);
        prediosGenerados.get(index).setAlicuotaUtil(alicuotaUtil.equals(BigDecimal.ZERO) ? null : alicuotaUtil);
        prediosGenerados.get(index).setAreaConstPh(areaConstruccion.equals(BigDecimal.ZERO) ? null : areaConstruccion);
        prediosGenerados.get(index).setAreaDeclaradaConst(areaDeclarada.equals(BigDecimal.ZERO) ? null : areaDeclarada);

        sumaAlicuotasComunal();

        errorMensajeTotalAlicuotaComunal();
    }

    /**
     * @param posPredio
     * @param postComponente
     */
    public void deleteComponenteAlicuotas(int posPredio, int postComponente) {
        index = posPredio;

        CatPredioAlicuotaComponente comp = prediosGenerados.get(index).getAlicuotaComponentes().get(postComponente);
        if (!componenteEliminar.contains(comp)) {
            componenteEliminar.add(comp);
        }
        prediosGenerados.get(index).getAlicuotaComponentes().remove(postComponente);
    }

    /**
     * @param pos
     * @param e
     */
    public void updateEscritura(int pos, CatEscritura e) {
        index = pos;
        prediosGenerados.get(index).setEscritura(e);

    }

    /**
     * @param pos
     */
    public void grabarEscritura(int pos) {
        index = pos;
        CatEscritura e = prediosGenerados.get(index).getEscritura();
        if (e.getIdEscritura() == null) {
            e.setFecCre(new Date());
        }
        prediosGenerados.get(index).setTieneEscritura(Boolean.TRUE);
        CatPredio p = (CatPredio) manager.persist(prediosGenerados.get(index));
        prediosGenerados.remove(index);
        prediosGenerados.add(index, p);
        e.setPredio(prediosGenerados.get(index));
        e.setEstado("A");
        e.setCantAlicuotas(null);
        try {

            e = (CatEscritura) manager.persist(e);
            prediosGenerados.get(index).setEscritura(e);
            com.origami.common.util.JsfUtil.addInformationMessage("Escritura", " actualizada con exito.");
            JsfUtil.update("growl");
        } catch (Exception ex) {
            JsfUtil.addErrorMessage("Error: Escritura no grabada.", "");
            JsfUtil.update("growl");
        }

    }

    /**
     * @param propietario
     * @param pos
     */
    public void propietario(CatPredioPropietario propietario, int pos) {
        index = pos;
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(prediosGenerados.get(index).getId().toString());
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
        p.add("true");
        params.put("editar", p);

        Utils.openDialog("/resources/dialog/propietarios_1", params, "300", "35");
    }

    /**
     * @param event
     */
    public void procesarPropietario(SelectEvent event) {

        propietarioSeleccionado = (CatPredioPropietario) event.getObject();
        if (propietarioSeleccionado != null) {

            if (!prediosGenerados.get(index).getCatPredioPropietarioCollection().contains(propietarioSeleccionado)) {
                prediosGenerados.get(index).getCatPredioPropietarioCollection().add(propietarioSeleccionado);
            } else {
            }

            com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Propietarios actualizadas satisfactoriamente");
            JsfUtil.update("phs:" + index + ":dtPropietarios");
        }
    }

    /**
     * @param propietario
     * @param post
     */
    public void eliminarPropietario(CatPredioPropietario propietario, int post) {
        index = post;
        propietario.setEstado("I");
        propietario.setModificado(sess.getNameUser());
        propietario = catastroService.guardarPropietario(propietario, sess.getNameUser());
        prediosGenerados.get(index).getCatPredioPropietarioCollection().remove(propietario);
        JsfUtil.addInformationMessage("Propietario", "Propietario eliminado.");
        JsfUtil.update("phs:" + index + ":dtPropietarios");
    }

    /**
     * Se realiza la verificacion que se halla seleccionado el bloque, y se
     * envia a mostrar el dialogo para ingreso de bloque
     *
     * @param ed
     */
    public void bloque(CatPredioEdificacion ed) {
        if (ed != null) {
            // Si el predio fue editado en el grafico buscamos el registro del bloque
            if (Utils.isNotEmpty(bloqueGisFinal)) {
                for (BloquePredio bloqueGi : bloqueGisFinal) {
                    if (Objects.equals(bloqueGi.getNumBloq(), ed.getNoEdificacion())) {
                        ss.agregarParametro(keyGeoBloque, bloqueGi);
                    }
                }
            }
        } else {
            if (geoBloqueSeleccionado == null) {
                JsfUtil.addWarningMessage("Advertencia.", "Debe Seleccionar el bloque a ingresar en la tabla 'Bloque Nuevos'.");
                return;
            }
            ss.agregarParametro(keyGeoBloque, this.geoBloqueSeleccionado);
        }

        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predioMatriz.getId().toString());
        params.put("idPredio", p);

        p = new ArrayList<>();
        p.add((ed == null) + "");
        params.put("nuevo", p);

        if (ed != null) {
            p = new ArrayList<>();
            p.add(ed.getId().toString());
            params.put("idCatPredioBloq", p);
        }
        p = new ArrayList<>();
        p.add("false");
        params.put("ver", p);

        Utils.openDialog("/resources/dialog/edificacionesPredio", params, "520");
    }

    /**
     * Procesa el bloque despues que se cierra el dialogo de ingreso de bloque
     *
     * @param event
     */
    public void procesarBloque(SelectEvent event) {
        CatPredioEdificacion bloque = (CatPredioEdificacion) event.getObject();
        if (bloque != null) {
            verificarBloque(bloque, predioMatriz);

            predioMatriz.setAreaDeclaradaConst(this.sumarAreaConst());
            predioMatriz.setAreaCubiertaConstr(predioMatriz.getAreaDeclaradaConst());
            if (ss.tieneParametro(keyGeoBloque)) {
                ss.getParametros().remove(keyGeoBloque);
            }
            // Verificamos que haya seleccionado un bloque gis
            if (geoBloqueSeleccionado != null) {
                if (bloqueGisFinal == null) {
                    bloqueGisFinal = new ArrayList<>();
                }
                bloqueGisFinal.add(geoBloqueSeleccionado);
                bloqueGis.remove(geoBloqueSeleccionado);
                geoBloqueSeleccionado = null;
            }
            if (predioMatriz.getCatPredioS4() == null) {
                CatPredioS4 catPredioS4 = new CatPredioS4();
                catPredioS4.setPredio(predioMatriz);
                predioMatriz.setCatPredioS4((CatPredioS4) this.manager.persist(catPredioS4));

            }
            if (predioMatriz.getCatPredioS4().getEstadoSolar() == null || predioMatriz.getCatPredioS4().getEstadoSolar().equals(this.catastroService.getDefaultItem("predio.estado_solar"))) {
                predioMatriz.getCatPredioS4().setEstadoSolar(this.catastroService.getItemByCatalagoOrder("predio.estado_solar", BigInteger.ONE));
                this.manager.persist(predioMatriz.getCatPredioS4());
            }
            manager.persist(predioMatriz);
            edificaciones = predioMatriz.getCatPredioEdificacionCollection();
            /*try {
                manager.flush();
            } catch (Exception e) {
                LOG.log(Level.WARNING, "No se pudo hacer flush antes de la valoración", e);
            }*/
            this.eventValoracion.fire(new ValorarPredioPost(this.predioMatriz.getClaveCat(), this.predioMatriz.getPredialant(), 2, this.predioMatriz.getTipoPredio()));
            System.out.println("areaTerrenoComunal " + predioMatriz.getAreaTerrenoComunal() + "areaCubiertaConstrComunal" + predioMatriz.getAreaCubiertaConstrComunal());

            actualizarPredioMatrizPostValoracion();
        }
    }

    private void actualizarPredioMatrizPostValoracion() {
        try {
            predioMatriz = manager.find(CatPredio.class, predioMatriz.getId());
            predioMatriz = this.catastroService.sumarAreasAvaluos(predioMatriz, null);
            edificaciones = predioMatriz.getCatPredioEdificacionCollection();

            System.out.println("areaTerrenoComunal " + predioMatriz.getAreaTerrenoComunal()
                    + " areaCubiertaConstrComunal " + predioMatriz.getAreaCubiertaConstrComunal());
            System.out.println("Avaluo Construccion " + predioMatriz.getAvaluoConstruccion());
            JsfUtil.update("pngAvaluos");
            JsfUtil.redirectCurrentPage();
        } catch (Exception e) {
            LOG.log(Level.WARNING, "No se pudo refrescar predioMatriz post valoración", e);
        }
    }


    public void verificarBloque(CatPredioEdificacion bloque, CatPredio predioMatriz) {
        if (Utils.isEmpty(predioMatriz.getCatPredioEdificacionCollection())) {
            predioMatriz.setCatPredioEdificacionCollection(new ArrayList<>());
        }
        if (!predioMatriz.getCatPredioEdificacionCollection().contains(bloque)) {
            predioMatriz.getCatPredioEdificacionCollection().add(bloque);
        } else {
            ((List) predioMatriz.getCatPredioEdificacionCollection()).set(((List) predioMatriz.getCatPredioEdificacionCollection()).indexOf(bloque), bloque);
        }
    }

    public void ingresoObsBloque(CatPredioEdificacion edificacion) {
        this.edificacion = edificacion;
        JsfUtil.update("dlgConfirmarEliminacion");
    }

    public void eliminarBloque() {
        try {
            if (this.observacionEliminacion == null) {
                JsfUtil.addErrorMessage("", "Debe Ingresar el motivo de la eliminación");
                return;
            }
            if (this.observacionEliminacion.trim().length() == 0) {
                JsfUtil.addErrorMessage("", "Debe Ingresar el motivo de la eliminación");
                return;
            }
            String jsAnt = generarJson(predioMatriz);
            edificacion.setEstado("I");
            edificacion.setObservaciones(this.observacionEliminacion);
            edificacion.setModificado(this.session.getNameUser());
            //reemplaza el numero de bloque de los bloques superiores al eliminado
            if (predioMatriz.getAreaDeclaradaConst() == null) {
                predioMatriz.setAreaDeclaradaConst(BigDecimal.ZERO);
            }
            if (edificacion.getAreaBloque() == null) {
                edificacion.setAreaBloque(BigDecimal.ZERO);
            }
            if (predioMatriz.getAreaDeclaradaConst().doubleValue() > 0) {
                predioMatriz.setAreaDeclaradaConst(predioMatriz.getAreaDeclaradaConst().subtract(edificacion.getAreaBloque()));
            }
            this.catastroService.guardarEdificacion(edificacion);
            edificaciones.remove(edificacion);
            predioMatriz.setCatPredioEdificacionCollection(edificaciones);
            predioMatriz = this.catastroService.savePredio(predioMatriz);
            String js = generarJson(predioMatriz);
            if (catastroService.guardarHistoricoPredio(predioMatriz.getNumPredio().longValue(), jsAnt, js, this.session.getNameUser(), "INGRESO DE PH TAREA: " + this.currentTask.getId(), (GeDocumentos) null)) {
                JsfUtil.addInformationMessage("Edificacion", "Edificación eliminada.");
                JsfUtil.executeJS("PF('dlgConfirmarEliminacion').hide()");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

    public String generarJson(CatPredio p) {
        if (p.getCatEscrituraCollection() != null) {
            for (CatEscritura catEscritura : p.getCatEscrituraCollection()) {

            }
        }
        JsonUtils jsonUtils = new JsonUtils();
        return jsonUtils.generarJson(p);
    }

    /**
     * @param event
     */
    public void handleFileDocumentBySave(FileUploadEvent event) {
        try {
            Date d = new Date();
            File file = new File(SisVars.rutaRepotiorioArchivo + d.getTime() + event.getFile().getFileName());

            InputStream is;
            is = event.getFile().getInputStream();
            OutputStream out = new FileOutputStream(file);
            byte buf[] = new byte[1024];
            int len;
            while ((len = is.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            Long documentoId = fserv.uploadFile(event.getFile().getInputStream(), event.getFile().getFileName(), event.getFile().getContentType());
            documentoBean.setFechaCreacion(new Date());
            documentoBean.setNombre(event.getFile().getFileName());
            documentoBean.setRaiz(predioMatriz.getId());
            documentoBean.setContentType(event.getFile().getContentType());
            documentoBean.setDocumentoId(documentoId);
            documentoBean.setIdentificacion("Propiedad Horizontal");
            GeDocumentos saveDocumento = documentoBean.saveDocumento();
            if (saveDocumento != null) {
                this.idDoc = saveDocumento.getId();
            }
            is.close();
            out.close();
            com.origami.common.util.JsfUtil.addInformationMessage("Información", "Archivo cargado satisfactoriamente.");
        } catch (IOException e) {
            Logger.getLogger(RegistrarCuadroAlicuotas.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param pt
     */
    public void calcularAlicuota(CatPredio pt) {
        if (pt == null) {
            return;
        }
        if (pt.getAlicuotaConst() == null) {
            JsfUtil.addInformationMessage("Información", "Debe ingresar la alícuota.");
            return;
        }

        predioMatriz.setAlicuotaTerreno(Utils.verificarBigDecimalNull(predioMatriz.getAlicuotaTerreno()));
        predioMatriz.setAreaSolar(Utils.verificarBigDecimalNull(predioMatriz.getAreaSolar()));
        predioMatriz.setAreaTerrenoComunal(Utils.verificarBigDecimalNull(predioMatriz.getAreaTerrenoComunal()));
        predioMatriz.setAreaDeclaradaConst(Utils.verificarBigDecimalNull(predioMatriz.getAreaDeclaradaConst()));
        predioMatriz.setAvaluoSolar(Utils.verificarBigDecimalNull(predioMatriz.getAvaluoSolar()));
        predioMatriz.setAvaluoConstruccion(Utils.verificarBigDecimalNull(predioMatriz.getAvaluoConstruccion()));
        predioMatriz.setAvaluoMunicipal(Utils.verificarBigDecimalNull(predioMatriz.getAvaluoMunicipal()));
        predioMatriz.setAvaluoObraComplement(Utils.verificarBigDecimalNull(predioMatriz.getAvaluoObraComplement()));
        predioMatriz.setBaseImponible(Utils.verificarBigDecimalNull(predioMatriz.getBaseImponible()));
        predioMatriz.setAreaCubiertaConstrComunal(Utils.verificarBigDecimalNull(predioMatriz.getAreaCubiertaConstrComunal()));

        verificarAvaluoConstruccion();
        pt.setAlicuotaTerreno(pt.getAlicuotaTerreno().doubleValue() <= 0 ? pt.getAlicuotaConst() : pt.getAlicuotaTerreno());
        pt.setAlicuotaUtil(pt.getAlicuotaUtil() == null ? pt.getAlicuotaConst() : pt.getAlicuotaTerreno());

        pt.setAlicuotaConstComunal(pt.getAlicuotaConstComunal() == null ? pt.getAlicuotaConst() : pt.getAlicuotaConstComunal());
        pt.setAlicuotaTerrenoComunal(pt.getAlicuotaTerrenoComunal() == null ? pt.getAlicuotaConst() : pt.getAlicuotaTerrenoComunal());

        BigDecimal alicuotaTerreno = pt.getAlicuotaTerreno().divide(new BigDecimal(100), 7, BigDecimal.ROUND_HALF_UP);
        pt.setAreaSolar(alicuotaTerreno.multiply(predioMatriz.getAreaSolar()).setScale(2, BigDecimal.ROUND_HALF_UP));
        pt.setAreaCubiertaTerrenoTotal(alicuotaTerreno.multiply(predioMatriz.getAreaSolar()).setScale(2, BigDecimal.ROUND_HALF_UP));
        pt.setAreeaCubiertaTerrenoComunal(pt.getAlicuotaTerrenoComunal().multiply(predioMatriz.getAreaTerrenoComunal()).divide(BigDecimal.valueOf(100.00), 2, RoundingMode.HALF_UP));
        pt.setAreaCubiertaTerreno(pt.getAreaCubiertaTerrenoTotal().subtract(pt.getAreeaCubiertaTerrenoComunal()));

        BigDecimal alicuotaConstru = pt.getAlicuotaConst().divide(new BigDecimal(100), 7, BigDecimal.ROUND_HALF_UP);
        pt.setAreaDeclaradaConst(alicuotaConstru.multiply(predioMatriz.getAreaDeclaradaConst()).setScale(2, BigDecimal.ROUND_HALF_UP));
        pt.setAreaCubiertaConstr(alicuotaConstru.multiply(predioMatriz.getAreaDeclaradaConst()).setScale(2, BigDecimal.ROUND_HALF_UP));

        pt.setAreaCubiertaConstrComunal(pt.getAlicuotaConstComunal().multiply(predioMatriz.getAreaCubiertaConstrComunal()).divide(BigDecimal.valueOf(100.00), 2, RoundingMode.HALF_UP));
        pt.setAreaCubiertaConstTotal(pt.getAreaCubiertaConstr().add(pt.getAreaCubiertaConstrComunal()));

        pt.setAvaluoSolar(alicuotaTerreno.multiply(predioMatriz.getAvaluoSolar(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
        BigDecimal alc = alicuotaConstru;

        //CAMPOS ASISGNADOS EN REUNIÒN

        if (pt.getTransients() != null) {
            Boolean restriccion = (Boolean) pt.getTransients().getOrDefault("tieneRestriccion", false);
            if (Boolean.TRUE.equals(restriccion)) {
                pt.setAvaluoConstruccion(BigDecimal.ZERO);
                pt.setAvaluoMunicipal(pt.getAvaluoSolar());
                pt.setBaseImponible(pt.getAvaluoMunicipal());
                String comentarioRestriccion = (String) pt.getTransients().getOrDefault("comentarioRestriccion", "");

                if (Utils.isEmptyString(comentarioRestriccion)) {
                    comentarioRestriccion = "BE NO EDIFICADO";
                }
                if ("null".equals(comentarioRestriccion)) {
                    comentarioRestriccion = "BE NO EDIFICADO";
                }
                pt.getTransients().put("comentarioRestriccion", comentarioRestriccion);
            } else {
                pt.getTransients().put("comentarioRestriccion", "");
                pt.setAvaluoConstruccion(alc.multiply(predioMatriz.getAvaluoConstruccion(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                pt.setAvaluoObraComplement(alc.multiply(predioMatriz.getAvaluoObraComplement(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                pt.setBaseImponible(alc.multiply(predioMatriz.getBaseImponible(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                pt.setAvaluoMunicipal(alc.multiply(predioMatriz.getAvaluoMunicipal(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
            }
        }

        sumaAlicuotasComunal();
    }

    private void verificarAvaluoConstruccion() {
        if (Utils.isNotEmpty(predioMatriz.getCatPredioEdificacionCollection())) {
            BigDecimal avaluoCons = BigDecimal.ZERO;
            for (CatPredioEdificacion e : predioMatriz.getCatPredioEdificacionCollection()) {
                if (e.getExtras().getAvaluo() == null) {
                    e.getExtras().setAvaluo(BigDecimal.ZERO);
                }
                avaluoCons = avaluoCons.add(e.getExtras().getAvaluo());
            }
            predioMatriz.setAvaluoConstruccion(avaluoCons);
            manager.persist(predioMatriz);
        }
    }

    private void errorMensajeTotalAlicuotaComunal() {
        if (!validarSumaAlicuotas()) {
            JsfUtil.addErrorMessage("Error", "La suma de alícuotas es mayor al 100%.");
        }
    }

    /**
     *
     */
    public void checkTieneEscritura() {
        predioMatriz.setCantAlicuotas(escritura.getCantAlicuotas());
    }
//<editor-fold defaultstate="collapsed" desc="GETTER AND SETTER">

    /**
     * @return
     */
    public CatPredioLazy getPredios() {
        return predios;
    }

    /**
     * @param predios
     */
    public void setPredios(CatPredioLazy predios) {
        this.predios = predios;
    }

    /**
     * @return
     */
    public CatPredio getPredioSeleccionado() {
        return predioSeleccionado;
    }

    /**
     * @param predioSeleccionado
     */
    public void setPredioSeleccionado(CatPredio predioSeleccionado) {
        this.predioSeleccionado = predioSeleccionado;
    }

    /**
     * @return
     */
    public List<CatCiudadela> getCiudadelas() {
        return ciudadelas;
    }

    /**
     * @param ciudadelas
     */
    public void setCiudadelas(List<CatCiudadela> ciudadelas) {
        this.ciudadelas = ciudadelas;
    }

    /**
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
    public Collection<CatPredioEdificacion> getEdificaciones() {
        return edificaciones;
    }

    /**
     * @param edificaciones
     */
    public void setEdificaciones(Collection<CatPredioEdificacion> edificaciones) {
        this.edificaciones = edificaciones;
    }

    /**
     * @return
     */
    public List<NivelModel> getNiveles() {
        return niveles;
    }

    /**
     * @param niveles
     */
    public void setNiveles(List<NivelModel> niveles) {
        this.niveles = niveles;
    }

    /**
     * @return
     */
    public List<CatPredio> getPrediosGenerados() {
        return prediosGenerados;
    }

    /**
     * @param prediosGenerados
     */
    public void setPrediosGenerados(List<CatPredio> prediosGenerados) {
        this.prediosGenerados = prediosGenerados;
    }

    /**
     * @return
     */
    public List<CatPredio> getPrediosGeneradosFiltrados() {
        return prediosGeneradosFiltrados;
    }

    /**
     * @param prediosGeneradosFiltrados
     */
    public void setPrediosGeneradosFiltrados(List<CatPredio> prediosGeneradosFiltrados) {
        this.prediosGeneradosFiltrados = prediosGeneradosFiltrados;
    }

    /**
     * @return
     */
    public CatPredio getPredioMatriz() {
        return predioMatriz;
    }

    /**
     * @param predioMatriz
     */
    public void setPredioMatriz(CatPredio predioMatriz) {
        this.predioMatriz = predioMatriz;
    }


    /**
     * @return
     */
    public BigDecimal getTotalAlicuotasComunal() {
        return totalAlicuotasComunal;
    }

    /**
     * @param totalAlicuotasComunal
     */
    public void setTotalAlicuotasComunal(BigDecimal totalAlicuotasComunal) {
        this.totalAlicuotasComunal = totalAlicuotasComunal;
    }

    /**
     * @return
     */
    public int getIndex() {
        return index;
    }

    /**
     * @param index
     */
    public void setIndex(int index) {
        this.index = index;
    }

    /**
     * @return
     */
    public CatPredioPropietario getProp() {
        return prop;
    }

    /**
     * @param prop
     */
    public void setProp(CatPredioPropietario prop) {
        this.prop = prop;
    }

    /**
     * @return
     */
    public CatPredioAlicuotaComponente getComponenteSeleccionado() {
        return componenteSeleccionado;
    }

    /**
     * @param componenteSeleccionado
     */
    public void setComponenteSeleccionado(CatPredioAlicuotaComponente componenteSeleccionado) {
        this.componenteSeleccionado = componenteSeleccionado;
    }

    /**
     * @return
     */
    public Long getIdDoc() {
        return idDoc;
    }

    /**
     * @param idDoc
     */
    public void setIdDoc(Long idDoc) {
        this.idDoc = idDoc;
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
    public boolean isTieneEscritura() {
        return tieneEscritura;
    }

    /**
     * @param tieneEscritura
     */
    public void setTieneEscritura(boolean tieneEscritura) {
        this.tieneEscritura = tieneEscritura;
    }

    /**
     * @param argumento
     * @return
     */
    public List<CtlgItem> getListado(String argumento) {
//
        List<CtlgItem> ctlgItem = (List<CtlgItem>) manager.findAllEntCopy(Querys.getCtlgItemaASC, new String[]{"catalogo"}, new Object[]{argumento});
        return ctlgItem;
    }

    /**
     * @return
     */
    public List<BloquePredio> getBloqueGis() {
        return bloqueGis;
    }

    /**
     * @param bloqueGis
     */
    public void setBloqueGis(List<BloquePredio> bloqueGis) {
        this.bloqueGis = bloqueGis;
    }

    /**
     * @return
     */
    public BloquePredio getGeoBloqueSeleccionado() {
        return geoBloqueSeleccionado;
    }

    /**
     * @param geoBloqueSeleccionado
     */
    public void setGeoBloqueSeleccionado(BloquePredio geoBloqueSeleccionado) {
        this.geoBloqueSeleccionado = geoBloqueSeleccionado;
    }

    public HistoricoTramites getHt() {
        return ht;
    }

    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
    }

    public Map<Short, ModelPhs> getCount() {
        return count;
    }

    public void setCount(Map<Short, ModelPhs> count) {
        this.count = count;
    }

    public boolean isRenderCompletar() {
        return renderCompletar;
    }

    public void setRenderCompletar(boolean renderCompletar) {
        this.renderCompletar = renderCompletar;
    }

    public boolean isFinalizar() {
        return finalizar;
    }

    public void setFinalizar(boolean finalizar) {
        this.finalizar = finalizar;
    }

    public List<HistoricoTramiteDet> getDetallesTramite() {
        return detallesTramite;
    }

    public void setDetallesTramite(List<HistoricoTramiteDet> detallesTramite) {
        this.detallesTramite = detallesTramite;
    }

    public List<CatPredio> getPrediosTemp() {
        return prediosTemp;
    }

    public void setPrediosTemp(List<CatPredio> prediosTemp) {
        this.prediosTemp = prediosTemp;
    }

    public String getObservacionEliminacion() {
        return observacionEliminacion;
    }

    public void setObservacionEliminacion(String observacionEliminacion) {
        this.observacionEliminacion = observacionEliminacion;
    }

    public Boolean getHabilitarCompletar() {
        return habilitarCompletar;
    }

    public void setHabilitarCompletar(Boolean habilitarCompletar) {
        this.habilitarCompletar = habilitarCompletar;
    }


}
