/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans.component;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.CtlgItem;
import com.modulo.catastro.entities.Expropiaciones;
import com.modulo.catastro.entities.ExpropiacionesDetalle;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.geotx.model.CtAreasAfectacion;
import com.origami.catastro.extras.geotx.model.CtSectoresValor;
import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.geo.CtEjesValor;
import com.origami.sgm.models.OperacionesMatematicas;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class ExpropiacionView implements Serializable {

    /**
     *
     */
    private static final Logger LOG = Logger.getLogger(ExpropiacionView.class.getName());

    /**
     *
     */
    @Inject
    private CatastroServices catast;
    @Inject
    private ServiceDataBaseIb dataBaseIb;

    /**
     *
     */
    @Inject
    private Entitymanager manager;

    @Inject
    private ServletSession ss;

    /**
     *
     */
    private Boolean nuevo;

    /**
     *
     */
    private Expropiaciones expropiacion;

    /**
     *
     */
    private String idCatPredioBloq;

    /**
     *
     */
    private String idPredio;

    /**
     *
     */
    private String esNuevo;

    /**
     *
     */
    private String ver;

    /**
     *
     */
    private Boolean esVer;

    /**
     *
     */
    @Inject
    private UserSession us;

    private PredioAllService predioGraficoServ;
    private ExpropiacionesDetalle detalle;
    private ResultadoProceso rubro;
    private List<CtAreasAfectacion> listAreaAfect;
    private Converter<ResultadoProceso> converterRp = new Converter<ResultadoProceso>() {
        @Override
        public ResultadoProceso getAsObject(FacesContext context, UIComponent component, String value) {
            if (value == null) {
                return null;
            }
            if (value.trim().length() <= 0) {
                return null;
            }
            List<ResultadoProceso> catalogo = bucarCatalogo();
            if (catalogo == null) {
                return null;
            }
            ResultadoProceso get = catalogo.get(catalogo.indexOf(new ResultadoProceso(Integer.valueOf(value))));
            return get;
        }

        @Override
        public String getAsString(FacesContext context, UIComponent component, ResultadoProceso value) {
            if (value == null) {
                return null;
            }
            return value.getId() + "";
        }
    };

    /**
     * La carga Incial de esta metodo esta sobreescrito en la BloquesIbarra.
     */
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                nuevo = Boolean.valueOf(esNuevo);
                esVer = Boolean.valueOf(ver);
                if (nuevo) {
                    expropiacion = new Expropiaciones();
                    expropiacion.setEstado(EstadosPredio.ACTIVO);
                    if (idPredio != null) {
                        expropiacion.setPredio(this.catast.getPredioId(Long.valueOf(idPredio)));
                        System.out.println("Predio " + expropiacion.getPredio());
                        if (expropiacion.getPredio() == null) {
                            expropiacion.setPredio(new CatPredio());
                        } else {
                            this.predioGraficoServ = dataBaseIb.getDatosGraficosPredio(expropiacion.getPredio(), Arrays.asList("*"));
                            if (this.predioGraficoServ == null) {
                                this.predioGraficoServ = new PredioAllService();
                            }
                            expropiacion.setClaveNueva(expropiacion.getPredio().getClaveCat());
                        }
                    } else {
                        idPredio = "-1";
                        expropiacion.setPredio(new CatPredio());
                        predioGraficoServ = new PredioAllService();
                    }
                    expropiacion.setPredioGraficoServ(predioGraficoServ);
                    esVer = false;
                } else {
                    // Buscamos la expropiacion existente
                    if (idCatPredioBloq == null) {
                        return;
                    }
                    System.out.println("Identificador expropiacion: " + idCatPredioBloq);
                    expropiacion = manager.find(Expropiaciones.class, Long.valueOf(idCatPredioBloq));
                    if (Utils.isNotEmpty(expropiacion.getDetalles())) {
                        for (ExpropiacionesDetalle dt : expropiacion.getDetalles()) {
                            if ("TERRENNO".equals(dt.getTipoReporte()) || "RESUMEN".equals(dt.getTipoReporte())) {
                                int indexOf = bucarCatalogo(dt.getTipoDetalle()).indexOf(new ResultadoProceso(dt.getRubro()));
                                if (indexOf > -1) {
                                    dt.setRubroModel(bucarCatalogo(dt.getTipoDetalle()).get(bucarCatalogo(dt.getTipoDetalle()).indexOf(new ResultadoProceso(dt.getRubro()))));
                                } else {
                                    System.out.println("Rubro " + dt.getRubro());
                                }
                            } else {
                                if (dt.getRubro() != null) {
                                    dt.setCatCul(catast.getCtlgitemById(dt.getRubro().longValue()));
                                }
                            }
                        }
                        procesarDetalle();
                    }
                    // Buscamos la informacion adicional grafica
                    this.predioGraficoServ = dataBaseIb.getDatosGraficosPredio(expropiacion.getPredio(), Arrays.asList("*"));
                }
                if (predioGraficoServ == null) {
                    predioGraficoServ = new PredioAllService();
                }
                if (predioGraficoServ.getCtSectoresValor() == null) {
                    predioGraficoServ.setCtSectoresValor(new CtSectoresValor());
                }
                if (predioGraficoServ.getEjeC() == null) {
                    predioGraficoServ.setEjeC(new CtEjesValor());
                }
                detalle = new ExpropiacionesDetalle();
                detalle.setCodigoExporpiacion(expropiacion);
                detalle.setId(Double.valueOf((Math.random() * 1000) * -1).longValue());
            }
        } catch (NumberFormatException ne) {
            LOG.log(Level.SEVERE, null, ne);
        }
    }

    private void procesarDetalle() {
        expropiacion.setDetallesTer(null);
        expropiacion.getDetallesTer();
        expropiacion.setDetallesObrCul(null);
        expropiacion.getDetallesObrCul();
        expropiacion.setDetallesValorIndividual(null);
        expropiacion.getDetallesValorIndividual();
    }

    public void buscarPredio() {
        if (expropiacion.getClaveNueva() == null) {
            JsfUtil.addErrorMessage("Buscar Predio", "Debe ingresar la clave del predio a buscar");
            return;
        }
        if (expropiacion.getClaveNueva().trim().length() <= 5) {
            JsfUtil.addErrorMessage("Buscar Predio", "Debe ingresar la clave completa del predio a buscar");
            return;
        }

        expropiacion.setPredio(this.catast.getPredioByClaveCat(expropiacion.getClaveNueva(), "A"));
        System.out.println("Predio " + expropiacion.getPredio());
        if (expropiacion.getPredio() == null) {
            expropiacion.setPredio(new CatPredio());
        } else {
            this.predioGraficoServ = dataBaseIb.getDatosGraficosPredio(expropiacion.getPredio(), Arrays.asList("*"));
            if (this.predioGraficoServ == null) {
                this.predioGraficoServ = new PredioAllService();
            }
            if (predioGraficoServ.getCtSectoresValor() == null) {
                predioGraficoServ.setCtSectoresValor(new CtSectoresValor());
            }
            if (predioGraficoServ.getEjeC() == null) {
                predioGraficoServ.setEjeC(new CtEjesValor());
            }
        }
        listAreaAfect = dataBaseIb.getDatosGraficosAreaAfectPredio(expropiacion.getPredio());
        expropiacion.setPredioGraficoServ(predioGraficoServ);
    }

    public void procesarRubro() {
        if (rubro != null) {
            switch (rubro.getId()) {
                case 1:
                    if (predioGraficoServ.getEjeC() == null) {
                        JsfUtil.addInformationMessage("Predio no se encuentra en un eje de valor", "");
                        return;
                    }
                    if (predioGraficoServ.getEjeC().getValor() == null) {
                        JsfUtil.addInformationMessage("Predio no se encuentra en un eje de valor", "");
                        return;
                    }
                    detalle.setValorCaract(BigDecimal.valueOf(predioGraficoServ.getEjeC().getValor()).setScale(2, RoundingMode.HALF_UP));
                    detalle.setEjeValor(predioGraficoServ.getEjeC());
                    detalle.setNombreDetalle(rubro.getMensajeerror() + " " + predioGraficoServ.getEjeC().getCodigo());
                    break;
                case 3:
                    if (predioGraficoServ.getCtSectoresValor() == null) {
                        JsfUtil.addErrorMessage("Predio no se encuentra en un sector de valor", "");
                        return;
                    }
                    detalle.setValorCaract(predioGraficoServ.getCtSectoresValor().getCostoDeZ().setScale(2, RoundingMode.HALF_UP));
                    detalle.setSectorValor(predioGraficoServ.getCtSectoresValor());
                    detalle.setNombreDetalle(rubro.getMensajeerror() + " " + predioGraficoServ.getCtSectoresValor().getNZona());
                    break;
                case 4:
                    if (predioGraficoServ.getCtSectoresValor() == null) {
                        JsfUtil.addErrorMessage("Predio no se encuentra en un sector de valor", "");
                        return;
                    }
                    detalle.setValorCaract(predioGraficoServ.getCtSectoresValor().getTotalZona().setScale(2, RoundingMode.HALF_UP));
                    detalle.setSectorValor(predioGraficoServ.getCtSectoresValor());
                    detalle.setNombreDetalle(rubro.getMensajeerror() + " (SECTOR DE VALOR " + predioGraficoServ.getCtSectoresValor().getNZona() + " CON PONDERACIÓN DE LA MANZANA E INDICADORES DE TERRENO)");
                    break;
                case 12: // Franja de Intervencion Eje
                    detalle.setRubroRelacionado(1);
                    detalle.setNombreDetalle(rubro.getMensajeerror());
                    if (Utils.isNotEmpty(listAreaAfect)) {
                        for (CtAreasAfectacion af : listAreaAfect) {
                            if ("ATF".equalsIgnoreCase(af.getTipoAfectacion())) {
                                detalle.setValorCaract(BigDecimal.valueOf(af.getArea()));
                                detalle.setNombreDetalle(rubro.getMensajeerror());
                            }
                        }
                    }
                    break;
                case 13: // Franja de Intervencion Indicadores del Sector
                    detalle.setRubroRelacionado(8);
                    detalle.setNombreDetalle(rubro.getMensajeerror());
                    if (Utils.isNotEmpty(listAreaAfect)) {
                        for (CtAreasAfectacion af : listAreaAfect) {
                            if ("ATS".equalsIgnoreCase(af.getTipoAfectacion())) {
                                detalle.setValorCaract(BigDecimal.valueOf(af.getArea()));
                                detalle.setNombreDetalle(rubro.getMensajeerror());
                            }
                        }
                    }
                    Optional<ExpropiacionesDetalle> detalleFrente = expropiacion.getDetallesTer().stream().filter(ed -> ed.getRubro().equals(12)).findFirst();
                    if (detalleFrente.isPresent()) {
                        detalle.setValorCaract(expropiacion.getPredio().getAreaSolar().subtract(detalleFrente.get().getValorAfectado()).setScale(2, RoundingMode.HALF_UP));
                    }
                    break;
                case 14: // Franja de Intervencion Indicadores del Sector
                    detalle.setNombreDetalle(rubro.getMensajeerror());
                    if (Utils.isNotEmpty(listAreaAfect)) {
                        for (CtAreasAfectacion af : listAreaAfect) {
                            if ("ATI".equalsIgnoreCase(af.getTipoAfectacion())) {
                                detalle.setValorCaract(BigDecimal.valueOf(af.getArea()));
                                detalle.setNombreDetalle(rubro.getMensajeerror());
                            }
                        }
                    }
                    break;
                case 15: // Franja de Intervencion Indicadores del Sector
                    detalle.setNombreDetalle(rubro.getMensajeerror());
                    BigDecimal areaSobrante = expropiacion.getPredio().getAreaSolar();
                    if (Utils.isNotEmpty(expropiacion.getDetallesValorIndividual())) {
                        for (ExpropiacionesDetalle af : expropiacion.getDetallesValorIndividual()) {
                            areaSobrante = areaSobrante.subtract(af.getArea());
                        }
                    }
                    detalle.setArea(areaSobrante);
                    Optional<ExpropiacionesDetalle> detalleSectorValor = expropiacion.getDetallesTer().stream().filter(ed -> ed.getRubro().equals(3)).findFirst();
                    if (detalleSectorValor.isPresent()) {
                        detalle.setValorCaract(detalleSectorValor.get().getValorAfectado().setScale(2, RoundingMode.HALF_UP));
                    }
                    detalle.setNombreDetalle(rubro.getMensajeerror() + "(" + predioGraficoServ.getCtSectoresValor().getNZona() + ")  CON PONDERACIÓN DE LA MANZANA");
                    try {
                        detalle.setValorAfectado(detalle.getArea().multiply(detalle.getValorCaract()));
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                default:
                    detalle.setNombreDetalle(rubro.getMensajeerror());
                    break;
            }
        }
    }

    public void procesarDetalleAdc() {
        if (detalle.getCatalogoAdicional() != null) {
            detalle.setValorCaract(detalle.getCatalogoAdicional().getFactor());
        }
    }

    public void agregarDetalle() {
        if (detalle != null) {
            if (detalle.getTipoDetalle() != null) {
                if (rubro == null) {
                    JsfUtil.addErrorMessage("Debe seleccionar un rubro", "");
                    return;
                }
                if (expropiacion.getDetallesTer() == null) {
                    expropiacion.setDetallesTer(new ArrayList<>());
                }
                detalle.setRubroModel(rubro);
                detalle.setRubro(rubro.getId());
                if (detalle.getTipoReporte() == null) {
                    detalle.setTipoReporte("TERRENO");
                }
                if (rubro.getId() != 15) {
                    if (expropiacion.getDetallesTer().contains(detalle)) {
                        expropiacion.getDetallesTer().set(expropiacion.getDetallesTer().indexOf(detalle), detalle);
                    } else {
                        expropiacion.getDetallesTer().add(detalle);
                    }
                }
                this.calcularValores();

                if (detalle.getRubroRelacionado() != null) {
                    Optional<ExpropiacionesDetalle> detalleEje = expropiacion.getDetallesTer().stream().filter(ed -> ed.getRubro().equals(detalle.getRubroRelacionado())).findFirst();
                    ExpropiacionesDetalle di = new ExpropiacionesDetalle();
                    di.setId(Double.valueOf((Math.random() * 1000) * -1).longValue());
                    di.setTipoReporte("RESUMEN");
                    di.setCodigoExporpiacion(expropiacion);
                    switch (rubro.getId()) {
                        case 12:
                            di.setNombreDetalle(rubro.getMensajeerror() + ": " + predioGraficoServ.getEjeC().getCodigo() + " " + predioGraficoServ.getEjeC().getDescripcion());
                            break;
                        case 13:
                            di.setNombreDetalle(rubro.getMensajeerror() + ": " + predioGraficoServ.getCtSectoresValor().getNZona());
                            break;
                    }

                    if (detalleEje.isPresent()) {
                        di.setArea(detalle.getValorAfectado());
                        di.setValorCaract(detalleEje.get().getValorAfectado());
                        di.setValorAfectado(di.getArea().multiply(di.getValorCaract(), MathContext.DECIMAL32).setScale(2, RoundingMode.HALF_UP));
                        expropiacion.getDetallesValorIndividual().add(di);
                        System.out.println("Detalle eje afectación: " + di);
                    }
                }
                if (rubro.getId() == 15) {
                    detalle.setTipoReporte("RESUMEN");
                    if (expropiacion.getDetallesValorIndividual().contains(detalle)) {
                        expropiacion.getDetallesValorIndividual().set(expropiacion.getDetallesValorIndividual().indexOf(detalle), detalle);
                    } else {
                        expropiacion.getDetallesValorIndividual().add(detalle);
                    }
                }
                CtlgItem tipoDetalle = detalle.getTipoDetalle();
                detalle = new ExpropiacionesDetalle();
                detalle.setCodigoExporpiacion(expropiacion);
                detalle.setId(Double.valueOf((Math.random() * 1000) * -1).longValue());
                detalle.setTipoDetalle(tipoDetalle);
                rubro = null;
            } else {
                JsfUtil.addErrorMessage("Debe seleccionar un tipo de detalle.", "");
            }
        } else {
            System.out.println("Detalle es nulo");
        }
    }

    private void calcularValores() {
        int count = 0;
        Map<Integer, OperacionesMatematicas> val1 = new HashMap<>(expropiacion.getDetallesTer().size());
        for (ExpropiacionesDetalle dt : expropiacion.getDetallesTer()) {
            OperacionesMatematicas opm;
            if (val1.containsKey(dt.getTipoDetalle().getOrden())) {
                opm = val1.get(dt.getTipoDetalle().getOrden());
                if (dt.getRubroModel() == null) {
                    dt.setRubroModel(bucarCatalogo(dt.getTipoDetalle()).get(bucarCatalogo(dt.getTipoDetalle()).indexOf(new ResultadoProceso(dt.getRubro()))));
                }
                opm.add(dt.getValorCaract(), (dt.getRubroModel() == null ? "M" : dt.getRubroModel().getOp()));
            } else {
                if (dt.getRubroModel() == null) {
                    dt.setRubroModel(bucarCatalogo(dt.getTipoDetalle()).get(bucarCatalogo(dt.getTipoDetalle()).indexOf(new ResultadoProceso(dt.getRubro()))));
                }
                opm = new OperacionesMatematicas(dt.getValorCaract(), (dt.getRubroModel() == null ? "M" : dt.getRubroModel().getOp()));
            }
            if (dt.getTipoDetalle().getOrden() == 3) {
                count++;
                if (count == 1) {
                    OperacionesMatematicas get = val1.get((dt.getTipoDetalle().getOrden() - 1));
                    if (get != null) {
                        opm.add(get.getValor(), "M");
                    }
                }
            }
            val1.put(dt.getTipoDetalle().getOrden(), opm);
            dt.setOpm(opm);
        }
    }

    public void eliminarDetalle(ExpropiacionesDetalle detalle) {
        expropiacion.getDetallesTer().remove(detalle);
        manager.delete(detalle);
        this.calcularValores();
    }

    public void editarRubro(ExpropiacionesDetalle detalle) {
        this.detalle = detalle;
        List<ResultadoProceso> catalogo = bucarCatalogo();
        this.rubro = catalogo.get(catalogo.indexOf(new ResultadoProceso(detalle.getRubro())));
        switch (rubro.getId()) {
            case 12: // Franja de Intervencion Eje
                this.detalle.setRubroRelacionado(1);
                break;
            case 13: // Franja de Intervencion Indicadores del Sector
                this.detalle.setRubroRelacionado(8);
                break;
        }
        this.detalle.setRubroModel(rubro);
    }

    public void agregarExpropiacion() {
        try {
            if (expropiacion.getDetalles() == null) {
                expropiacion.setDetalles(new ArrayList<>());
            }
            expropiacion.getDetalles().clear();
            if (Utils.isNotEmpty(expropiacion.getDetallesTer())) {
                expropiacion.getDetalles().addAll(expropiacion.getDetallesTer());
            }
            if (Utils.isNotEmpty(expropiacion.getDetallesObrCul())) {
                expropiacion.getDetalles().addAll(expropiacion.getDetallesObrCul());
            }
            if (Utils.isNotEmpty(expropiacion.getDetallesValorIndividual())) {
                for (ExpropiacionesDetalle dt : expropiacion.getDetallesValorIndividual()) {
                    if (dt.getId() < 0) {
                        dt.setId(null);
                    }
                    dt.setTipoReporte("RESUMEN");
                    expropiacion.getDetalles().add(dt);
                }
            }
            for (ExpropiacionesDetalle dt : expropiacion.getDetalles()) {
                if (dt.getId() != null) {
                    if (dt.getId() < 0) {
                        dt.setId(null);
                    }
                }
            }

            expropiacion.setFechaCreacion(new Date());
            expropiacion.setUsuarioCreacion(us.getNameUser());
            expropiacion.setNombreUsuario(us.getNombrePersonaLogeada());
            expropiacion.setFechaModificacion(new Date());
            expropiacion.setUsuarioModificacion(us.getNameUser());

            expropiacion = manager.persist(expropiacion);
            if (expropiacion != null) {
                procesarDetalle();
                JsfUtil.addInformationMessage("Datos guardados correctamente.", "");
            } else {
                JsfUtil.addErrorMessage("Ocurrio un error al guardar datos de la Expropiación.", "");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void modificarExpropiacion() {
        try {
            if (expropiacion.getDetalles() == null) {
                expropiacion.setDetalles(new ArrayList<>());
            }
            expropiacion.getDetalles().clear();
            if (Utils.isNotEmpty(expropiacion.getDetallesTer())) {
                expropiacion.getDetalles().addAll(expropiacion.getDetallesTer());
            }
            if (Utils.isNotEmpty(expropiacion.getDetallesObrCul())) {
                expropiacion.getDetalles().addAll(expropiacion.getDetallesObrCul());
            }
            if (Utils.isNotEmpty(expropiacion.getDetallesValorIndividual())) {
                for (ExpropiacionesDetalle dt : expropiacion.getDetallesValorIndividual()) {
                    if (dt != null) {
                        if (dt.getId() < 0) {
                            dt.setId(null);
                        }
                        System.out.println("Agregando detalle resumen");
                        dt.setTipoReporte("RESUMEN");
                        expropiacion.getDetalles().add(dt);
                    }
                }
            }
            for (ExpropiacionesDetalle dt : expropiacion.getDetalles()) {
                if (dt != null) {
                    if (dt.getId() != null && dt.getId() < 0) {
                        dt.setId(null);
                    }
                }
            }
            if (expropiacion.getFechaCreacion() == null) {
                expropiacion.setFechaCreacion(new Date());
                expropiacion.setUsuarioCreacion(us.getNameUser());
                expropiacion.setNombreUsuario(us.getNombrePersonaLogeada());
            }
            expropiacion.setFechaModificacion(new Date());
            expropiacion.setUsuarioModificacion(us.getNameUser());
            if (expropiacion.getNombreUsuario() == null) {
                expropiacion.setNombreUsuario(us.getNombrePersonaLogeada());
            }

            manager.update(expropiacion);
            procesarDetalle();
            JsfUtil.addInformationMessage("Datos modificados correctamente.", "");
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Ocurrio un error al modificar los datos de la Expropiación.", "");
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void imprimir() {
        try {
            String footer = SisVars.sisLogo1.substring(0, SisVars.sisLogo1.length() - 6) + "-footer.png";
            ss.instanciarParametros();
            ss.setNombreReporte("expropiacionInformeTecnico");
            ss.setNombreSubCarpeta("/catastro/certificados/");
            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.logoReportes));
            ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
            ss.agregarParametro("LOGO_FOOTER", footer);
            ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
//            ss.agregarParametro("NOMBRE_CERTIFICADO", nombreCertificado);
            ss.agregarParametro("USUARIO", this.us.getNameUser());
            ss.agregarParametro("FECHA", new Date());
            expropiacion.setPredioGraficoServ(predioGraficoServ);
            ss.setDataSource(Arrays.asList(expropiacion));
            JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

    public String buscarCatlogoObCu(CtlgItem rb) {
        if (rb == null) {
            return "";
        }
        switch (rb.getOrden()) {
            case 4:
                return "CICLO CORTO";
            case 5:
                return "CICLO LARGO";
            default:
                return "exprop.obras_int";
        }
    }

    public void agregarObraCult() {
        try {
            if (detalle.getTipoDetalle() == null) {
                JsfUtil.addErrorMessage("Debe seleccionar la categoria", "");
                return;
            }
            if (detalle.getCatalogoAdicional() == null) {
                JsfUtil.addErrorMessage("Debe seleccionar el tipo", "");
                return;
            }
            if (detalle.getCatCul() == null) {
                JsfUtil.addErrorMessage("Debe seleccionar la unidad de medida", "");
                return;
            }
            if (detalle.getTipoDetalle().getOrden() != 5) {
                if (detalle.getValorCoeficienteAfec() == null) {
                    JsfUtil.addErrorMessage("Debe ingresar la Longitud", "");
                    return;
                }
                if (detalle.getValorAfectado() == null) {
                    JsfUtil.addErrorMessage("Debe ingresar la Altura", "");
                    return;
                }
                detalle.setArea(detalle.getValorCoeficienteAfec().multiply(detalle.getValorAfectado(), MathContext.DECIMAL32));
            } else {
                if (detalle.getValorCoeficienteAfec() != null && detalle.getValorAfectado() != null) {
                    detalle.setArea(detalle.getValorCoeficienteAfec().multiply(detalle.getValorAfectado(), MathContext.DECIMAL32));
                }
                if (detalle.getArea() == null) {
                    JsfUtil.addErrorMessage("Debe la cantidad", "");
                    return;
                }
            }
            detalle.setRubro(detalle.getCatCul().getId().intValue());
            detalle.setValorCaract((detalle.getArea().multiply(detalle.getCatalogoAdicional().getFactor(), MathContext.DECIMAL32)).setScale(2, RoundingMode.HALF_UP));
            if (detalle.getValorDepreciacion() != null) {
                if (detalle.getValorDepreciacion().doubleValue() < 0) {
                    JsfUtil.addErrorMessage("Debe la depreciación debe ser mayor a cero", "");
                    return;
                }
                if (detalle.getValorDepreciacion().doubleValue() > 100) {
                    JsfUtil.addErrorMessage("Debe la depreciación debe ser menor a 100", "");
                    return;
                }
                detalle.setValorCaract((detalle.getValorCaract().multiply(detalle.getValorDepreciacion().divide(BigDecimal.valueOf(100.00), MathContext.DECIMAL32), MathContext.DECIMAL32)).setScale(2, RoundingMode.HALF_UP));
            }
            if (expropiacion.getDetallesObrCul() == null) {
                expropiacion.setDetallesObrCul(new ArrayList<>());
            }
            detalle.setNombreDetalle(detalle.getCatalogoAdicional().getValor());
            detalle.setTipoReporte("OBRAS Y CULTIVOS");
            if (expropiacion.getDetallesObrCul().contains(detalle)) {
                expropiacion.getDetallesObrCul().set(expropiacion.getDetallesObrCul().indexOf(detalle), detalle);
            } else {
                expropiacion.getDetallesObrCul().add(detalle);
            }
            detalle = new ExpropiacionesDetalle();
            detalle.setCodigoExporpiacion(expropiacion);
            detalle.setId(Double.valueOf((Math.random() * 1000) * -1).longValue());
//            JsfUtil.executeJS("tipoObCu:expropiacion-tipo_detalle_oc-input");
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Ocurrio un error al agregar .", "");
            LOG.log(Level.SEVERE, ver, e);
        }
    }

    public void eliminarDetalleObrCul(ExpropiacionesDetalle detalle) {
        expropiacion.getDetallesObrCul().remove(detalle);
    }

    public void editarRubroObrCul(ExpropiacionesDetalle detalle) {
        this.detalle = detalle;
    }

    /**
     *
     */
    public void cerrar() {
        try {
            if (expropiacion.getId() == null) {
                System.out.println("Expropiacion sin guardar...");
            }
            JsfUtil.closeDialog(expropiacion);
        } catch (Exception e) {
            Logger.getLogger(ExpropiacionView.class.getName()).log(Level.SEVERE, "Cerrar Dialog", e);
        }
    }

    public List<ResultadoProceso> bucarCatalogo() {
        try {
            List<ResultadoProceso> catlogo = new ArrayList<>();
            if (detalle != null) {
                if (detalle.getTipoDetalle() != null) {
                    if (null != detalle.getTipoDetalle().getOrden()) {
                        switch (detalle.getTipoDetalle().getOrden()) {
                            case 1:
                                catlogo.add(new ResultadoProceso(1, null, "Valor Eje"));
                                catlogo.add(new ResultadoProceso(2, "predio.loc_manzana", "Localización en la Manzana"));
                                break;
                            case 2:
                                catlogo.add(new ResultadoProceso(3, null, "Sector de Valor"));
                                catlogo.add(new ResultadoProceso(4, null, "Ponderación del Sector", "D"));
                                catlogo.add(new ResultadoProceso(5, null, "Ponderación de la Manzana"));
                                break;
                            case 3:
                                catlogo.add(new ResultadoProceso(6, "predio.tipo_suelo", "Caracteristica del Suelo"));
                                catlogo.add(new ResultadoProceso(7, "predio.topografia", "Topografia"));
                                catlogo.add(new ResultadoProceso(8, "predio.relac_frente_fondo", "Relacion Frente Fondo"));
                                catlogo.add(new ResultadoProceso(9, "predio.forma_solar", "Forma"));
                                catlogo.add(new ResultadoProceso(10, "predio.superf_rang_varac", "Superficie (Rando de Variación)"));
                                catlogo.add(new ResultadoProceso(11, "predio.loc_manzana", "Localización en la Manzana"));
                                break;
                            case 4:
//                                catlogo.add(new ResultadoProceso(12, null, "Terreno Frentista"));
                                catlogo.add(new ResultadoProceso(12, null, "FRANJA DE INTERVENCIÓN EJE DE VALOR"));
                                break;
                            case 5:
//                                catlogo.add(new ResultadoProceso(13, null, "Terreno"));
                                catlogo.add(new ResultadoProceso(13, null, "FRANJA DE INTERVENCIÓN POR INDICADORES DEL SECTOR"));
                                break;
                            case 6:
                                catlogo.add(new ResultadoProceso(14, null, "Terreno"));
                                break;
                            case 7:
                                catlogo.add(new ResultadoProceso(15, null, "Terreno Sobrante"));
                                break;
                            default:
                                break;
                        }
                    }
                }
            }
            return catlogo;
        } catch (Exception e) {
        }
        return null;
    }

    public List<ResultadoProceso> bucarCatalogo(CtlgItem tipoDet) {
        try {
            List<ResultadoProceso> catlogo = new ArrayList<>();
            if (tipoDet != null) {
                if (null != tipoDet.getOrden()) {
                    switch (tipoDet.getOrden()) {
                        case 1:
                            catlogo.add(new ResultadoProceso(1, null, "Valor Eje"));
                            catlogo.add(new ResultadoProceso(2, "predio.loc_manzana", "Localización en la Manzana"));
                            break;
                        case 2:
                            catlogo.add(new ResultadoProceso(3, null, "Sector de Valor"));
                            catlogo.add(new ResultadoProceso(4, null, "Ponderación del Sector", "D"));
                            catlogo.add(new ResultadoProceso(5, null, "Ponderación de la Manzana"));
                            break;
                        case 3:
                            catlogo.add(new ResultadoProceso(6, "predio.tipo_suelo", "Caracteristica del Suelo"));
                            catlogo.add(new ResultadoProceso(7, "predio.topografia", "Topografia"));
                            catlogo.add(new ResultadoProceso(8, "predio.relac_frente_fondo", "Relacion Frente Fondo"));
                            catlogo.add(new ResultadoProceso(9, "predio.forma_solar", "Forma"));
                            catlogo.add(new ResultadoProceso(10, "predio.superf_rang_varac", "Superficie (Rando de Variación)"));
                            catlogo.add(new ResultadoProceso(11, "predio.loc_manzana", "Localización en la Manzana"));
                            break;
                        case 4:
                            catlogo.add(new ResultadoProceso(12, null, "FRANJA DE INTERVENCIÓN EJE DE VALOR"));
                            break;
                        case 5:
//                                catlogo.add(new ResultadoProceso(13, null, "Terreno"));
                            catlogo.add(new ResultadoProceso(13, null, "FRANJA DE INTERVENCIÓN POR INDICADORES DEL SECTOR"));
                            break;
                        case 6:
                            catlogo.add(new ResultadoProceso(14, null, "Terreno"));
                            break;
                        case 7:
                            catlogo.add(new ResultadoProceso(15, null, "Terreno Sobrante"));
                            break;
                        default:
                            break;
                    }
                }
            }
            return catlogo;
        } catch (Exception e) {
        }
        return null;
    }

    //<editor-fold defaultstate="collapsed" desc="GETTER AND SETTER">

    /**
     * @return
     */
    public Boolean getNuevo() {
        return nuevo;
    }

    /**
     * @param nuevo
     */
    public void setNuevo(Boolean nuevo) {
        this.nuevo = nuevo;
    }

    /**
     * @return
     */
    public String getIdCatPredioBloq() {
        return idCatPredioBloq;
    }

    /**
     * @param idCatPredioBloq
     */
    public void setIdCatPredioBloq(String idCatPredioBloq) {
        this.idCatPredioBloq = idCatPredioBloq;
    }

    /**
     * @return
     */
    public String getIdPredio() {
        return idPredio;
    }

    /**
     * @param idPredio
     */
    public void setIdPredio(String idPredio) {
        this.idPredio = idPredio;
    }

    /**
     * @return
     */
    public String getEsNuevo() {
        return esNuevo;
    }

    /**
     * @param esNuevo
     */
    public void setEsNuevo(String esNuevo) {
        this.esNuevo = esNuevo;
    }

    /**
     * @return
     */
    public String getVer() {
        return ver;
    }

    /**
     * @param ver
     */
    public void setVer(String ver) {
        this.ver = ver;
    }

    /**
     * @return
     */
    public Boolean getEsVer() {
        return esVer;
    }

    /**
     * @param esVer
     */
    public void setEsVer(Boolean esVer) {
        this.esVer = esVer;
    }

    public Expropiaciones getExpropiacion() {
        return expropiacion;
    }

    public void setExpropiacion(Expropiaciones expropiacion) {
        this.expropiacion = expropiacion;
    }

    public PredioAllService getPredioGraficoServ() {
        return predioGraficoServ;
    }

    public void setPredioGraficoServ(PredioAllService predioGraficoServ) {
        this.predioGraficoServ = predioGraficoServ;
    }

    public ExpropiacionesDetalle getDetalle() {
        return detalle;
    }

    public void setDetalle(ExpropiacionesDetalle detalle) {
        this.detalle = detalle;
    }

    public ResultadoProceso getRubro() {
        return rubro;
    }

    public void setRubro(ResultadoProceso rubro) {
        this.rubro = rubro;
    }

    public Converter<ResultadoProceso> getConverterRp() {
        return converterRp;
    }

    public void setConverterRp(Converter<ResultadoProceso> converterRp) {
        this.converterRp = converterRp;
    }
//</editor-fold>

}
