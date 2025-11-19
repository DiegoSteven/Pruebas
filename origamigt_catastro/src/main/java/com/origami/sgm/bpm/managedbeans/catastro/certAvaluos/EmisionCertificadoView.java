package com.origami.sgm.bpm.managedbeans.catastro.certAvaluos;

import com.origami.app.config.FormatosCache;
import com.origami.app.config.SisVars;
import com.origami.catastro.extras.entities.CatPredioropietariosExtras;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;
import com.origami.catastro.extras.procesos.ventanilla.services.GenerarCertificadosService;
import com.origami.catastro.services.impl.SeriveceOtrasBases;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.models.Correo;
import com.origami.common.models.commons.CreacionCertificado;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.DatoSeguro;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.geo.GeodataService;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import org.primefaces.event.SelectEvent;
import org.slf4j.LoggerFactory;

import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.File;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.*;
import java.util.stream.Collectors;

@Named
@ViewScoped
public class EmisionCertificadoView implements Serializable {

    private static final org.slf4j.Logger LOG = LoggerFactory.getLogger(EmisionCertificadoView.class);
    @Inject
    private UserSession sess;
    @Inject
    private ServletSession ss;
    @Inject
    private FormatosCache formatosCache;
    @Inject
    protected SeriveceOtrasBases quipux;
    @Inject
    private GenerarCertificadosService certificadoService;
    @Inject
    private ServiceDataBaseIb ib;
    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catastro;
    @Inject
    private GeodataService geodataService;
    @Inject
    private OmegaUploader omegaUploader;

    private Boolean showCerts = false;
    private Boolean generado = Boolean.FALSE;
    private Boolean btnDisabled = Boolean.FALSE;
    private String footer;
    private String claveFirma;
    private CatCertificadoAvaluo cert;
    private List<FormatoReporte> formatosReportes;
    private CreacionCertificado nuevoCertificado;
    private Map<Short, CatParroquia> tempParroquias = new HashMap<>();
    private Boolean certificadoBienesMunicipal;

    @PostConstruct
    public void load() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                if (ss.getParametros() == null || ss.getParametros().isEmpty()) {
                    ss.instanciarParametros();
                }
                nuevoCertificado = new CreacionCertificado();

