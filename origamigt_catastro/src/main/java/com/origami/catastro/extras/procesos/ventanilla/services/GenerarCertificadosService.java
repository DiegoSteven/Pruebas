/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos.ventanilla.services;

import com.origami.app.config.SisVars;
import com.origami.catastro.extras.procesos.ventanilla.models.Persona;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.geo.GeodataService;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.servlet.ServletContext;
import net.sf.jasperreports.engine.JasperPrint;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador del facelet de certificados.
 *
 * @author Angel Navarro
 */
@Stateless(name = "generarCertificadosService")
@Dependent
public class GenerarCertificadosService implements Serializable {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(GenerarCertificadosService.class.getName());

    @Inject
    private Entitymanager manager;
    @Inject
    private CatastroServices catastro;
    @Inject
    private OmegaUploader omegaUploader;
    @Inject
    private UserSession sess;
    @Inject
    private ServletSession ss;
    @Inject
    private GeodataService geodataService;
    @Inject
    private ServiceDataBaseIb ib;
    private List<FormatoReporte> formatosReportes;
    private String footer;


    /**
     * Realiza la validación para cada uno de los diferentes certificados, y
     * llama al método donde se envian los parametros para el reporte y con el
     * nombre del reporte
     *
     * @return
     */
    public byte[] imprimirCertificado(ServletContext servletContext, boolean previsualizar, int idCertificado, CatPredio predio, Persona solicitante, String numTramite, String tipo) {

        List<CatPredio> predios = new ArrayList<>();
        FormatoReporte frep = null;
        try {
            Map<String, Object> pm = new HashMap<>();

            pm.put("estado", Boolean.TRUE);
            formatosReportes = manager.findObjectByParameterList(FormatoReporte.class, pm);
            frep = formatosReportes.stream().filter(f -> f.getId().intValue() == idCertificado).findFirst().get();
            footer = SisVars.sisLogo1.substring(0, SisVars.sisLogo1.length() - 6) + "-footer.png";
            if (predio != null) {
                predios.add(predio);
            }
            if (idCertificado == 2) {
                predios = llenarPredio(solicitante.getNumIdentificacion());

                if (Utils.isEmpty(predios)) {
                    frep = formatosReportes.stream().filter(f -> f.getId().intValue() == 5).findFirst().get();
                }
            }

        } catch (Exception e) {
            Logger.getLogger(GenerarCertificadosService.class.getName()).log(Level.SEVERE, null, e);
        }

        this.generarCertificado(predios, servletContext, frep, previsualizar, solicitante, numTramite);
        return generarArchivoCertificado(servletContext, tipo);
    }

