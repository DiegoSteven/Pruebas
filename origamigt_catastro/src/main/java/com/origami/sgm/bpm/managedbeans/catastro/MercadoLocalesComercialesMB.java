/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.common.lazy.LazyModel;
import com.origami.common.util.FilesUtil;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.FichaMercado;
import com.origami.sgm.entities.FotoPredio;
import com.origami.sgm.entities.GeDocumentos;
import com.origami.sgm.entities.Mercado;
import com.origami.sgm.entities.TarifasArriendo;
import com.origami.sgm.entities.models.TipoTarifaArriendo;
import com.origami.sgm.services.ejbs.arriendo.CatPredioService;
import com.origami.sgm.services.ejbs.arriendo.FichaMercadoService;
import com.origami.sgm.services.ejbs.arriendo.MercadoService;
import com.origami.sgm.services.ejbs.arriendo.TarifaArriendoService;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.ejbs.censocat.UploadDocumento;
import com.origami.sgm.services.ejbs.censocat.UploadFotoBean;
import static com.origami.tramite.beans.BpmnBaseRoot.LOG;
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
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FileUploadEvent;

/**
 *
 * @author ORIGAMI
 */
@Named(value = "MercadoLocalesComercialesMB")
@ViewScoped
public class MercadoLocalesComercialesMB implements Serializable {

    @Inject
    private UserSession ss;
    @Inject
    private MercadoService mercadoService;
    @Inject
    private FichaMercadoService fichaMercadoService;
    @Inject
    private TarifaArriendoService tarifasArriendoService;
    @Inject
    private CatPredioService predioService;
    @jakarta.inject.Inject
    private Entitymanager em;
    @Inject
    protected OmegaUploader fserv;
    @Inject
    protected UploadFotoBean fotoBean;
    @Inject
    protected UploadDocumento documentoBean;
    @Inject
    private ServiceDataBaseIb serviceDataBaseIb;

    private LazyModel<FichaMercado> fichas;
    private List<FichaMercado> fichaSeleccionada;

    private LazyModel<CatPredio> lazy;
    private List<Mercado> mercados;
    private Mercado mercado;
    private List<BigInteger> prediosMatriz;
    private CatPredio predioSeleccionado;
    private CatPredio predio;
    private int crieterioFiltro = 1;
    private FichaMercado fichaMercado;
    private CiuCiudadano ocupante;
    private CiuCiudadano conyugue;
    private CiuCiudadano arrendador;
    private int opcionOcupacion = 1;
    private int tiempOcupacion = 1;
    private Date fechaInicio;
    private Date fechaFin;
    private Date fechaUltimoPago;
    private TarifasArriendo tarifaArriendo;
    private List<TarifasArriendo> tarifasArriendo;
    private List<String> infraEstructuraSeleccionada;
    private List<String> documentosPresentados;
    private String encuestador;
    private String identificacion;
    private String identificacionOtro;
    private int tipoPersona;
    private Boolean editarDatos = Boolean.FALSE;
    private String identificacionOcupante;
    private String identificacionConyuge;
    private BigInteger meses;
    private BigInteger anios;
    private String claveCatastral;
    private String codigoTipoProducto;
    private List<TipoTarifaArriendo> listaTarifa;
    private String observacionEliminacion;
    private List<FotoPredio> fotosPredios;
    private LazyModel<GeDocumentos> fotos;
    private GeDocumentos documento;
    private LazyModel<GeDocumentos> documentos;

    @PostConstruct
    protected void load() {
        observacionEliminacion = "";
        codigoTipoProducto = "";
        claveCatastral = "";
        meses = BigInteger.ZERO;
        anios = BigInteger.ZERO;
        identificacionOcupante = "";
        identificacionConyuge = "";
        tipoPersona = 1;
        identificacion = "";
        identificacionOtro = "";
        fichaMercado = new FichaMercado();
        mercados = new ArrayList<>();
        predioSeleccionado = new CatPredio();
        cargarMercadosActivos();
        lazy = new LazyModel<>(CatPredio.class);
        lazy.getFilterss().put("estado", 'A');
        lazy.getFilterss().put("propiedadHorizontal", Boolean.TRUE);
        lazy.getFilterss().put("predioRaiz", prediosMatriz);

        fichas = new LazyModel<>(FichaMercado.class);
        fichas.getFilterss().put("estado", true);
        fichaSeleccionada = new ArrayList<>();
        cargarListaTarifas();
        fotosPredios = new ArrayList<>();
        documento = new GeDocumentos();

    }

