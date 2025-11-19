/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.common.lazy.LazyModel;
import com.origami.common.util.JsfUtil;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.FichaMercado;
import com.origami.sgm.entities.Mercado;
import com.origami.sgm.entities.TarifasArriendo;
import com.origami.sgm.services.ejbs.arriendo.CatPredioService;
import com.origami.sgm.services.ejbs.arriendo.FichaMercadoService;
import com.origami.sgm.services.ejbs.arriendo.MercadoService;
import com.origami.sgm.services.ejbs.arriendo.TarifaArriendoService;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.ejbs.censocat.UploadDocumento;
import com.origami.common.util.FilesUtil;
import com.origami.common.util.Utils;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatPredioPropietario;
import com.origami.sgm.entities.FotoPredio;
import com.origami.sgm.entities.GeDocumentos;
import com.origami.sgm.entities.models.TipoTarifaArriendo;
import com.origami.sgm.services.ejbs.censocat.UploadFotoBean;
import com.origami.entitymanager.Entitymanager;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Named;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import org.primefaces.event.FileUploadEvent;

/**
 *
 * @author ORIGAMI
 */
@Named
@ViewScoped
public class FichaMercadoMB implements Serializable {

    private static final Logger LOG = Logger.getLogger(FichaMercadoMB.class.getName());

    @Inject
    private FichaMercadoService fichaMercadoService;
    @Inject
    private MercadoService mercadoService;
    @Inject
    private UserSession ss;
    @Inject
    private TarifaArriendoService tarifasArriendoService;
    @Inject
    private CatPredioService predioService;
    @Inject
    protected UploadDocumento documentoBean;
    @Inject
    protected OmegaUploader fserv;
    @Inject
    protected UploadFotoBean fotoBean;
    @jakarta.inject.Inject
    private Entitymanager em;

    @Inject
    private ServiceDataBaseIb serviceDataBaseIb;

    private GeDocumentos documento;
    private FichaMercado fichaMercado;
    private List<Mercado> mercados;
    private Mercado mercado;
    private LazyModel<CatPredio> localesLazy;
    private CatPredio predio;
    private LazyModel<FichaMercado> fichasRegistradas;
    private LazyModel<CiuCiudadano> ciudadanos;
    private String propietariosPuesto = "";
    // 1 ocupante
    // 2 conyuge
    // 3 arrendador
    private int tipoPersona;
    private CiuCiudadano ocupante;
    private CiuCiudadano conyugue;
    private CiuCiudadano arrendador;
    private String identificacionConyuge;
    private String identificacionOtro;
    private String identificacionOcupante;
    // 1 propietario
    // 2 arrendado
    // 3 otro
    private int opcionOcupacion = 1;
    // 1 meses
    // 2 anios
    private int tiempOcupacion = 1;
    private Date fechaInicio;
    private Date fechaFin;
    private Date fechaUltimoPago;
    private TarifasArriendo tarifaArriendo;
    private List<TarifasArriendo> tarifasArriendo;
    private List<String> infraEstructuraSeleccionada;
    private List<String> documentosPresentados;
    private String encuestador;
    private BigInteger meses;
    private BigInteger anios;
    private LazyModel<GeDocumentos> documentos;
    private Boolean ocupantePropietario = Boolean.FALSE;
    private String codigoTipoProducto = "";
    private List<TipoTarifaArriendo> listaTarifa;
    private List<FotoPredio> fotosPredios;
    private LazyModel<GeDocumentos> fotos;

    @PostConstruct
    protected void load() {
        if (!JsfUtil.isAjaxRequest()) {
            fechaUltimoPago = new Date();
            fechaFin = new Date();
            fechaInicio = new Date();
            meses = BigInteger.ZERO;
            anios = BigInteger.ZERO;
            identificacionOcupante = "";
            encuestador = ss.getNombrePersonaLogeada();
            tarifasArriendo = new ArrayList<>();
            identificacionConyuge = "";
            ocupante = new CiuCiudadano();
            conyugue = new CiuCiudadano();
            arrendador = new CiuCiudadano();
            tipoPersona = 1;
            fichaMercado = new FichaMercado();
            fichaMercado.setEstadoLocal("Abierto");
            mercado = new Mercado();
            predio = new CatPredio();
            fichaMercado.setMercado(mercado);
            fichaMercado.setFechaRegistro(new Date());
            fichaMercado.setPredio(predio);
            fichaMercado.setPatenteMunicipal(Boolean.FALSE);
            fichaMercado.setGuardiaPrivada(Boolean.FALSE);
            infraEstructuraSeleccionada = new ArrayList<>();
            documentosPresentados = new ArrayList<>();
            documento = new GeDocumentos();
            cargarMercados();
            cargarTarifasArriendo();
            listaTarifa = new ArrayList<>();
//        fichaRegistradas();
            cargarListaTarifas();
            fotosPredios = new ArrayList<>();
        }
    }