    /**
     * Genera el certificado
     */
    private void generarCertificado(List<CatPredio> predios, ServletContext servletContext, FormatoReporte frep, boolean previsualizar, Persona solicitante, String numTramite) {

        // Verificar si existe un predio
        Collection<CatPredioPropietario> propietarios;
        if (Utils.isNotEmpty(predios)) {
            propietarios = predios.get(0).getCatPredioPropietarioCollection();
        } else {
            propietarios = null;
        }

        String detalle = this.llenarFormato(predios, solicitante, frep, numTramite, propietarios);
        String petIdentificacion = solicitante.getNumIdentificacion();
        String petNombres = solicitante.getNombreCompleto();
        String usuarioSolicitante = solicitante.getNumIdentificacion();
        String nombreCertificado = frep.getCodigo();
        switch (frep.getId().intValue()) {
            case 1: // Avalúo de un predio
                nombreCertificado = "CERTIFICADO DE AVALÚOS Y CATASTROS";
                break;
            case 2: // Bienes de un predio
                nombreCertificado = "CERTIFICADO DE PROPIEDADES CATASTRADAS";
                break;
            case 3: // Ficha catastral solo un predio
                nombreCertificado = "FICHA CATASTRAL";
                break;

            case 9: // Certificado de edad de la construcción
                // Si es PH
                if (Boolean.TRUE.equals(predios.get(0).getPropiedadHorizontal())) {
                    if (Utils.isEmpty(predios.get(0).getCatPredioEdificacionCollection())) {
                        Collection<CatPredioEdificacion> edificacions = catastro.getEdificacionesPhs(new CatPredio(predios.get(0).getPredioRaiz().longValue()), predios.get(0).getBloque());
                        predios.get(0).setCatPredioEdificacionCollection(edificacions);
                    } else {
                        System.out.println("\tPredio ph tiene bloques ");
                    }
                }
                break;
        }
        try {
            CatPredio predio = null;
            if (Utils.isNotEmpty(predios)) {
                predios.forEach(catPre -> {
                    if (Utils.isNotEmpty(catPre.getCatPredioPropietarioCollection())) {
                        for (CatPredioPropietario cppm : catPre.getCatPredioPropietarioCollection()) {
                            if (cppm.getCiuCedRuc().equals(petIdentificacion) && cppm.getEstado().equalsIgnoreCase("A")) {
                                if (cppm.getPorcentajePosecion() == null) {
                                    cppm.setPorcentajePosecion(BigDecimal.ZERO);
                                }
                                catPre.setAmri(cppm.getPorcentajePosecion());
                            }
                            if ("1060000260001".equalsIgnoreCase(cppm.getCiuCedRuc()) || "1060000260002".equalsIgnoreCase(cppm.getCiuCedRuc())) {
                                catPre.setEsMunicipal(true);
                            }
                        }
                    } else {
                        catPre.setAmri(BigDecimal.valueOf(100.00));
                    }
                    catPre.setAnioCatastro(this.ib.findAnioCatastro(catPre.getId()));
                    if (catPre.getAnioCatastro() == null || catPre.getAnioCatastro() == 0) {
                        catPre.setAnioCatastro(Utils.getAnio(catPre.getInstCreacion()));
                    }
                    if (catPre.getAnioCatastro() > 2017 && catPre.getPredioRaiz() != null) {
                        catPre.setAnioCatastroMatriz(this.ib.findAnioCatastro(catPre.getPredioRaiz().longValue()));
                    }
                    if (catPre.getAmri() == null) {
                        catPre.setAmri(BigDecimal.valueOf(100.00));
                    }
                });
                predio = predios.get(0);
            }
            CatCertificadoAvaluo cert = null;
            try {
                cert = new CatCertificadoAvaluo();
                cert.setFormato(frep);
                cert.setIdentificacion(petIdentificacion + "/" + petNombres);
                cert.setDetalle(detalle);
                if (Utils.isNotEmptyString(sess.getNameUser())) {
                    cert.setUsuario(sess.getNameUser());
                } else {
                    cert.setUsuario(usuarioSolicitante);
                }

                cert.setFecha(new Date());
                cert.setEstado(true);

                if (!previsualizar) {
                    cert.setNumCert(catastro.getNumCertificado());
                    if (cert.getNumCert() == null) {
                        JsfUtil.addErrorMessage("Error", "No se pudo generar el certificado, cierre sesión y vuelva ingresar.");
                        return;
                    }
                    cert = manager.persist(cert);
                } else {
                    cert.setNumCert(new BigInteger("0"));
                    cert.setId(0L);
                }
            } catch (Exception e) {
                LOG.log(Level.SEVERE, "Guardado de certificado", e);
            }

            String LOGO;
            String LOGO1;
            String SUBREPORT;
            if (servletContext != null) {
                LOGO = servletContext.getRealPath(SisVars.logoReportes);
                LOGO1 = servletContext.getRealPath(SisVars.sisLogo1);
                SUBREPORT = servletContext.getRealPath(SisVars.REPORTES + "/");
            } else {
                LOGO = JsfUtil.getRealPath(SisVars.logoReportes);
                LOGO1 = JsfUtil.getRealPath(SisVars.sisLogo1);
                SUBREPORT = JsfUtil.getRealPath(SisVars.REPORTES + "/");
            }


            ss.setNombreReporte(frep.getReporte());
//            ss.setSaveFile(Boolean.TRUE);
            ss.setNombreSubCarpeta("/catastro/certificados/");
            ss.agregarParametro("LOGO", LOGO);
            ss.agregarParametro("LOGO_1", LOGO1);
            ss.agregarParametro("LOGO_FOOTER", footer);
            ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
            ss.agregarParametro("NOMBRE_CERTIFICADO", nombreCertificado);
            ss.agregarParametro("DETALLE", detalle);
            ss.agregarParametro("FECHA", cert.getFecha());
            ss.agregarParametro("NUM_CERTIFICADO", cert.getNumCert());

            ss.agregarParametro("PETIDOR", petNombres);
            ss.agregarParametro("PERTIDOR_IDNT", petIdentificacion);
            ss.agregarParametro("CODIGO", cert.getId());
            ss.agregarParametro("ANIO", Utils.getAnio(new Date()));
            ss.agregarParametro("SUBREPORT_DIR", SUBREPORT);
            ss.agregarParametro("URL_DOMINIO", "https://ventanilladigital.ibarra.gob.ec/#/validarDocumentos?codigo="); // URL de ventanilla, debería ir en appProps
            ss.agregarParametro("VALIDO", false);
            ss.setTieneDatasource(Boolean.FALSE);
            if (!nombreCertificado.equals("CERTIFICADO EDAD DE CONSTRUCCION")) {
                ss.setDataSource(predios);
            }

            // AGREGAMOS LOS DATOS DE LA FICHA CATASTRAL AL CERTIFICADO
            if (nombreCertificado.equals("FICHA CATASTRAL")) {
                Map<String, Object> reporteadd = new HashMap<>();
                reporteadd.put("nombreSubCarpeta", "/catastro/Ibarra");
                reporteadd.put("nombreReporte", "fichaMiduvi");

                if (predio != null) {
                    String path;
                    if (servletContext != null) {
                        path = servletContext.getRealPath("/");
                    } else {
                        path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                    }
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

                    reporteadd.put("LOGO", LOGO);
                    reporteadd.put("LOGO2", LOGO1);
                    reporteadd.put("SUBREPORT_DIR_TITLE", path + "reportes/");
                    reporteadd.put("SUBREPORT_DIR", path + "reportes/catastro/Ibarra/");
                    ss.addParametrosReportes(reporteadd);
                    int countEdif = 0;
                    if (predio.getCatPredioEdificacionCollection() != null && !Utils.isEmpty(predio.getCatPredioEdificacionCollection())) {
                        String edificaciones = "";
                        for (CatPredioEdificacion edif : predio.getCatPredioEdificacionCollection()) {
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

            if (nombreCertificado.equals("CERTIFICADO EDAD DE CONSTRUCCION")) {
                ss.addParametro("nombreSubCarpeta", "/catastro/Ibarra");
                ss.addParametro("nombreReporte", "EdadConstruccion");
                ss.addParametro("LOGO", LOGO);
                ss.agregarParametro("CODIGO", cert.getId());
                ss.addParametro("clave_predio", predio.getClaveCat());
                ss.addParametro("system", sess.getNameUser());
                ss.addParametro("tramite", numTramite);
                ss.addParametro("FECHA", new Date());
                ss.agregarParametro("NUM_CERTIFICADO", cert.getNumCert());
                ss.addParametro("TITULO", SisVars.NOMBREMUNICIPIO);
                ss.addParametro("LOGO_1", LOGO1);
                ss.addParametro("nombreCompletoUsuario", sess.getUsuario().getEnte().getNombreCompleto());
                ss.setImprimir(true);
            }

            ss.setFirmarDoc(false);

        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    public String llenarNombres(Collection<CatPredioPropietario> props, Persona solicitante) {
        String propietarios = "";
        String textCed = " con el número de CED/RUC/PASP: ";
        if (Utils.isNotEmpty(props)) {
            if (solicitante == null) {
                int c = 1;
                for (CatPredioPropietario next : props) {
                    if (next.getId() != null) {
                        if (c > 1) {
                            propietarios = propietarios + " Y ";
                        }
                        if (next.getExtras() != null) {
                            next.getExtras().setCiudadano(this.ib.getCiudadano(next.getCiuCedRuc()));
                            if (next.getExtras().getCiudadano() != null) {
                                propietarios = propietarios + next.getExtras().getCiudadano().nombresCompletos() + textCed + next.getExtras().getCiudadano().getCiuCedRuc();
                            } else {
                                propietarios = propietarios + Utils.isEmpty(next.getExtras().getNombresCompletos()) + Utils.isEmpty(textCed) + Utils.isEmpty(next.getCiuCedRuc());
                            }
                            if (next.getExtras().getOtros() != null && !next.getExtras().getOtros().trim().isEmpty()) {
                                propietarios = propietarios + " " + Utils.isEmpty(next.getExtras().getOtros());
                            }
                        }
                        c++;
                    }
                }
                if (props.size() == 1) {
                    propietarios = propietarios.replace("Y ACCIONISTAS", "Y");
                }
            } else {
                int c = 1;
                for (CatPredioPropietario next : props) {
                    if (next.getId() != null) {
                        if (solicitante.getNumIdentificacion().equalsIgnoreCase(next.getCiuCedRuc())) {
                            if (c > 1) {
                                propietarios = propietarios + " Y ";
                            }
                            if (next.getExtras() != null) {
                                next.getExtras().setCiudadano(this.ib.getCiudadano(next.getCiuCedRuc()));
                                if (next.getExtras().getCiudadano() != null) {
                                    propietarios = propietarios + next.getExtras().getCiudadano().nombresCompletos() + textCed + next.getExtras().getCiudadano().getCiuCedRuc();
                                } else {
                                    propietarios = propietarios + Utils.isEmpty(next.getExtras().getNombresCompletos()) + Utils.isEmpty(textCed) + Utils.isEmpty(next.getCiuCedRuc());
                                }
                                if (next.getExtras().getOtros() != null && !next.getExtras().getOtros().trim().isEmpty()) {
                                    propietarios = propietarios + " " + Utils.isEmpty(next.getExtras().getOtros());
                                }
                            }
                            c++;
                        }
                    }
                }
                if (props.size() == 1) {
                    propietarios = propietarios.replace("Y ACCIONISTAS", "Y");
                }
            }
        }
        return propietarios;
    }

    public String llenarFormato(List<CatPredio> predios, Persona solicitante, FormatoReporte frep, String numTramite, Collection<CatPredioPropietario> propietarios) {
        String detalle = "";
        try {
            if (frep.getId().intValue() == 5) {
                String textCed = " con el número de CED/RUC/PASP: ";
                String petNombres = "";
                if (solicitante != null) {
                    petNombres = solicitante.getNombreCompleto() + textCed + solicitante.getNumIdentificacion();
                } else {
                    petNombres = "" + textCed + solicitante.getNumIdentificacion();
                    System.out.println("\tSolicitantes es null");
                }
                System.out.println("\tfrep.getFormato() " + frep.getFormato() + " petNombres " + petNombres);
                detalle = String.format(frep.getFormato(), SisVars.NOMBREMUNICIPIO, petNombres);
            } else {
                // Todos los formatos
                CatPredio predio = null;
                String ubicacion = "";
                if (Utils.isNotEmpty(predios)) {
                    predio = predios.get(0);
                    ubicacion = predio.getDireccionPredio();
                }
                detalle = frep.getFormato();
                if (detalle.contains(":nombreMunicipio")) {
                    detalle = detalle.replace(":nombreMunicipio", SisVars.NOMBREMUNICIPIO);
                }
                if (detalle.contains(":claveCat")) {
                    detalle = detalle.replace(":claveCat", predio == null ? "" : predio.getClaveCat());
                }
                if (detalle.contains(":ubicacion")) {
                    detalle = detalle.replace(":ubicacion", ubicacion);
                }
                if (detalle.contains(":propietario")) {
                    String nombrePropietarios = llenarNombres(propietarios, solicitante);
                    detalle = detalle.replace(":propietario", nombrePropietarios);
                }
                if (detalle.contains(":numTramite")) {
                    detalle = detalle.replace(":numTramite", numTramite);
                }
                if (detalle.contains(":parroquia")) {
                    detalle = detalle.replace(":parroquia", predio == null ? "" : predio.getCatParroquia().getDescripcion());
                }
                detalle.replace("\n", "<br/>");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return detalle;
    }

    public List<CatPredio> llenarPredio(String ciRuc) {

        List<CatPredio> prediostemp = this.catastro.getPrediosSinMatrices(ciRuc, null);
        List<CatPredio> predios = new ArrayList<>();

        if (Utils.isNotEmpty(prediostemp)) {
            for (CatPredio catPredio : prediostemp) {
                if (!catPredio.getFichaMadre()) {
                    if (!predios.contains(catPredio)) {
                        if (catPredio.getEstado().equalsIgnoreCase(EstadosPredio.ACTIVO)) {
                            catPredio.setCatParroquia(catastro.getCatParroquia(catPredio.getParroquia()));
                            if (catPredio.getAmri() == null) {
                                catPredio.setAmri(new BigDecimal(100.00));
                            }
                            if (catPredio.getAmri().doubleValue() < 100.00) {
                                procesarPorcentajePropietario(catPredio, ciRuc);
                            }
                            predios.add(catPredio);
                        }
                    }
                }
            }
        }
        predios = limpiarRepetidos(predios);
        return predios;
    }

    private void procesarPorcentajePropietario(CatPredio catPredio, String petIdentificacion) {
        if (Utils.isNotEmpty(catPredio.getCatPredioPropietarioCollection())) {
            for (CatPredioPropietario cppm : catPredio.getCatPredioPropietarioCollection()) {
                if (cppm.getCiuCedRuc().equals(petIdentificacion) && cppm.getEstado().equalsIgnoreCase("A")) {
                    if (cppm.getPorcentajePosecion() == null) {
                        cppm.setPorcentajePosecion(BigDecimal.valueOf(100.00));
                    }
                    catPredio.setAmri(cppm.getPorcentajePosecion());
                    if (catPredio.getAmri().doubleValue() < 100.00) {
                        setearPorcetajeCorresponde(catPredio, cppm);
                    }
                    System.out.println("    --> " + catPredio.getAmri());
                }
            }
        }
    }

    private void setearPorcetajeCorresponde(CatPredio predio, CatPredioPropietario cpp) {
        BigDecimal cienPorc = BigDecimal.valueOf(100.00);
        BigDecimal porcentajePosecion = cpp.getPorcentajePosecion();

        if (predio.getAvaluoSolar() == null) {
            predio.setAvaluoSolar(BigDecimal.ONE);
        }
        if (predio.getAvaluoSolar().compareTo(BigDecimal.ONE) > 0) {
            predio.setAvaluoSolar(predio.getAvaluoSolar().multiply(porcentajePosecion, MathContext.DECIMAL32).divide(cienPorc, MathContext.DECIMAL32));
        }
        if (predio.getAvaluoConstruccion() == null) {
            predio.setAvaluoConstruccion(BigDecimal.ONE);
        }
        if (predio.getAvaluoConstruccion().compareTo(BigDecimal.ONE) > 0) {
            predio.setAvaluoConstruccion(predio.getAvaluoConstruccion().multiply(porcentajePosecion, MathContext.DECIMAL32).divide(cienPorc, MathContext.DECIMAL32));
        }
        if (predio.getAvaluoObraComplement() == null) {
            predio.setAvaluoObraComplement(BigDecimal.ONE);
        }
        if (predio.getAvaluoObraComplement().compareTo(BigDecimal.ONE) > 0) {
            predio.setAvaluoObraComplement(predio.getAvaluoObraComplement().multiply(porcentajePosecion, MathContext.DECIMAL32).divide(cienPorc, MathContext.DECIMAL32));
        }
        if (predio.getAvaluoMunicipal() == null) {
            predio.setAvaluoMunicipal(BigDecimal.ONE);
        }
        if (predio.getAvaluoMunicipal().compareTo(BigDecimal.ONE) > 0) {
            predio.setAvaluoMunicipal(predio.getAvaluoMunicipal().multiply(porcentajePosecion, MathContext.DECIMAL32).divide(cienPorc, MathContext.DECIMAL32));
        }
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

    public byte[] generarArchivoCertificado(ServletContext servletContext, String tipoTramite) {
        Boolean mostrarFechaImpr = true;
        JasperPrint jasperPrint;
//        Connection conn = null;
//        try {
//            boolean esSolicitudCatastro = "TRAMITE_SOLICITUD_CATASTRO".equalsIgnoreCase(tipoTramite);
//
//            if ("bienes-2".equalsIgnoreCase(ss.getNombreReporte())) {
//                ss.setNombreReporte(esSolicitudCatastro ? "bienes-2NewManual" : "bienes-2New");
//            } else {
//                ss.setNombreReporte(esSolicitudCatastro ? "EdadConstruccionNewManual" : "EdadConstruccionNew");
//            }
//
//            String ruta;
//            if (servletContext != null) {
//                ruta = servletContext.getRealPath(rutaReporte(ss.getNombreReporte(), ss.getNombreSubCarpeta()));
//            } else {
//                ruta = JsfUtil.getRealPath(rutaReporte(ss.getNombreReporte(), ss.getNombreSubCarpeta()));
//            }
//
//            ss.addParametro("MOSTRAR_FECHA_IMPRESION", mostrarFechaImpr);
//
//            if (!ss.tieneParametro("SUBREPORT_DIR")) {
//                ss.addParametro("SUBREPORT_DIR", JsfUtil.getRealPath("/reportes/"));
//            }
//            if (ss.getDataSource() == null) {
//                conn = entityManagerService.getConnection();
//                jasperPrint = JasperFillManager.fillReport(ruta, ss.getParametros(), conn);
//            } else {
//                JRDataSource dataSource = new JRBeanCollectionDataSource(ss.getDataSource());
//                jasperPrint = JasperFillManager.fillReport(ruta, ss.getParametros(), dataSource);
//            }
//
//            if (ss.getAgregarReporte()) {
//                if (conn == null) {
//                    conn = entityManagerService.getConnection();
//                }
//                if (ss.getReportes() != null) {
//                    for (Map<String, Object> reporte : ss.getReportes()) {
//                        if (servletContext != null) {
//                            ruta = servletContext.getRealPath(rutaReporte((String) reporte.get("nombreReporte"), (String) reporte.get("nombreSubCarpeta")));
//                        } else {
//                            ruta = JsfUtil.getRealPath(rutaReporte((String) reporte.get("nombreReporte"), (String) reporte.get("nombreSubCarpeta")));
//                        }
//                        JasperPrint jasperPrint2;
//                        if (reporte.containsKey("DATASOURCE")) {
//                            jasperPrint2 = JasperFillManager.fillReport(ruta, reporte, new JRBeanCollectionDataSource((Collection<?>) reporte.get("DATASOURCE")));
//                        } else {
//                            if (conn == null) {
//                                conn = entityManagerService.getConnection();
//                                reporte.put("REPORT_CONNECTION", conn);
//                            }
//                            jasperPrint2 = JasperFillManager.fillReport(ruta, reporte, conn);
//                        }
//                        if (jasperPrint2.getPages() != null && jasperPrint2.getPages().size() > 0) {
//                            jasperPrint2.getPages().forEach(pg -> {
//                                jasperPrint.addPage(pg);
//                            });
//                        }
//                    }
//                }
//            }
//
//            return JasperExportManager.exportReportToPdf(jasperPrint);
//
//        } catch (JRException e) {
//            throw new RuntimeException(e);
//        }
        return null;
    }

    private String rutaReporte(String nombreReporte, String nombreSubCarpeta) {
        if (nombreSubCarpeta == null) {
            return "//reportes//" + nombreReporte + ".jasper";
        } else {
            return "//reportes//" + nombreSubCarpeta + "//" + nombreReporte + ".jasper";
        }
    }


    public Boolean cambiarEstadoFacturaRentas(String claveCat, BigInteger numCert, String petIdentificacion, Integer idFact) {
        System.out.println("Cambiar estado Factura" + idFact);
        if (idFact != null) {
            System.out.println("Actualizando fac" + idFact);
            String update = "UPDATE rentas.ren_bandeja_especies SET be_estado = 'I', " + "be_contribuyente = ?, be_clave_catastral = ?, " + "be_usuario_imprime = ?, be_numero_copia = ?,be_fecha_imprime=cast(? as date) " + "WHERE be_id = " + idFact;
            try {
                AclUser user = manager.find(AclUser.class, sess.getUserId());
                return manager.executeNativeQuery(update, new Object[]{petIdentificacion, claveCat, (user.getUsuarioSigm() == null ? sess.getNameUser() : user.getUsuarioSigm()), numCert, Utils.dateFormatPattern("yyyy-MM-dd", new Date())});
            } catch (Exception e) {
                System.out.println("Error el actualizar factura cambiarEstadoFacturaRentas: " + e.getMessage());
            }
            System.out.println("Siguiente Fact: " + idFact);
        } else {
            System.out.println("No se puedo cambiar el estado de la factura del certificado... cambiarEstadoFacturaRentas");
        }
        return false;
    }

    public Integer getIdFact(String codigo) {
        String sqlGetId = "SELECT be_id as id FROM rentas.ren_bandeja_especies " + "WHERE (be_contribuyente_facrtua= '%s' OR be_factura= '%s') AND " + "(be_estado='F' OR be_estado='X') AND be_especie=6 LIMIT 1";
        Integer id = (Integer) manager.getNativeQuery(String.format(sqlGetId, codigo, codigo));
        if (id != null) {
            return id;
        } else {
            System.out.println("No se puedo obtener el id de la especie usuario " + this.sess.getNameUser());
        }
        return null;
    }

}
