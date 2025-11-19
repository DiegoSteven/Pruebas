package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.app.config.SisVars;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.catastro.extras.entities.ibarra.RestricionPredio;
import com.origami.catastro.extras.geotx.model.BloquePredio;
import com.origami.catastro.extras.geotx.model.CtObrasInternasModel;
import com.origami.catastro.extras.geotx.model.CtSectoresValor;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.procesos.ventanilla.services.AppServices;
import com.origami.catastro.extras.procesos.ventanilla.services.BpmnService;
import com.origami.catastro.extras.services.ProcesoServices;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.lazy.LazyModel;
import com.origami.common.util.EntityBeanCopy;
import com.origami.common.util.FilesUtil;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.view.TareasActivas;
import com.origami.sgm.enums.TipoProceso;
import com.origami.sgm.geo.CtEjesValor;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.ejbs.censocat.UploadDocumento;
import com.origami.sgm.services.ejbs.censocat.UploadFotoBean;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.event.SelectEvent;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 * @override Angel Navarro
 */
@Named
@ViewScoped
public class FichaPredial extends PredioUtil implements Serializable {

    /**
     *
     */
    @Inject
    protected ServletSession ss;

    /**
     *
     */
    @Inject
    protected OmegaUploader fserv;

    /**
     *
     */
    @Inject
    protected UploadFotoBean fotoBean;

    /**
     *
     */
    @Inject
    protected UploadDocumento documentoBean;

    /**
     *
     */
    @Inject
    protected FusionDivisionServices divisionServices;

    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    @Inject
    private BpmnService bpmnService;

    /**
     *
     */
    @Inject
    protected ProcesoServices procesoServices;

    @Inject
    protected AppServices appServices;

    /**
     *
     */
    protected Boolean editable = false;
    protected Boolean edita_localizacion = false;

    /**
     *
     */
    protected CatCanton canton;

    /**
     *
     */
    protected Long predioLink;
    /**
     *
     */
    protected CatEscritura escritura = new CatEscritura();

    /**
     *
     */
    protected BaseLazyDataModel<CatEscritura> escrituras;

    /**
     *
     */
    protected List<CatPredioPropietario> propietarios;
    private static final Logger LOG = Logger.getLogger(FichaPredial.class.getName());


    /**
     *
     */
    protected List<FotoPredio> fotos;

    /**
     *
     */
    protected CatParroquia parroquia;

    /**
     *
     */
    protected List<CatCanton> cantones;

    /**
     *
     */
    protected Boolean controlAddUp;

    /**
     *
     */
    protected CatEnte actualizadorPredio;

    /**
     *
     */
    protected CatEnte fiscalizadorPredio;

    /**
     *
     */
    protected CatEnte enteHorizontal;


    /**
     *
     */
    protected Boolean esPersona = true;


    /**
     *
     */
    protected String predioId;

    /**
     *
     */
    protected String claveCat;

    /**
     *
     */
    protected Boolean coopropietarios;

    /**
     *
     */
    protected Boolean ph = Boolean.FALSE;
//variaables para cuando el predio fue dividido y se necesita mostrar la raiz

    /**
     *
     */
    protected CatPredioFusionDivision catPredioFusionDivision;

    /**
     *
     */
    protected String observacionEliminar;

    /**
     *
     */
    protected String updateTableDocumento;

    /**
     *
     */
    protected String observacionRestriccion;

    /**
     *
     */
    protected List<String> observacionRestricciones;

    /**
     *
     */
    protected Object objectoEliminar;

    /**
     *
     */
    protected Integer tipoEliminar;

    /**
     *
     */
    protected Boolean esTarea = false;

    /**
     *
     */
    protected Boolean esTareaAp = false;

    /**
     *
     */
    protected Short codProvincia = SisVars.PROVINCIA;

    /**
     *
     */
    protected String observaciones;

    /**
     *
     */
    protected int tipoTarea = 1;

    /**
     *
     */
    protected Boolean editarClave = false;

    // VARIABLES INTEGRACION GRAFICA
//    private Integer tipoEliminar;
//    private Boolean esTarea = false;
    private String tipoDocumentoAdj;

    private List<CatPredioObraInterna> obrasInternas;
    private List<CatPredioClasificRural> clasificaciones;
    private List<CatPredioCultivo> cultivos;
    private LazyModel<GeDocumentos> documentos;
    private CatProvincia provincia;

    private String taskKey;
    private List<BloquePredio> bloqueGis;
    private BloquePredio geoBloqueSeleccionado;
    private CtObrasInternasModel geoObraInterna;
    private final String keyGeoBloque = "geoBloque", keyGeoObra = "geoObraInter";
    private String jsTarea = null;
    private TipoProceso proceso;
    private PredioAllService predioGraficoServ;
    private FinanPrestamoPredio prestamoPredio;

    /**
     *
     */
    @jakarta.annotation.PostConstruct
    public void load() {
        try {
            codProvincia = SisVars.PROVINCIA;
            if (!JsfUtil.isAjaxRequest()) {
                cargarQueryPar();
                this.cargarDatos();
                if (esProcesoActualizacionAreasLind()) {
                    this.getSumaAreaPredioDesmenbraciones();
                    this.getCalcularExcedenteDiferencia();
                    this.getPorcentajeExcedenteDiferencia();
                }
                try {
                    if (Utils.isEmpty(this.usosA)) {
                        this.em.getNativeQuery("SELECT sgm_app.copy_data_predio(" + this.predio.getPredioRaiz().longValue() + ", " + predio.getId() + ")", null);
                        this.predio.setCatPredioS6(this.catas.getCatPredioS6(this.predio.getCatPredioS6().getId()));
                        listarUsos();
                    }
                } catch (Exception e) {
                    System.out.println("Error al copiar usos " + e.getMessage());
                }
                documento = new GeDocumentos();
                setPredioAnt(this.generarJson(this.predio));
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, usr, e);
        }
    }

    /**
     * Calcula la diferencia o el excendete
     *
     * @return diferencia o el excendete
     */
    public BigDecimal getCalcularExcedenteDiferencia() {
        if (escritura == null) {
            return BigDecimal.ZERO;
        }
        if (escritura.getAreaSolar() == null && !esPosesion()) {
            com.origami.common.util.JsfUtil.addErrorMessage("Advertencia", "El area de escritura debe ser ingresado.");
            return BigDecimal.ZERO;
        }
        if (escritura.getAreaSolar() == null) {
            escritura.setAreaSolar(BigDecimal.ZERO);
        }
        // Validamos que el area de la escritura sea ingresada.
        // Restamos el area de escritura menos la suma de (area plano + desmenbraciones)
        caracteristicas.setSuperfice(this.getSumaAreaPredioDesmenbraciones().subtract(escritura.getAreaSolar()).setScale(6, RoundingMode.HALF_UP));
        return caracteristicas.getSuperfice();
    }

    /**
     * Realiza la suma del area de plano mas el area de desmenbaciones
     *
     * @return area plano + desmenbraciones
     */
    public BigDecimal getSumaAreaPredioDesmenbraciones() {
        if (escritura.getAreaConstruccion() == null) {
            escritura.setAreaConstruccion(BigDecimal.ZERO);
        }
        // Sumamos las area plano + desmenbraciones
        return predio.getAreaSolar().add(escritura.getAreaConstruccion());
    }

    /**
     * @return
     */
    public Boolean esProcesoActualizacionAreasLind() {
        if (proceso == null) {
            if (ss.getParametros() != null && ss.getParametros().get("proceso") != null) {
                proceso = (TipoProceso) ss.getParametros().get("proceso");
            }
            if (proceso == null) {
                return false;
            }
        }

        return proceso.equals(TipoProceso.ACTIALIZAR_AREAS_LINDEROS);
    }

    /**
     *
     */
    public void cargarQueryPar() {
        if (JsfUtil.getRequestParameter("predioId") != null) {
            predioLink = Long.valueOf(JsfUtil.getRequestParameter("predioId"));
        }
        claveCat = JsfUtil.getRequestParameter("claveCat");
    }