                if (sess != null && sess.getUsuario() != null) {
                    showCerts = Boolean.FALSE;
                    // Cargar formatos de reporte solo si no están cargados
                    if (Utils.isEmpty(formatosReportes)) {
                        formatosReportes = formatosCache.getFormatos();
                        List<FormatoReporte> frTemp = new ArrayList<>();
                        int countTemp = 0;
                        for (FormatoReporte fp : formatosReportes) {
                            if (fp.getId() == 5L) {
                                nuevoCertificado.setFaux(fp);
                                System.out.println("Formato " + nuevoCertificado.getFaux());
                            } else if (!sess.getRoles().contains(215L)) {
                                if (!fp.getVentanilla()) {
                                    frTemp.add(fp);
                                }
                            } else {
                                if (fp.getVentanilla()) {
                                    if (countTemp == 0) {
                                        nuevoCertificado.setFacturado(true);
                                    }
                                    frTemp.add(fp);
                                }
                            }
                        }
                        formatosReportes = frTemp;
                        formatosReportes.remove(nuevoCertificado.getFaux());
                    }

                    showCerts = false;
                    footer = SisVars.sisLogo1.substring(0, SisVars.sisLogo1.length() - 6) + "-footer.png";
                    nuevoCertificado.setFrep(new FormatoReporte());
                }
            }
        } catch (Exception e) {
            LOG.error("Iniciar vista.", e);
        }
    }

    public void nuevo() {
        this.showCerts = Boolean.FALSE;
        this.btnDisabled = Boolean.FALSE;
        FormatoReporte faux = nuevoCertificado.getFaux();
        nuevoCertificado = new CreacionCertificado();
        nuevoCertificado.setFaux(faux);
        nuevoCertificado.setFacturado(true);
        showCerts = false;
        generado = Boolean.FALSE;
        tempParroquias.clear();
        CatCertificadoAvaluo cert = null;
//        if (sess == null || sess.getUsuario() == null) {
//          FacesContext ctx = FacesContext.getCurrentInstance();
//          HttpServletRequest servletRequest = (HttpServletRequest) ctx.getExternalContext().getRequest();
//          String fullURI = servletRequest.getRequestURI().replace(SisVars.urlbase, "");
//          fullURI = fullURI.replace(".xhtml", "?faces-redirect=true");
//          JsfUtil.redirect(fullURI);
//        }
    }

    public void verificarCodigo() {
        try {
            showCerts = false;
            if (nuevoCertificado.getTipo() == 2) {
                nuevoCertificado.setRadicado(quipux.getDataQuipux(nuevoCertificado.getCodigo()));
                showCerts = true;
            } else {
                if (Boolean.TRUE.equals(nuevoCertificado.getFacturado())) {
                    Integer countFactura = quipux.countFactura(nuevoCertificado.getCodigo());
                    nuevoCertificado.setCountFactura(countFactura);
                    if (countFactura > 0) {
                        nuevoCertificado.setIdFact(certificadoService.getIdFact(nuevoCertificado.getCodigo()));
                        if (nuevoCertificado.getIdFact() > 0) {
                            showCerts = true;
                            JsfUtil.addInformationMessage("Info!", "Se encontró una factura o especie con el #" + nuevoCertificado.getCodigo());
                        } else {
                            System.out.println("No se puedo obtener el id de la especie usuario " + this.sess.getNameUser());
                        }
                    } else {

                        if (sess.getRoles().contains(220L) || sess.getIsAdmin()) {
                            JsfUtil.addWarningMessage("Advertencia!", "No se encontró ningún título de crédito. Se emitirá un certificado sin asociarse a una factura o especie.");
                            showCerts = true;
                        } else {
                            JsfUtil.addWarningMessage("Advertencia!", "El número de factura o de cédula ingresado ya no está disponible para generar un certificado.");
                        }
                    }
                } else {
                    showCerts = true;
                }
            }

        } catch (Exception e) {
            LOG.error("Mostrar predios", e);
        }
    }

    public void tipoCertificado() {

        if (nuevoCertificado.getFrep() == null) {
            return;
        }

        if (nuevoCertificado.getFrep().getId() == 1) {
            nuevoCertificado.setCertificadoAvaluoIndividual(true);
        }

        if (nuevoCertificado.getFrep().getId().intValue() == 2) {
            nuevoCertificado.setTipoConsulta(2);
            certificadoBienesMunicipal = Boolean.FALSE;
        } else {
            nuevoCertificado.setTipoConsulta(1);
        }
    }

    public void mostrarDialogo(String page) {
        try {
            Utils.openDialog(page, null, "550", "80");
        } catch (Exception e) {
            LOG.error("Mostrar predios", e);
        }
    }

    public void procesarPetidor(SelectEvent event) {
        try {
            CiuCiudadano en = (CiuCiudadano) event.getObject();
            if (en != null) {
                nuevoCertificado.setPetNombres(en.getCiuNombreCompleto());
                nuevoCertificado.setPetIdentificacion(en.getCiuCedRuc());
            }
        } catch (Exception e) {
            LOG.error("Procesar Petidor Alterno", e);
        }
    }

    public void abrirOtros() {
        nuevoCertificado.setOtroNombres("");
        nuevoCertificado.setOtroCedRUc("");
        nuevoCertificado.setOtroObservaciones("");
        nuevoCertificado.setOtroTipo("");
        nuevoCertificado.setOtroNombres("");

        JsfUtil.executeJS("PF('dlgprop').show()");
        JsfUtil.update("frmprop");
    }

    public void procesarOtros(SelectEvent event) {
        try {
            CiuCiudadano en = (CiuCiudadano) event.getObject();
            nuevoCertificado.setOtroNombres(en.getCiuNombreCompleto());
            ;
            nuevoCertificado.setOtroCedRUc(en.getCiuCedRuc());
        } catch (Exception e) {
            LOG.error("Procesar Petidor Alterno", e);
        }
    }

    public void agregarOtros() {
        if (nuevoCertificado.getOtroObservaciones() == null || nuevoCertificado.getOtroObservaciones().trim().isEmpty()) {
            JsfUtil.addWarningMessage("Advertencia", "Debe seleccionar la observación");
            return;
        }

        CatPredioPropietario prop = new CatPredioPropietario();
        prop.setCiuCedRuc(nuevoCertificado.getOtroCedRUc());
        prop.setId(Double.valueOf(Math.random() * 100).longValue());
        if (prop.getExtras() == null) {
            prop.setExtras(new CatPredioropietariosExtras());
        }
        prop.getExtras().setNombresCompletos(nuevoCertificado.getOtroNombres());
        prop.getExtras().setOtros(nuevoCertificado.getOtroObservaciones());

        if (Utils.isNotEmpty(nuevoCertificado.getPredioPropietarios())) {
            for (CatPredioPropietario predioPropietario : nuevoCertificado.getPredioPropietarios()) {
                if (predioPropietario.getExtras().getOtros() != null && !predioPropietario.getExtras().getOtros().trim().isEmpty()) {
                    if (!predioPropietario.getExtras().getOtros().equals(nuevoCertificado.getOtroObservaciones())) {
                        JsfUtil.addWarningMessage("Advertencia", "Exiten propietarios con observaciones diferentes a " + nuevoCertificado.getOtroObservaciones());
                        return;
                    }
                }
            }

        }
        nuevoCertificado.getPredioPropietarios().add(prop);
        FormatoReporte frep = nuevoCertificado.getFrep();
        if (Utils.isEmpty(nuevoCertificado.getPredios()) && frep.getId().intValue() == 2) {
            frep = nuevoCertificado.getFaux();
        }
        nuevoCertificado.setDetalle(certificadoService.llenarFormato(nuevoCertificado.getPredios(), nuevoCertificado.getSolicitante(), frep, nuevoCertificado.getCodigo(), nuevoCertificado.getPredioPropietarios()));
        JsfUtil.executeJS("PF('dlgprop').hide()");
        JsfUtil.update("mainForm:frmCertificados");

    }

    public void verificarCiudadano() {
        DatoSeguro data = null;
        if (nuevoCertificado.getOtroTipo() == null) {
            JsfUtil.addInformationMessage("Advertencia", "El tipo de identificación no puede estar vacio");
            return;
        }
        if (nuevoCertificado.getOtroCedRUc() == null) {
            JsfUtil.addInformationMessage("Advertencia", "El número de identificación no puede estar vacio");
            return;
        }
        if (nuevoCertificado.getOtroCedRUc() != null) {

            if (nuevoCertificado.getOtroTipo().equals("C") || nuevoCertificado.getOtroTipo().equals("R")) {
                if (data != null) {
                    String fields[];
                    Integer num;
                    String nombre = "";
                    String aux = "";

                    try {
                        if (data != null) {
                            data.setDescripcion(Utils.verificarContenido(data.getDescripcion()));
                            fields = data.getDescripcion().split(" ");
                            num = fields.length;

                            switch (num) {
                                case 3:
                                    nombre = fields[0] + " " + fields[1] + " " + fields[2];

                                    break;
                                case 4:
                                    nombre = fields[0] + " " + fields[1] + " " + fields[2] + " " + fields[3];
                                    break;
                                case 5:
                                    nombre = fields[0] + " " + fields[1] + " " + fields[2] + " " + fields[3] + " " + fields[4];
                                    break;
                                default:
                                    nombre = fields[0] + " " + fields[1];

                                    for (int i = 2; i < num; i++) {
                                        aux = aux + fields[i];
                                        if (i != num - 1) {
                                            aux = aux + " ";
                                        }
                                    }
                                    nombre = fields[0] + " " + fields[1] + " " + aux;
                                    break;
                            }
                            nuevoCertificado.setOtroNombres(nombre);
                            nuevoCertificado.setOtroCedRUc(data.getIdentificacion());

                        }
                    } catch (Exception e) {
                        LOG.error("llenar Ciudadano", e);
                    }
                    JsfUtil.update("frmprop:nombre_input");

                } else {
                    if (!Utils.validateCCRuc(nuevoCertificado.getOtroCedRUc())) {
                        JsfUtil.addInformationMessage("Advertencia", "El número de identificación es incorrecto");
                        return;
                    }
                }

            }
        }

    }

    public void onRowSelect(SelectEvent event) {
        try {
            if (nuevoCertificado.getCpp() != null) {
                nuevoCertificado.getPredios().clear();
                nuevoCertificado.setCiuRuc(nuevoCertificado.getCpp().getCiuCedRuc());
                nuevoCertificado.setPetNombres(nuevoCertificado.getCpp().getExtras().getNombresCompletos());
                nuevoCertificado.setPetIdentificacion(nuevoCertificado.getCpp().getCiuCedRuc());
                List<CatPredio> predioList = this.catastro.getPrediosSinMatrices(nuevoCertificado.getCiuRuc(), null);
                if (predioList != null) {
                    nuevoCertificado.getPredios().addAll(predioList);
                    nuevoCertificado.getPredios().forEach((predio) -> {
                        setParroquia(predio);
                    });
                }
                procesarAcciones(nuevoCertificado.getPredios());
                FormatoReporte frep = nuevoCertificado.getFrep();
                if (Utils.isEmpty(nuevoCertificado.getPredios()) && frep.getId().intValue() == 2) {
                    frep = nuevoCertificado.getFaux();
                }
                nuevoCertificado.setDetalle(certificadoService.llenarFormato(nuevoCertificado.getPredios(), nuevoCertificado.getSolicitante(), frep, nuevoCertificado.getCodigo(), nuevoCertificado.getPredioPropietarios()));
            }
        } catch (Exception e) {
            LOG.error("Procesar predios", e);
        }
    }

    private void setParroquia(CatPredio predio) {
        if (predio.getCatParroquia() == null) {
            CatParroquia parroquia = null;
            if (tempParroquias.containsKey(predio.getParroquia())) {
                parroquia = tempParroquias.get(predio.getParroquia());
            } else {
                parroquia = catastro.getCatParroquia(predio.getParroquia());
                tempParroquias.put(predio.getParroquia(), parroquia);
            }
            predio.setCatParroquia(parroquia);
        }
    }

    public void borrarDatos() {
        nuevoCertificado.setSeleccion(null);
        nuevoCertificado.setSeleccionados(null);
    }

    public void abrirDialogo() {
        String dgl = "";
        if (nuevoCertificado.getTipoConsulta() == 1) {
            dgl = "/resources/dialog/predios";
        } else {
            dgl = "/resources/dialog/Ciudadanos";
        }
        mostrarDialogo(dgl);
    }

    public void procesarPredios(SelectEvent event) {
        try {
            if (event.getObject() instanceof CiuCiudadano) {
                CiuCiudadano ciudadano = (CiuCiudadano) event.getObject();
                if (ciudadano == null) {
                    return;
                }
                nuevoCertificado.setCiuRuc(ciudadano.getCiuCedRuc());
                nuevoCertificado.setPetNombres(ciudadano.getCiuNombreCompleto());
                nuevoCertificado.setPetIdentificacion(ciudadano.getCiuCedRuc());
                nuevoCertificado.setPredioPropietarios(this.catastro.getPropietarios(ciudadano.getCiuCedRuc()));

                if (!Utils.isNotEmpty(nuevoCertificado.getPredioPropietarios())) {
                    CatPredioPropietario aux = new CatPredioPropietario();
                    aux.setCiuCedRuc(ciudadano.getCiuCedRuc());
                    aux.getExtras().setNombresCompletos(ciudadano.getCiuNombreCompleto());
                    aux.getExtras().setOtros("");
                    aux.setId(Double.valueOf(Math.random() * 100).longValue());
                    nuevoCertificado.getPredioPropietarios().add(aux);
                    Persona p = new Persona();
                    p.setNumIdentificacion(ciudadano.getCiuCedRuc());
                    p.setNombreCompleto(ciudadano.getCiuNombreCompleto());
                    nuevoCertificado.setSolicitante(p);
                }

                if (nuevoCertificado.getFrep().getId().intValue() == 2) {
                    Persona p = new Persona();
                    p.setNumIdentificacion(ciudadano.getCiuCedRuc());
                    p.setNombreCompleto(ciudadano.getCiuNombreCompleto());
                    nuevoCertificado.setSolicitante(p);
                    nuevoCertificado.setCpp(nuevoCertificado.getPredioPropietarios().stream().filter(predio -> predio.getCiuCedRuc().equalsIgnoreCase(p.getNumIdentificacion()))
                            .collect(Collectors.toList()).get(0));
                }
                llenarPredio(ciudadano.getCiuCedRuc(), ciudadano);
                nuevoCertificado.setPredioPropietarios(limpiarRepetidosPP(nuevoCertificado.getPredioPropietarios()));
            } else {

                List<CatPredio> p = (List<CatPredio>) event.getObject();
                List<CatPredio> temp = new ArrayList<>();

                for (CatPredio catPredio : p) {
                    setParroquia(catPredio);

                    if (Utils.isNotEmpty(catPredio.getCatPredioPropietarioCollection())) {
                        for (CatPredioPropietario pp : catPredio.getCatPredioPropietarioCollection()) {
                            boolean equals = false;
                            if (Utils.isNotEmpty(nuevoCertificado.getPredioPropietarios())) {
                                for (CatPredioPropietario pps : nuevoCertificado.getPredioPropietarios()) {
                                    equals = pps.getCiuCedRuc().equals(pp.getCiuCedRuc());
                                }
                            }
                            if (!equals) {
                                nuevoCertificado.getPredioPropietarios().add(pp);
                            }
                        }
                    }

                    if (!nuevoCertificado.getPredios().contains(catPredio)) {
                        if (!catPredio.getFichaMadre()) {
                            temp.add(catPredio);
                        }
                    }
                }
                if (nuevoCertificado.getFrep().getId() == 2l) {
                    nuevoCertificado.setCpp(Utils.get(p.get(0).getCatPredioPropietarioCollection(), 0));
                } else {
                    nuevoCertificado.setSeleccion(p.get(0));
                    Utils.isNotEmpty(nuevoCertificado.getSeleccion().getCatPredioPropietarioCollection());
                    nuevoCertificado.setPredioPropietarios(limpiarRepetidosPP(nuevoCertificado.getSeleccion().getCatPredioPropietarioCollection()));
                    CatPredioPropietario propietario = Utils.get(nuevoCertificado.getSeleccion().getCatPredioPropietarioCollection(), 0);
                    if (propietario != null) {
                        nuevoCertificado.setCiuRuc(propietario.getCiuCedRuc());
                        nuevoCertificado.setPetNombres(propietario.getExtras().getNombresCompletos());
                        nuevoCertificado.setPetIdentificacion(propietario.getCiuCedRuc());
                    }
                }
                nuevoCertificado.setPredios(Utils.verificarRepetidos(new ArrayList<>(), nuevoCertificado.getPredios(), temp, 0));

                if (Utils.isNotEmpty(nuevoCertificado.getPredioPropietarios())) {
                    for (CatPredioPropietario cpp : nuevoCertificado.getPredioPropietarios()) {
                        llenarPredio(cpp.getCiuCedRuc(), null);
                    }
                }
            }
            procesarAcciones(nuevoCertificado.getPredios());
            FormatoReporte frep = nuevoCertificado.getFrep();
            if (Utils.isEmpty(nuevoCertificado.getPredios()) && frep.getId().intValue() == 2) {
                System.out.println("Certificados sin bienes: " + frep.getId());
                frep = nuevoCertificado.getFaux();
            }
            String detalle = certificadoService.llenarFormato(nuevoCertificado.getPredios(), nuevoCertificado.getSolicitante(), frep, nuevoCertificado.getCodigo(), nuevoCertificado.getPredioPropietarios());
            nuevoCertificado.setDetalle(detalle);
        } catch (Exception e) {
            LOG.error("Procesar predios", e);
        }
    }

    public void llenarPredio(String ciRuc, CiuCiudadano en) {
        List<CatPredio> prediostemp = this.catastro.getPrediosSinMatrices(ciRuc, nuevoCertificado.getPredioPropietarios());

        if (Utils.isNotEmpty(prediostemp)) {
            System.out.println("\tPredio a llenar: " + prediostemp.size());
            for (CatPredio catPredio : prediostemp) {
                if (!catPredio.getFichaMadre()) {
                    if (!nuevoCertificado.getPredios().contains(catPredio)) {
                        Utils.isNotEmpty(catPredio.getCatPredioPropietarioCollection());
                        if (catPredio.getEstado().equalsIgnoreCase(EstadosPredio.ACTIVO)) {
                            setParroquia(catPredio);
                            procesarPorcentajePropietaro(catPredio);
                            try {
                                nuevoCertificado.getPredios().add(catPredio);
                            } catch (Exception e) {
                                List<CatPredio> list = new ArrayList<>(nuevoCertificado.getPredios());
                                list.add(catPredio);
                                nuevoCertificado.setPredios(list);
                            }
                        }
                    }
                }
            }
        }

        nuevoCertificado.setPredios(limpiarRepetidos(nuevoCertificado.getPredios()));
    }

    private void procesarPorcentajePropietaro(CatPredio catPredio) {
        if (Utils.isNotEmpty(catPredio.getCatPredioPropietarioCollection())) {
            for (CatPredioPropietario cppm : catPredio.getCatPredioPropietarioCollection()) {
                boolean esMunicipal = false;
                if (cppm.getCiuCedRuc().startsWith("10600002600")) {
                    esMunicipal = true;
                }
                if (esMunicipal) {
                    catPredio.setEsMunicipal(true);
                }
            }
        }
    }

    private List<CatPredioPropietario> limpiarRepetidosPP(Collection<CatPredioPropietario> predioPropietarios) {
        if (Utils.isEmpty(predioPropietarios)) {
            return null;
        }

        Map<String, CatPredioPropietario> pt = new HashMap<>();
        for (CatPredioPropietario propietario : predioPropietarios) {
            pt.put(propietario.getCiuCedRuc(), propietario);
        }
        List<CatPredioPropietario> prediosT = new ArrayList<>();
        for (Map.Entry<String, CatPredioPropietario> propietario : pt.entrySet()) {
            prediosT.add(propietario.getValue());
        }
        return prediosT;
    }

    private List<CatPredio> limpiarRepetidos(List<CatPredio> predios) {
        if (Utils.isEmpty(predios)) {
            return null;
        }
        Map<Long, CatPredio> pt = new HashMap<>();
        for (CatPredio predio : predios) {
            pt.put(predio.getId(), predio);
        }
        List<CatPredio> prediosT = new ArrayList<>();
        for (Map.Entry<Long, CatPredio> catPredio : pt.entrySet()) {
            prediosT.add(catPredio.getValue());
        }
        return prediosT;
    }

    public void sumarPlusvalias() {
        nuevoCertificado.setAvaluoPlussolar(Utils.inicializarDecimal(nuevoCertificado.getAvaluoPlussolar()));
        nuevoCertificado.setAvaluoPlusconstruccion(Utils.inicializarDecimal(nuevoCertificado.getAvaluoPlusconstruccion()));
        nuevoCertificado.setAvaluoPluObraComplement(Utils.inicializarDecimal(nuevoCertificado.getAvaluoPluObraComplement()));
        nuevoCertificado.setAvaluoPlusmunicipal((nuevoCertificado.getAvaluoPlussolar().add(nuevoCertificado.getAvaluoPlusconstruccion()).add(nuevoCertificado.getAvaluoPluObraComplement())));

        JsfUtil.update("frmplusvalia:tot_plusvalia");
    }

    public void guardarPlusvalia() {
        if (nuevoCertificado.getSeleccion() != null) {
            nuevoCertificado.getSeleccion().setAvaluoPlussolar(nuevoCertificado.getAvaluoPlussolar());
            nuevoCertificado.getSeleccion().setAvaluoPluObraComplement(nuevoCertificado.getAvaluoPluObraComplement());
            nuevoCertificado.getSeleccion().setAvaluoPlusconstruccion(nuevoCertificado.getAvaluoPlusconstruccion());
            nuevoCertificado.getSeleccion().setAvaluoPlusmunicipal(nuevoCertificado.getAvaluoPlusmunicipal());
            nuevoCertificado.getPredios().addAll(Arrays.asList(nuevoCertificado.getSeleccion()));
            this.generarCertificado("CERTIFICADO DE AVALUO ACTUALIZADO");
            JsfUtil.executeJS("PF('dlgPlusvalia').hide()");

        }
    }

    public void eliminar(CatPredio cp) {
        if (cp != null) {
            nuevoCertificado.getPredios().remove(cp);
        }
    }

    public void onRowSelectPredios(SelectEvent event) {
        if (nuevoCertificado.getFacturado()) {
            if (nuevoCertificado.getCountFactura() != null && Utils.isNotEmpty(nuevoCertificado.getSeleccionados())) {
                if (nuevoCertificado.getSeleccionados().size() == nuevoCertificado.getCountFactura()) {
                    this.setBtnDisabled(false);
                    JsfUtil.addInformationMessage("!Informacion", "El numero de certificados pagados es igual a los predios seleccionados.");
                } else if (nuevoCertificado.getSeleccionados().size() > nuevoCertificado.getCountFactura()) {
                    JsfUtil.addWarningMessage("!Error", "Los predios seleccionados es mayor a los certificados pagados.");
                    this.setBtnDisabled(true);
                    try {
                        System.out.println("Index of " + nuevoCertificado.getSeleccionados().indexOf(event.getObject()));
                        boolean remove = nuevoCertificado.getSeleccionados().remove((CatPredio) event.getObject());
                        System.out.println("Removido " + remove);
                    } catch (Exception e) {
                        System.out.println("Error el remover objecto en certificado onRowSelectPredios: \n " + e.getMessage());
                    }
                }
            }
        }
    }

    private void procesarAcciones(List<CatPredio> predios) {
        try {
            if (Utils.isNotEmpty(predios)) {
                if (nuevoCertificado.getCpp() != null) {
                    for (CatPredio predio : predios) {
                        if (Utils.isNotEmpty(predio.getCatPredioPropietarioCollection())) {
                            for (CatPredioPropietario cpp : predio.getCatPredioPropietarioCollection()) {
                                if (cpp.getCiuCedRuc().equals(nuevoCertificado.getCpp().getCiuCedRuc()) && cpp.getEstado().equalsIgnoreCase("A")) {
                                    boolean tieneAccionistas = cpp.getPorcentajePosecion().compareTo(BigDecimal.valueOf(100)) < 0;
                                    if (cpp.getPorcentajePosecion() == null) {
                                        cpp.setPorcentajePosecion(BigDecimal.valueOf(100.00));
                                    }
                                    predio.setAmri(cpp.getPorcentajePosecion());
                                    if (tieneAccionistas) {
                                        setearPorcetajeCorresponde(predio, cpp);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Seteamos el 100% de las acciones cuando no se selecciona nada
                    BigDecimal procentajePosecion = BigDecimal.valueOf(100.00);
                    for (CatPredio predio : predios) {
                        if (predio.getAmri() == null) {
                            predio.setAmri(procentajePosecion);
                        }
                    }
                }
            }
        } catch (Exception e) {
            LOG.error(nuevoCertificado.getCodigo(), e);
        }
    }

    private void setearPorcetajeCorresponde(CatPredio predio, CatPredioPropietario cpp) {
        predio.setAvaluoSolar(Utils.inicializarDecimal(predio.getAvaluoSolar()));
        predio.setAvaluoObraComplement(Utils.inicializarDecimal(predio.getAvaluoObraComplement()));
        predio.setAvaluoConstruccion(Utils.inicializarDecimal(predio.getAvaluoConstruccion()));
        predio.setAvaluoMunicipal(Utils.inicializarDecimal(predio.getAvaluoMunicipal()));
        if (cpp != null) {
            if (cpp.getPorcentajePosecion().compareTo(BigDecimal.valueOf(100)) < 0) {
                BigDecimal avaluoMunicipalProporcional = predio.getAvaluoMunicipal().multiply(cpp.getPorcentajePosecion(), MathContext.DECIMAL32).divide(BigDecimal.valueOf(100.00), MathContext.DECIMAL32);
                System.out.println("\tProcesando acciones del propietario Seleccionado: " + cpp.getPorcentajePosecion() + "avaluoMunicipalProporcional: " + avaluoMunicipalProporcional);
                predio.setAvaluoMunicipalProporcional(avaluoMunicipalProporcional);
            }
        }
    }

    public void showPdfFirmado(FirmaElectronica event) {
        if (event.getArchivoFirmado() != null) {
            String rutaFile = SisVars.rutaRepotiorioArchivo + "certificados/";
            if (SisVars.enviarCertificado) {
                Correo correo = new Correo();
                correo.setDestinatario("navarroangelr@gamil.com");
                correo.setAsunto("Emisión de certificado " + nuevoCertificado.getNombreCert());
                correo.setMensaje("Se ha generado un ertifiado de " + nuevoCertificado.getNombreCert() + " a pedido de " + nuevoCertificado.getPetNombres() + "\n\n\n" + "Este correo solo en informativo.");
                this.ib.enviarCorreo(correo);
            }
            ss.agregarParametro("download", Boolean.FALSE);
            ss.setNombreDocumento(event.getArchivoFirmado().replaceFirst("ar_", rutaFile));
            JsfUtil.redirectNewTab(SisVars.urlbase + "ViewSystemDocs");
        } else {
            System.out.println("No se encontro archivo firmado " + event);
            JsfUtil.addErrorMessage("Certificado", "No se encontro archivo.");
        }
    }

    public void imprimirCertificado() {
        // Validaciones iniciales antes de generar el certificado
        if (nuevoCertificado.getFrep() == null) {
            return;
        }
        if (Utils.isEmpty(nuevoCertificado.getPredios()) && nuevoCertificado.getFrep().getId().intValue() != 2) {
            return;
        }
        if (Utils.isEmpty(nuevoCertificado.getPredios())) {
            nuevoCertificado.setPredios(null);
        }

        List<CatPredio> predios = null;
        switch (nuevoCertificado.getFrep().getId().intValue()) {
            case 1: // Avaluo es de un predio
                if (nuevoCertificado.getCertificadoAvaluoIndividual()) {
                    if (nuevoCertificado.getSeleccion() != null) {
                        predios = Arrays.asList(nuevoCertificado.getSeleccion());
                    }
                    if (Utils.isEmpty(predios) && nuevoCertificado.getPredios().size() == 1) {
                        predios = nuevoCertificado.getPredios();
                    }
                    if (Utils.isEmpty(predios)) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe seleccionar un predio.");
                        return;
                    }
                } else {
                    if (Utils.isEmpty(nuevoCertificado.getSeleccionados())) {
                        com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe seleccionar los predios que desea generar el certificado.");
                        return;
                    }
                    nuevoCertificado.setSeleccion(nuevoCertificado.getSeleccionados().get(0));
                    nuevoCertificado.getSeleccionados().remove(nuevoCertificado.getSeleccion());
                    predios = new ArrayList<>(Arrays.asList(nuevoCertificado.getSeleccion()));
                    System.out.println("Cuantos hay seleccionado " + nuevoCertificado.getSeleccionados().size());
                }
                nuevoCertificado.setPredios(predios);
                System.out.println("Predios a procesar en ficha catasral: " + (predios.size()));
                this.generarCertificado("CERTIFICADO DE AVALÚOS Y CATASTROS");
                break;
            case 2: // Bienes todos los predios
                System.out.println("-- > seleccion " + nuevoCertificado.getSeleccion() + " predios " + (nuevoCertificado.getPredios() == null ? 0 : nuevoCertificado.getPredios().size()));
                this.generarCertificado("CERTIFICADO DE PROPIEDADES CATASTRADAS");
                break;
            case 3: // Ficha catastral solo un predio
                if (nuevoCertificado.getSeleccion() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe seleccionar un predio.");
                    return;
                }
                List<CatPredio> list = new ArrayList<>(nuevoCertificado.getPredios());
                nuevoCertificado.getPredios().clear();
                nuevoCertificado.getPredios().add(nuevoCertificado.getSeleccion());
                this.generarCertificado("FICHA CATASTRAL");
                nuevoCertificado.setPredios(list);
                break;
            case 4: // Certificado de plusvalia solo un predio
                if (nuevoCertificado.getPredios().size() > 1 && nuevoCertificado.getSeleccion() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe seleccionar un predio.");
                    return;
                }

                if (nuevoCertificado.getSeleccion() != null) {

                    if (nuevoCertificado.getSeleccion().getAvaluoPlussolar() != null) {
                        nuevoCertificado.setAvaluoPlussolar(nuevoCertificado.getSeleccion().getAvaluoPlussolar());
                    } else {
                        nuevoCertificado.setAvaluoPlussolar(BigDecimal.ZERO);
                    }

                    if (nuevoCertificado.getSeleccion().getAvaluoPlusconstruccion() != null) {
                        nuevoCertificado.setAvaluoPlusconstruccion(nuevoCertificado.getSeleccion().getAvaluoPlusconstruccion());
                    } else {
                        nuevoCertificado.setAvaluoPlusconstruccion(BigDecimal.ZERO);
                    }

                    if (nuevoCertificado.getSeleccion().getAvaluoPluObraComplement() != null) {
                        nuevoCertificado.setAvaluoPluObraComplement(nuevoCertificado.getSeleccion().getAvaluoPluObraComplement());
                    } else {
                        nuevoCertificado.setAvaluoPluObraComplement(BigDecimal.ZERO);
                    }

                    if (nuevoCertificado.getSeleccion().getAvaluoPlusmunicipal() != null) {
                        nuevoCertificado.setAvaluoPlusmunicipal(nuevoCertificado.getSeleccion().getAvaluoPlusmunicipal());
                    } else {
                        nuevoCertificado.setAvaluoPlusmunicipal(BigDecimal.ZERO);
                    }

                    JsfUtil.executeJS("PF('dlgPlusvalia').show()");
                    JsfUtil.update("frmplusvalia");
                }
                break;
            case 19:
                this.generarCertificado(nuevoCertificado.getFrep().getCodigo());
                break;
            default:
                if (nuevoCertificado.getFrep().getId() == 9L) {
                    if (Boolean.TRUE.equals(nuevoCertificado.getSeleccion().getPropiedadHorizontal())) {
                        if (Utils.isEmpty(nuevoCertificado.getSeleccion().getCatPredioEdificacionCollection())) {
                            Collection<CatPredioEdificacion> edificacions = this.catastro.getEdificacionesPhs(new CatPredio(nuevoCertificado.getSeleccion().getPredioRaiz().longValue()), nuevoCertificado.getSeleccion().getBloque());
                            nuevoCertificado.getSeleccion().setCatPredioEdificacionCollection(edificacions);
                        } else {
                            System.out.println("\tPredio ph tiene bloques ");
                        }
                    }
                }
                if (nuevoCertificado.getPredios().size() > 1 && nuevoCertificado.getSeleccion() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe seleccionar un predio.");
                    return;
                }
                if (nuevoCertificado.getSeleccion() == null) {
                    com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe seleccionar un predio.");
                    return;
                }
                nuevoCertificado.setPredios(Arrays.asList(nuevoCertificado.getSeleccion()));
                this.generarCertificado(nuevoCertificado.getFrep().getCodigo());
                break;
        }
        boolean esMunicipal = false;
        if (nuevoCertificado.getPetIdentificacion().startsWith("10600002600")) {
            esMunicipal = true;
        }
        System.out.println("Es municipal " + esMunicipal);
        if (!esMunicipal) {
            nuevo();
        }
    }

    private void generarCertificado(String nombreCertificado) {
        Integer count = 80;
        try {
            if (nombreCertificado == null) {
                JsfUtil.addErrorMessage("Error", "Debe seleccionar un nombre certificado.");
                return;
            }
            if ("".equalsIgnoreCase(nombreCertificado.trim())) {
                JsfUtil.addErrorMessage("Error", "Debe seleccionar un nombre certificado.");
                return;
            }

            FormatoReporte frep = nuevoCertificado.getFrep();
            if (Utils.isEmpty(nuevoCertificado.getPredios()) && frep.getId().intValue() == 2) {
                frep = nuevoCertificado.getFaux();
            }
            String reporte = frep.getReporte();
            System.out.println("\t//frep.getReporte()>>>" + reporte + " certificadoAvaluoIndividual " + nuevoCertificado.getCertificadoAvaluoIndividual() + " tipo " + nuevoCertificado.getFrep().getId());
            nuevoCertificado.setNombreCert(nombreCertificado);
            nuevoCertificado.setClavesPredios("");
            if (Utils.isNotEmpty(nuevoCertificado.getPredios())) {
                nuevoCertificado.setClavesPredios(" /Claves catastrales/");
                nuevoCertificado.getPredios().forEach((predio) -> {
                    nuevoCertificado.setClavesPredios(nuevoCertificado.getClavesPredios() + predio.getClaveCat() + "/");
                    predio.setAnioCatastro(this.ib.findAnioCatastro(predio.getId()));
                    if (predio.getAnioCatastro() == null || predio.getAnioCatastro() == 0) {
                        predio.setAnioCatastro(Utils.getAnio(predio.getInstCreacion()));
                    }
                    if (predio.getAnioCatastro() > 2017 && predio.getPredioRaiz() != null) {
                        predio.setAnioCatastroMatriz(this.ib.findAnioCatastro(predio.getPredioRaiz().longValue()));
                    }
                });
                nuevoCertificado.setClavesPredios(nuevoCertificado.getDetalle() + nuevoCertificado.getClavesPredios());
            }
            try {
                cert = new CatCertificadoAvaluo();
                cert.setFormato(nuevoCertificado.getFrep());
                cert.setIdentificacion(nuevoCertificado.getPetIdentificacion() + "/" + nuevoCertificado.getPetNombres());
                cert.setDetalle(nuevoCertificado.getDetalle());
//                cert.setCodigoActual(nuevoCertificado.getClavesPredios());
//                cert.setFecAct(new Date());
                cert.setUsuario(sess.getNameUser());
                cert.setFecha(new Date());
                cert.setEstado(true);

                if (nuevoCertificado.getFrep().getGeneraCobro()) {
                    cert.setNumCert(catastro.getNumCertificado());
                    if (cert.getNumCert() == null) {
                        JsfUtil.addErrorMessage("Error", "No se pudo generar el certificado, cierre sesión y vuelva ingresar.");
                        return;
                    }

                    String claveCatastral;

                    if (Utils.isNotEmpty(nuevoCertificado.getPredios())) {
                        claveCatastral = nuevoCertificado.getPredios().get(0).getClaveCat();
                    } else {
                        claveCatastral = null;
                    }

                    certificadoService.cambiarEstadoFacturaRentas(claveCatastral, cert.getNumCert(), nuevoCertificado.getPetIdentificacion(), nuevoCertificado.getIdFact());
                }
//                cert.setCodigo(nuevoCertificado.getCodigo());
//                cert.setCodigoAnterior(Utils.toJson(nuevoCertificado.cloneCertificado()));
                count++;
                cert = manager.persist(cert);
            } catch (Exception e) {
                LOG.error("Guardado de certificado", e);
            }

            ss.instanciarParametros();
            if (reporte.equalsIgnoreCase("bienes-2")) {
                reporte = "bienesMod";
            }
            ss.setNombreReporte(reporte);

            if (nombreCertificado.equals("CERTIFICADO DE AVALUO ACTUALIZADO")) {
                manager.persist(nuevoCertificado.getPredios().get(0));
            }
            ss.setNombreSubCarpeta("/catastro/certificados/");
            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.logoReportes));
            ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
            ss.agregarParametro("LOGO_FOOTER", footer);
            ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
            ss.agregarParametro("NOMBRE_CERTIFICADO", nombreCertificado);
            ss.agregarParametro("DETALLE", nuevoCertificado.getDetalle());
            ss.agregarParametro("USUARIO", cert.getUsuario());
            ss.agregarParametro("FECHA", cert.getFecha());
            ss.agregarParametro("NUM_CERTIFICADO", cert.getNumCert());
            ss.agregarParametro("PETIDOR", nuevoCertificado.getPetNombres());
            ss.agregarParametro("PERTIDOR_IDNT", nuevoCertificado.getPetIdentificacion());
            ss.agregarParametro("CODIGO", cert.getId());
            ss.agregarParametro("ANIO", nuevoCertificado.getAnioValorizacion());
            ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
            ss.agregarParametro("FUNCIONARIO", sess.getNombrePersonaLogeada());
            ss.agregarParametro("DOMINIO_VALIDACION", SisVars.urlDominioValidacion);
            ss.agregarParametro("VALIDO", nuevoCertificado.getRadicado() != null);
            ss.setSaveFile(true);
            ss.setTieneDatasource(Boolean.FALSE);
            if (!nombreCertificado.equals("CERTIFICADO EDAD DE CONSTRUCCION")) {
                System.out.println("\t predios >>>" + nuevoCertificado.getPredios());
                ss.setDataSource(nuevoCertificado.getPredios());
            }
            if (nuevoCertificado.getBloqueSeleccionado() != null) {
                if (nuevoCertificado.getFrep().getCodigo().equalsIgnoreCase("valorEdificacion")) {
                    nuevoCertificado.getSeleccion().setAreaDeclaradaConst(nuevoCertificado.getBloqueSeleccionado().getAreaBloque());
                    nuevoCertificado.setPredios(Arrays.asList(nuevoCertificado.getSeleccion()));
                }
            }
            // SI NO ES CERTIFICADO DE AVALUO INDIVIDUAL AGREGAMOS LOS OTROS CERTIFICADOS
            count = procesarCertificadoMasivoAval(nombreCertificado, reporte, count);
            // AGREGAMOS LOS DATOS DE LA FICHA CATASTRAL AL CERTIFICADO
            count = procesarCertificadoFichaPredial(nombreCertificado, count);
            // DATOS PARA CERTIFICADO DE EDAD DE CONSTRUCCION
            procesarCertificadoEdadConstruc(nombreCertificado);

            System.out.println("Habiltar firma " + SisVars.habilitarFirma + " Parametros " + ss.getParametros());
            showCerts = false;
            if (SisVars.habilitarFirma) {
                if (SisVars.habilitarFirmaAutomatica) {
                    if (claveFirma == null) {
                        JsfUtil.addErrorMessage("Firma Electronica", "Debe ingresar la clave de la firma");
                        return;
                    }
                }
                ss.setFirmarDoc(true);
                String rutaFile = SisVars.rutaRepotiorioArchivo + "certificados/";
                String certificado = rutaFile + reporte + "_" + Utils.dateFormatPattern("yyyyMMddHHmmssSSS", new Date()) + ".pdf";
                FirmaElectronica fe = Utils.clone(sess.getFirmaElectronica());
                fe.setArchivoFirmar(new File(certificado).getAbsolutePath());
                ss.setUrlSaveFile(fe.getArchivoFirmar());
                ss.addParametro("firmaElectronica", fe);
                ss.addParametro("imagenPDF", true);
                ss.setFirmarDoc(true);
                JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
                if (SisVars.habilitarFirmaAutomatica) {
                    fe.setClave(claveFirma);
                    fe.setMotivo("Firmado Electrónicamente por FirmaEC");
                    fe.setUrlQr("");
//                    fe.setNumeroPagina(1);
                    fe.setPalabraHasta(cert.getUsuario());
                    FirmaElectronica archivoGenerado = (FirmaElectronica) Utils.httpConsumerServicePost(fe, SisVars.wsFirmaEC + "firmaElectronica/generar", FirmaElectronica.class);
                    if (archivoGenerado != null) {
                        if (archivoGenerado.getArchivoFirmado() != null) {
                            System.out.println("Certificado correctamente");
                            showPdfFirmado(archivoGenerado);
                        } else {
                            System.out.println("No se puedo firmar el certificado");
                            JsfUtil.addInformationMessage("Archivo firmado", "No se puedo firmar el certificado");
                        }
                    }
                } else {
                    Utils.openDialog("/resources/dialog/dlgFirmaElectronica", null, "600", "60");
                }

            } else {
                ss.setFirmarDoc(false);
                JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
            }
            JsfUtil.update("mainForm");
            generado = Boolean.TRUE;
        } catch (Exception e) {
            LOG.error(null, e);
        }
    }

    private void procesarCertificadoEdadConstruc(String nombreCertificado) {
        if (nombreCertificado.equals("CERTIFICADO EDAD DE CONSTRUCCION")) {
            System.out.println("\tCertificado de construccion");
            ss.addParametro("nombreSubCarpeta", "/catastro/Ibarra");
            ss.addParametro("nombreReporte", "EdadConstruccion");
            ss.addParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
            System.out.println("seleccion.getClaveCat()" + nuevoCertificado.getSeleccion().getClaveCat());
            ss.agregarParametro("CODIGO", cert.getId());
            ss.addParametro("clave_predio", nuevoCertificado.getSeleccion().getClaveCat());
            ss.addParametro("system", sess.getNameUser());
            ss.agregarParametro("FUNCIONARIO", sess.getNombrePersonaLogeada());
            ss.addParametro("tramite", nuevoCertificado.getCodigo());
            ss.addParametro("FECHA", new Date());
            ss.agregarParametro("NUM_CERTIFICADO", cert.getNumCert());
            ss.addParametro("TITULO", SisVars.NOMBREMUNICIPIO);
            ss.addParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
            ss.addParametro("nombreCompletoUsuario", sess.getUsuario().getEnte().getNombreCompleto());
            ss.setImprimir(true);
        }
    }

    private Integer procesarCertificadoFichaPredial(String nombreCertificado, Integer count) {
        if (nombreCertificado.equals("FICHA CATASTRAL")) {
            Map<String, Object> reporteadd = new HashMap<>();
            reporteadd.put("nombreSubCarpeta", "/catastro/Ibarra");
            reporteadd.put("nombreReporte", "fichaMiduvi");

            CatPredio predio = nuevoCertificado.getPredios().get(0);
            if (predio != null) {
                String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                int numFotos = 1;
                List<FotoPredio> fotos = null;
                if (predio.getPredioRaiz() == null) {
                    fotos = manager.findAll(Querys.getFotosIdPredio, new String[]{"predio"}, new Object[]{predio.getId()});
                } else {
                    fotos = manager.findAll(Querys.getFotosIdPredio, new String[]{"predio"}, new Object[]{predio.getPredioRaiz().longValue()});
                }

                if (Utils.isNotEmpty(fotos)) {
                    fotos = fotos.subList(0, (fotos.size() < 4 ? fotos.size() : 4));
                    for (FotoPredio foto : fotos) {
                        switch (numFotos) {
                            case 1:
                                reporteadd.put("FachadaFrontal", omegaUploader.streamFile(foto.getFileOid()));
                                break;
                            case 2:
                                reporteadd.put("FachadaIzquierda", omegaUploader.streamFile(foto.getFileOid()));
                                break;
                            case 3:
                                reporteadd.put("FachadaDerecha", omegaUploader.streamFile(foto.getFileOid()));
                                break;
                            case 4:
                                reporteadd.put("FachadaPosterior", omegaUploader.streamFile(foto.getFileOid()));
                                break;
                        }
                        numFotos++;
                    }
                }
                reporteadd.put("predio", predio.getId());
                reporteadd.put("IMAGEN_PREDIO", geodataService.getUrlPredioImage(predio.getClaveCat(), predio.getPropiedadHorizontal()));

                reporteadd.put("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                reporteadd.put("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
                reporteadd.put("SUBREPORT_DIR_TITLE", path + "reportes/");
                reporteadd.put("SUBREPORT_DIR", path + "reportes/catastro/Ibarra/");
                ss.addParametrosReportes(reporteadd);
                int countEdif = 0;
                if (predio.getCatPredioEdificacionCollection() != null && !Utils.isEmpty(predio.getCatPredioEdificacionCollection())) {
                    System.out.println("\tAgregando construcciones en ficha predial");
                    String edificaciones = "";
                    for (CatPredioEdificacion edif : predio.getCatPredioEdificacionCollection()) {
                        count++;
                        countEdif++;
                        edificaciones += edif.getId().toString() + ",";
                        if ((countEdif % 4) == 0 || (predio.getCatPredioEdificacionCollection().size() - countEdif) == 0) {
                            edificaciones = edificaciones.substring(0, edificaciones.length() - 1);
                            reporteadd = new HashMap<>();
                            reporteadd.put("nombreSubCarpeta", "/catastro/Ibarra");
                            reporteadd.put("nombreReporte", "fichaMiduviBloques");
                            reporteadd.put("predio", predio.getId());
                            reporteadd.put("edificaciones", edificaciones);
                            ss.addParametrosReportes(reporteadd);
                            edificaciones = "";
                        }
                    }
                }

                ss.setAgregarReporte(true);
                ss.setImprimir(true);
                ss.getReportes().size();
            }
        }
        return count;
    }

    private Integer procesarCertificadoMasivoAval(String nombreCertificado, String reporte, Integer count) {
        if (nombreCertificado.equals("CERTIFICADO DE AVALÚOS Y CATASTROS") && !nuevoCertificado.getCertificadoAvaluoIndividual()) {
            Map<String, Object> temp = new HashMap<>();
            temp.putAll(ss.getParametros());
            System.out.println("Imprimiendo seleccionados: " + nuevoCertificado.getSeleccionados().size());
            for (CatPredio select : nuevoCertificado.getSeleccionados()) {
                System.out.println("Seleccionado: " + select.getId());
                if (!Objects.equals(select.getId(), nuevoCertificado.getPredios().get(0).getId())) {
                    System.out.println("Add Pos: " + select.getId());
                    Map<String, Object> reporteadd = new HashMap<>();
                    reporteadd.putAll(temp);
                    reporteadd.put("nombreSubCarpeta", "/catastro/certificados/");
                    reporteadd.put("nombreReporte", reporte);
                    String clavesPredios1 = " /Claves catastrales/";
                    clavesPredios1 += select.getClaveCat() + "/";
                    clavesPredios1 = nuevoCertificado.getDetalle() + clavesPredios1;
                    try {
                        CatCertificadoAvaluo cert1 = new CatCertificadoAvaluo();
                        cert1.setFormato(nuevoCertificado.getFrep());
                        cert1.setIdentificacion(nuevoCertificado.getPetIdentificacion() + "/" + nuevoCertificado.getPetNombres());
                        cert1.setDetalle(clavesPredios1);
                        cert1.setUsuario(sess.getNameUser());
                        cert1.setFecha(new Date());
                        if (nuevoCertificado.getFrep().getGeneraCobro()) {
                            cert1.setNumCert(catastro.getNumCertificado());
                            System.out.println("Generando certificados " + select.getClaveCat() + "-" + cert1.getNumCert());
                            certificadoService.cambiarEstadoFacturaRentas(select.getClaveCat(), cert1.getNumCert(), nuevoCertificado.getPetIdentificacion(), nuevoCertificado.getIdFact());
                        }
                        count++;
                        cert1.setEstado(true);
                        // GUARDAMOS EL CERTIFICADO
                        cert1 = manager.persist(cert1);
                        reporteadd.put("FECHA", cert1.getFecha());
                        reporteadd.put("NUM_CERTIFICADO", cert1.getNumCert());

                        reporteadd.put("CODIGO", cert1.getId());
//                            reporteadd.put("PORCENTAJE_POSESSION", porcentajePosecion);
                        reporteadd.put("DATASOURCE", Arrays.asList(select));
                        // AGREGAMOS CADA UNO DE LOS REPORTES
                        ss.addParametrosReportes(reporteadd);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            // INDICAMOS QUE VAMOS VAMOS A AGREGAR VARIOS REPORTES AL MISMO REPORTE
            if (Utils.isNotEmpty(nuevoCertificado.getSeleccionados()) && Utils.isNotEmpty(ss.getReportes())) {
                ss.getReportes().size();
                ss.setAgregarReporte(true);
            }
        }
        return count;
    }

    public void cambiarTipoBusqueda() {
        if (certificadoBienesMunicipal) {
            nuevoCertificado.setTipoConsulta(1);
        } else {
            nuevoCertificado.setTipoConsulta(2);
        }
    }

    public Boolean getShowCerts() {
        return showCerts;
    }

    public void setShowCerts(Boolean showCerts) {
        this.showCerts = showCerts;
    }

    public CreacionCertificado getNuevoCertificado() {
        return nuevoCertificado;
    }

    public void setNuevoCertificado(CreacionCertificado nuevoCertificado) {
        this.nuevoCertificado = nuevoCertificado;
    }

    public List<FormatoReporte> getFormatosReportes() {
        return formatosReportes;
    }

    public void setFormatosReportes(List<FormatoReporte> formatosReportes) {
        this.formatosReportes = formatosReportes;
    }

    public Boolean getGenerado() {
        return generado;
    }

    public void setGenerado(Boolean generado) {
        this.generado = generado;
    }

    public Boolean getBtnDisabled() {
        return btnDisabled;
    }

    public void setBtnDisabled(Boolean btnDisabled) {
        this.btnDisabled = btnDisabled;
    }

    public Boolean getCertificadoBienesMunicipal() {
        return certificadoBienesMunicipal;
    }

    public void setCertificadoBienesMunicipal(Boolean certificadoBienesMunicipal) {
        this.certificadoBienesMunicipal = certificadoBienesMunicipal;
    }
}