    public void cargarListaTarifas() {
        listaTarifa = fichaMercadoService.traerTarifasAnteriores();
    }

    public void limpiar() {
        fichas = new LazyModel<>(FichaMercado.class);
        fichas.getFilterss().put("estado", true);
        mercado = new Mercado();
        cargarMercadosActivos();
    }

    public void buscarDatos() {
        fichas = new LazyModel<>(FichaMercado.class);
        if (crieterioFiltro == 1) {
            fichas.getFilterss().put("estado", true);
            fichas.getFilterss().put("mercado.id", mercado.getId());
        }
        if (crieterioFiltro == 2) {
            fichas.getFilterss().put("estado", true);
            fichas.getFilterss().put("predio.claveCat", claveCatastral);
        }

        if (crieterioFiltro == 6) {
            fichas.getFilterss().put("estado", true);
            fichas.getFilterss().put("predio.predialant:contains", claveCatastral);
        }
        if (crieterioFiltro == 3) {
            fichas.getFilterss().put("estado", true);
            fichas.getFilterss().put("identificacionOcupante", claveCatastral);
        }
        if (crieterioFiltro == 4) {
            fichas.getFilterss().put("estado", true);
            fichas.getFilterss().put("identificacionArrendador", claveCatastral);
        }
        if (crieterioFiltro == 5) {
            fichas.getFilterss().put("estado", true);
            fichas.getFilterss().put("usuarioCreacion", claveCatastral);
        }
        if (crieterioFiltro == 7) {
            fichas.getFilterss().put("estado", true);
            fichas.getFilterss().put("predio.nombreEdificio", claveCatastral);
        }
    }