    /**
     *
     */
    protected void cargarDatos() {
        try {
            if (claveCat != null || (sess != null && ss.getParametros() != null)) {
                if (ss.tieneParametro("taskId") && !Boolean.parseBoolean(ss.getParametros().get("edit").toString())) {
                    esTareaAp = true;
                }
                if (ss.tieneParametro("taskId") && Boolean.parseBoolean(ss.getParametros().get("edit").toString())) {
                    esTarea = true;
                    sess.setTaskID(ss.getParametros().get("taskId").toString());
                }
                if (ss.tieneParametro("taskName")) {
                    taskKey = ss.getParametro("taskName").toString();
                } else {
                    taskKey = "Edicion Alfanumerico";
                }
                this.init();
                Long id = null;
                if (claveCat != null) {
                    if (claveCat.length() == 24) {
                        predio = catas.getPredioByClaveCatAnt(claveCat);
                    } else {
                        predio = catas.getPredioByClaveCat(claveCat);
                    }
                } else {
                    if (predioLink == null) {
                        if (ss.tieneParametro("idPredio")) {
                            id = Long.parseLong(ss.getParametro("idPredio").toString());
                        }
                        if (ss.tieneParametro("edit")) {
                            editable = Boolean.parseBoolean(ss.getParametro("edit").toString());
                            //agregado (Mali) si es rol de editar localizacion
                            if (editable) {
                                edita_localizacion = true;
                            } else {
                                edita_localizacion = false;
                                if (sess.getRoles().contains(225L)) {
                                    edita_localizacion = true;
                                }
                            }
                        }
                    } else {
                        editable = false;
                        //agregado (Mali) si es rol de editar localizacion
                        if (sess.getRoles().contains(225L)) {
                            edita_localizacion = true;
                        } else {
                            edita_localizacion = false;
                        }
                    }
                    if (id == null) {
                        JsfUtil.redirect("/vistaprocesos/catastro/predios.xhtml");
                    } else {
                        predio = catas.getPredioId(id);
                    }
                }
                if (predio != null) {
                    System.out.println("Usuario " + sess.getNameUser() + " editando Predio con id " + predio.getId() + " y clave " + predio.getClaveCat() + ", numero Predio " + predio.getNumPredio());
                    if (predio.getCiudadela() != null && predio.getTipoConjunto() == null) {
                        if (predio.getCiudadela().getCodTipoConjunto() != null) {
                            predio.setTipoConjunto((CatTipoConjunto) EntityBeanCopy.clone(predio.getCiudadela().getCodTipoConjunto()));
                        }
                    }
                    if (predio.getCatPredioS4() == null) {
                        caracteristicas = new CatPredioS4();
                        caracteristicas.setPredio(predio);
                        predio.setCatPredioS4(caracteristicas);
                    }
                    caracteristicas = predio.getCatPredioS4();
                    if (predio.getCatPredioS6() == null) {
                        servicios = new CatPredioS6();
                        servicios.setPredio(predio);
                        predio.setCatPredioS6(servicios);
                    }
                    servicios = predio.getCatPredioS6();

                    this.setUsr(sess.getNameUser());
                    escritura = (CatEscritura) EntityBeanCopy.clone(catas.getEscritura(Querys.getCatEscrituraByPredioUltima, new String[]{"predio"}, new Object[]{predio}));
                    if (escritura == null) {
                        escritura = new CatEscritura();
                        escritura.setPredio(predio);
                        escritura.setEstado("A");
                        escritura.setSecuencia(new BigInteger("1"));
                    }
                    bloques = (List<CatPredioEdificacion>) predio.getCatPredioEdificacionCollection();
                    if (bloques == null) {
                        bloques = new ArrayList<>();
                    }
                    propietarios = this.getCiudadano((List<CatPredioPropietario>) predio.getCatPredioPropietarioCollection());
                    clasificaciones = predio.getCatPredioClasificRuralCollection();
                    obrasInternas = (List<CatPredioObraInterna>) predio.getCatPredioObraInternaCollection();
                    this.cargarDoc();
                    this.getDatosBloques();
                    cargarPrestamos();
                    usosA = new ArrayList<>();
                    if (propietarios == null) {
                        propietarios = new ArrayList<>();
                    }
                    this.cargarFotos();
                    if (editable) {
                        try {
                            this.defaultCatalogos();
                            this.setPredioAnt(generarJson(predio));
                        } catch (Exception e) {
                            LOG.log(Level.WARNING, null, e);
                        }
                    }
                    listarUsos();
                    this.verificarRestriccion();
                    if (this.predio.getPropiedadHorizontal() == false || this.predio.getPropiedadHorizontal() == null) {
                        this.predio.setAreaDeclaradaConst(this.sumarAreaConst());
                        this.predio.setAreaCubiertaConstr(predio.getAreaDeclaradaConst());
                        this.predio.setAreaCubiertaConstrComunal(this.sumarAreaConstComunal());
                    }
                    // Verificamos Si hay Bloque nuevo en la edicion de una tarea
                    if (ss.tieneParametro("idTramite")) {
                        this.jsTarea = getPredioAnt();
                        BigDecimal areaTemp = BigDecimal.ZERO;
                        if (ss.tieneParametro("areaGrafica")) {
                            areaTemp = new BigDecimal(ss.getParametro("areaGrafica").toString());
                            if (esPh()) {
                                this.calcularAreaTerrAlic();
                                this.calcularAreaConsAlic();
                            } else {
                                if (this.esPredioRural()) {
                                    this.caracteristicas.setAreaGraficaLote(areaTemp.setScale(6, RoundingMode.HALF_UP).divide(BigDecimal.valueOf(10000.00)));
                                    this.predio.setAreaSolar(areaTemp.divide(BigDecimal.valueOf(10000.00)).setScale(6, RoundingMode.HALF_UP));
                                } else {
                                    this.predio.setAreaSolar(areaTemp.setScale(2, RoundingMode.HALF_UP));
                                    this.caracteristicas.setAreaGraficaLote(areaTemp.setScale(2, RoundingMode.HALF_UP));
                                }
                            }

                        }
                    }
                    this.cargarDatosEspaciales();
                    // cargamos los documentos
                    documentos = new LazyModel<>(GeDocumentos.class);
                    documentos.addFilter("raiz", BigInteger.valueOf(predio.getId()));
                    documentos.addSorted("fechaCreacion", "ASC");
                } else {
                    JsfUtil.redirectFaces("/vistaprocesos/catastro/predios.xhtml");
                }
            } else {
                JsfUtil.redirectFaces("/vistaprocesos/catastro/predios.xhtml");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarDatosEspaciales() {
        try {
            if (esTarea || esTareaAp) {
                if (this.ss.getParametros().containsKey("Poligono")) {
                    predioGraficoServ = (PredioAllService) this.ss.getParametro("Poligono");
                } else {
                    if (this.ss.existeParametro("idPrediosTx")) {
                        predioGraficoServ = dataBaseIb.getDatosGraficosPredio(Integer.valueOf(this.ss.getParametros().get("idPrediosTx").toString()));
                    } else if (this.predio.getPredioRaiz() != null && this.predio.getPropiedadHorizontal() == true) {
                        CatPredio predioRaiz = getPredioRaiz();
                        predioGraficoServ = dataBaseIb.getDatosGraficosPredio(predioRaiz, Arrays.asList("*"));
                    } else {
                        predioGraficoServ = dataBaseIb.getDatosGraficosPredio(this.predio, Arrays.asList("*"));
                    }
                }
                if (predioGraficoServ != null) {
                    bloqueGis = this.predioGraficoServ.bloqueNuevos();
                    if (ss.tieneParametro("idTramite")) {
                        if (predio.getAreaSolar().compareTo(predioGraficoServ.getArea()) != 0) {
                            if (predio.getTipoPredio().equalsIgnoreCase("R")) {
                                predio.setAreaSolar(predioGraficoServ.getArea().divide(BigDecimal.valueOf(10000.00)));
                            } else {
                                predio.setAreaSolar(predioGraficoServ.getArea());
                            }
                        }
                    }
                }
            } else {
                if (this.ss.existeParametro("idPrediosTx")) {
                    predioGraficoServ = dataBaseIb.getDatosGraficosPredio(Integer.valueOf(this.ss.getParametros().get("idPrediosTx").toString()));
                } else {
                    predioGraficoServ = dataBaseIb.getDatosGraficosPredio(predio, Arrays.asList("*"));
                }
            }
            if (predioGraficoServ == null) {
                predioGraficoServ = new PredioAllService();
            }
            if (predioGraficoServ.getArea() != null) {
                if (this.esTarea && this.editable) {
                    if (esPh()) {
                        this.calcularAreaTerrAlic();
                        this.calcularAreaConsAlic();
                    } else {
                        if (this.esPredioRural()) {
                            this.caracteristicas.setAreaGraficaLote(predioGraficoServ.getArea().setScale(6, RoundingMode.HALF_UP).divide(BigDecimal.valueOf(10000.00)));
                            this.predio.setAreaSolar(predioGraficoServ.getArea().divide(BigDecimal.valueOf(10000.00)).setScale(6, RoundingMode.HALF_UP));
                        } else {
                            this.predio.setAreaSolar(predioGraficoServ.getArea().setScale(2, RoundingMode.HALF_UP));
                            this.caracteristicas.setAreaGraficaLote(predioGraficoServ.getArea().setScale(2, RoundingMode.HALF_UP));
                        }
                    }
                }

                JsfUtil.update("frmLinderos:pLinderos1");
            }
            if (predioGraficoServ.getCtSectoresValor() == null) {
                predioGraficoServ.setCtSectoresValor(new CtSectoresValor());
            }
            if (predioGraficoServ.getEjeC() == null) {
                predioGraficoServ.setEjeC(new CtEjesValor());
            }
        } catch (Exception e) {
            System.out.println("Error se encontro grafico " + this.predio.getClaveCat() + " tipo predio " + this.predio.getTipoPredio() + " >> " + e);
            LOG.log(Level.SEVERE, usr, e);
        }
    }

    public void actualizarFrenteGrafico() {
        try {
            if (predioGraficoServ != null) {
                if (this.caracteristicas.getFrente1() != null) {
                    if (predioGraficoServ.getFrente() != null) {
                        if (caracteristicas.getFrente1().doubleValue() != predioGraficoServ.getFrente().doubleValue()) {
                            this.caracteristicas.setFrente1(predioGraficoServ.getFrente());
                        }
                    }
                } else {
                    this.caracteristicas.setFrente1(predioGraficoServ.getFrente().setScale(3));
                }
                if (this.caracteristicas.getFondo1() != null && this.caracteristicas.getFrente1().compareTo(BigDecimal.ZERO) < 0) {
                    BigDecimal fondR = predioGraficoServ.getArea().divide(this.caracteristicas.getFrente1(), 3, RoundingMode.HALF_UP);
                    if (fondR.doubleValue() != fondR.doubleValue()) {
                        this.caracteristicas.setFondo1(fondR);
                    }
                } else {
                    try {
                        this.caracteristicas.setFondo1(predioGraficoServ.getArea().setScale(6).divide(this.caracteristicas.getFrente1(), 3, RoundingMode.HALF_UP));
                    } catch (Exception e) {
                        System.out.println("Obtener Fondo " + e.getMessage());
                    }
                }
                this.calcularFondoRelativo();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, usr, e);
        }
    }

    /**
     * Calcula el porcentaje de diferencia o excendete
     *
     * @return porcentaje de diferencia o excendete
     */
    public BigDecimal getPorcentajeExcedenteDiferencia() {
        if (!esPosesion()) {
            if (escritura.getAreaSolar() == null) {
                com.origami.common.util.JsfUtil.addErrorMessage("Advertencia", "El area de escritura debe ser ingresado.");
                escritura.setAreaSolar(BigDecimal.ZERO);
                return BigDecimal.ZERO;
            }
            // Validamos que el area de la escritura sea ingresada.
            if (escritura.getAreaSolar().compareTo(BigDecimal.ZERO) <= 0) {
                JsfUtil.addWarningMessage("Advertencia", "El area de escritura debe ser mayor a cero.");
                return BigDecimal.ZERO;
            }
        }
        if (caracteristicas.getSuperfice() == null) {
            caracteristicas.setSuperfice(BigDecimal.ZERO);
        }
        // Restamos el area de escritura menos la suma de (area plano + desmenbraciones)
        if (escritura.getAreaSolar().doubleValue() > 0 && caracteristicas.getSuperfice().doubleValue() > 0) {
            caracteristicas.setFrenteTotal((caracteristicas.getSuperfice().divide(escritura.getAreaSolar(), 5, RoundingMode.HALF_UP)).multiply(BigDecimal.valueOf(100.00)));
        }
        if (caracteristicas.getFrenteTotal() == null) {
            return BigDecimal.ZERO;
        }
        return caracteristicas.getFrenteTotal();
    }

    /**
     *
     */
    public void verificarRestriccion() {
        List<RestricionPredio> rest = dataBaseIb.findRestriccionPredio(predio.getClaveCat());
        if (rest != null) {
            observacionRestricciones = new ArrayList<>();
            rest.forEach((rt) -> {
                observacionRestricciones.add("Tipo de Restricción " + rt.getRestricciones().getDescripcionRestriccion() + ", " + Utils.isEmpty(rt.getComentario()));
            });
        } else {
            observacionRestriccion = null;
        }
    }

    /**
     * @return
     */
    public String claveCatastralCompleta() {
        if (predio == null) {
            return null;
        }
        String clave = predio.getClaveCat();
        String prov = clave.substring(0, 2);
        if (prov.equals("99")) {
            prov = String.format("%02d", SisVars.PROVINCIA);
        }
        String a = clave.substring(2, clave.length());
        a = prov + a;
        return a;
    }

    /**
     * @param event
     */
    public void handleFileUpload(FileUploadEvent event) {
        try {
            Long fileId = fserv.uploadFile(FilesUtil.copyFileServer1(event), event.getFile().getFileName(), event.getFile().getContentType());
            fotoBean.setNombre(event.getFile().getFileName());
            fotoBean.setPredioId(predio.getNumPredio().longValue());
            fotoBean.setIdPredio(predio.getId());
            fotoBean.setContentType(event.getFile().getContentType());
            fotoBean.setFileId(fileId);
            fotoBean.saveFoto();
            System.out.println("Foto Guardada... " + "Foto: " + event.getFile().getFileName() + " oid " + fileId);
            cargarFotos();
            com.origami.common.util.JsfUtil.addInformationMessage("Nota1", "Foto guardada satisfactoriamente");
        } catch (IOException e) {
            Logger.getLogger(FichaPredial.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param event
     */
    public void handleFileDocumentBySave(FileUploadEvent event) {
        try {
            Long documentoId = fserv.uploadFile(FilesUtil.copyFileServer1(event), event.getFile().getFileName(), event.getFile().getContentType());
            if (documentoId != null) {
                documentoBean.setFechaCreacion(new Date());
                documentoBean.setNombre(event.getFile().getFileName());
                documentoBean.setRaiz(predio.getId());
                documentoBean.setContentType(event.getFile().getContentType());
                documentoBean.setDocumentoId(documentoId);
                documentoBean.setIdentificacion("Datos Prediales");
                if (this.documento != null) {
                    documentoBean.setIdentDocum(documento.getIdentDocum());
                }
                this.setDocumento(documentoBean.saveDocumento());
                JsfUtil.update("docAdj");
                JsfUtil.addInformationMessage(event.getFile().getFileName(), "Archivo cargado Satisfactoriamente");
            } else {
                JsfUtil.addErrorMessage("Archivo", "Ocurrio un error al cargar archivo: " + event.getFile().getFileName());
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    protected void listarUsos() {
        try {
            if (predio.getCatPredioS6() != null) {
                if (predio.getCatPredioS6().getUsosList() != null) {
                    if (Utils.isNotEmpty(predio.getCatPredioS6().getUsosList())) {
                        predio.getCatPredioS6().getUsosList().forEach((ci) -> {
                            usosA.add(ci);
                        });
                    }
                    this.predio.getCatPredioS6().setUsosList(usosA);
                } else {
                    usosA = new ArrayList<>();
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }

    }

    /**
     *
     */
    protected void defaultCatalogos() {
        if (this.predio != null) {
            if (this.predio.getClasificacionSuelo() == null) {
                this.predio.setClasificacionSuelo(this.catas.getDefaultItem("predio.clasificacion_suelo"));
            }
            if (this.predio.getConstructividad() == null) {
                this.predio.setConstructividad(this.catas.getDefaultItem("predio.constructividad_suelo"));
            }
            if (this.predio.getTipovia() == null) {
                this.predio.setTipovia(this.catas.getDefaultItem("predio.vias"));
            }

            if (this.caracteristicas != null) {
                if (this.caracteristicas.getCoberturaPredominante() == null) {
                    this.caracteristicas.setCoberturaPredominante(this.catas.getDefaultItem("predio.cobertura_predominante"));
                }
                if (this.caracteristicas.getEcosistemaRelevante() == null) {
                    this.caracteristicas.setEcosistemaRelevante(this.catas.getDefaultItem("predio.ecosistema_relevante"));
                }
            }
            if (this.servicios != null) {
                if (this.servicios.getAbastAgua() == null) {
                    this.servicios.setAbastAgua(this.catas.getDefaultItem("predio.abastecimiento_agua"));
                }
                if (this.servicios.getAbastAguaRecibe() == null) {
                    this.servicios.setAbastAguaRecibe(this.catas.getDefaultItem("predio.agua_recibe"));
                }
                if (this.servicios.getAbasteElectrico() == null) {
                    this.servicios.setAbasteElectrico(this.catas.getDefaultItem("energia.electrica.proviene"));
                }
                if (this.servicios.getEvacAguasServ() == null) {
                    this.servicios.setEvacAguasServ(this.catas.getDefaultItem("predio.evac_aguas_serv"));
                }
                if (this.servicios.getRecolBasura() == null) {
                    this.servicios.setRecolBasura(this.catas.getDefaultItem("predio.recol_basura_medio"));
                }
            }

            if (predio.getPropiedad() == null) {
                for (CatPropiedadItem pi : getTiposPropiedad()) {
                    if (pi.getOrden().compareTo(BigInteger.ONE) == 0) {
                        predio.setPropiedad(pi);
                        break;
                    }
                }
            }
        } else {
            System.out.println("No se puede cargar catalogos por default...");
        }
    }

    /**
     *
     */
    public void cargarPrestamos() {
        if (this.predio != null) {
            prestamoPredio = (FinanPrestamoPredio) em.find(Querys.getFinanciamientoPredio, new String[]{"predio"}, new Object[]{predio});
            cultivos = predio.getCatPredioCultivoCollection();
        }
        if (prestamoPredio == null) {
            prestamoPredio = new FinanPrestamoPredio();
        }
    }

    /**
     *
     */
    protected void listarViaseInstalacionesEspeciales() {
        Collection<CtlgItem> xvias;
        Collection<CtlgItem> xinstalaciones;
        if (predio.getCatPredioS6() != null) {
            xvias = predio.getCatPredioS6().getCtlgItemCollection();
            xinstalaciones = predio.getCatPredioS6().getCtlgItemCollectionInstalacionEspecial();
            if (xvias != null && !xvias.isEmpty()) {

                for (Iterator<CtlgItem> iterator = xvias.iterator(); iterator.hasNext(); ) {
                    CtlgItem v = iterator.next();
                    if (!vias.contains(v)) {
                        vias.add(v);
                    }
                }

//                for (CtlgItem v : viasClone) {
//                    if (!vias.contains(v)) {
//                        vias.add(v);
//                    }
//
//                }
            } else {
                servicios.setCtlgItemCollection(vias);
            }
            if (xinstalaciones != null && !xinstalaciones.isEmpty()) {
                for (CtlgItem v : xinstalaciones) {
                    instalacionesEspeciales.add(v);
                }
            } else {
                servicios.setCtlgItemCollectionInstalacionEspecial(instalacionesEspeciales);
            }
        }
    }

    /**
     *
     */
    public void cargarFotos() {
        if (predio == null) {
            return;
        }
        fotos = em.findAll(Querys.getFotosIdPredio, new String[]{"predio"}, new Object[]{predio.getId()});
        fotos.size();
        try {
            if (fotos == null) {
                fotos = new ArrayList<>();
            }
            List<FotoPredio> ftsb = em.findAll(Querys.getFotosBloquePredio, new String[]{"codPredio"}, new Object[]{predio.getNumPredio().longValue()});
            if (ftsb != null) {
                fotos.addAll(ftsb);
            }
        } catch (Exception r) {
            LOG.log(Level.SEVERE, "", r);
        }
    }

    /**
     * @param argumento
     * @return
     */
    public List<CtlgItem> getListado(String argumento) {
//
        List<CtlgItem> ctlgItem = (List<CtlgItem>) em.findAllEntCopy(Querys.getCtlgItemaASC, new String[]{"catalogo"}, new Object[]{argumento});
        return ctlgItem;
    }

    /**
     * @param propietario
     */
    public void propietario(CatPredioPropietario propietario) {
        if (!seccion1()) {
            return;
        }
        if (propietario == null) {
            if (this.verificarPorcentajePosession()) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info.", "No se puede agregar propietario ya esta completo el 100 % de acciones.");
                return;
            }
        }
        ss.addParametro("propietarios", this.propietarios);
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (propietario != null) {
            if (propietario.getId() != null) {
                p.add(propietario.getId().toString());
            } else {
                com.origami.common.util.JsfUtil.addErrorMessage("Erro.", "Propietario no puede ser editado, debe guardar antes de continuar.");
                return;
            }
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
        p.add(editable.toString());
        params.put("editar", p);
        p = new ArrayList<>();
        p.add("false");
        params.put("persistir", p);
        Utils.openDialog("/resources/dialog/propietarios_1", params, "330", "45");
    }

    /**
     * @param event
     */
    public void procesarPropietario(SelectEvent event) {
        CatPredioPropietario propEdit = (CatPredioPropietario) event.getObject();
        if (propEdit == null) {
            return;
        }
        int indexTitular = 0;
        int indexPP = -1;
        for (int i = 0; i < this.propietarios.size(); i++) {
            CatPredioPropietario p = this.propietarios.get(i);
            if (p != null) {
                if (p.getEstado().equalsIgnoreCase("A") && p.getTipo().getOrden() == 1) {
                    indexTitular = i;
                }
                if ("A".equalsIgnoreCase(p.getEstado()) && Objects.equals(p.getCiuCedRuc(), propEdit.getCiuCedRuc())) {
                    indexPP = i;
                }
            }
        }

        if (propEdit != null) {

            if (indexTitular > -1) {
                if (indexPP > -1) {
                    if (this.propietarios.get(indexPP).getPorcentajePosecion().doubleValue() != propEdit.getPorcentajePosecion().doubleValue()) {
                        BigDecimal diff = this.propietarios.get(indexPP).getPorcentajePosecion().subtract(propEdit.getPorcentajePosecion());
                        this.propietarios.get(indexTitular).setPorcentajePosecion(this.propietarios.get(indexTitular).getPorcentajePosecion().add(diff));
                    }
                } else {
                    if (Utils.isNotEmpty(this.propietarios)) {
                        if (!this.propietarios.get(indexTitular).equals(propEdit)) {
                            BigDecimal decimal = this.propietarios.get(indexTitular).getPorcentajePosecion().subtract(propEdit.getPorcentajePosecion());
                            this.propietarios.get(indexTitular).setPorcentajePosecion(decimal);
                        }
                    }
                }
            }

            BigDecimal posecion = sumarPorcentajePosecion(propEdit);
            if (posecion.doubleValue() >= 100.00) {
                propEdit.setPorcentajePosecion(BigDecimal.ZERO);
                JsfUtil.addErrorMessage("", "La suma de acciones alcanzo el 100%, debe primero disminuir el valor al propietario que desea restarle o sumarle");
                //return;
            } else {
                BigDecimal posecions = posecion.add(propEdit.getPorcentajePosecion());
                if (posecions.doubleValue() > 100.00) {
                    BigDecimal value = BigDecimal.valueOf(100.00 - posecions.doubleValue());
                    if (value.doubleValue() < 0) {
                        value = BigDecimal.ZERO;
                    }
                    propEdit.setPorcentajePosecion(value);
                    JsfUtil.addErrorMessage("", "La suma de acciones alcanzo el 100%, debe primero disminuir el valor al propietario que desea restarle o sumarle");
                }
            }
            if (propEdit.getId() != null) {
                if (!propietarios.contains(propEdit)) {
                    CiuCiudadano ciu = (CiuCiudadano) em.getNativeQueryPropietarios(Querys.getCiudadano(propEdit.getCiuCedRuc()));
                    propEdit.getExtras().setCiudadano(ciu);
                    propietarios.add(propEdit);
                } else {
                    if (propietarios.contains(propEdit)) {
                        propietarios.set(propietarios.indexOf(propEdit), propEdit);
                    } else {
                        propietarios.set(indexPP, propEdit);
                    }
                }
            } else {
                if (indexPP > -1) {
                    propietarios.set(indexPP, propEdit);
                    System.out.println("Editar propietario existente");
                } else {
                    System.out.println("Agregar nuevo propietario");
                    propietarios.add(propEdit);
                }
            }
            propietarios.stream().filter(pp -> (pp.getCopropietario() != null)).filter(pp -> (pp.getEstado().equalsIgnoreCase("A") && pp.getCopropietario())).forEachOrdered(_item -> {
                coopropietarios = true;
            });
            predio.setCatPredioPropietarioCollection(propietarios);
            JsfUtil.update("frmEscrituras:dtPropietarios");
        }
    }

    public BigDecimal sumarPorcentajePosecion(CatPredioPropietario ignorar) {
        if (Utils.isNotEmpty(propietarios)) {
            BigDecimal sum = BigDecimal.ZERO;
            for (int i = 0; i < this.propietarios.size(); i++) {
                CatPredioPropietario p = this.propietarios.get(i);
                if (ignorar != null) {
                    if (ignorar.getId() != null) {
                        if (ignorar.getId().equals(p.getId())) {
                            continue;
                        }
                    }
                }
                sum = sum.add(p.getPorcentajePosecion());
            }
            return sum;
        }
        return BigDecimal.ZERO;
    }

    /**
     * @param propietario
     */
    public void eliminarPropietario(CatPredioPropietario propietario) {
        int indexTitular = -1;
        for (int i = 0; i < this.propietarios.size(); i++) {
            CatPredioPropietario p = this.propietarios.get(i);
            if (p.getEstado().equalsIgnoreCase("A") && p.getTipo().getOrden() == 1) {
                indexTitular = i;
                break;
            }
        }

        if (propietario.getId() == null) {
            int indexPP = -1;
            for (int i = 0; i < this.propietarios.size(); i++) {
                CatPredioPropietario pp = this.propietarios.get(i);
                if (propietario.getCiuCedRuc().equalsIgnoreCase(pp.getCiuCedRuc())) {
                    indexPP = i;
                    break;
                }
            }
            if (indexPP > -1) {
                propietarios.remove(indexPP);
            }
            if (indexTitular > -1) {
                this.propietarios.get(indexTitular).setPorcentajePosecion(this.propietarios.get(indexTitular).getPorcentajePosecion().add(propietario.getPorcentajePosecion()));
            }
            this.predio.setCatPredioPropietarioCollection(propietarios);
        } else {
            if (propietario.getTipo().getOrden() == 1) {
                com.origami.common.util.JsfUtil.addErrorMessage("Propietario", "Titular no puede ser eliminado.");
                return;
            }
            propietario.setEstado("I");
            propietario.setModificado(sess.getNameUser());
            if (indexTitular > -1) {
                this.propietarios.get(indexTitular).setPorcentajePosecion(this.propietarios.get(indexTitular).getPorcentajePosecion().add(propietario.getPorcentajePosecion()));
            }
            this.catas.guardarPropietarioCiudadano(propietario, sess.getNameUser());
            this.propietarios.remove(propietario);
            this.predio.setCatPredioPropietarioCollection(propietarios);
            this.em.persist(predio);
        }
        JsfUtil.addInformationMessage("Propietario", "Propietario eliminado.");
        JsfUtil.update("frmEscrituras:dtPropietarios");
    }

    public void verHistorialTransferencia() {
        ss.addParametro("propietarios", this.propietarios);
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        Utils.openDialog("/resources/dialog/historialTransferenciaDominio", params, "330", "65");
    }

    private void getDatosBloques() {
        if (predio.getVivCencalEstadoAcabadoPiso() == null || predio.getVivCencalAcabadoPiso() == null) {
            if (Utils.isNotEmpty(predio.getCatPredioEdificacionCollection())) {
                CatPredioEdificacion get = Utils.get(predio.getCatPredioEdificacionCollection(), 0);
                if (predio.getVivCencalEstadoAcabadoPiso() == null) {
                    predio.setVivCencalEstadoAcabadoPiso(get.getEstadoConservacion());
                }
                if (predio.getVivCencalAcabadoPiso() == null) {
                    for (CatPredioEdificacionProp b : get.getCatPredioEdificacionPropCollection()) {
                        if (b.getProp().getCategoria().getGuiOrden() == 9) {
                            predio.setVivCencalAcabadoPiso(catas.getItemByCatalagoOrder("predio.bloque.revestpiso", b.getProp().getOrden()));
                            break;
                        }
                    }
                }
            }
        }
    }

    /**
     * Carga los documentos adjuntados al predio
     */
    private void cargarDoc() {
        if (predio != null) {
//            documentos = new BaseLazyDataModel<GeDocumentos>(GeDocumentos.class, new String[]{"raiz"}, new Object[]{predio.getId()}, "fechaCreacion", "DESC");
        }
    }

    /**
     * Carga los datos de la tabla Ciudadanos
     *
     * @param propietariosTemp
     * @return
     */
    public List<CatPredioPropietario> getCiudadano(List<CatPredioPropietario> propietariosTemp) {
        List<CatPredioPropietario> props = new ArrayList<>();
        for (CatPredioPropietario cpp : propietariosTemp) {
            cpp.getExtras().setCiudadano((CiuCiudadano) this.dataBaseIb.getCiudadano(cpp.getCiuCedRuc()));
            props.add(cpp);
        }
        return props;

    }

    /**
     * Metodo para indicar si es un predio rural.
     *
     * @return
     */
    public Boolean esPredioRural() {
        return predio.getTipoPredio().equalsIgnoreCase("R") || predio.getTipoPredio().startsWith("R") || predio.getTipoPredio().contains("R");
    }

    /**
     * @param clasificSueloRural
     */
    public void clasificacionSueloRural(CatPredioClasificRural clasificSueloRural) {
        if (!seccion1()) {
            return;
        }
        if (!seccion2()) {
            return;
        }

        if (Utils.isNotEmpty(clasificaciones)) {
            BigDecimal areatem = BigDecimal.ZERO;
            for (CatPredioClasificRural c : clasificaciones) {
                areatem = areatem.add(c.getSuperficie());
            }
            if (clasificSueloRural == null) {
                if (areatem.compareTo(predio.getAreaSolar()) == 0) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "La suma de Areas de las clases de suelo, es igual al Total del Area del terreno.");
                    // TODO: descomentar cuando se pase a produccion
                    return;
                }
            }
        }

        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        p.add(Boolean.toString((clasificSueloRural == null)));
        params.put("nuevo", p);
        p = new ArrayList<>();
        if (clasificSueloRural != null) {
            if (clasificSueloRural.getId() != null) {
                p.add(clasificSueloRural.getId().toString());
                params.put("idCatClasiSueloRural", p);
            }
        }
        p = new ArrayList<>();
        p.add(ver.toString());
        params.put("ver", p);
        ver = false;
        Utils.openDialog("/resources/dialog/clasificacionSueloRural", params, "200", "45");
    }

    /**
     * @param cultivo
     */
    public void cultivo(CatPredioCultivo cultivo) {
        if (!seccion1()) {
            return;
        }
        if (!seccion2()) {
            return;
        }
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (cultivo != null && cultivo.getId() != null) {
            p.add(cultivo.getId().toString());
        }
        params.put("idCatPredioCult", p);
        p = new ArrayList<>();
        p.add(Boolean.toString((cultivo == null)));

        params.put("nuevo", p);
        p = new ArrayList<>();
        p.add(ver.toString());
        params.put("ver", p);
        ver = false;
        Utils.openDialog("/resources/dialog/cultivos", params, "250", "45");
    }

    /**
     * @param event
     */
    public void procesarClasificSueloRural(SelectEvent event) {
        CatPredioClasificRural clasificacion = (CatPredioClasificRural) event.getObject();
        if (clasificaciones == null) {
            clasificaciones = new ArrayList<>();
        }
        if (clasificacion != null) {
            if (!clasificaciones.contains(clasificacion)) {
                clasificaciones.add(clasificacion);
            } else {
                clasificaciones.set(clasificaciones.indexOf(clasificacion), clasificacion);
            }
            predio.setCatPredioClasificRuralCollection(clasificaciones);
            predio.getCatPredioS6().setUsosList(usosA);
            if (this.saveHistoric(predio, "ACTUALIZACION INFORMACION DE CARACTERISTICAS", null, null, null, null)) {
                com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Clasificación actualizada satisfactoriamente.");
            }
        }
//        HiberUtil.refreshObject(predio);
        JsfUtil.update("frmDatosPredio:tvUbicacion:avalSolar");
        JsfUtil.update("frmDatosPredio:tvUbicacion:avalMunicipal");
        JsfUtil.update("frmDatosPredio:tvUbicacion:avalBaseImp");
    }

    /**
     * @param event
     */
    public void procesarCultivo(SelectEvent event) {
        CatPredioCultivo cultivo = (CatPredioCultivo) event.getObject();
        if (cultivos == null) {
            cultivos = new ArrayList<>();
        }
        if (cultivo != null) {
            if (!cultivos.contains(cultivo)) {
                cultivos.add(cultivo);
            } else {
                cultivos.set(cultivos.indexOf(cultivo), cultivo);
            }

            predio.setCatPredioCultivoCollection(cultivos);
            predio.getCatPredioS6().setUsosList(usosA);
            predio.setAreaCultivos(this.sumarCultivos());
            predio = catas.savePredio(predio);
            if (this.saveHistoric(predio, "ACTUALIZACION INFORMACION DE CARACTERISTICAS", null, null, null, null)) {
                com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Cultivo Agregado correctamente.");
            }
        }
    }

    /**
     * @param cultivo
     */
    public void eliminarCultivo(CatPredioCultivo cultivo) {
        cultivo.setEstado("I");
        cultivo.setModificado(sess.getNameUser());
        catas.guardarCultivo(cultivo, sess.getNameUser());
        cultivos.remove(cultivo);
        predio.setCatPredioCultivoCollection(cultivos);
        predio.setAreaCultivos(this.sumarCultivos());
        predio = catas.savePredio(predio);
        if (this.saveHistoric(predio, "ACTUALIZACION INFORMACION DE CARACTERISTICAS", null, null, null, null)) {
            JsfUtil.addInformationMessage("Cultivo", "Cultivo eliminado.");
            JsfUtil.update("frmCaracSolar:dtCultivos");
        }

    }

    private BigDecimal sumarCultivos() {
        try {
            if (Utils.isEmpty(cultivos)) {
                return BigDecimal.ZERO;
            }
            BigDecimal area = BigDecimal.ZERO;
            for (CatPredioCultivo c : cultivos) {
                if (c.getArea() == null) {
                    c.setArea(BigDecimal.ZERO);
                }
                area = area.add(c.getArea());
            }
            return area;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return BigDecimal.ZERO;
    }

    /**
     * @param clasificacion
     */
    public void eliminarClasificRural(CatPredioClasificRural clasificacion) {
        clasificacion.setEstado("I");
        clasificacion.setModificado(sess.getNameUser());
        catas.guardarClasificacionSueloRural(clasificacion, sess.getNameUser());
        clasificaciones.remove(clasificacion);
        predio.setCatPredioClasificRuralCollection(clasificaciones);
        if (this.saveHistoric(predio, "ACTUALIZACION INFORMACION DE CARACTERISTICAS", null, null, null, null)) {
            JsfUtil.addInformationMessage("Clasificación", "Clasificación eliminada.");
        }
    }

    /**
     * Abrimos el dialogo para agreger o editar un bloque.
     *
     * <p>
     * Si es nuevo verificamos que se seleccione un bloque gis, caso contrario
     * no le dejamos agregar el bloque
     * </p>
     *
     * @param bloque
     */
    @Override
    public void bloque(CatPredioEdificacion bloque) {
        if (!this.estaEdificado()) {
            if (caracteristicas.getEstadoSolar() == null) {
                if (!seccion3()) {
                    return;
                }
            }
            JsfUtil.addWarningMessage("Advertencia", "El predio tiene Ocupacion: ." + caracteristicas.getEstadoSolar().getValor());
            return;
        }
        if (!seccion1()) {
            return;
        }
        if (!seccion2()) {
            return;
        }
        if (!seccion3()) {
            return;
        }

        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (bloque != null && bloque.getId() != null) {
            p.add(bloque.getId().toString());
            params.put("idCatPredioBloq", p);
            // Si el predio fue editado en el grafico buscamos el registro del bloque
            if (Utils.isNotEmpty(predioGraficoServ.getBloques())) {
                ss.agregarParametro(keyGeoBloque, predioGraficoServ.getBloque(bloque.getNoEdificacion()));
            }
        } else {
            // verificamos que se haya seleccionado un bloque gis para poder dejar ingresar el predio
            if (this.geoBloqueSeleccionado == null) {
                JsfUtil.addErrorMessage("Error", "Debe Seleccionar el bloque a ingresar en la tabla 'Bloque Nuevos'");
                return;
            }
            ss.agregarParametro(keyGeoBloque, this.geoBloqueSeleccionado);
        }

        p = new ArrayList<>();
        p.add(Boolean.toString((bloque == null)));
        params.put("nuevo", p);
        p = new ArrayList<>();
        p.add(ver.toString());
        params.put("ver", p);
        ver = false;

        Utils.openDialog("/resources/dialog/edificacionesPredio", params, "500");
    }

    /**
     * Procesamos la respuesta del dialogo de bloque.
     *
     * @param event Respuesta del dialogo de bloque.
     */
    @Override
    public void procesarBloque(SelectEvent event) {
        CatPredioEdificacion bloque = (CatPredioEdificacion) event.getObject();
        if (bloque != null) {
            if (!bloques.contains(bloque)) {
                bloques.add(bloque);
            } else {
                bloques.set(bloques.indexOf(bloque), bloque);
            }
            predio.setAreaDeclaradaConst(this.sumarAreaConst());
            predio.setAreaCubiertaConstr(predio.getAreaDeclaradaConst());
            predio.setAreaCubiertaConstrComunal(this.sumarAreaConstComunal());

            avaluoMunicipal(false);

            if (this.esPh()) {
                this.calcularAreaConsAlic();
            }
            predio = (CatPredio) this.em.persist(predio);
            // removemos el parametro para dejar libre el ingreso de bloque
            if (ss.tieneParametro(keyGeoBloque)) {
                ss.getParametros().remove(keyGeoBloque);
            }
            // Verificamos que haya seleccionado un bloque gis
            if (geoBloqueSeleccionado != null) {
                bloqueGis.remove(geoBloqueSeleccionado);
                geoBloqueSeleccionado = null;
            }
            if (this.saveHistoric(predio, "ACTUALIZACION CARACTERIZACION Y ELEMENTOS CONSTRUCTIVOS DE LA EDIFICACION", null, null, null, null)) {
                JsfUtil.addInformationMessage("Nota!", "Bloques actualizados satisfactoriamente");
                if (this.esPh()) {
                    JsfUtil.update("frmCaracSolar:panelGridPhsHijas");
                }
                JsfUtil.update("frmDatosPredio:tvUbicacion");
                JsfUtil.update("frmEdificaciones:dtBloques");
                JsfUtil.update("frmDatosPredio:tvUbicacion:fdsAvaluos");
                JsfUtil.update("frmDatosPredio:tvUbicacion:pgAvaluos");
            }
            bloques = (List<CatPredioEdificacion>) this.catas.getEdificaciones(predio);
            predio.setCatPredioEdificacionCollection(bloques);
        }
    }

    public void limpiarJefeHogar() {
        System.out.println("Falta Implementar jefe de hogar");
    }

    /**
     *
     */
    public void saveEscrituraControl() {
        cantones = em.findAllEntCopy(CatCanton.class);
        controlAddUp = true;
    }

    /**
     * @param linderos
     */
    public void listarPredios(Integer linderos) {
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getParroquia().toString());
        params.put("parroquia", p);
        p = new ArrayList<>();
        p.add(predio.getZona().toString());
        params.put("zona", p);
        p = new ArrayList<>();
        p.add(predio.getSector().toString());
        params.put("sector", p);
        p = new ArrayList<>();
        p.add(predio.getMz().toString());
        params.put("mz", p);
        Utils.openDialog("/resources/dialog/predios", params, "450", "65");
    }

    /**
     * @param event
     */
    @Override
    public void openDialog(ActionEvent event) {
        this.idActionListenner = event.getComponent().getId();
        if (validaciones()) {
            JsfUtil.update(":frmSubirDocumentosDialog");
            JsfUtil.executeJS("PF('dlgSubirDocumento').show()");
        }
    }

    /**
     * @return
     */
    @Override
    public Boolean validaciones() {
        switch (this.idActionListenner) {
            case "btnS1": // IDENTIFICACION Y UBICACION DEL PREDIO
                if (!seccion1()) {
                    return false;
                }
                break;
            case "btnS2": // IDENTIFICACION LEGAL
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                break;
            case "btnS3": // CARACTERIZACION DEL LOTE
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                if (!seccion3()) {
                    return false;
                }
                break;
            case "btnS7": // LINDEROS
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                if (!seccion3()) {
                    return false;
                }
                break;
            case "btnS10": // VIVIENDA CENSAL
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                if (!seccion3()) {
                    return false;
                }
                if (!seccion5()) {
                    return false;
                }
                break;
            case "btnS8": // responsables
                if (!seccion1()) {
                    return false;
                }
                if (!seccion2()) {
                    return false;
                }
                if (!seccion3()) {
                    return false;
                }
                break;

            default:
                break;
        }
        this.calcularFondoRelativo();
        return true;
    }

    /**
     * @return
     */
    @Override
    public Boolean seccion1() {
        if (appconfig.isLocked(sess.getIpClient() + ":" + usr, predio.getId())) {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "El predio esta siendo editado por otro usuario no se puede realizar el guardado!");
            return false;
        }
        if (!esPredioRural()) {
            if (predio.getCalle() == null) {
                JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar por lo menos la calle principal.");
                return false;
            }
        }
        if (Utils.isEmpty(usosA)) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar por lo menos un uso del predio.");
            return false;
        }
        if (Objects.isNull(predio.getTipoConjunto())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar el Espacio Urbano / Rural.");
            return false;
        }
        if (Objects.isNull(predio.getCiudadela())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar el Nombre del espacio urbano / rural.");
            return false;
        }
        return true;
    }

    /**
     * @return
     */
    @Override
    public Boolean seccion2() {
        if (Objects.isNull(predio.getPropiedad())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Tenencia.");
            return false;
        }
        if (Objects.isNull(predio.getFormaAdquisicion())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Forma de Adquisición o Tenencia.");
            return false;
        }
        if (Utils.isNotEmpty(propietarios)) {
            BigDecimal porcentajePosession = BigDecimal.ZERO;
            boolean existeTitular = false;
            int count = 0;
            for (CatPredioPropietario propietario : propietarios) {
                if (propietario.getEstado().equalsIgnoreCase("A")) {
                    porcentajePosession = porcentajePosession.add(propietario.getPorcentajePosecion());
                    if (propietario.getTipo().getOrden() == 1) {
                        existeTitular = true;
                        count++;
                    }
                }
            }
            if (!existeTitular) {
                JsfUtil.addWarningMessage("Advertencia!", "Debe existir por lo menos un titular.");
                return false;
            }
//            if (count > 1) {
//                JsfUtil.addWarningMessage("Advertencia!", "Existe mas de un titular.");
//                return false;
//            }
//            if (porcentajePosession.doubleValue() > 100 /* && porcentajePosession.doubleValue() < 100 */) {
//                JsfUtil.addWarningMessage("Advertencia!", "El Porcentaje Posesión de los propietarios debe sumar el 100%.");
//                return false;
//            }
        }
        if (ss.getParametros().get("proceso") != null) {
            TipoProceso proceso = (TipoProceso) ss.getParametros().get("proceso");
            if (proceso.equals(TipoProceso.ACTIALIZAR_AREAS_LINDEROS)) {
//                if (Utils.isEmpty(predio.getCatEscrituraCollection()) && !esPosesion()) {
//                    JsfUtil.addWarningMessage( "Advertencia!", "Debe Ingresar la escritura.");
//                    return false;
//                }
            }
        }
        return true;
    }

    /**
     * @return
     */
    @Override
    public Boolean seccion3() {
        for (CatPredioPropietario propietario : propietarios) {
            if (propietario.getEstado().equalsIgnoreCase("A")) {
                if (propietario.getId() == null) {
                    JsfUtil.addWarningMessage("Advertencia!", "Debe guardar los datos de propietarios en la seccion 2.");
                    return false;
                }
            }
        }
        if (Objects.isNull(caracteristicas.getLocManzana())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Localizacion en Mz.");
            return false;
        }
        if (!this.estaEdificado() && Utils.isNotEmpty(predio.getCatPredioEdificacionCollection())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe eliminar los bloques para continuar.");
            return false;
        }
        if (Objects.isNull(caracteristicas.getEstadoSolar())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Ocupacion.");
            return false;
        }
        if (Objects.isNull(predio.getTipoSuelo())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Caract. Suelo.");
            return false;
        }
        if (Objects.isNull(predio.getTopografiaSolar())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Topografia.");
            return false;
        }
        if (Objects.isNull(predio.getFormaSolar())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Forma del predio.");
            return false;
        }
        if (Objects.isNull(predio.getConstructividad())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Constructividad.");
            return false;
        }
        if (Utils.isNotEmpty(predio.getCatPredioClasificRuralCollection())) {
            for (CatPredioClasificRural cpc : predio.getCatPredioClasificRuralCollection()) {
                if (cpc.getValorTerreno() == null) {
                    JsfUtil.addWarningMessage("Error!", "Debe Valorar la calidad del suelo del predio.");
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * @return
     */
    @Override
    public Boolean seccion5() {
        if (Objects.isNull(predio.getClasificacionVivienda())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la  Clasificacion Vivienda.");
            return false;
        }
        if (Objects.isNull(predio.getTipoVivienda())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Tipo Vivienda.");
            return false;
        }
        if (Objects.isNull(predio.getCondicionVivienda())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Condicion Vivienda.");
            return false;
        }
        if (Objects.isNull(servicios.getAbastAgua())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar Agua Proviene.");
            return false;
        }
        if (Objects.isNull(servicios.getAbastAguaRecibe())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar Agua Recibe.");
            return false;
        }
        if (Objects.isNull(servicios.getEvacAguasServ())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar Eliminacion Excretas.");
            return false;
        }
        if (Objects.isNull(predio.getTenenciaVivienda())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar la Tenencia de Vivienda.");
            return false;
        }
        if (Objects.isNull(predio.getNumHabitaciones())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Habitaciones.");
            return false;
        }
        if (Objects.isNull(predio.getNumDormitorios())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Dormitorios.");
            return false;
        }
        if (Objects.isNull(predio.getNumEspaciosBanios())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingressar los Espacios Para Bañarse o Duchas.");
            return false;
        }
        if (Objects.isNull(predio.getHabitantes())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Habitantes.");
            return false;
        }
        if (Objects.isNull(predio.getNumHogares())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Hogares.");
            return false;
        }
        if (Objects.isNull(predio.getNumCelulares())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar el Numero de Telefonos Celulares .");
            return false;
        }
        if (Objects.isNull(predio.getVivCencalPoseeTelfConvencional())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingressar si Posee Telefono Convencional.");
            return false;
        }
        if (Objects.isNull(predio.getVivCencalServInternet())) {
            JsfUtil.addWarningMessage("Advertencia!", "Debe ingresar si tiene Servicio de Internet.");
            return false;
        }
        return true;
    }

    public void salir() {
        String key = sess.getIpClient() + ":" + usr;
        appconfig.unLocked(key, predioLink);
        JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/predios.xhtml");
    }

    /**
     * @param p
     * @return
     */
    @Override
    public String generarJson(CatPredio p) {
        if (p == null) {
            return null;
        }
        if (p.getCatEscrituraCollection() != null) {
            p.getCatEscrituraCollection().stream().map((catEscritura) -> {

                return catEscritura;
            }).filter((catEscritura) -> (catEscritura.getExtras() != null)).filter((catEscritura) -> (catEscritura.getExtras().getProvincia() != null)).forEachOrdered((catEscritura) -> {

            });
        }
        com.origami.censocat.restful.JsonUtils jsonUtils = new com.origami.censocat.restful.JsonUtils();
        return jsonUtils.generarJson(p);
    }

    /**
     *
     */
    public void calcularAreaTerrAlic() {
        if (esPh()) {
            try {
                if (predio.getAlicuotaTerreno() == null) {
                    JsfUtil.addInformationMessage("Debe ingresar la alicuita de terreno.", "");
                    return;
                }
                if (predio.getPredioRaiz() == null) {
                    JsfUtil.addInformationMessage("No tiene asociado un predio matriz.", "");
                    return;
                }
                CatPredio pr = (CatPredio) EntityBeanCopy.clone(catas.getPredioId(predio.getPredioRaiz().longValue()));
                if (pr.getAreaSolar() == null) {
                    pr.setAreaSolar(BigDecimal.ZERO);
                }
                if (pr.getAreaDeclaradaConst() == null) {
                    pr.setAreaDeclaradaConst(BigDecimal.ZERO);
                }
                if (pr.getAreaTerrenoComunal() == null) {
                    pr.setAreaTerrenoComunal(BigDecimal.ZERO);
                }
                predio.setAlicuotaTerreno(predio.getAlicuotaTerreno() == null ? BigDecimal.ZERO : predio.getAlicuotaTerreno());
                predio.setAlicuotaTerrenoComunal(predio.getAlicuotaConst() == null ? BigDecimal.ZERO : predio.getAlicuotaConst());
                predio.setAreaSolar((predio.getAlicuotaTerreno().multiply(pr.getAreaSolar())).divide(BigDecimal.valueOf(100.00)));

                predio.setAreaCubiertaTerrenoTotal((predio.getAlicuotaTerreno() == null ? BigDecimal.ZERO : predio.getAlicuotaTerreno()).multiply(pr.getAreaSolar()).divide(BigDecimal.valueOf(100.00), 2, RoundingMode.HALF_UP));
                predio.setAreeaCubiertaTerrenoComunal((predio.getAlicuotaTerrenoComunal() == null ? BigDecimal.ZERO : predio.getAlicuotaTerrenoComunal()).multiply(pr.getAreaTerrenoComunal()).divide(BigDecimal.valueOf(100.00), 2, RoundingMode.HALF_UP));
                predio.setAreaCubiertaTerreno(predio.getAreaCubiertaTerrenoTotal().subtract(predio.getAreeaCubiertaTerrenoComunal()));
                //CAMPOS ASISGNADOS EN REUNIÒN
                predio.setAreaSolar(predio.getAreaCubiertaTerreno());

                predio.setAvaluoSolar((predio.getAlicuotaTerreno().multiply(pr.getAvaluoSolar())).divide(BigDecimal.valueOf(100.00)));
                predio.setAvaluoMunicipal(predio.getAvaluoConstruccion().add(predio.getAvaluoSolar()));
                predio.setBaseImponible(predio.getAvaluoConstruccion().add(predio.getAvaluoSolar()));
            } catch (Exception e) {
                LOG.log(Level.SEVERE, "", e);
            }
        }
    }

    /**
     * @param pr
     * @return
     */
    public BigDecimal getAreaConstSegunAlicuota(CatPredio pr) {
        try {
            return (predio.getAlicuotaConst().divide(BigDecimal.valueOf(100.00))).multiply(pr.getAreaDeclaradaConst());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
        return BigDecimal.ZERO;
    }

    /**
     * @param event
     */
    public void seleccionarPredio(SelectEvent event) {
        try {
            if (event != null) {
                if (event.getObject() == null) {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Debe seleccionar el predio...");
                    return;
                }

                List<CatPredio> temp = (List<CatPredio>) event.getObject();
                if (temp != null && temp.size() > 0) {
                    CatPredio cp = temp.get(0);
                    if (Objects.equals(cp.getParroquia(), predio.getParroquia()) && Objects.equals(cp.getZona(), predio.getZona()) && Objects.equals(cp.getSector(), predio.getSector()) && Objects.equals(cp.getMz(), predio.getMz())) {
                        predioColind = cp;
                        nombreLindero = cp.getClaveCat();
                        JsfUtil.update(":frmLinderos");
                        JsfUtil.addInformationMessage("Información", "El predio Seleccionado: " + cp.getClaveCat());
                    } else {
                        JsfUtil.addInformationMessage("Información", "El predio no corresponde a la misma parroquia, zona, sector o manzana.");
                    }
                } else {
                    JsfUtil.addInformationMessage("Información", "No ha seleccionado ningun predio.");
                }

            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, predioId, e);
        }
    }

    /**
     * @param predio
     */
    public void redirectFichaPredial(CatPredio predio) {
        if (predio == null) {
            JsfUtil.addInformationMessage("Informacion", "No se encontro predio.");
        }
        if (predio.getId() == null) {
            JsfUtil.addInformationMessage("Informacion", "No se encontro predio.");
        }

        JsfUtil.redirectNewTab(SisVars.urlbase + "vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml?predio=" + predio.getId());
    }

    /**
     *
     */
    public void redirecGeoportal() {
        try {
            String url = "https://gisimi.ibarra.gob.ec/GsVisor.php/sfGuardAuth/IngresoExternoEmb?username=SISAC&password=SISAC&clave_catastral=" + this.predio.getClaveCat();
            JsfUtil.redirectNewTab(url);
        } catch (Exception ex) {
            Logger.getLogger(FichaPredial.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     *
     */
    public void aniosAnteriores() {
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getPredialant());
        params.put("clave", p);
        p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        Utils.openDialog("/mantenimientos/aniosAnteriores", params, "420");
    }

    /**
     *
     */
    public void saveCensalService() {
        try {
            if (predio.getCatPredioS6() != null) {
                this.servicios = predio.getCatPredioS6();
                this.servicios.setPredio(predio);
            } else {
                this.servicios = new CatPredioS6();
                this.servicios.setPredio(predio);
            }
        } catch (NumberFormatException ne) {
            LOG.log(Level.SEVERE, "Obtener datos ficha saveCensalService", ne);
        }
        try {
            listarViaseInstalacionesEspeciales();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Llenar saveCensalService", e);
        }

        try {
            this.guardarServicios(this.servicios, null, this.instalacionesEspeciales, this.enteHorizontal);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Guardar saveCensalService", e);
        }

    }

    public void agregarLindero() {
        try {
            if (orientacion == null) {
                JsfUtil.addInformationMessage("Nota!", "Debe seleccionar la orientación.");
                return;
            }
            if (nombreLindero == null) {
                JsfUtil.addInformationMessage("Nota!", "No ha Ingresado o seleccionado ningun predio.");
                return;
            }
            if (nombreLindero.length() == 0) {
                JsfUtil.addInformationMessage("Nota!", "No ha Ingresado o seleccionado ningun predio.");
                return;
            }
            if (Utils.isEmpty(predio.getPredioCollection())) {
                predio.setPredioCollection(new ArrayList<>());
            }
            for (CatPredioLinderos cpl : predio.getPredioCollection()) {
                if (cpl.getPredio() != null) {
                    if (cpl.getPredio().equals(predioColind) && cpl.getOrientacion().equals(orientacion)) {
                        JsfUtil.addInformationMessage("Nota!", "Predio ya ha sido ingresado.");
                        return;
                    }
                }
            }
            CatPredioLinderos c = new CatPredioLinderos();
            c.setColindante(nombreLindero);
            c.setEstado("A");
            c.setOrientacion(orientacion);
            c.setPredio(predio);
            c.setPredioColindante(predioColind);
            if (predio.getPredioCollection().add(c)) {
                JsfUtil.addInformationMessage("Nota!", "Predio agregado correctamente.");
                predioColind = null;
                nombreLindero = null;
                orientacion = null;
                guardarLinderos();
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, "", e);
        }
    }

    public void eliminarLindero(CatPredioLinderos c) {
        try {
            if (c.getId() != null) {
                c.setEstado("I");
                if (catas.actualizarLindero(c)) {
                    predio.getPredioCollection().remove(c);
                }
            } else {
                int index = 0;
                for (CatPredioLinderos lindero : predio.getPredioCollection()) {
                    if (lindero.getOrientacion() == c.getOrientacion() && lindero.getColindante() == c.getColindante()) {
                        break;
                    }
                    index++;
                }
                predio.getPredioCollection().remove(index);
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, "", e);
        }
    }

    public void guardarLinderos() {
        try {
            if (!processMethod()) {
                return;
            }
            obs = "Actualizacion Informacion de Linderos";
            List<CatPredioLinderos> lind = catas.guardarLinderos(predio.getPredioCollection());
            if (Utils.isNotEmpty(lind)) {
                predio.setPredioCollection(lind);
                this.fichaModelAnt = this.fichaModelAct;
                if (saveHistoric(predio, obs, this.fichaEdifAnt, this.fichaEdifAct, this.fichaModelAnt, this.fichaModelAct)) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Linderos prediales actualizadas satisfactoriamente");
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Ha ocurrido un error al actualizar el Historico de Linderos prediales");
                }
            } else {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Ha ocurrido un error al actualizar los Linderos prediales, verifique que los campos esten ingresados correctamente");
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
        }
    }

    public Boolean processMethod() {
        if (remotteCommand != null) {
            if (remotteCommand.equalsIgnoreCase("RC1")) {
                guardarDatosPredio("ACTUALIZACION DE IDENTIFICACION Y UBICACION PREDIAL", informante);
            } else if (remotteCommand.equalsIgnoreCase("RC2")) {
                BigDecimal posecion = sumarPorcentajePosecion(null);
                System.out.println(predio.getClaveCat() + " Porcentaje a procesar " + posecion);
                if (posecion.doubleValue() > 100.00) {
                    JsfUtil.addErrorMessage("", "El porcentaje de acciones supera el 100%");
                    return false;
                }
                boolean saved = this.em.saveList(propietarios);
                System.out.println("Guardado " + saved);
                revisarTenencia();
                guardarDatosPredio("ACTUALIZACION DE IDENTIFICACION LEGAL", informante);
            } else if (remotteCommand.equalsIgnoreCase("RC3")) {
                guardarCaracteristicas(caracteristicas, predio, servicios);
            } else if (remotteCommand.equalsIgnoreCase("RC8")) {
                saveResponsable(actualizadorPredio, fiscalizadorPredio, null);
            } else if (remotteCommand.equalsIgnoreCase("RC10")) {
                saveCensalService();
            }
        }
        return true;
    }

    private void revisarTenencia() {

        boolean tienePropietarioPublico = propietarios.stream().anyMatch(p -> Utils.verificarSectorPublico(p.getCiuCedRuc()));

        if (predio.getPropiedad() == null) {
            Long tipoId = tienePropietarioPublico ? 1L : 2L;
            CatPropiedadItem item = buscarTipoPropiedad(tipoId);
            predio.setPropiedad(item);
            JsfUtil.addInformationMessage("Info", "Transferencia exitosa. El tipo de tenencia del predio pasó a ser " + item.getNombre());
            return;
        }

        Long idActual = predio.getPropiedad().getId();

        if (tienePropietarioPublico && Long.valueOf(2).equals(idActual)) {
            predio.setPropiedad(buscarTipoPropiedad(1L));
            JsfUtil.addInformationMessage("Info", "El tipo de tenencia del predio pasó a ser PÚBLICO.");
        } else if (!tienePropietarioPublico && Long.valueOf(1).equals(idActual)) {
            predio.setPropiedad(buscarTipoPropiedad(2L));
            JsfUtil.addInformationMessage("Info", "El tipo de tenencia del predio pasó a ser PRIVADO.");
        }

        JsfUtil.update("frmEscrituras");
    }

    private CatPropiedadItem buscarTipoPropiedad(Long id) {
        return getTiposPropiedad().stream().filter(tp -> id.equals(tp.getId())).findFirst().orElse(null);
    }

    /**
     *
     */
    public void verificarAreaAumento() {
        if (this.esPh()) {
            BigDecimal areaAumento = this.sumarAreaConst();
            if (areaAumento.doubleValue() > 0) {
                predio.setAreaAumentoCons(areaAumento.subtract(predio.getAreaDeclaradaConst()));
                predio.setAreaTotalCons(areaAumento);
            } else {
                predio.setAreaTotalCons(predio.getAreaDeclaradaConst());
            }
        }
    }

    /**
     *
     */
    public void calcularAreaConsAlic() {
        if (esPh()) {
            TipoProceso tipoProceso = (TipoProceso) ss.getParametro("proceso");
            System.out.println("Procesos " + tipoProceso);
            try {
                if (predio.getAlicuotaConst() == null) {
                    JsfUtil.addInformationMessage("Debe ingresar la alicuita de construccion.", "");
                    return;
                }
                if (predio.getAlicuotaConst().compareTo(BigDecimal.ZERO) <= 0) {
                    JsfUtil.addInformationMessage("Debe ingresar la alicuita de construccion mayor a cero.", "");
                    return;
                }
                if (predio.getPredioRaiz() == null) {
                    JsfUtil.addInformationMessage("No tiene asociado un predio matriz.", "");
                    return;
                }
                CatPredio predioRaiz = (CatPredio) EntityBeanCopy.clone(catas.getPredioId(predio.getPredioRaiz().longValue()));
                predio.setAlicuotaConst(predio.getAlicuotaConst() == null ? BigDecimal.ZERO : predio.getAlicuotaConst());
                predio.setAlicuotaConstComunal(predio.getAlicuotaConst() == null ? BigDecimal.ZERO : predio.getAlicuotaConst());
                predioRaiz.setAreaConsBienComunal(predioRaiz.getAreaConsBienComunal() == null ? BigDecimal.ZERO : predioRaiz.getAreaConsBienComunal());
                predio.setAreaDeclaradaConst(getAreaConstSegunAlicuota(predioRaiz));
                predio.setAreaCubiertaConstr((predio.getAlicuotaConst() == null ? BigDecimal.ZERO : predio.getAlicuotaConst()).multiply(predioRaiz.getAreaDeclaradaConst()).divide(BigDecimal.valueOf(100.00), 2, RoundingMode.HALF_UP));
                predio.setAreaCubiertaConstrComunal((predio.getAlicuotaConstComunal() == null ? BigDecimal.ZERO : predio.getAlicuotaConstComunal()).multiply(predioRaiz.getAreaConsBienComunal()).divide(BigDecimal.valueOf(100.00), 2, RoundingMode.HALF_UP));
                predio.setAreaCubiertaConstTotal(predio.getAreaCubiertaConstr().add(predio.getAreaCubiertaConstrComunal()));
                predio.setAreaDeclaradaConst(predio.getAreaCubiertaConstr());
                predio.setAvaluoConstruccion((predio.getAlicuotaConst().divide(BigDecimal.valueOf(100.00))).multiply(predioRaiz.getAvaluoConstruccion()));
                predio.setAvaluoMunicipal(predio.getAvaluoConstruccion().add(predio.getAvaluoSolar()));
                predio.setBaseImponible(predio.getAvaluoConstruccion().add(predio.getAvaluoSolar()));
                verificarAreaAumento();
                System.out.println("Area de construccion: " + predio.getAvaluoConstruccion());
                JsfUtil.update(Arrays.asList("frmCaracSolar:aDecConst", "frmDatosPredio:tvUbicacion:fdsAreas", "frmDatosPredio:tvUbicacion:fdsAvaluos"));
            } catch (Exception e) {
                LOG.log(Level.SEVERE, "", e);
            }
        }
    }

    public void actualizarAreasBloques() {
        boolean esPh = esPh();
        System.out.println("actualizarAreasBloques " + esPh);
        validarNulos();
        if (esPh) {
            calcularAreaConsAlic();
        } else {
            predio.setAreaDeclaradaConst(sumarAreaConst());
            predio.setAreaCubiertaConstrComunal(sumarAreaConstComunal());
            predio.setAreaCubiertaConstTotal(predio.getAreaDeclaradaConst().add(predio.getAreaCubiertaConstrComunal()));

            if (Utils.isEmpty(bloques) && !this.predio.getFichaMadre()) {
                this.predio.setAvaluoConstruccion(BigDecimal.ZERO);
            }

            avaluoMunicipal(false);
        }
    }

    public void avaluoMunicipal(Boolean save) {
        validarNulos();
        predio.setAvaluoMunicipal(predio.getAvaluoSolar().add(predio.getAvaluoConstruccion()).add(predio.getAvaluoObraComplement()).add(predio.getAvaluoCultivos()));
        predio.setBaseImponible(predio.getAvaluoMunicipal());
        if (save) {
            catas.savePredio(predio);
        }
    }

    private void validarNulos() {
        if (this.predio.getAvaluoObraComplement() == null) {
            this.predio.setAvaluoObraComplement(BigDecimal.ZERO);
        }
        if (this.predio.getAvaluoCultivos() == null) {
            this.predio.setAvaluoCultivos(BigDecimal.ZERO);
        }
        if (this.predio.getAvaluoSolar() == null) {
            this.predio.setAvaluoSolar(BigDecimal.ZERO);
        }
        if (this.predio.getAvaluoConstruccion() == null) {
            this.predio.setAvaluoConstruccion(BigDecimal.ZERO);
        }
        if (predio.getAreaDeclaradaConst() == null) {
            predio.setAreaDeclaradaConst(BigDecimal.ZERO);
        }
        if (predio.getAreaCubiertaConstrComunal() == null) {
            predio.setAreaCubiertaConstrComunal(BigDecimal.ZERO);
        }
        if (predio.getAreaCubiertaConstr() == null) {
            predio.setAreaCubiertaConstr(BigDecimal.ZERO);
        }
    }

    /**
     * @param observacion
     * @param informante
     * @return
     */
    public Boolean guardarDatosPredio(String observacion, CatEnte informante) {
        try {
            if (observacion == null || observacion.equals("")) {
                observacion = "Actualizacion Informacion de Datos catastrales";
            }
            if (predio != null) {
                if (!seccion1()) {
                    return false;
                }
                try {
                    predio.setClaveCat(claveCatastral(predio));
                } catch (Exception e) {
                }
                if (servicios != null) {
                    if (Utils.isNotEmpty(usosA)) {
                        servicios.setUsosList(usosA);
                        servicios.getPredio().setCatPredioPropietarioCollection(null);
                        predio.setCatPredioS6(this.catas.guardarPredioS6(servicios));
                    }
                }
                actualizarAreasBloques();
                if (predio != null) {
                    caracteristicas.getPredio().setCatPredioPropietarioCollection(null);
                    predio.setCatPredioS4(this.catas.guardarPredioS4(caracteristicas));
                    predio.setCatPredioPropietarioCollection(propietarios);
                    actualizarAreasBloques();
                    predio = catas.guardarPredio(predio);
                    if (saveHistoric(predio, observacion, null, null, null, null)) {
                        servicios = predio.getCatPredioS6();
                        this.propietarios = (List<CatPredioPropietario>) predio.getCatPredioPropietarioCollection();
                        return true;
                    } else {
                        com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "Problemas al guardar Datos Historicos del Predio");
                        return false;
                    }
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Ha ocurrido un error al actualizar la informacion predial, verifique que los campos esten ingresados correctamente");
                }
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
        }
        return false;
    }

    public void saveResponsable(CatEnte actualizadorPredio, CatEnte fiscalizador, CatEnte enteHorizontal) {
        try {
            if (actualizadorPredio != null && actualizadorPredio.getId() != null) {
                predio.setResponsableActualizadorPredial(actualizadorPredio);
            }
            if (fiscalizador != null && fiscalizador.getId() != null) {
                predio.setResponsableFiscalizadorPredial(fiscalizador);
            }
            if (enteHorizontal != null && enteHorizontal.getId() != null) {
                predio.setEnteHorizontal(enteHorizontal);
            }

            if (this.guardarDatosPredio("ACTUALIZACION DE RESPONSABLES", informante) == true) {

                if (catas.saveUpdatePredio(predio) != null) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Datos de Responsables Agregados Correctamente", "");
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "No se pudo realizar la Actualizacion");
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    /**
     * @param s6
     * @param vias
     * @param instalaciones
     * @param enteHorizontal
     */
    public void guardarServicios(CatPredioS6 s6, List<CtlgItem> vias, List<CtlgItem> instalaciones, CatEnte enteHorizontal) {
//
        if (this.getRemotteCommand().equalsIgnoreCase("rc10")) {
            obs = "ACTUALIZACION DE INFORMACION DE VIVIENDA CENSAL";
        } else {
            obs = "Actualizacion Informacion de Servicios";
        }
        if (enteHorizontal != null) {
            if (enteHorizontal.getId() != null) {
                this.saveResponsable(null, null, enteHorizontal);
            }
            if (this.validarServicios(s6) == false) {
                return;
            }
        }
        try {
            CatPredioS6 s6Temp = catas.guardarPredioS6(s6, vias, instalaciones);
            if (s6Temp != null) {
                predio.setCatPredioS6(s6Temp);
                this.servicios = s6Temp;
                if (this.guardarDatosPredio(obs, informante) == true) {
                    com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Datos Actualizados satisfactoriamente");
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Ha ocurrido un error al Actualizar, verifique que los campos esten ingresados correctamente");
                }
            } else {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Ha ocurrido un error al actualizar los servicios prediales, verifique que los campos esten ingresados correctamente");
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param propietario
     */
    public void saveEscrituraControl(CatEscritura propietario) {
        if (!seccion1()) {
            return;
        }
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (propietario != null && propietario.getIdEscritura() != null) {
            p.add(propietario.getIdEscritura().toString());
        }
        params.put("idEscritura", p);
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
        p.add(editable.toString());
        params.put("editar", p);

        if (sess.getRoles().contains(205L)) {
            Utils.openDialog("/resources/dialog/escrituraRpi", params, "350", "75");
        } else {
            Utils.openDialog("/resources/dialog/escritura", params, "350", "75");
        }
    }

    /**
     * @param event
     */
    public void procesarEscritura(SelectEvent event) {
        List<CatEscritura> escriturasConsulta = em.findAll(Querys.getEscriturasByPredio, new String[]{"predio"}, new Object[]{predio});
        this.predio.setCatEscrituraCollection(escriturasConsulta);
        escritura = (CatEscritura) EntityBeanCopy.clone(event.getObject());
        if (saveHistoric(predio, "ACTUALIZACION DE IDENTIFICACION LEGAL", getFichaEdifAnt(), getFichaEdifAct(), getFichaModelAnt(), getFichaModelAct())) {
            JsfUtil.addInformationMessage("Exito", "Datos grabados Satisfactoriamente");
        } else {
            JsfUtil.addInformationMessage("Exito", "Datos grabados Satisfactoriamente");
        }
        if (esProcesoActualizacionAreasLind()) {
            this.getSumaAreaPredioDesmenbraciones();
            this.getCalcularExcedenteDiferencia();
            this.getPorcentajeExcedenteDiferencia();
            JsfUtil.update("frmDatosPredio:tvUbicacion:infAdcActAreasLinderos");
            JsfUtil.update("frmDatosPredio:tvUbicacion:infAdcActAreasLinderos");
            JsfUtil.update("frmDatosPredio:tvUbicacion:infAdcActAreasLinderos");
        }
    }

    /**
     * @param s4
     * @param p
     * @param s6
     */
    public void guardarCaracteristicas(CatPredioS4 s4, CatPredio p, CatPredioS6 s6) {
        try {
            obs = "ACTUALIZACION INFORMACION DE CARACTERISTICAS";
            servicios = s6;
            if (this.esPh()) {
                this.calcularAreaConsAlic();
                // this.calcularAreaTerrAlic();
            }
            if (s4 != null) {
                caracteristicas = catas.guardarPredioS4(caracteristicas);
                predio.setCatPredioS4(caracteristicas);
            }
            if (this.guardarDatosPredio(obs, informante)) {
                JsfUtil.update("frmViviendaCensal:btnS10");
                JsfUtil.update("frmViviendaCensal:field1");
                JsfUtil.update("frmViviendaCensal:fieldJH");
                JsfUtil.update("frmViviendaCensal:fieldNV");
                JsfUtil.update("frmViviendaCensal:pngObsVn");
            }
        } catch (Exception e) {
            log.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param tipo
     * @return
     */
    public CtlgItem listadoItemsCultivos(CtlgItem tipo) {
        if (tipo == null) {
            return null;
        }
        if (tipo.getHijo() != null) {
            return (CtlgItem) EntityBeanCopy.clone(em.find(Querys.getCtlgItemaByCultivosHijos, new String[]{"hijo"}, new Object[]{tipo.getHijo()}));
        }
        return null;
    }

    /**
     * @return
     */
    public Boolean esPh() {
        return predio.getPropiedadHorizontal();
    }

    /**
     * @return
     */
    public Boolean getEditable() {
        return editable;
    }

    /**
     * @param editable
     */
    public void setEditable(Boolean editable) {
        this.editable = editable;
    }

    /**
     * @return
     */
    public List<CatPredioPropietario> getPropietarios() {
        return propietarios;
    }

    /**
     * @param propietarios
     */
    public void setPropietarios(List<CatPredioPropietario> propietarios) {
        this.propietarios = propietarios;
    }

    /**
     * @return
     */
    public List<CtlgItem> getUsosA() {
        return usosA;
    }

    /**
     * @param usosA
     */
    public void setUsosA(List<CtlgItem> usosA) {
        this.usosA = usosA;
    }

    /**
     * @return
     */
    public List<FotoPredio> getFotos() {
        return fotos;
    }

    /**
     * @param fotos
     */
    public void setFotos(List<FotoPredio> fotos) {
        this.fotos = fotos;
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
    public CatParroquia getParroquia() {
        return parroquia;
    }

    /**
     * @param parroquia
     */
    public void setParroquia(CatParroquia parroquia) {
        this.parroquia = parroquia;
    }

    /**
     * @return
     */
    public List<CtlgItem> getVias() {
        return vias;
    }

    /**
     * @param vias
     */
    public void setVias(List<CtlgItem> vias) {
        this.vias = vias;
    }

    /**
     * @return
     */
    public BaseLazyDataModel<CatEscritura> getEscrituras() {
        return escrituras;
    }

    /**
     * @param escrituras
     */
    public void setEscrituras(BaseLazyDataModel<CatEscritura> escrituras) {
        this.escrituras = escrituras;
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
    public CatCanton getCanton() {
        if (canton == null) {
            canton = new CatCanton();
        }

        return canton;
    }

    /**
     * @param canton
     */
    public void setCanton(CatCanton canton) {
        this.canton = canton;
    }

    public CatEnte getActualizadorPredio() {
        if (actualizadorPredio == null) {
            if (predio.getResponsableActualizadorPredial() != null) {
                actualizadorPredio = predio.getResponsableActualizadorPredial();
            } else {
                actualizadorPredio = new CatEnte();
            }
        }
        return actualizadorPredio;
    }

    /**
     * @param actualizadorPredio
     */
    public void setActualizadorPredio(CatEnte actualizadorPredio) {
        this.actualizadorPredio = actualizadorPredio;
    }

    /**
     * @return
     */
    public CatEnte getFiscalizadorPredio() {
        if (fiscalizadorPredio == null) {
            if (predio.getResponsableFiscalizadorPredial() != null) {
                fiscalizadorPredio = predio.getResponsableFiscalizadorPredial();
            } else {
                fiscalizadorPredio = new CatEnte();
            }
        }
        return fiscalizadorPredio;
    }

    private BigDecimal sumarObras() {
        try {
            if (Utils.isEmpty(obrasInternas)) {
                return BigDecimal.ZERO;
            }
            BigDecimal area = BigDecimal.ZERO;
            for (CatPredioObraInterna obrasInterna : obrasInternas) {
                if (obrasInterna.getArea() == null) {
                    obrasInterna.setArea(BigDecimal.ZERO);
                }
                area = area.add(obrasInterna.getArea());
            }
            return area;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, usr, e);
        }
        return BigDecimal.ZERO;
    }

    private BigDecimal sumarAvaluoObras() {
        try {
            if (Utils.isEmpty(obrasInternas)) {
                return BigDecimal.ZERO;
            }
            BigDecimal avaluo = BigDecimal.ZERO;
            for (CatPredioObraInterna obrasInterna : obrasInternas) {
                if (obrasInterna.getAvaluo() == null) {
                    obrasInterna.setAvaluo(BigDecimal.ZERO);
                }
                avaluo = avaluo.add(obrasInterna.getAvaluo());
            }
            return avaluo;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, usr, e);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Si no Existe bloques ingresados retorna 0.
     *
     * @return Suma de los bloques si existe, caso contrario 0.
     */
    private BigDecimal sumarAreaConst() {
        try {
            if (Utils.isEmpty(bloques)) {
                return BigDecimal.ZERO;
            }
            BigDecimal areaConst = BigDecimal.ZERO;
            for (CatPredioEdificacion b : bloques) {
                if (b.getNoEdificacion() <= Short.valueOf("0")) {
                    continue;
                }
                if (b.getAreaBloque() == null) {
                    b.setAreaBloque(BigDecimal.ZERO);
                }
                if (b.getEstado().equalsIgnoreCase(com.origami.sgm.entities.models.EstadosPredio.ACTIVO)) {
                    areaConst = areaConst.add(b.getAreaBloque());
                }
            }
            return areaConst;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Si no Existe bloques ingresados retorna 0.
     *
     * @return Suma de los bloques si existe, caso contrario 0.
     */
    private BigDecimal sumarAreaConstComunal() {
        try {
            if (Utils.isEmpty(bloques)) {
                return BigDecimal.ZERO;
            }
            BigDecimal areaConst = BigDecimal.ZERO;
            for (CatPredioEdificacion b : bloques) {
                if (b.getNoEdificacion() <= Short.valueOf("0")) {
                    if (b.getAreaBloque() == null) {
                        b.setAreaBloque(BigDecimal.ZERO);
                    }
                    if (b.getEstado().equalsIgnoreCase(com.origami.sgm.entities.models.EstadosPredio.ACTIVO)) {
                        areaConst = areaConst.add(b.getAreaBloque());
                    }
                }
            }
            return areaConst;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
        return BigDecimal.ZERO;
    }

    /**
     * @param fiscalizadorPredio
     */
    public void setFiscalizadorPredio(CatEnte fiscalizadorPredio) {
        this.fiscalizadorPredio = fiscalizadorPredio;
    }

    public Boolean getEsPersona() {
        return esPersona;
    }

    /**
     * @param esPersona
     */
    public void setEsPersona(Boolean esPersona) {
        this.esPersona = esPersona;
    }

    public String getPredioId() {
        return predioId;
    }

    /**
     * @param predioId
     */
    public void setPredioId(String predioId) {
        this.predioId = predioId;
    }

    /**
     * @return
     */
    public CatPredio getPredioRaiz() {
        if (predio == null) {
            return null;
        }
        if (predio.getPredioRaiz() != null) {
            return (CatPredio) EntityBeanCopy.clone(em.find(CatPredio.class, predio.getPredioRaiz().longValue()));
        }
        return null;
    }

    /**
     * @return
     */
    public Boolean getPh() {
        return ph;
    }

    /**
     * @param ph
     */
    public void setPh(Boolean ph) {
        this.ph = ph;
    }


    /**
     * @return
     */
    public String getObservacionEliminar() {
        return observacionEliminar;
    }

    /**
     * @param observacionEliminar
     */
    public void setObservacionEliminar(String observacionEliminar) {
        this.observacionEliminar = observacionEliminar;
    }

    /**
     * @return
     */
    public Object getObjectoEliminar() {
        return objectoEliminar;
    }

    /**
     * @param objectoEliminar
     */
    public void setObjectoEliminar(Object objectoEliminar) {
        this.objectoEliminar = objectoEliminar;
    }

    /**
     *
     */
    public void eliminarObs() {

        if (observacionEliminar == null) {
            JsfUtil.addWarningMessage("Advertencia", "Debe ingresar la observación");
            return;
        }
        switch (this.tipoEliminar) {
            case 1: // propeitarios
                CatPredioPropietario pp = (CatPredioPropietario) getObjectoEliminar();
                pp.setObservaciones(observacionEliminar);
                this.eliminarPropietario(pp);
                JsfUtil.update("frmEscrituras:dtPropietarios");
                break;
            case 2:// cultivo
                CatPredioCultivo cp = (CatPredioCultivo) getObjectoEliminar();
                cp.setObservaciones(observacionEliminar);
                this.eliminarCultivo(cp);
                JsfUtil.update("frmCaracSolar:dtCultivos");
                break;
            case 3:// clasificación suelo rural
                CatPredioClasificRural ccp = (CatPredioClasificRural) getObjectoEliminar();
                ccp.setObservaciones(observacionEliminar);
                this.eliminarClasificRural(ccp);
                JsfUtil.update("frmCaracSolar:dtSueloRural");
                break;
            case 4:// bloque
                CatPredioEdificacion cb = (CatPredioEdificacion) getObjectoEliminar();
                cb.setObservaciones(observacionEliminar);
                this.eliminarBloque(cb);
                JsfUtil.update("frmEdificaciones:dtBloques");
                JsfUtil.update("frmViviendaCensal:btnS10");
                JsfUtil.update("frmViviendaCensal:field1");
                JsfUtil.update("frmViviendaCensal:fieldJH");
                JsfUtil.update("frmViviendaCensal:fieldNV");
                JsfUtil.update("frmViviendaCensal:pngObsVn");
                break;
            case 5:// obraInterna
                CatPredioObraInterna coi = (CatPredioObraInterna) getObjectoEliminar();
                coi.setObservaciones(observacionEliminar);
                eliminarObraCompl(coi);
                JsfUtil.update("frmEdificaciones:dtObrasInternas");
                break;
            default:
                break;
        }
        JsfUtil.executeJS("PF('dlgConfirmarEliminacion').hide()");
    }

    /**
     * @param obraInterna
     */
    public void obraInterna(CatPredioObraInterna obraInterna) {
        if (!seccion1()) {
            return;
        }
        if (!seccion2()) {
            return;
        }
        if (!seccion3()) {
            return;
        }
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (obraInterna != null && obraInterna.getId() != null) {
            p.add(obraInterna.getId().toString());
            params.put("idCatPredioObraInterna", p);
        } else {
            if (geoObraInterna == null) {
                JsfUtil.addInformationMessage("Obra", "Debe selecciona un obra");
                return;
            }
            ss.addParametro(keyGeoObra, geoObraInterna);
        }

        p = new ArrayList<>();
        p.add(Boolean.toString((obraInterna == null)));
        params.put("nuevo", p);

        p = new ArrayList<>();
        p.add(ver.toString());
        params.put("ver", p);
        ver = false;
        Utils.openDialog("/resources/dialog/obraInterna", params, "250", "45");
    }

    /**
     * @param event
     */
    public void procesarObraInterna(SelectEvent event) {
        CatPredioObraInterna obraInterna = (CatPredioObraInterna) event.getObject();
        if (Utils.isEmpty(obrasInternas)) {
            obrasInternas = new ArrayList<>();
        }
        if (obraInterna != null) {
            if (!obrasInternas.contains(obraInterna)) {
                obrasInternas.add(obraInterna);
            } else {
                obrasInternas.set(obrasInternas.indexOf(obraInterna), obraInterna);
            }
            if (this.predio.getAvaluoObraComplement() == null) {
                this.predio.setAvaluoObraComplement(BigDecimal.ZERO);
            }
            predio.setAreaObras(this.sumarObras());
            predio.setAvaluoObraComplement(this.sumarAvaluoObras());
            this.predio.setCatPredioObraInternaCollection(obrasInternas);
            avaluoMunicipal(true);
            if (this.saveHistoric(predio, "ACTUALIZACION CARACTERIZACION Y ELEMENTOS CONSTRUCTIVOS DE LA EDIFICACION", null, null, null, null)) {
                com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Obras Internas actualizadas satisfactoriamente");
            } else {
                com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Ocurrio un error al guardar Obras Internas");
            }
        }
    }

    /**
     * @param obra
     */
    public void eliminarObraCompl(CatPredioObraInterna obra) {
        obra.setEstado("I");
        obra.setModificado(sess.getNameUser());
        obra = catas.guardarObraInterna(obra, null);
        obrasInternas.remove(obra);
        if (this.predio.getAvaluoObraComplement() == null) {
            this.predio.setAvaluoObraComplement(BigDecimal.ZERO);
        }
        predio.setAreaObras(this.sumarObras());
        predio.setAvaluoObraComplement(this.sumarAvaluoObras());
        avaluoMunicipal(true);

        predio.setCatPredioObraInternaCollection(obrasInternas);
        if (this.saveHistoric(predio, "Bloque", null, null, null, null)) {
            JsfUtil.addInformationMessage("Edificacion", "Edificacion eliminada.");
        }
        JsfUtil.addInformationMessage("Nota!", "Obra Interna o Complementaria eliminada.");
    }

    /**
     * @param tipoEliminar
     */
    public void observacionesEliminar(Integer tipoEliminar) {
        this.tipoEliminar = tipoEliminar;
        if (this.tipoEliminar == 1) {
            if (this.propietarios.size() == 1) {
                com.origami.common.util.JsfUtil.addErrorMessage("Propietario", "No se pueden eliminar todos los propietarios.");
                return;
            }
        }
        this.observacionEliminar = null;
        JsfUtil.executeJS("PF('dlgConfirmarEliminacion').show()");
        JsfUtil.update("frmConfirmarEliminacion");
    }

    /**
     *
     */
    public void calcularFondoRelativo() {
        if ((this.predio.getTipoPredio().equalsIgnoreCase("U") || this.predio.getTipoPredio().contains("U")) && !this.predio.getPropiedadHorizontal()) {
            if (caracteristicas == null) {
                return;
            }
            if (caracteristicas.getFrente1() == null) {
                JsfUtil.addInformationMessage("Debe ingresar el frente.", "");
                return;
            }
            if (predio.getAreaSolar() == null) {
                return;
            }
            try {
                caracteristicas.setFondo1(predio.getAreaSolar().divide(caracteristicas.getFrente1(), RoundingMode.HALF_UP));
            } catch (Exception e) {
                System.out.println("Calcular fondo Relativo " + e.getMessage());
            }
        }
    }

    private Boolean esPosesion() {
        return predio.getFormaAdquisicion() != null && (predio.getFormaAdquisicion().getCodename().equals("posesion") || predio.getFormaAdquisicion().getCodename().equals("mostrenco"));
    }

    /**
     *
     */
    public void completarEdicion() {
        try {
            String tipo = null;
            if (this.ss.getParametros() != null) {
                if (!seccion1() || !seccion2() || !seccion3()) {
                    return;
                }
                if (estaEdificado()) {
                    if (!seccion5()) {
                        return;
                    }
                }
                Boolean tramiteVentanilla = Boolean.FALSE;
                if (ss.tieneParametro("esVentanilla")) {
                    tramiteVentanilla = (Boolean) ss.getParametro("esVentanilla");
                }
                System.out.println("tramiteVentanilla " + tramiteVentanilla + " ss.getParametros().get(\"formEdicion\")" + ss.getParametros().get("formEdicion") + " tipo " + tipo);
                if (ss.getParametros().get("idTramite") != null) {
                    TipoProceso proceso = TipoProceso.DIVIDIR_PREDIO;
                    if (ss.getParametros().get("proceso") != null) {
                        proceso = (TipoProceso) ss.getParametros().get("proceso");
                    }
                    // Validamos si hay excedente o diferencia solo para ACTIALIZAR_AREAS_LINDEROS
                    if (proceso.equals(TipoProceso.ACTIALIZAR_AREAS_LINDEROS)) {
                        // Validación de Ingreso de Documento en proceso de actualización de areas y linderos
                        if (Boolean.TRUE.equals(this.predio.getTienePlanimetria())) {
                            if (this.getDocumento() == null) {
                                GeDocumentos docPlan = verificarPlanimetria();
                                if (docPlan == null) {
                                    JsfUtil.addErrorMessage("", "Debe subir el plano de la planimetria.");
                                    return;
                                } else {
                                    this.setDocumento(docPlan);
                                }
                            }
                            if (this.getDocumento().getId() == null) {
                                GeDocumentos docPlan = verificarPlanimetria();
                                if (docPlan == null) {
                                    JsfUtil.addErrorMessage("", "Debe subir el plano de la planimetria.");
                                    return;
                                } else {
                                    this.setDocumento(docPlan);
                                }
                            }
                        }
                        if (!esPosesion()) {
                            int compareTo = getPorcentajeExcedenteDiferencia().compareTo(BigDecimal.TEN);
                            // Verificamos si hay excedente
                            String comentario = "";
                            if (compareTo >= 0) {
                                JsfUtil.addInformationMessage("Advertencia", "Existe excedente entre el area de escritura y la suma de area de plano mas area de desmenbraciones");
                                comentario = "Predio debe regularizar el excedente";
                                tipo = "excedente";
                                this.registrarRestriccion(comentario);
                            }
                            compareTo = getPorcentajeExcedenteDiferencia().compareTo(BigDecimal.valueOf(-0.10));
                            // Verificamos si hay diferencia
                            if (compareTo <= 0) {
                                JsfUtil.addInformationMessage("Advertencia", "Existe diferencia entre el area de escritura y la suma de area de plano mas area de desmenbraciones");
                                comentario = "Predio debe regularizar la diferencia";
                                tipo = "diferencia";
                                this.registrarRestriccion(comentario);
                            }
                        }
                    }
                    if (Boolean.FALSE.equals(tramiteVentanilla)) {
                        divisionServices.actualizarDetalleTramite(Long.valueOf(ss.getParametros().get("idTramite").toString()), predio, true, BigInteger.ONE, proceso, false);
                        Long idTramite = Long.valueOf(ss.getParametros().get("idTramite").toString());
                        Long idPredio = Long.valueOf(ss.getParametros().get("idPredio").toString());
                        saveObservation(idTramite, idPredio, taskKey, observaciones, sess.getNameUser());
                    } else {
                        ss.agregarParametro("observacionesTarea", observaciones);
                        TareasActivas a = (TareasActivas) ss.getParametros().get("tareaSeleccionada");
                        a.setObservacion(observaciones);
                        bpmnService.guardarObservacion(a);
                        a.getSolicitudServicio().setComentario("EDICIÓN REALIZADA");
                        a.getSolicitudServicio().setUsuarioModifica(sess.getName_user());
                        a.getSolicitudServicio().setFechaModifica(new Date());
                        appServices.guardarEntity(a.getSolicitudServicio(), SisVars.wsInterna);
                    }
                    this.setPredioAnt(this.jsTarea);
                    this.guardarDatosPredio("TAREA No.: " + taskKey, informante);
//                    dataBaseIb.crearBloqueGis(bloqueGisFinal);
                    JsfUtil.addInformationMessage("Info", "Tarea completada con exito.");
                    // Mostramos el reporte
                    if (tipo != null) {
                        this.generarReporteDiferenciaExcedente(tipo);
                    }
                    JsfUtil.update("tdatos");
                    JsfUtil.redirect(ss.getParametros().get("formEdicion").toString());

                }
                ss.getParametros().remove("areaGrafica");

            }
        } catch (Exception e) {
            System.out.println("Error al completar tarea " + e.getMessage());
            e.printStackTrace();
        }
    }

    private GeDocumentos verificarPlanimetria() {
        GeDocumentos docPlan = null;
        Iterator<GeDocumentos> iter = this.getDocumentos().iterator();
        try {
            while (iter.hasNext()) {
                GeDocumentos next = iter.next();
                if ("Planimetria".equalsIgnoreCase(next.getIdentDocum())) {
                    docPlan = next;
                    break;
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, usr, e);
        }
        return docPlan;
    }

    /**
     * Registro de restriccion de predio
     *
     * @param comentario Comentario para la restriccion.
     */
    private void registrarRestriccion(String comentario) {
        // Asignamos la clave compuesta
        com.origami.catastro.extras.entities.ibarra.RestricionPredio rest = this.dataBaseIb.findRestricciones(predio.getClaveCat(), 5);
        if (rest != null) {
            // Asginamos el comentario
            rest.setComentario(comentario);
            // Asignamos la fecha de inicio
            rest.setFechaInicio(new Date());
            // Asignamos el tramite con el que creo la actualizacion de areas y linderos
            rest.setNumeroTramite(ss.getParametros().get("tramiteQuipux") == null ? null : (String) ss.getParametros().get("tramiteQuipux"));
            // Asignamos el id del predio
            rest.setPredio(BigInteger.valueOf(predio.getId()));
            this.dataBaseIb.getManager().persist(rest);
        } else {
            //Creamos una nueva instancia de una RestricionPredio
            rest = new RestricionPredio(predio.getClaveCat(), 5);
            // Asginamos el comentario
            rest.setComentario(comentario);
            // Asignamos la fecha de inicio
            rest.setFechaInicio(new Date());
            // Asignamos el tramite con el que creo la actualizacion de areas y linderos
            rest.setNumeroTramite(ss.getParametros().get("tramiteQuipux") == null ? null : (String) ss.getParametros().get("tramiteQuipux"));
            // Asignamos el id del predio
            rest.setPredio(BigInteger.valueOf(predio.getId()));
            rest.setEstado("A");
            rest.setUsuarioIngreso(this.sess.getNameUser());
            // Asignamos la restriccion
            rest.setRestricciones(new com.origami.catastro.extras.entities.ibarra.Restricciones(5));
            // Guardamos la nueva restriccion para este predio
            this.dataBaseIb.saveUpdateRestriccionPredio(rest);
        }
    }

    /**
     * @param tipo
     */
    public void generarReporteDiferenciaExcedente(String tipo) {
        // AGREGAMOS LOS PARAMETROS QUE NESECITA EL REPORTE
        ss.agregarParametro("NUM_TRAMITE", ss.getParametros().get("tramiteQuipux").toString());
        ss.agregarParametro("TIPO", tipo);
        // Indicamos al reporte que no nesecitamos conexion a la base de datos
        ss.setTieneDatasource(false);
        // Nombre del reporte
        ss.setNombreReporte("diferenciaExcedente");
        //Indicamos la ruta donde esta el reporte
        ss.setNombreSubCarpeta("catastro/informesProcesos");
        // pasamos los datos para el reporte
        ss.setDataSource(Arrays.asList(this.predio));
        // Ejecutamos el reporte
        JsfUtil.redirect(com.origami.app.config.SisVars.urlbase + "Documento");
    }

    /**
     * @param estado
     */
    public void cambiarEstadoPredioTarea(Integer estado) {
        if (this.ss.getParametros() != null) {

            sess.setTaskID(ss.getParametro("taskId").toString());
            if (ss.getParametro("idTramite") != null) {
                TipoProceso proceso = TipoProceso.DIVIDIR_PREDIO;
                if (ss.getParametros().get("proceso") != null) {
                    proceso = (TipoProceso) ss.getParametro("proceso");

                }
                BigDecimal areaTemp = BigDecimal.ZERO;
                if (ss.tieneParametro("areaGrafica")) {
                    areaTemp = new BigDecimal(ss.getParametro("areaGrafica").toString());
                    if (this.esPredioRural()) {
                        this.caracteristicas.setAreaGraficaLote(areaTemp.setScale(6, RoundingMode.HALF_UP).divide(BigDecimal.valueOf(10000.00)));
                        this.predio.setAreaSolar(areaTemp.divide(BigDecimal.valueOf(10000.00)).setScale(6, RoundingMode.HALF_UP));
                    } else {
                        this.predio.setAreaSolar(areaTemp.setScale(2, RoundingMode.HALF_UP));
                        this.caracteristicas.setAreaGraficaLote(areaTemp.setScale(2, RoundingMode.HALF_UP));
                    }
                    this.em.persist(this.predio);
                    this.em.persist(this.caracteristicas);
                } else {
                    this.em.update(this.predio);
                }

                Long idTramite = Long.valueOf(ss.getParametro("idTramite").toString());
                Long idPredio = Long.valueOf(ss.getParametro("idPredio").toString());
                String taskKey = ss.getParametro("taskName").toString();
                Boolean tramiteVentanilla = Boolean.FALSE;
                if (ss.tieneParametro("esVentanilla")) {
                    tramiteVentanilla = (Boolean) ss.getParametro("esVentanilla");
                }
                if (Boolean.TRUE.equals(tramiteVentanilla)) {
                    TareasActivas a = (TareasActivas) ss.getParametros().get("tareaSeleccionada");
                    a.setObservacion(observaciones);
                    bpmnService.guardarObservacion(a);

                    if (estado == 1) {
                        a.getSolicitudServicio().setCaracteristica("EDICIÓN APROBADA");
                        a.getSolicitudServicio().setComentario("EDICIÓN REALIZADA");
                    } else {
                        a.getSolicitudServicio().setCaracteristica("EDICIÓN RECHAZADA");
                        a.getSolicitudServicio().setComentario("PENDIENTE DE EDICIÓN");
                    }

                    a.getSolicitudServicio().setUsuarioModifica(sess.getName_user());
                    a.getSolicitudServicio().setFechaModifica(new Date());

                    appServices.guardarEntity(a.getSolicitudServicio(), SisVars.wsInterna);

                } else {
                    saveObservation(idTramite, idPredio, taskKey, observaciones, sess.getNameUser());
                    divisionServices.actualizarDetalleTramite(idTramite, predio, true, BigInteger.valueOf(estado), proceso, true);
                }
            }
            JsfUtil.addInformationMessage("Info", "Tarea " + (estado == 1 ? "aprobada " : "rechazada ") + "con éxito.");
            if (ss.getParametros().get("formRevision") != null) {
                JsfUtil.redirectFaces(ss.getParametros().get("formRevision").toString());
            } else {
                JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/predios.xhtml");
            }
            ss.getParametros().remove("areaGrafica");
        }
    }

    /**
     * @param event
     */
    public void buscarCiudadano(ActionEvent event) {
        try {
            CiuCiudadano ciudadanoEnte = null;
            switch (event.getComponent().getId()) {
                case "btnFiscalizadorResponsable":
                    if (predio.getCiuFiscalizador() == null) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "debe Ingresar el numero de identificacion");
                        return;
                    }
                    ciudadanoEnte = (CiuCiudadano) em.getNativeQueryPropietarios(Querys.getCiudadano(predio.getCiuFiscalizador()));
                    if (ciudadanoEnte == null) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro ciudadano");
                        return;
                    }
                    this.predio.setCiuFiscalizador(ciudadanoEnte.getCiuCedRuc());
                    this.predio.setCiuNombresFiscalizador(ciudadanoEnte.nombresCompletos());
                    JsfUtil.update(":frmResponsables:actFisc");
                    break;
                case "btnActualizadorResponsable":
                    if (predio.getCiuActualizador() == null) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "debe Ingresar el numero de identificacion");
                        return;
                    }
                    ciudadanoEnte = (CiuCiudadano) em.getNativeQueryPropietarios(Querys.getCiudadano(predio.getCiuActualizador()));
                    if (ciudadanoEnte == null) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro ciudadano");
                        return;
                    }
                    this.predio.setCiuActualizador(ciudadanoEnte.getCiuCedRuc());
                    this.predio.setCiuNombresActualizador(ciudadanoEnte.nombresCompletos());
                    JsfUtil.update(":frmResponsables:actPredial");
                    break;
                case "btnEnteHorizontal":
                    if (predio.getCiuHorizontal() == null) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "debe Ingresar el numero de identificacion");
                        return;
                    }
                    ciudadanoEnte = (CiuCiudadano) em.getNativeQueryPropietarios(Querys.getCiudadano(predio.getCiuHorizontal()));
                    if (ciudadanoEnte == null) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro ciudadano");
                        return;
                    }
                    this.predio.setCiuHorizontal(ciudadanoEnte.getCiuCedRuc());
                    this.predio.setCiuNombresHorizontal(ciudadanoEnte.nombresCompletos());
                    JsfUtil.update("frmViviendaCensal:pngJefeHogar");
                    break;
                case "pngObsVn":
                    if (predio.getCiuInformante() == null) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "debe Ingresar el numero de identificacion");
                        return;
                    }
                    ciudadanoEnte = (CiuCiudadano) em.getNativeQueryPropietarios(Querys.getCiudadano(predio.getCiuInformante()));
                    if (ciudadanoEnte == null) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "No se encontro ciudadano");
                        return;
                    }
                    predio.setCiuInformante(ciudadanoEnte.getCiuCedRuc());
                    predio.setCiuNombresInformante(ciudadanoEnte.nombresCompletos());
                    JsfUtil.update("frmViviendaCensal:pngObsVn");
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void aprobar() {
        this.cambiarEstadoPredioTarea(1);
    }

    /**
     *
     */
    public void rechazar() {
        this.cambiarEstadoPredioTarea(2);
    }

    /**
     * @return
     */
    public Boolean getEsTareaAp() {
        return esTareaAp;
    }

    /**
     * @param esTareaAp
     */
    public void setEsTareaAp(Boolean esTareaAp) {
        this.esTareaAp = esTareaAp;
    }

    /**
     * @return
     */
    public String getClaveCat() {
        return claveCat;
    }

    /**
     * @param claveCat
     */
    public void setClaveCat(String claveCat) {
        this.claveCat = claveCat;
    }

    /**
     * @return
     */
    public String getUpdateTableDocumento() {
        return updateTableDocumento;
    }

    /**
     * @param updateTableDocumento
     */
    public void setUpdateTableDocumento(String updateTableDocumento) {
        this.updateTableDocumento = updateTableDocumento;
    }

    /**
     * @return
     */
    public Short getCodProvincia() {
        return codProvincia;
    }

    /**
     * @param codProvincia
     */
    public void setCodProvincia(Short codProvincia) {
        this.codProvincia = codProvincia;
    }

    /**
     * @return
     */
    public List<String> getObservacionRestricciones() {
        return observacionRestricciones;
    }

    /**
     * @param observacionRestricciones
     */
    public void setObservacionRestricciones(List<String> observacionRestricciones) {
        this.observacionRestricciones = observacionRestricciones;
    }

    /**
     * @return
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * @param observaciones
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    /**
     * @return
     */
    public int getTipoTarea() {
        return tipoTarea;
    }

    /**
     * @param tipoTarea
     */
    public void setTipoTarea(int tipoTarea) {
        this.tipoTarea = tipoTarea;
    }

    /**
     *
     */
    public void guardarObservaciones() {
        try {
            if (this.ss.getParametros() != null) {
                this.ss.getParametros().remove("tipoTramite");
            }
            switch (this.tipoTarea) {
                case 1: {
                    rechazar();
                    break;
                }
                case 2: {
                    aprobar();
                    break;
                }
                case 3: {
                    completarEdicion();
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveObservation(Long idTramite, Long idPredio, String taskName, String obs, String user) {
        procesoServices.guardarObservaciones(idTramite, user, obs, taskName, idPredio);
    }

    /**
     * @param tipoTarea
     */
    public void showDialogObservaciones(int tipoTarea) {
        this.tipoTarea = tipoTarea;
        JsfUtil.executeJS("PF('obs').show();");
    }

    /**
     * @return
     */
    public String getUpdateLinderos() {
        return "frmLinderos";
    }

    /**
     * @return
     */
    public Boolean getEditarClave() {
        Long verificador = 174l;
        if (Utils.isEmpty(sess.getRoles())) {
            return false;
        }
        if (editarClave) {
            if (sess.getRoles().contains(verificador)) {
                editarClave = false;
            }
        }
        return editarClave;
    }

    /**
     * @param editarClave
     */
    public void setEditarClave(Boolean editarClave) {
        this.editarClave = editarClave;
    }

    /**
     * @return
     */
    public BigDecimal getAreaDeclaradaConst() {
        if (predio.getAreaAumentoCons() == null && predio.getAreaDeclaradaConst() == null) {
            return BigDecimal.ZERO;
        }
        if (predio.getAreaAumentoCons() == null) {
            predio.setAreaAumentoCons(BigDecimal.ZERO);
        }
        if (predio.getAreaDeclaradaConst() == null) {
            predio.setAreaDeclaradaConst(BigDecimal.ZERO);
        }
        return predio.getAreaDeclaradaConst().subtract(predio.getAreaAumentoCons());
    }

    /**
     * @return
     */
    public Boolean getEsTarea() {
        return esTarea;
    }

    /**
     * @param esTarea
     */
    public void setEsTarea(Boolean esTarea) {
        this.esTarea = esTarea;
    }

    /**
     * @return
     */
    public String getTipoDocumentoAdj() {
        return tipoDocumentoAdj;
    }

    /**
     * @param tipoDocumentoAdj
     */
    public void setTipoDocumentoAdj(String tipoDocumentoAdj) {
        this.tipoDocumentoAdj = tipoDocumentoAdj;
    }

    /**
     * @return
     */
    public List<CatPredioObraInterna> getObrasInternas() {
        return obrasInternas;
    }

    /**
     * @param obrasInternas
     */
    public void setObrasInternas(List<CatPredioObraInterna> obrasInternas) {
        this.obrasInternas = obrasInternas;
    }

    /**
     * @return
     */
    public List<CatPredioClasificRural> getClasificaciones() {
        return clasificaciones;
    }

    /**
     * @param clasificaciones
     */
    public void setClasificaciones(List<CatPredioClasificRural> clasificaciones) {
        this.clasificaciones = clasificaciones;
    }

    /**
     * @return
     */
    public List<CatPredioCultivo> getCultivos() {
        return cultivos;
    }

    /**
     * @param cultivos
     */
    public void setCultivos(List<CatPredioCultivo> cultivos) {
        this.cultivos = cultivos;
    }

    /**
     * @return
     */
    public LazyModel<GeDocumentos> getDocumentos() {
        return documentos;
    }

    /**
     * @param documentos
     */
    public void setDocumentos(LazyModel<GeDocumentos> documentos) {
        this.documentos = documentos;
    }

    /**
     * @return
     */
    public CatProvincia getProvincia() {
        return provincia;
    }

    /**
     * @param provincia
     */
    public void setProvincia(CatProvincia provincia) {
        this.provincia = provincia;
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

    public FinanPrestamoPredio getPrestamoPredio() {
        return prestamoPredio;
    }

    public void setPrestamoPredio(FinanPrestamoPredio prestamoPredio) {
        this.prestamoPredio = prestamoPredio;
    }

    private boolean verificarPorcentajePosession() {
        if (Utils.isNotEmpty(this.propietarios)) {
            for (CatPredioPropietario pp : this.propietarios) {
                if (pp.getTipo().getOrden() == 1) {
                    return pp.getPorcentajePosecion().doubleValue() == 0;
                }
            }
        }
        return false;
    }

    /**
     * @return
     */
    public BigDecimal getPorcentajePosession() {
        BigDecimal suma = BigDecimal.ZERO;
        if (Utils.isNotEmpty(this.propietarios)) {
            for (CatPredioPropietario pp : this.propietarios) {
                if (pp.getEstado().equalsIgnoreCase(com.origami.sgm.entities.models.EstadosPredio.ACTIVO)) {
                    suma = suma.add(pp.getPorcentajePosecion());
                }
            }
        }
        return suma;
    }

    public PredioAllService getPredioGraficoServ() {
        return predioGraficoServ;
    }

    public void setPredioGraficoServ(PredioAllService predioGraficoServ) {
        this.predioGraficoServ = predioGraficoServ;
    }

    public Boolean getEdita_localizacion() {
        return edita_localizacion;
    }

    public void setEdita_localizacion(Boolean edita_localizacion) {
        this.edita_localizacion = edita_localizacion;
    }

    public CtObrasInternasModel getGeoObraInterna() {
        return geoObraInterna;
    }

    public void setGeoObraInterna(CtObrasInternasModel geoObraInterna) {
        this.geoObraInterna = geoObraInterna;
    }

}