    public void pasarFrente() {
        fichaMercado.setFrente2(fichaMercado.getFrente1());
    }

    public void pasarFondo() {
        fichaMercado.setFondo2(fichaMercado.getFondo1());
    }

    public void cargarListaTarifas() {
        listaTarifa = fichaMercadoService.traerTarifasAnteriores();
    }

    public void handleFileDocumentBySaveFOTO(FileUploadEvent event) {
        try {
            if (predio == null) {
                return;
            }
            Long fileId = fserv.uploadFile(FilesUtil.copyFileServer1(event), event.getFile().getFileName(), event.getFile().getContentType());
            if (fileId != null) {
                fotoBean.setNombre(event.getFile().getFileName());
                fotoBean.setPredioId(predio.getId());
                fotoBean.setIdPredio(predio.getId());
                fotoBean.setContentType(event.getFile().getContentType());
                fotoBean.setFileId(fileId);
                fotoBean.saveFoto();
                System.out.println("Foto Guardada... " + "Foto: " + event.getFile().getFileName() + " oid " + fileId);
                cargarFotos();
                JsfUtil.addInformationMessage("Nota1", "Foto guardada satisfactoriamente");
            } else {
                JsfUtil.addErrorMessage("Archivo", "Ocurrio un error al cargar archivo: " + event.getFile().getFileName());
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarFotos() {
        if (predio.getId() == null) {
            return;
        }
        fotosPredios = em.findAll(Querys.getFotosPredioMercado, new String[]{"codPredio"}, new Object[]{predio.getId()});
        try {
            if (fotos == null) {
                fotosPredios = new ArrayList<>();
            }
            List<FotoPredio> ftsb = em.findAll(Querys.getFotosPredioMercado, new String[]{"codPredio"}, new Object[]{predio.getId()});
            if (ftsb != null) {
                fotosPredios.addAll(ftsb);
                System.out.println("CARGA TODO");
            }
        } catch (Exception r) {
            LOG.log(Level.SEVERE, "", r);
        }
    }

    public void handleFileDocumentBySave(FileUploadEvent event) {
        try {
            if (fichaMercado.getPredio() == null) {
                return;
            }
            if (fichaMercado.getPredio().getId() == null) {
                JsfUtil.addInformationMessage("", "DEBE SELECCIONAR EL PREDIO ANTES DE SUBIR DOCUMENTOS");
            } else {
                Long documentoId = fserv.uploadFile(FilesUtil.copyFileServer1(event), event.getFile().getFileName(), event.getFile().getContentType());
                if (documentoId != null) {
                    documentoBean.setFechaCreacion(new Date());
                    documentoBean.setNombre(event.getFile().getFileName());
                    documentoBean.setRaiz(fichaMercado.getPredio().getId());
                    documentoBean.setContentType(event.getFile().getContentType());
                    documentoBean.setDocumentoId(documentoId);
                    documentoBean.setIdentificacion("ARRIENDO-DOCUMENTO");
                    if (this.documento != null) {
                        System.out.println("documento.getIdentDocum()_ " + documento.getIdentDocum());
                        documentoBean.setIdentDocum(documento.getIdentDocum());
                    }
                    this.setDocumento(documentoBean.saveDocumento());
                    cargarDatos();
                    JsfUtil.addInformationMessage(event.getFile().getFileName(), "Archivo cargado Satisfactoriamente");
                } else {
                    JsfUtil.addErrorMessage("Archivo", "Ocurrio un error al cargar archivo: " + event.getFile().getFileName());
                }
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public void cargarDatos() {
        documentos = new LazyModel<>(GeDocumentos.class);
        documentos.addFilter("raiz", BigInteger.valueOf(fichaMercado.getPredio().getId()));
        documentos.addFilter("identificacion", "ARRIENDO-DOCUMENTO");
        documentos.addSorted("fechaCreacion", "ASC");
    }

    public void guardarEditarFichaMercado() {

        if (fichaMercado.getId() != null) {
            fichaMercadoService.edit(fichaMercado);
        } else {
            fichaMercadoService.create(fichaMercado);
        }
    }

    public void validarDatosIngresados() {

    }

    public void cargarTarifasArriendo() {
        tarifasArriendo = tarifasArriendoService.getTarifasList();
    }

    public void cargarCiudadanos() {
        ciudadanos = new LazyModel<>(CiuCiudadano.class);
        ciudadanos.getFilterss().put("ciuEstado", 65);
        System.out.println("ejecuta metodos");
    }

    public void cargarMercados() {
        try {
            mercados = new ArrayList<>();
            mercados = mercadoService.getMercadosActivos();
        } catch (Exception ex) {
            JsfUtil.addWarningMessage("", "Error al cargar mercados");
        }
    }

    public void contribuyenteArrendador() {
        tipoPersona = 3;
    }

    public void buscarOcupante() {
        try {
            System.out.println("identificacionOtro: " + identificacionOcupante);
            if (predio.getId() != null) {
                if (!identificacionOcupante.trim().isEmpty()) {
                    CiuCiudadano ciudadanoSeleccionado = fichaMercadoService.buscarCiudadano(identificacionOcupante);
                    if (ciudadanoSeleccionado == null) {
                        JsfUtil.addWarningMessage("", "DATOS NO ENCONTRADOS");
                        ciudadanoSeleccionado = new CiuCiudadano();
                        ocupante = new CiuCiudadano();
                    } else {
                        ocupante = ciudadanoSeleccionado;
                        fichaMercado.setOcupante(BigInteger.valueOf(ciudadanoSeleccionado.getCiuCodigo()));
                        //validando datos para arrendador
                        if (!predio.getCatPredioPropietarioCollection().isEmpty()) {
                            System.out.println("predio: " + predio.getCatPredioPropietarioCollection());
                            for (CatPredioPropietario item : predio.getCatPredioPropietarioCollection()) {
                                if (ocupante.getCiuCedRuc().trim().equals(item.getCiuCedRuc().trim())) {
                                    ocupantePropietario = Boolean.TRUE;
                                    fichaMercado.setAnioPatente(fichaMercadoService.ultimoAnioPatente(ocupante.getCiuCedRuc()));
                                    break;
                                } else {
                                    ocupantePropietario = Boolean.FALSE;
                                }

                            }
                        }
                    }

                } else {
                    JsfUtil.addInformationMessage("", "Debe digitar la cedula del ocupante");
                }
            } else {
                JsfUtil.addInformationMessage("", "Debe seleccionar un predio");
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

    public void buscarConyuge() {
        try {
            System.out.println("identificacionOtro: " + identificacionConyuge);
            if (!identificacionConyuge.trim().isEmpty()) {
                CiuCiudadano ciudadanoSeleccionado = fichaMercadoService.buscarCiudadano(identificacionConyuge);
                if (ciudadanoSeleccionado == null) {
                    JsfUtil.addWarningMessage("", "DATOS NO ENCONTRADOS");
                    conyugue = new CiuCiudadano();
                } else {
                    conyugue = ciudadanoSeleccionado;
                    fichaMercado.setCedulaConyuge(ciudadanoSeleccionado.getCiuCedRuc());
                    fichaMercado.setNombreCompletoConyuge(ciudadanoSeleccionado.getCiuNombreCompleto());
                }
            } else {
                JsfUtil.addInformationMessage("", "Debe digitar la cedula del conyuge");
            }

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

    public void seleccionarContribuyenete() {
        // 1 ocupante
        // 2 conyuge
        // 3 arrendador
        try {
            CiuCiudadano ciudadanoSeleccionado = fichaMercadoService.buscarCiudadano(identificacionConyuge);
            System.out.println("DATO ENCONTRADO: " + ciudadanoSeleccionado);
            System.out.println("tipoPersona: " + tipoPersona);
            if (tipoPersona == 1) {
                ocupante = ciudadanoSeleccionado;
                fichaMercado.setOcupante(BigInteger.valueOf(ciudadanoSeleccionado.getCiuCodigo()));
                fichaMercado.setTelefono(ciudadanoSeleccionado.getCiuMovil());
                fichaMercado.setCorreo(ciudadanoSeleccionado.getCiuEmail());
            }
            if (tipoPersona == 2) {
                conyugue = ciudadanoSeleccionado;
                fichaMercado.setNombreCompletoConyuge(ciudadanoSeleccionado.getCiuNombreCompleto());
                fichaMercado.setCedulaConyuge(ciudadanoSeleccionado.getCiuCedRuc());
            }
            if (tipoPersona == 3) {
                arrendador = ciudadanoSeleccionado;
                fichaMercado.setArrendador(BigInteger.valueOf(ciudadanoSeleccionado.getCiuCodigo()));
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }

    }

    public void seleccionarContribuyeneteOtro() {
        try {
            System.out.println("identificacionOtro: " + identificacionOtro);
            CiuCiudadano ciudadanoSeleccionado = fichaMercadoService.buscarCiudadano(identificacionOtro);
            if (ciudadanoSeleccionado == null) {
                JsfUtil.addWarningMessage("", "SIN RESULTADOS");
                arrendador = new CiuCiudadano();
            } else {
                arrendador = ciudadanoSeleccionado;
                fichaMercado.setArrendador(BigInteger.valueOf(ciudadanoSeleccionado.getCiuCodigo()));
                fichaMercado.setAnioPatente(fichaMercadoService.ultimoAnioPatente(identificacionOtro));
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }

    }

    public void predioSelccionado(CatPredio predioSeleccionado) {
        predio = predioSeleccionado;
        fichaMercado.setPredio(predio);
        fichaMercado.setMercado(mercado);
        propietariosPuesto = predio.getNombrePropietarios();
        System.out.println("mercado: " + fichaMercado.getMercado().getUbicacion());
        System.out.println("Predio: " + fichaMercado.getPredio().getClaveCat());
    }

    public void fichaRegistradas() {
        fichasRegistradas = new LazyModel<>(FichaMercado.class);
        fichasRegistradas.getFilterss().put("estado", true);
        fichasRegistradas.getFilterss().put("usuarioCreacion", ss.getNameUser());
    }

    public void actualizarPrediosMercado() {
        if (mercado != null) {
            if (mercado.getPredio() != null) {
                localesLazy = new LazyModel<>(CatPredio.class);
                localesLazy.getFilterss().put("estado", 'A');
                localesLazy.getFilterss().put("fichaMercado:equal", null);
            }
        } else {
            System.out.println("NUL");
        }
    }

    public void eliminarFicha(FichaMercado ficha) {
        ficha.setEstado(Boolean.FALSE);
        ficha.setUsuarioModificacion(ss.getNameUser());
        ficha.setFechaModificacion(new Date());
        fichaMercadoService.edit(ficha);
        JsfUtil.addSuccessMessage("", "Se eliminí con éxito");
    }

    public void editarFicha(FichaMercado ficha) {
        String texto1 = "";
        String texto2 = "";
        fichaMercado = ficha;
        ocupante = fichaMercadoService.buscarCiudadanoId(ficha.getOcupante());
        arrendador = fichaMercadoService.buscarCiudadanoId(ficha.getArrendador());
        if (ficha.getOcupPropietario() == Boolean.TRUE) {
            opcionOcupacion = 1;
        }
        if (ficha.getOcupArrendado() == Boolean.TRUE) {
            opcionOcupacion = 2;
        }
        if (ficha.getOcupOtro() == Boolean.TRUE) {
            opcionOcupacion = 3;
        }
        fechaInicio = ficha.getContratoFecIni();
        fechaFin = ficha.getContratoFecFin();
        fechaUltimoPago = ficha.getContratoUltimoPago();
//        tarifaArriendo = ficha.getTipoProducto();
        infraEstructuraSeleccionada = new ArrayList<>();
        documentosPresentados = new ArrayList<>();
        if (Objects.equals(ficha.getMesa(), Boolean.TRUE)) {
            infraEstructuraSeleccionada.add("Mesa");
        }
        if (Objects.equals(ficha.getCobacha(), Boolean.TRUE)) {
            infraEstructuraSeleccionada.add("Cobacha");
        }
        if (Objects.equals(ficha.getLocal(), Boolean.TRUE)) {
            infraEstructuraSeleccionada.add("Local");
        }
        if (Objects.equals(ficha.getMadera(), Boolean.TRUE)) {
            infraEstructuraSeleccionada.add("Madera");
        }
        if (Objects.equals(ficha.getHormigon(), Boolean.TRUE)) {
            infraEstructuraSeleccionada.add("Hormigon");
        }
        if (Objects.equals(ficha.getMetalica(), Boolean.TRUE)) {
            infraEstructuraSeleccionada.add("Metalica");
        }
        if (Objects.equals(ficha.getMixta(), Boolean.TRUE)) {
            infraEstructuraSeleccionada.add("Mixta");
        }
        if (Objects.equals(ficha.getContrato(), Boolean.TRUE)) {
            documentosPresentados.add("CONTRATO");
        }
        if (Objects.equals(ficha.getUltimoPago(), Boolean.TRUE)) {
            documentosPresentados.add("PAGO");
        }
        if (Objects.equals(ficha.getPatente(), Boolean.TRUE)) {
            documentosPresentados.add("PATENTE");
        }
    }

    public Boolean validadDatos() {
        Boolean validado = Boolean.TRUE;
        if (ocupante.getCiuCedRuc().trim().isEmpty()) {
            validado = Boolean.FALSE;
            JsfUtil.addInformationMessage("", "Debe seleccionar al menos el ocupante");
        }
        if (meses.intValue() < 0) {
            validado = Boolean.FALSE;
            JsfUtil.addInformationMessage("", "El campo meses no acepta datos negativos");
        }
        if (anios.intValue() < 0) {
            validado = Boolean.FALSE;
            JsfUtil.addInformationMessage("", "El campo año no acepta datos negativos");
        }
        if (anios.intValue() == 0 && meses.intValue() == 0) {
            validado = Boolean.FALSE;
            JsfUtil.addInformationMessage("", "Al menos el campo mes debe ser 1");
        }
        return validado;
    }

    public void guardar() {
        try {
            if (fichaMercado.getMercado() != null && fichaMercado.getMercado().getId() != null
                    && fichaMercado.getPredio() != null && fichaMercado.getPredio().getId() != null) {
                if ("Cerrado".equalsIgnoreCase(fichaMercado.getEstadoLocal())) {
                    if (fichaMercado.getObservaciones() == null || fichaMercado.getObservaciones().trim().length() < 1) {
                        JsfUtil.addWarningMessage("", "Debe ingresar la observación.");
                        return;
                    }
                } else {
                    if (fichaMercadoService.predioRegistrado(fichaMercado.getPredio())) {
                        JsfUtil.addWarningMessage("", "Ya existe un ficha registrado con este predio.");
                        return;
                    }
                    if (ocupante.getCiuCodigo() == null) {
                        System.out.println("ocupante ceduala: " + identificacionOcupante);
                        CiuCiudadano narrendador = serviceDataBaseIb.getCiudadano(identificacionOcupante);
                        if (narrendador == null) {
                            ocupante.setCiuCedRuc(identificacionOcupante);
                            narrendador = serviceDataBaseIb.saveUpdateCiudadano(ocupante);
                            if (narrendador != null) {
                                ocupante = narrendador;
                                fichaMercado.setOcupante(BigInteger.valueOf(narrendador.getCiuCodigo()));
                            } else {
                                JsfUtil.addWarningMessage("", "Error al guardar Ciudadano");
                                return;
                            }
                        } else {
                            ocupante = narrendador;
                            fichaMercado.setOcupante(BigInteger.valueOf(narrendador.getCiuCodigo()));
                        }

                    }
                    if (fichaMercado.getOcupante() == null) {
                        JsfUtil.addErrorMessage("", "Debe ingresar los datos del ocupante.");
                        return;
                    } else {
                        fichaMercado.setRegNombreOcupante(ocupante.getCiuNombreCompleto());
                    }
                    if (ocupante.getCiuPais() == null || "".equalsIgnoreCase(ocupante.getCiuPais())) {
                        JsfUtil.addErrorMessage("", "Debe ingresar la nacionalidad.");
                        return;
                    }
                    if (ocupante.getCiuEstadoCivil() == null || "".equalsIgnoreCase(ocupante.getCiuEstadoCivil())) {
                        JsfUtil.addErrorMessage("", "Debe ingresar el estado civil.");
                        return;
                    }
                    if (opcionOcupacion == 2) {
                        if (identificacionOtro == null || "".equalsIgnoreCase(identificacionOtro)) {
                            JsfUtil.addErrorMessage("", "Debe ingresar el Arrendador.");
                            return;
                        }
                    }
                    if (meses == null && anios == null) {
                        JsfUtil.addErrorMessage("", "Debe ingresar el tiempo de ocupación.");
                        return;
                    }
                    if ((meses != null && meses.doubleValue() == 0) && (anios != null && anios.doubleValue() == 0)) {
                        JsfUtil.addErrorMessage("", "Debe ingresar el tiempo de ocupación.");
                        return;
                    }
                    if (fichaMercado.getPatenteMunicipal() == null) {
                        JsfUtil.addErrorMessage("", "Debe escoger Patente Municipal 'Si' o 'No'.");
                        return;
                    }
                    if (fichaMercado.getGuardiaPrivada() == null) {
                        JsfUtil.addErrorMessage("", "Debe escoger Guardia Privado 'Si' o 'No'.");
                        return;
                    }
                    if (codigoTipoProducto == null || codigoTipoProducto.trim().length() == 0) {
                        JsfUtil.addErrorMessage("", "Debe el producto que vende.");
                        return;
                    }
                    if (Utils.isEmpty(infraEstructuraSeleccionada)) {
                        JsfUtil.addErrorMessage("", "Debe escoger un Tipo de Infraestructura entre 'Mesa', 'Cobacha', 'Local'. Y un Tipo Material entre 'Madera', 'Hormigon', 'Metalica', 'Mixta'.");
                        return;
                    }
                    if (!Utils.containsAny(infraEstructuraSeleccionada, List.of("Mesa", "Cobacha", "Local"))) {
                        JsfUtil.addErrorMessage("", "Debe escoger un Tipo de Infraestructura entre 'Mesa', 'Cobacha', 'Local'.");
                        return;
                    }
                    if (!Utils.containsAny(infraEstructuraSeleccionada, List.of("Madera", "Hormigon", "Metalica", "Mixta"))) {
                        JsfUtil.addErrorMessage("", "Debe escoger un Tipo Material entre 'Madera', 'Hormigon', 'Metalica', 'Mixta'.");
                        return;
                    }
                    if (fichaMercado.getFrente1() == null || fichaMercado.getFrente1().doubleValue() == 0) {
                        JsfUtil.addErrorMessage("", "Debe ingresar la media de Fondo.");
                        return;
                    }
                    if (fichaMercado.getFondo1() == null || fichaMercado.getFondo1().doubleValue() == 0) {
                        JsfUtil.addErrorMessage("", "Debe ingresar la media de Fondo.");
                        return;
                    }
                    if (arrendador.getCiuCodigo() == null) {
                        if ((identificacionOtro != null && identificacionOtro.trim().length() > 0)) {
                            CiuCiudadano narrendador = serviceDataBaseIb.getCiudadano(identificacionOtro);
                            if (narrendador == null) {
                                System.out.println("Arrendador ceduala: " + identificacionOtro);
                                arrendador.setCiuCedRuc(identificacionOtro);
                                narrendador = serviceDataBaseIb.saveUpdateCiudadano(arrendador);
                                if (narrendador != null) {
                                    fichaMercado.setArrendador(BigInteger.valueOf(narrendador.getCiuCodigo()));
                                    arrendador = narrendador;
                                } else {
                                    JsfUtil.addWarningMessage("", "Error al guardar Ciudadano");
                                    return;
                                }
                            } else {
                                arrendador = narrendador;
                                fichaMercado.setArrendador(BigInteger.valueOf(narrendador.getCiuCodigo()));
                            }
                        }
                    }
                }
                if (fichaMercado.getSecuenciaCenso() == null) {
                    JsfUtil.addErrorMessage("", "Debe ingresar el Número de Sticker.");
                    return;
                }
                /* if (arrendador.getCiuCedRuc() == null || arrendador.getCiuCedRuc().trim().length() == 0) {
                    arrendador.setCiuCedRuc(identificacionOtro);
                    CiuCiudadano narrendador = serviceDataBaseIb.saveUpdateCiudadano(arrendador);
                    if (narrendador != null) {
                        fichaMercado.setArrendador(BigInteger.valueOf(narrendador.getCiuCodigo()));
                    } else {
                        JsfUtil.addWarningMessage("", "Error al guardar Ciudadano");
                        return;
                    }
                }*/
                if (ocupante.getCiuCedRuc() != null) {
                    if (ocupante != null) {
                        fichaMercado.setOcupante(BigInteger.valueOf(ocupante.getCiuCodigo()));
                    }
                    System.out.println("true");
                    fichaMercado.setRegIdentificacionOcupante(identificacionOcupante);
                    fichaMercado.setRegNacionalidadOcupante(ocupante.getCiuPais());
                    fichaMercado.setRegNombreOcupante(ocupante.getCiuNombreCompleto());
                    fichaMercado.setRegEmailOcupante(fichaMercado.getCorreo());
                    fichaMercado.setTelefono(fichaMercado.getTelefono());
                } else {
                    System.out.println("false");
                    //registro al ocupante
                    fichaMercado.setRegIdentificacionOcupante(identificacionOcupante);
                    fichaMercado.setRegNacionalidadOcupante(ocupante.getCiuPais());
                    fichaMercado.setRegNombreOcupante(ocupante.getCiuNombreCompleto());
                    fichaMercado.setRegEmailOcupante(fichaMercado.getCorreo());
                    fichaMercado.setTelefono(fichaMercado.getTelefono());
                }
                if (arrendador != null && arrendador.getCiuCodigo() != null) {
                    fichaMercado.setArrendador(BigInteger.valueOf(arrendador.getCiuCodigo()));
                }
                if (identificacionConyuge != null && identificacionConyuge.trim().length() > 0) {
                    fichaMercado.setCedulaConyuge(identificacionConyuge);
                }
                fichaMercado.setOcupPropietario(opcionOcupacion == 1 ? Boolean.TRUE : Boolean.FALSE);
                fichaMercado.setOcupArrendado(opcionOcupacion == 2 ? Boolean.TRUE : Boolean.FALSE);
                fichaMercado.setOcupOtro(opcionOcupacion == 3 ? Boolean.TRUE : Boolean.FALSE);
                fichaMercado.setTipoOcupacionMeses(meses);
                fichaMercado.setTipoProducto(codigoTipoProducto);
                fichaMercado.setTipoOcupacionAnios(anios);
                fichaMercado.setContratoFecIni(fechaInicio);
                fichaMercado.setContratoFecFin(fechaFin);
                fichaMercado.setContratoUltimoPago(fechaUltimoPago);
                fichaMercado.setNombreEncuestador(encuestador);
                System.out.println("LISTA: " + infraEstructuraSeleccionada.toString());
                fichaMercado.setMesa(Boolean.FALSE);
                fichaMercado.setCobacha(Boolean.FALSE);
                fichaMercado.setLocal(Boolean.FALSE);
                fichaMercado.setMadera(Boolean.FALSE);
                fichaMercado.setHormigon(Boolean.FALSE);
                fichaMercado.setMetalica(Boolean.FALSE);
                fichaMercado.setMixta(Boolean.FALSE);
                fichaMercado.setContrato(Boolean.FALSE);
                fichaMercado.setUltimoPago(Boolean.FALSE);
                fichaMercado.setPatente(Boolean.FALSE);
                for (String item : infraEstructuraSeleccionada) {
                    if (item.equals("Mesa")) {
                        fichaMercado.setMesa(Boolean.TRUE);
                    }
                    if (item.equals("Cobacha")) {
                        fichaMercado.setCobacha(Boolean.TRUE);
                    }
                    if (item.equals("Local")) {
                        fichaMercado.setLocal(Boolean.TRUE);
                    }
                    if (item.equals("Madera")) {
                        fichaMercado.setMadera(Boolean.TRUE);
                    }
                    if (item.equals("Hormigon")) {
                        fichaMercado.setHormigon(Boolean.TRUE);
                    }
                    if (item.equals("Metalica")) {
                        fichaMercado.setMetalica(Boolean.TRUE);
                    }
                    if (item.equals("Mixta")) {
                        fichaMercado.setMixta(Boolean.TRUE);
                    }
                }
                System.out.println("LISTA2: " + documentosPresentados.toString());
                for (String item : documentosPresentados) {
                    if (item.equals("CONTRATO")) {
                        fichaMercado.setContrato(Boolean.TRUE);
                    }
                    if (item.equals("PAGO")) {
                        fichaMercado.setUltimoPago(Boolean.TRUE);
                    }
                    if (item.equals("PATENTE")) {
                        fichaMercado.setPatente(Boolean.TRUE);
                    }
                }
                fichaMercado.setEstado(Boolean.TRUE);
                fichaMercado.setFechaCreacion(new Date());
                fichaMercado.setUsuarioCreacion(ss.getNameUser());
                //valido la secuencia para ver si ya fue registrada
                if (validandoSecuencia(fichaMercado.getSecuenciaCenso()) == Boolean.FALSE) {
                    fichaMercado = fichaMercadoService.create(fichaMercado);
                    //actualizo el predio con la ficha
                    CatPredio p = fichaMercado.getPredio();
                    p.setFichaMercado(fichaMercado);
                    predioService.edit(p);
                    JsfUtil.addInformationMessage("", "Se creó con éxito");
                    load();
//                        JsfUtil.redirectFaces(JsfUtil.getHostContextUrl());
                    JsfUtil.redirectFaces("/faces/arriendo/fichaMercado.xhtml");
                } else {
                    JsfUtil.addWarningMessage("", "LA SECUENCIA YA FUE REGISTRADA");
                }
            } else {
                JsfUtil.addWarningMessage("", "DEBE SELECCIONAR EL MERCADO Y EL PUESTO");
            }
        } catch (Exception ex) {
            JsfUtil.addInformationMessage("", "Hubo un error al procesar los datos");
            System.out.println("ex: " + ex.getMessage());
            LOG.log(Level.SEVERE, "Error al guardar datos de Encuestador: " + encuestador, ex);
        }
    }

    public boolean validandoSecuencia(String secuencia) {
        FichaMercado fichaValida = new FichaMercado();
        Boolean existe = Boolean.FALSE;
        BigInteger secuenciaEntero = new BigInteger(secuencia);
        System.out.println("Numero : " + secuenciaEntero);
        String cadenaConCeros = Utils.completarCadenaConCeros(secuenciaEntero.toString(), 6);
        System.out.println("cadena con ceros: " + cadenaConCeros);
        //pregunto si existe la secuencia
        fichaValida = fichaMercadoService.buscarSecuencia(cadenaConCeros);
        if (fichaValida != null) {
            existe = true;
        } else {
            fichaMercado.setSecuenciaCenso(cadenaConCeros);
            existe = false;
        }
        return existe;
    }

    public FichaMercado getFichaMercado() {
        return fichaMercado;
    }

    public void setFichaMercado(FichaMercado fichaMercado) {
        this.fichaMercado = fichaMercado;
    }

    public List<Mercado> getMercados() {
        return mercados;
    }

    public void setMercados(List<Mercado> mercados) {
        this.mercados = mercados;
    }

    public Mercado getMercado() {
        return mercado;
    }

    public void setMercado(Mercado mercado) {
        this.mercado = mercado;
    }

    public LazyModel<CatPredio> getLocalesLazy() {
        return localesLazy;
    }

    public void setLocalesLazy(LazyModel<CatPredio> localesLazy) {
        this.localesLazy = localesLazy;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public LazyModel<FichaMercado> getFichasRegistradas() {
        return fichasRegistradas;
    }

    public void setFichasRegistradas(LazyModel<FichaMercado> fichasRegistradas) {
        this.fichasRegistradas = fichasRegistradas;
    }

    public int getTipoPersona() {
        return tipoPersona;
    }

    public void setTipoPersona(int tipoPersona) {
        this.tipoPersona = tipoPersona;
    }

    public LazyModel<CiuCiudadano> getCiudadanos() {
        return ciudadanos;
    }

    public void setCiudadanos(LazyModel<CiuCiudadano> ciudadanos) {
        this.ciudadanos = ciudadanos;
    }

    public CiuCiudadano getOcupante() {
        return ocupante;
    }

    public void setOcupante(CiuCiudadano ocupante) {
        this.ocupante = ocupante;
    }

    public CiuCiudadano getConyugue() {
        return conyugue;
    }

    public void setConyugue(CiuCiudadano conyugue) {
        this.conyugue = conyugue;
    }

    public CiuCiudadano getArrendador() {
        return arrendador;
    }

    public void setArrendador(CiuCiudadano arrendador) {
        this.arrendador = arrendador;
    }

    public String getIdentificacionConyuge() {
        return identificacionConyuge;
    }

    public void setIdentificacionConyuge(String identificacionConyuge) {
        this.identificacionConyuge = identificacionConyuge;
    }

    public int getOpcionOcupacion() {
        return opcionOcupacion;
    }

    public void setOpcionOcupacion(int opcionOcupacion) {
        this.opcionOcupacion = opcionOcupacion;
    }

    public int getTiempOcupacion() {
        return tiempOcupacion;
    }

    public void setTiempOcupacion(int tiempOcupacion) {
        this.tiempOcupacion = tiempOcupacion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Date getFechaUltimoPago() {
        return fechaUltimoPago;
    }

    public void setFechaUltimoPago(Date fechaUltimoPago) {
        this.fechaUltimoPago = fechaUltimoPago;
    }

    public TarifasArriendo getTarifaArriendo() {
        return tarifaArriendo;
    }

    public void setTarifaArriendo(TarifasArriendo tarifaArriendo) {
        this.tarifaArriendo = tarifaArriendo;
    }

    public List<TarifasArriendo> getTarifasArriendo() {
        return tarifasArriendo;
    }

    public void setTarifasArriendo(List<TarifasArriendo> tarifasArriendo) {
        this.tarifasArriendo = tarifasArriendo;
    }

    public List<String> getInfraEstructuraSeleccionada() {
        return infraEstructuraSeleccionada;
    }

    public void setInfraEstructuraSeleccionada(List<String> infraEstructuraSeleccionada) {
        this.infraEstructuraSeleccionada = infraEstructuraSeleccionada;
    }

    public List<String> getDocumentosPresentados() {
        return documentosPresentados;
    }

    public void setDocumentosPresentados(List<String> documentosPresentados) {
        this.documentosPresentados = documentosPresentados;
    }

    public String getIdentificacionOtro() {
        return identificacionOtro;
    }

    public void setIdentificacionOtro(String identificacionOtro) {
        this.identificacionOtro = identificacionOtro;
    }

    public String getEncuestador() {
        return encuestador;
    }

    public void setEncuestador(String encuestador) {
        this.encuestador = encuestador;
    }

    public String getIdentificacionOcupante() {
        return identificacionOcupante;
    }

    public void setIdentificacionOcupante(String identificacionOcupante) {
        this.identificacionOcupante = identificacionOcupante;
    }

    public BigInteger getMeses() {
        return meses;
    }

    public void setMeses(BigInteger meses) {
        this.meses = meses;
    }

    public BigInteger getAnios() {
        return anios;
    }

    public void setAnios(BigInteger anios) {
        this.anios = anios;
    }

    public GeDocumentos getDocumento() {
        return documento;
    }

    public void setDocumento(GeDocumentos documento) {
        this.documento = documento;
    }

    public LazyModel<GeDocumentos> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(LazyModel<GeDocumentos> documentos) {
        this.documentos = documentos;
    }

    public String getPropietariosPuesto() {
        return propietariosPuesto;
    }

    public void setPropietariosPuesto(String propietariosPuesto) {
        this.propietariosPuesto = propietariosPuesto;
    }

    public Boolean getOcupantePropietario() {
        return ocupantePropietario;
    }

    public void setOcupantePropietario(Boolean ocupantePropietario) {
        this.ocupantePropietario = ocupantePropietario;
    }

    public String getCodigoTipoProducto() {
        return codigoTipoProducto;
    }

    public void setCodigoTipoProducto(String codigoTipoProducto) {
        this.codigoTipoProducto = codigoTipoProducto;
    }

    public List<TipoTarifaArriendo> getListaTarifa() {
        return listaTarifa;
    }

    public void setListaTarifa(List<TipoTarifaArriendo> listaTarifa) {
        this.listaTarifa = listaTarifa;
    }

    public List<FotoPredio> getFotosPredios() {
        return fotosPredios;
    }

    public void setFotosPredios(List<FotoPredio> fotosPredios) {
        this.fotosPredios = fotosPredios;
    }

    public LazyModel<GeDocumentos> getFotos() {
        return fotos;
    }

    public void setFotos(LazyModel<GeDocumentos> fotos) {
        this.fotos = fotos;
    }

}