    public void buscarOcupante() {
        try {
            System.out.println("identificacionOtro: " + identificacionOcupante);
            if (!identificacionOcupante.trim().isEmpty()) {
                CiuCiudadano ciudadanoSeleccionado = fichaMercadoService.buscarCiudadano(identificacionOcupante);
                if (ciudadanoSeleccionado == null) {
                    JsfUtil.addWarningMessage("", "DATOS NO ENCONTRADOS");
                } else {
                    ocupante = ciudadanoSeleccionado;
                    fichaMercado.setOcupante(BigInteger.valueOf(ciudadanoSeleccionado.getCiuCodigo()));
                }

            } else {
                JsfUtil.addInformationMessage("", "Debe digitar la cedula del ocupante");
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

    public void instanciar() {
        System.out.println("Instanciando Patametros");
        fechaInicio = new Date();
        fechaFin = new Date();
        fechaUltimoPago = new Date();
        encuestador = ss.getNombrePersonaLogeada();
        tarifasArriendo = new ArrayList<>();
        identificacion = "";
        ocupante = new CiuCiudadano();
        conyugue = new CiuCiudadano();
        arrendador = new CiuCiudadano();
        tipoPersona = 1;
        fichaMercado = new FichaMercado();
        mercado = new Mercado();
        predio = new CatPredio();
        fichaMercado.setMercado(mercado);
        fichaMercado.setPredio(predio);
        fichaMercado.setGuardiaPrivada(Boolean.TRUE);
        fichaMercado.setPatenteMunicipal(Boolean.TRUE);
        infraEstructuraSeleccionada = new ArrayList<>();
        documentosPresentados = new ArrayList<>();
        cargarTarifasArriendo();
    }

    public void redirecGeoportal(CatPredio predio) {
        try {
            String url = "https://gisimi.ibarra.gob.ec/GsVisor.php/sfGuardAuth/IngresoExternoEmb?username=SISAC&password=SISAC&clave_catastral="
                    + predio.getClaveCat();
            JsfUtil.redirectNewTab(url);
        } catch (Exception ex) {
            Logger.getLogger(FichaPredial.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void editar() {
        fichaMercadoService.edit(fichaMercado);
        JsfUtil.addInformationMessage("", "Datos Actualizados con éxito");
    }

    public void cargarFotos() {
        fotosPredios = em.findAll(Querys.getFotosPredioMercado, new String[]{"codPredio"}, new Object[]{fichaMercado.getPredio().getId()});
        try {
            if (fotos == null) {
                fotosPredios = new ArrayList<>();
                System.out.println("NULL");
                System.out.println("fotosPredios.size();: " + fotosPredios.size());
            }
            List<FotoPredio> ftsb = em.findAll(Querys.getFotosPredioMercado, new String[]{"codPredio"}, new Object[]{fichaMercado.getPredio().getId()});
            if (ftsb != null) {
                fotosPredios.addAll(ftsb);
                System.out.println("CARGA TODO");
            }
        } catch (Exception r) {
            LOG.log(Level.SEVERE, "", r);
        }
    }

    public void cargarDatos() {
        System.out.println("fichaMercado.getPredio().getId(): " + fichaMercado.getPredio().getId());
        documentos = new LazyModel<>(GeDocumentos.class);
        documentos.addFilter("raiz", BigInteger.valueOf(fichaMercado.getPredio().getId()));
//        documentos.addFilter("identificacion", "ARRIENDO-DOCUMENTO");
//        documentos.addSorted("fechaCreacion", "ASC");
    }

    public void seleccionarContribuyenete() {
        // 1 ocupante
        // 2 conyuge
        // 3 arrendador
        try {
            CiuCiudadano ciudadanoSeleccionado = fichaMercadoService.buscarCiudadano(identificacion);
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
            } else {
                arrendador = ciudadanoSeleccionado;
                fichaMercado.setArrendador(BigInteger.valueOf(ciudadanoSeleccionado.getCiuCodigo()));
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }

    }

    public void visualizarFichaMercado(FichaMercado ficha) {
        if (ficha == null) {
//            JsfUtil.addWarningMessage("", "No existen datos de registro de local comercial");
            instanciar();
        } else {
            editarDatos = Boolean.FALSE;
            System.out.println("CARGA INFORMACION");
            ocupante = fichaMercadoService.buscarCiudadanoId(ficha.getOcupante());
            if (ocupante == null) {
                ocupante = new CiuCiudadano();
            } else {
                identificacionOcupante = ocupante.getCiuCedRuc();
            }
            arrendador = fichaMercadoService.buscarCiudadanoId(ficha.getArrendador());
            if (arrendador == null) {
                arrendador = new CiuCiudadano();
            } else {
                identificacionOtro = arrendador.getCiuCedRuc();
            }
            fichaMercado = ficha;
            if (Objects.equals(ficha.getOcupPropietario(), Boolean.TRUE)) {
                opcionOcupacion = 1;
            }
            if (Objects.equals(ficha.getOcupArrendado(), Boolean.TRUE)) {
                opcionOcupacion = 2;
            }
            if (Objects.equals(ficha.getOcupOtro(), Boolean.TRUE)) {
                opcionOcupacion = 3;
            }
            fechaInicio = ficha.getContratoFecIni();
            fechaFin = ficha.getContratoFecFin();
            fechaUltimoPago = ficha.getContratoUltimoPago();
//            tarifaArriendo = ficha.getTipoProducto();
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
    }

    public void fichaSeleccionanda(FichaMercado fich) {
        fichaMercado = fich;
        cargarFotos();
        cargarDatos();
    }

    public void inactivarFicha() {
        System.out.println("FICHA MERCADO; " + fichaMercado.getId());
        if (!fichaMercado.getObservaciones().trim().isEmpty()) {
            fichaMercado.setUsuarioModificacion(ss.getNameUser());
            fichaMercado.setFechaModificacion(new Date());
            fichaMercado.setEstado(Boolean.FALSE);
//        fichaMercado.setObservaciones(observacionEliminacion);
            System.out.println("ficha_mercado_observacaion : " + fichaMercado.getObservaciones());
            fichaMercadoService.edit(fichaMercado);
            CatPredio p = fichaMercado.getPredio();
            p.setFichaMercado(null);
            predioService.edit(p);
            JsfUtil.addInformationMessage("", "Se inactivó con éxito");
            this.fichaMercado = new FichaMercado();
        } else {
            JsfUtil.addInformationMessage("", "Debe Ingresar la observación");
        }
    }

    public void guardarCambios() {
        try {
            if ("Cerrado".equalsIgnoreCase(fichaMercado.getEstadoLocal())) {
                if (fichaMercado.getObservaciones() == null || fichaMercado.getObservaciones().trim().length() < 1) {
                    JsfUtil.addWarningMessage("", "Debe ingresar la observación.");
                    return;
                }
            } else {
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
                if (fichaMercado.getTipoOcupacionMeses() == null && fichaMercado.getTipoOcupacionAnios() == null) {
                    JsfUtil.addErrorMessage("", "Debe ingresar el tiempo de ocupación.");
                    return;
                }
                if ((fichaMercado.getTipoOcupacionMeses() != null && fichaMercado.getTipoOcupacionMeses().doubleValue() == 0)
                        && (fichaMercado.getTipoOcupacionAnios() != null && fichaMercado.getTipoOcupacionAnios().doubleValue() == 0)) {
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
                if (fichaMercado.getSecuenciaCenso() == null) {
                    JsfUtil.addErrorMessage("", "Debe ingresar el Número de Sticker.");
                    return;
                }
            }
            System.out.println("codigoTipoProducto: " + codigoTipoProducto);
            if (ocupante != null && ocupante.getCiuCodigo() != null) {
                fichaMercado.setOcupante(BigInteger.valueOf(ocupante.getCiuCodigo()));
            }
            if (arrendador != null && arrendador.getCiuCodigo() != null) {
                fichaMercado.setArrendador(BigInteger.valueOf(arrendador.getCiuCodigo()));
            }
            fichaMercado.setOcupPropietario(opcionOcupacion == 1 ? Boolean.TRUE : Boolean.FALSE);
            fichaMercado.setOcupArrendado(opcionOcupacion == 2 ? Boolean.TRUE : Boolean.FALSE);
            fichaMercado.setOcupOtro(opcionOcupacion == 3 ? Boolean.TRUE : Boolean.FALSE);
            fichaMercado.setContratoFecIni(fechaInicio);
            fichaMercado.setContratoFecFin(fechaFin);
            fichaMercado.setContratoUltimoPago(fechaUltimoPago);
            fichaMercado.setTipoProducto(codigoTipoProducto);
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
//            if (fichaMercado.getId() == null) {
//                fichaMercado.setEstado(Boolean.TRUE);
//                fichaMercado.setFechaCreacion(new Date());
//                fichaMercado.setUsuarioCreacion(ss.getNameUser());
//                fichaMercado = fichaMercadoService.create(fichaMercado);
//                //actualizo el predio con la ficha
////                CatPredio p = fichaMercado.getPredio();
////                p.setFichaMercado(fichaMercado);
////                predioService.edit(p);
//                JsfUtil.executeJS("PF('dlgFicha').hide()");
//                JsfUtil.addInformationMessage("", "Datos Guardados con Éxito");
//            } else {
            fichaMercado.setUsuarioModificacion(ss.getNameUser());
            fichaMercado.setFechaModificacion(new Date());
            fichaMercadoService.edit(fichaMercado);
            JsfUtil.addInformationMessage("", "Datos Éditados con Éxito");
//            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, encuestador, e);
        }
    }

    public void editarCrear(FichaMercado ficha) {
        System.out.println("CARGA INFORMACION EDICION");
        ocupante = fichaMercadoService.buscarCiudadanoId(ficha.getOcupante());
        if (ocupante == null) {
            ocupante = new CiuCiudadano();
        } else {
            identificacionOcupante = ocupante.getCiuCedRuc();
        }
        arrendador = fichaMercadoService.buscarCiudadanoId(ficha.getArrendador());
        if (arrendador == null) {
            arrendador = new CiuCiudadano();
        } else {
            identificacionOtro = arrendador.getCiuCedRuc();
        }
        codigoTipoProducto = ficha.getTipoProducto();
        System.out.println("codigoTipoProducto: encontrado " + codigoTipoProducto);
        fichaMercado = ficha;
        fichaMercado.setTipoProducto(codigoTipoProducto);
        if (Objects.equals(Boolean.TRUE, ficha.getOcupPropietario())) {
            opcionOcupacion = 1;
        }
        if (Objects.equals(ficha.getOcupArrendado(), Boolean.TRUE)) {
            opcionOcupacion = 2;
        }
        if (Objects.equals(ficha.getOcupOtro(), Boolean.TRUE)) {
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

    public void cargarTarifasArriendo() {
        tarifasArriendo = tarifasArriendoService.getTarifasList();
    }

    public void cargarMercadosActivos() {
        mercados = mercadoService.getMercadosActivos();
        System.out.println("MERCADOS: " + mercados.size());
        if (!mercados.isEmpty()) {
            prediosMatriz = new ArrayList<>();
            for (Mercado x : mercados) {
                if (x.getPredio() != null) {
                    prediosMatriz.add(BigInteger.valueOf(x.getPredio().getId()));
                }
            }
            System.out.println("prediosMatriz: " + prediosMatriz);
        } else {
            JsfUtil.addInformationMessage("", "NO EXISTEN MERCADOS REGISTRADOS O ACTIVOS");
        }
    }

    public void handleFileDocumentBySaveFOTO(FileUploadEvent event) {
        try {
            Long fileId = fserv.uploadFile(FilesUtil.copyFileServer1(event), event.getFile().getFileName(), event.getFile().getContentType());
            if (fileId != null) {
                fotoBean.setNombre(event.getFile().getFileName());
                fotoBean.setPredioId(fichaMercado.getPredio().getId());
                fotoBean.setIdPredio(fichaMercado.getPredio().getId());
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

    public void handleFileDocumentBySave(FileUploadEvent event) {
        try {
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

    public LazyModel<CatPredio> getLazy() {
        return lazy;
    }

    public void setLazy(LazyModel<CatPredio> lazy) {
        this.lazy = lazy;
    }

    public List<Mercado> getMercados() {
        return mercados;
    }

    public void setMercados(List<Mercado> mercados) {
        this.mercados = mercados;
    }

    public List<BigInteger> getPrediosMatriz() {
        return prediosMatriz;
    }

    public void setPrediosMatriz(List<BigInteger> prediosMatriz) {
        this.prediosMatriz = prediosMatriz;
    }

    public CatPredio getPredioSeleccionado() {
        return predioSeleccionado;
    }

    public void setPredioSeleccionado(CatPredio predioSeleccionado) {
        this.predioSeleccionado = predioSeleccionado;
    }

    public int getCrieterioFiltro() {
        return crieterioFiltro;
    }

    public void setCrieterioFiltro(int crieterioFiltro) {
        this.crieterioFiltro = crieterioFiltro;
    }

    public FichaMercado getFichaMercado() {
        return fichaMercado;
    }

    public void setFichaMercado(FichaMercado fichaMercado) {
        this.fichaMercado = fichaMercado;
    }

    public UserSession getSs() {
        return ss;
    }

    public void setSs(UserSession ss) {
        this.ss = ss;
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

    public String getEncuestador() {
        return encuestador;
    }

    public void setEncuestador(String encuestador) {
        this.encuestador = encuestador;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getIdentificacionOtro() {
        return identificacionOtro;
    }

    public void setIdentificacionOtro(String identificacionOtro) {
        this.identificacionOtro = identificacionOtro;
    }

    public int getTipoPersona() {
        return tipoPersona;
    }

    public void setTipoPersona(int tipoPersona) {
        this.tipoPersona = tipoPersona;
    }

    public Mercado getMercado() {
        return mercado;
    }

    public void setMercado(Mercado mercado) {
        this.mercado = mercado;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public Boolean getEditarDatos() {
        return editarDatos;
    }

    public void setEditarDatos(Boolean editarDatos) {
        this.editarDatos = editarDatos;
    }

    public LazyModel<FichaMercado> getFichas() {
        return fichas;
    }

    public void setFichas(LazyModel<FichaMercado> fichas) {
        this.fichas = fichas;
    }

    public List<FichaMercado> getFichaSeleccionada() {
        return fichaSeleccionada;
    }

    public void setFichaSeleccionada(List<FichaMercado> fichaSeleccionada) {
        this.fichaSeleccionada = fichaSeleccionada;
    }

    public String getIdentificacionOcupante() {
        return identificacionOcupante;
    }

    public void setIdentificacionOcupante(String identificacionOcupante) {
        this.identificacionOcupante = identificacionOcupante;
    }

    public String getIdentificacionConyuge() {
        return identificacionConyuge;
    }

    public void setIdentificacionConyuge(String identificacionConyuge) {
        this.identificacionConyuge = identificacionConyuge;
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

    public String getClaveCatastral() {
        return claveCatastral;
    }

    public void setClaveCatastral(String claveCatastral) {
        this.claveCatastral = claveCatastral;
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

    public String getObservacionEliminacion() {
        return observacionEliminacion;
    }

    public void setObservacionEliminacion(String observacionEliminacion) {
        this.observacionEliminacion = observacionEliminacion;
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

}
