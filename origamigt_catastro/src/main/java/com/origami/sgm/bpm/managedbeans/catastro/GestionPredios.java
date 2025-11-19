/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.app.AcesosFicha;
import com.origami.app.AppConfig;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.catastro.extras.entities.ibarra.RestricionPredio;
import com.origami.common.lazy.LazyModel;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.*;
import com.origami.sgm.entities.historic.Predio;
import com.origami.sgm.entities.models.EstadosPredio;
import com.origami.sgm.events.EliminacionPredioPost;
import com.origami.sgm.geo.GeodataService;
import com.origami.sgm.lazymodels.CatPredioLazy;
import com.origami.sgm.reportes.PdfReporte;
import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import com.origami.entitymanager.Entitymanager;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.TabChangeEvent;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.MenuModel;
import org.primefaces.util.ComponentUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.faces.component.UIColumn;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.ValueHolder;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class GestionPredios extends PredioUtil implements Serializable {

    private static final Logger LOG = Logger.getLogger(GestionPredios.class.getName());

    /**
     *
     */
    @Inject
    protected UserSession sess;

    /**
     *
     */
    @Inject
    protected AppConfig appconfig;

    /**
     *
     */
    @Inject
    protected ServletSession ss;

    /**
     *
     */
    @Inject
    protected PdfReporte reporte;
    @Inject
    private AcesosFicha acesosFicha;
    /**
     *
     */
    protected int optFiltro;

    /**
     *
     */
    protected Boolean filtro,
    /**
     *
     */
    act = false;

    /**
     *
     */
    protected CatCiudadela ciudadela;

    /**
     *
     */
    protected List<CatCiudadela> ciudadelas;

    /**
     *
     */
    protected CatPredio predio;

    /**
     *
     */
    protected CatPredio p;

    /**
     *
     */
    protected Date fecha;

    /**
     *
     */
    protected Date fecha_hasta;

    /**
     *
     */
    protected CatPredioLazy predios;

    /**
     *
     */
    protected LazyModel<Predio> historico;

    /**
     *
     */
    protected HashMap<String, Object> params;

    /**
     *
     */
    protected List<CatPredio> predSel;

    /**
     *
     */
    @jakarta.inject.Inject
    protected Entitymanager manager;

    /**
     *
     */
    protected Integer minimo,
    /**
     *
     */
    maximo;

    /**
     *
     */
    protected CatPredioPropietario propietario;

    /**
     *
     */
    protected CatEnte contribuyenteConsulta;

    /**
     *
     */
    protected static final long serialVersionUID = 1L;

    /**
     *
     */
    protected CatParroquia parroquia;

    /**
     *
     */
    protected Integer anio = Utils.getAnio(new Date());

    /**
     *
     */
    protected Integer tipoReporte;

    /**
     *
     */
    protected List<AclUser> usuarios;

    /**
     *
     */
    protected AclUser user;
    private Boolean soloActivos = false;

    /**
     *
     */
    protected CiuCiudadano responsable;

    /**
     *
     */
    protected Long canton;
    //VARIABLES DIVISIO DE PREDIOS

    /**
     *
     */
    protected BigDecimal areaSolar = null;

    /**
     *
     */
    protected Integer solar,
    /**
     *
     */
    unidad;

    /**
     *
     */
    @Inject
    protected OmegaUploader omegaUploader;

    /**
     *
     */
    @jakarta.inject.Inject
    protected GeodataService geodataService;

    /**
     *
     */
    @jakarta.inject.Inject
    protected FusionDivisionServices fusionDivisionEjb;

    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb dataBaseIb;

    /**
     *
     */
    protected boolean accionDivisionFusion;

    /**
     *
     */
    protected String tipoPredio = null;

    /**
     *
     */
    protected String messageConfirm;

    /**
     *
     */
    protected Long numPrediosActivos,
    /**
     *
     */
    numPredios,
    /**
     *
     */
    numPrediosInactivos,
    /**
     *
     */
    numPrediosHistorico,
    /**
     *
     */
    numPrediosPrivados,
    /**
     *
     */
    numPrediosPublicos;

    /**
     *
     */
    protected BigDecimal avaluosTerrenos,
    /**
     *
     */
    avaluosConstruccion,
    /**
     *
     */
    avaluosPropiedad;

    /**
     *
     */
    protected Long conteoPrediosUrbanos,
    /**
     *
     */
    conteoPrediosRurales;

    /**
     *
     */
    @Inject
    protected Event<EliminacionPredioPost> eventEliminarPredio;
    private MenuModel model;
    @Autowired
    private MessageSource messageSource;

    /**
     *
     */
    @PostConstruct
    protected void load() {
        if (!JsfUtil.isAjaxRequest()) {
            messageConfirm = " ¿ Esta seguro que desea eliminar el predio seleccionado ? ";
            try {
                if (sess != null) {
                    solar = 0;
                    unidad = 0;
                    params = new HashMap<>();
                    optFiltro = 4;
                    filtro = true;
                    ss.instanciarParametros();
                    p = new CatPredio();

                    fecha = new Date();
                    fecha_hasta = new Date();
                    accionDivisionFusion = true;
                    predios = new CatPredioLazy();
                    predios.setTipoPredio(tipoPredio);
                    // 9 ADMIN
                    // 210 analista_catastro
                    // 211 responsable
                    //218 listar_predios_historicos
                    if (this.sess.getRoles().contains(9L)
                            || this.sess.getRoles().contains(210L)
                            || this.sess.getRoles().contains(211L)
                            || this.sess.getRoles().contains(218L)) {
                        getTotalesPredios();
                    } else {
                        predios.addFilter("estado", EstadosPredio.ACTIVOS_TEMPORALES);
                    }
                    predios.addSorted("estado", "ASC");
                    predios.addSorted("numPredio", "ASC");
                    parroquia = new CatParroquia();
                }
            } catch (Exception e) {
                Logger.getLogger(GestionPredios.class.getName()).log(Level.SEVERE, null, e);
            }
        }
    }

    public MenuModel getMenuModel() {
        DefaultMenuItem ver = newItemMenu("Ver", "Visualiza los datos de las fichas", "#{gestionPredios.ver(false)}", "ui-icon-search");
        DefaultMenuItem editar = newItemMenu("Editar", "Edita los datos de las fichas", "#{gestionPredios.ver(true)}", "ui-icon-pencil");
        DefaultMenuItem transf = newItemMenu("Transferencia dominio", "Permite realizar una transferencia de dominio", "#{gestionPredios.transferenciaDominio()}", "fa fa-random");
        DefaultMenuItem fichaRed = newItemMenu("Ficha Reducida", "Imprime información reducida sobre el predio", "#{gestionPredios.fichaReducida()}", "ui-icon-print");
        DefaultMenuItem historico = newItemMenu("Historico", "Muestra el historico del predio", "#{gestionPredios.verHistorial()}", "ui-icon-refresh");
        historico.setOncomplete("PF('dlgHistorial').show()");
        historico.setUpdate(":frmHistorico");
        /**
         * Por medio del presente me dirijo a Usted de la manera más comedida, para solicita se realice las revisiones y correcciones respectivas
         * cuando un predio se encuentra en estado histórico, al hacer clic con el botón derecho, sólo debe estar activa la opción Ver.
         * Las opciones Editar, Transferencia de dominio, ficha reducida deben estar inactivas
         */
        if (predio != null) {
            model = new DefaultMenuModel();
            model.getElements().add(ver);
            switch (predio.getEstado()) {
                case "A":
                    if (acesosFicha.editar()) {
                        model.getElements().add(editar);
                    }
                    if (acesosFicha.trasnferenciaDominio()) {
                        model.getElements().add(transf);
                    }
                    if (acesosFicha.imprimir()) {
                        model.getElements().add(fichaRed);
                    }
                    if (acesosFicha.historico()) {
                        model.getElements().add(historico);
                    }
                    break;
                case "P":
                    if (acesosFicha.historico()) {
                        model.getElements().add(historico);
                    }
                    if (acesosFicha.imprimir()) {
                        model.getElements().add(fichaRed);
                    }
                    break;
            }
            model.generateUniqueIds();
        }
        return model;
    }

    public DefaultMenuItem newItemMenu(String value, String title, String command, String icon) {
        DefaultMenuItem item = new DefaultMenuItem();
//        item.setId(Utils.getRandomUUID());
        item.setValue(value);
        item.setTitle(title);
        item.setCommand(command);
        item.setIcon(icon);
        return item;
    }

    public void preProcessXLS(Object document) {
        HSSFWorkbook wb = (HSSFWorkbook) document;
        HSSFSheet sheet = wb.createSheet("Predios");
        HSSFRow header = sheet.createRow(0);
        for (int i = 0; i < header.getPhysicalNumberOfCells(); i++) {
            HSSFCell cell = header.getCell(i);
            System.out.println("header " + cell.toString());
            // 14 - 15
//            cell.setCellType(CellType.NUMERIC);
        }
    }

    public String export(final UIColumn column) {
        BigDecimal value = BigDecimal.ZERO;
        try {
            for (UIComponent child : column.getChildren()) {
                if (child instanceof ValueHolder) {
                    String value1 = ComponentUtils.getValueToRender(FacesContext.getCurrentInstance(), child);
                    value = new BigDecimal(value1);
                }
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
            value = BigDecimal.ZERO;
        }
        return value.toString();
    }

    public void onTabChange(TabChangeEvent event) {
        if (event.getTab() != null) {
            System.out.println("Event " + event.getTab().getId());
            if ("tab3".equalsIgnoreCase(event.getTab().getId())) {
                getTotalesPredios();
                JsfUtil.update("frmPredios:tbConsultas:tab3");
            }
        }
    }

    /**
     *
     */
    public void getTotalesPredios() {
        numPredios = (Long) manager.find(Querys.numPredios);
        numPrediosActivos = (Long) manager.find(Querys.numPrediosActivos);
        numPrediosInactivos = (Long) manager.find(Querys.numPrediosInactivos);
        numPrediosHistorico = (Long) manager.find(Querys.numPrediosHistorico);
        avaluosTerrenos = (BigDecimal) manager.find(Querys.getTotalesAvaluosTerrenos);
        avaluosConstruccion = (BigDecimal) manager.find(Querys.getTotalesAvaluosConstruccion);
        conteoPrediosUrbanos = (Long) manager.find(Querys.getTotalesPrediosUrbanosPorTipoPredio, new String[]{"tipoPredio"}, new Object[]{"U"});
        conteoPrediosRurales = (Long) manager.find(Querys.getTotalesPrediosUrbanosPorTipoPredio, new String[]{"tipoPredio"}, new Object[]{"R"});

        avaluosPropiedad = (BigDecimal) manager.find(Querys.getTotalesAvaluosPropiedad);
        numPrediosPrivados = (Long) manager.find(Querys.getTotalesPrediosPrivados, new String[]{"nombre"}, new Object[]{"PRIVADO" + "%"});
        numPrediosPublicos = (Long) manager.find(Querys.getTotalesPrediosPublicos, new String[]{"nombre"}, new Object[]{"PUBLICO" + "%"});
    }

    /**
     *
     */
    public void filtrar() {
        filtro = optFiltro == 1;
        if (optFiltro == 6) {
            predios.setEsPropiedadHorizontal(true);
        }
    }

    /**
     *
     */
    public void predioCiudadeleas() {
        if (ciudadela != null) {
            try {
                ss.instanciarParametros();
                ss.agregarParametro("id_ciudadela", ciudadela.getId());
                ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath("/") + "reportes/catastro/");
                ss.setTieneDatasource(Boolean.TRUE);
                ss.setNombreReporte("/catastro/predios_por_ciudadela");
                JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "Documento");
            } catch (Exception ex) {
                Logger.getLogger(GestionPredios.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    /**
     * @param p
     * @param response
     * @param ruta
     */
    public void imprimirFicha(CatPredio p, HttpServletResponse response, String ruta) {
        try {
            if (p != null) {
                ss.borrarDatos();
                ss.instanciarParametros();
                String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                int numFotos = 1;
                List<FotoPredio> fotos = null;
                if (p.getPredioRaiz() == null) {
                    fotos = manager.findAll(Querys.getFotosIdPredio, new String[]{"predio"}, new Object[]{p.getId()});
                } else {
                    fotos = manager.findAll(Querys.getFotosIdPredio, new String[]{"predio"}, new Object[]{p.getPredioRaiz().longValue()});
                }
                if (Utils.isNotEmpty(fotos)) {
                    for (FotoPredio ft2 : fotos) {
                        switch (numFotos) {
                            case 1:
                                ss.agregarParametro("FachadaFrontal", omegaUploader.streamFile(ft2.getFileOid()));
                                break;
                            case 2:
                                ss.agregarParametro("FachadaIzquierda", omegaUploader.streamFile(ft2.getFileOid()));
                                break;
                            case 3:
                                ss.agregarParametro("FachadaDerecha", omegaUploader.streamFile(ft2.getFileOid()));
                                break;
                            case 4:
                                ss.agregarParametro("FachadaPosterior", omegaUploader.streamFile(ft2.getFileOid()));
                                break;
                        }
                        numFotos++;
                    }
                }
                ss.agregarParametro("IMAGEN_PREDIO", geodataService.getUrlPredioImage(p.getClaveCat(), predio.getPropiedadHorizontal()));
                ss.agregarParametro("COLINDANTES", geodataService.getUrlColindantesImage(p.getClaveCat(), predio.getPropiedadHorizontal()));

                ss.agregarParametro("predio", p.getId());
                ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                ss.agregarParametro("IMAGEN_PREDIO", SisVars.URLPLANOIMAGENPREDIO + p.getNumPredio());
                ss.setNombreReporte(p.getSolar() + "-" + p.getNumPredio());
                ss.agregarParametro("SUBREPORT_DIR", path + "reportes//catastro//San Vicente//");
                ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes//");

                List<CatPredioEdificacion> ed = new ArrayList<>();
                ed = manager.findAll(Querys.getCatPredioEdificacionByPredio, new String[]{"predio"}, new Object[]{p.getId()});

                int cont = 0;
                if (Utils.isNotEmpty(ed)) {
                    for (CatPredioEdificacion e : ed) {
                        cont++;
                    }
                }
                if (cont > 20) {
                    ss.setReportePDF(reporte.generarPdf("/reportes/catastro/San Vicente/fichaMiduviExtendidoII.jasper", ss.getParametros()));
                }
                if (cont >= 9 && cont <= 20) {
                    ss.setReportePDF(reporte.generarPdf("/reportes/catastro/San Vicente/fichaMiduviExtendido.jasper", ss.getParametros()));
                }
                if (cont < 9) {
                    ss.setReportePDF(reporte.generarPdf("/reportes/catastro/San Vicente/fichaMiduvi.jasper", ss.getParametros()));
                }

                reporte.downloadPDFarregloBytesConsecutive(ss.getReportePDF(), response, ruta);

            }
        } catch (SQLException e) {
            Logger.getLogger(GestionPredios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void fichaReducida() {
        try {
            // INICIAMOS EL MAPA DE PARAMETROS DEL SERVLET SESSION
            ss.instanciarParametros();
            // Obtenemos la imagen del predio
            ss.agregarParametro("IMAGEN_PREDIO", geodataService.getUrlPredioImage(predio.getClaveCat(), predio.getPropiedadHorizontal()));
            // Llenamos los parametros que nesecita el reporte
            ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath("reportes/catastro/Ibarra/"));
            ss.agregarParametro("SUBREPORT_DIR_TITLE", JsfUtil.getRealPath("reportes/"));
            ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
            ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
            ss.agregarParametro("USUARIO", sess.getNameUser());
            ss.agregarParametro("NOMBRES_USUARIOS", sess.getNombrePersonaLogeada());
            // Pasamos la conexion para el la cabecera del reporte
            ss.agregarParametro("REPORT_CONNECTION", manager.getConnection());
            // Pasamos la carpeta donde esta el reporte
            ss.setNombreSubCarpeta("catastro/Ibarra");
            // Indicamos al reporte que no nesecitamos conexion a la base de datos
            ss.setTieneDatasource(false);
            // Nombre del reporte
            ss.setNombreReporte("fichaReducida");
            // Nombre del archivo
            ss.setNombreDocumento("fichaReducida");
            // Pasamos el modelo de datos del predio
            ss.setDataSource(Arrays.asList(predio));

            // EJECUTAMOS EL SERVLET QUE MUESTRA EL REPORTE
            JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     * @param excel
     * @throws IOException
     * @throws SQLException
     */
    public void generarReportePrediosByUsos(Boolean excel) throws IOException, SQLException {
        if (p != null) {
            ss.borrarDatos();
            ss.instanciarParametros();
            ss.setTieneDatasource(Boolean.TRUE);
            ss.setNombreSubCarpeta("catastro//");
            String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
            List<Short> codParroquiaList = new ArrayList<>();
            if (parroquia == null) {
                for (CatParroquia codParroquia : this.getParroquias()) {
                    codParroquiaList.add(codParroquia.getCodigoParroquia().shortValue());
                }
                ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
            } else {
                if (parroquia.getCodigoParroquia() == null) {
                    codParroquiaList.add(parroquia.getCodNac());
                    ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
                } else {
                    codParroquiaList.add(parroquia.getCodigoParroquia().shortValue());
                    ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
                }
            }

            if (p != null) {
                List<Short> zonaList = new ArrayList<>();
                List<Short> mzList = new ArrayList<>();
                List<Short> sectorList = new ArrayList<>();
                if (p.getZona() != null) {
                    zonaList.clear();
                    if (p.getZona() == 0) {
                        zonaList = manager.findAll(Querys.getZonas);
                    } else {
                        zonaList.add(p.getZona());
                        ss.agregarParametro("ZONACOLL", zonaList);
                    }
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Debe Ingresar el valor de la Zona");
                }
                if (p.getSector() != null) {
                    sectorList.clear();
                    if (p.getSector() == 0) {
                        sectorList = manager.findAll(Querys.getSector);
                    } else {

                        sectorList.add(p.getSector());
                        ss.agregarParametro("SECTORCOLL", sectorList);
                    }

                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Debe Ingresar el valor del Sector");
                }
                if (p.getMz() != null) {
                    mzList.clear();
                    if (p.getMz() == 0) {
                        mzList = manager.findAll(Querys.getMz);
                        ss.agregarParametro("MZLIST", mzList);
                    } else {
                        mzList.add(p.getMz());
                        ss.agregarParametro("MZLIST", mzList);
                    }
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Debe Ingresar el valor de la Manzana");
                }

            }
            ss.agregarParametro("LOGO", path + SisVars.logoReportes);
            ss.agregarParametro("LOGO2", path + SisVars.sisLogo1);
            ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes/");
            ss.setNombreReporte("informePrediosByUsos");
//            ss.setReportePDF(reporte.generarPdf("/reportes/catastro/San Vicente/informePredios.jasper", ss.getParametros()));

            //reportes.descargarPDFarregloBytes(ss.getReportePDF());
            if (excel) {
                JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "DocumentoExcel");

            } else {
                JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "Documento");

            }
//            JsfUtil.redirectNewTab("/sgmEE/Documento");
        }
    }

    /**
     * @param excel
     * @throws IOException
     * @throws SQLException
     */
    public void generarReportePredios(Boolean excel) throws IOException, SQLException {
        if (p != null) {
            ss.borrarDatos();
            ss.instanciarParametros();
            ss.setTieneDatasource(Boolean.TRUE);
            ss.setNombreSubCarpeta("catastro/San Vicente/");
            String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
            List<Short> codParroquiaList = new ArrayList<>();
            if (parroquia == null) {
                for (CatParroquia codParroquia : this.getParroquias()) {
                    codParroquiaList.add(codParroquia.getCodigoParroquia().shortValue());
                }
                ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
            } else {
                if (parroquia.getCodigoParroquia() == null) {
                    codParroquiaList.add(parroquia.getCodNac());
                    ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
                } else {
                    codParroquiaList.add(parroquia.getCodigoParroquia().shortValue());
                    ss.agregarParametro("PARROQUIACOLL", codParroquiaList);
                }
            }

            if (p != null) {
                List<Short> zonaList = new ArrayList<>();
                List<Short> mzList = new ArrayList<>();
                List<Short> sectorList = new ArrayList<>();
                if (p.getZona() != null) {
                    zonaList.clear();
                    if (p.getZona() == 0) {
                        zonaList = manager.findAll(Querys.getZonas);
                    } else {
                        zonaList.add(p.getZona());
                        ss.agregarParametro("ZONACOLL", zonaList);
                    }
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Debe Ingresar el valor de la Zona");
                }
                if (p.getSector() != null) {
                    sectorList.clear();
                    if (p.getSector() == 0) {
                        sectorList = manager.findAll(Querys.getSector);
                    } else {

                        sectorList.add(p.getSector());
                        ss.agregarParametro("SECTORCOLL", sectorList);
                    }

                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Debe Ingresar el valor del Sector");
                }
                if (p.getMz() != null) {
                    System.out.println("getMz" + p.getMz());
                    mzList.clear();
                    if (p.getMz() == 0) {
                        mzList = manager.findAll(Querys.getMz);
                        ss.agregarParametro("MZLIST", mzList);
                    } else {
                        mzList.add(p.getMz());
                        ss.agregarParametro("MZLIST", mzList);
                    }
                } else {
                    com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "Debe Ingresar el valor de la Manzana");
                }

            }
            ss.agregarParametro("LOGO", path + SisVars.logoReportes);
            ss.agregarParametro("LOGO2", path + SisVars.sisLogo1);
            ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes/");
            ss.setNombreReporte("informePredios");
            if (excel) {
                JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "DocumentoExcel");
            } else {
                JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "Documento");
            }
        }
    }

    /**
     *
     */
    public void reporteModificacionesxUsuario() {

        try {
            if (p != null) {
                ss.borrarDatos();
                ss.instanciarParametros();
                String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                if (user == null) {
                    ss.agregarParametro("USUARIO", 0);
                } else {
                    ss.agregarParametro("USUARIO", Integer.parseInt(user.getId().toString()));
                }
                ss.setNombreReporte("informePrediosxUsuario");
                ss.agregarParametro("DESDE", fecha);
                ss.agregarParametro("HASTA", fecha_hasta);

                ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.logoReportes));
                ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
                ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes/");
                ss.agregarParametro("SUBREPORT_DIR", path + "reportes/");
                reporte.setServletSession(ss);
                ss.setReportePDF(reporte.generarPdf("/reportes/catastro/Ibarra/informePrediosxUsuario.jasper", ss.getParametros()));
                reporte.descargarPDFarregloBytes(ss.getReportePDF());

            }
        } catch (NumberFormatException | SQLException e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void reporteModificacionesxFecha() {
        try {
            if (p != null) {
                ss.instanciarParametros();
                String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                if (user == null) {
                    ss.agregarParametro("USUARIO", 0);
                } else {
                    ss.agregarParametro("USUARIO", Integer.parseInt(user.getId().toString()));
                }
                ss.agregarParametro("DESDE", fecha);
                ss.agregarParametro("HASTA", fecha_hasta);
                ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
                ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes/");
                ss.setNombreReporte("informeModificacionesxFecha");
                ss.setAgregarReporte(Boolean.FALSE);
                JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "Documento");
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param pt
     * @return
     */
    public String nombresPropietarios(CatPredio pt) {
        if (pt == null) {
            return null;
        }
        String nombres = "";
        StringBuilder sb = new StringBuilder();
        int num = 0;
        if (pt.getCatPredioPropietarioCollection() != null && !pt.getCatPredioPropietarioCollection().isEmpty()) {
            for (CatPredioPropietario cpp : pt.getCatPredioPropietarioCollection()) {
                num++;
                if (cpp.getExtras() != null) {
                    if (cpp.getExtras().getNombresCompletos() != null) {
                        nombres = cpp.getExtras().getNombresCompletos();
                        sb.append(nombres).append(" - ");
                    } else {
                        sb.append(nombres).append(" - ");
                    }
                }
            }
        }
        if (sb.length() >= 3) {
            sb.delete(sb.length() - 3, sb.length() - 1);
        }
        return sb.toString().toUpperCase();
    }

    /**
     *
     */
    public void imprimirReporte() {
        switch (this.tipoReporte) {
            case 1:
                this.reportePredioUsuario();
                break;
            case 2:
                this.reporteModificacionesxUsuario();
                break;
            case 3:
                this.reporteModificacionesxFecha();
                break;
            case 4:
                this.reporteModificacionesxFecha();
                break;
        }
    }

    /**
     *
     */
    public void reporteCatastro() {
        try {
            if (p != null) {

                ss.instanciarParametros();
                String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                if (parroquia == null) {
                    ss.agregarParametro("PARROQUIA", null);
                } else {
                    ss.agregarParametro("PARROQUIA", parroquia.getCodigoParroquia().shortValue());
                }
                ss.agregarParametro("SECTOR", p.getSector());
                ss.agregarParametro("MZ", p.getMz());
                ss.agregarParametro("ANIO", anio);
                ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
                ss.setNombreReporte("ReporteCatastro" + "");
                ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes//");
                ss.setReportePDF(reporte.generarPdf("/reportes/catastro/San Miguel/informeCatastroPrediosUrb.jasper", ss.getParametros()));
                reporte.descargarPDFarregloBytes(ss.getReportePDF());

            }
        } catch (SQLException e) {
            Logger.getLogger(GestionPredios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void reportePredioUsuario() {
        if (tipoReporte == null) {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Debe seleccionar el tipo de reporte a generar.");
            return;
        }
        switch (tipoReporte) {
            case 1:
                try {
                    if (p != null) {
                        ss.borrarDatos();
                        ss.instanciarParametros();
                        ss.setNombreSubCarpeta("catastro//Ibarra");
                        String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
                        if (user == null) {
                            ss.agregarParametro("USUARIO", 0);
                        } else {
                            ss.agregarParametro("USUARIO", Integer.parseInt(user.getId().toString()));
                        }
                        ss.agregarParametro("DESDE", fecha);
                        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
                        ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
                        ss.setNombreReporte("informePrediosporUsuario");
                        ss.setAgregarReporte(Boolean.FALSE);
                        ss.agregarParametro("SUBREPORT_DIR_TITLE", path + "reportes//");
                        ss.setTieneDatasource(true);
                        JsfUtil.redirectNewTab(com.origami.app.config.SisVars.urlbase + "DocumentoExcel");
                    }
                } catch (NumberFormatException e) {
                    LOG.log(Level.SEVERE, null, e);
                }
                break;
            default:
                this.imprimirReporte(tipoReporte);
                break;
        }

    }

    /**
     * @return
     */
    public SelectItem[] getLisUrbanizaciones() {
        int cantRegis = ciudadelas.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(ciudadelas.get(i).getNombre(), ciudadelas.get(i).getNombre());
        }
        return options;
    }

    /**
     * @param url
     */
    public void descargarDocumento(String url) {
        try {
            if (url != null && url.trim().length() > 0) {
                JsfUtil.redirectNewTab(SisVars.urlbase + "DescargarDocsRepositorio?idDoc=" + url + "&type=pdf");
            } else {
                com.origami.common.util.JsfUtil.addWarningMessage("No Existen Documentos para el Predio Seleccionado", "");
            }
        } catch (Exception e) {
            Logger.getLogger(GestionPredios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param edt
     */
    public void ver(boolean edt) {
        if (predio != null) {
            ss.agregarParametro("idPredio", predio.getId());
            ss.agregarParametro("edit", edt);
            if (edt) {
                if (!this.predioActivo() && !this.sess.getIsAdmin()) {
                    return;
                }
            }
            JsfUtil.redirectNewTab(SisVars.urlbase + "/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }
    }

    /**
     *
     */
    public void fusionar() {
        if (predio != null) {
            if (!this.predioActivo()) {
                return;
            }
            if (this.poseeDeudas(predio)) {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "El predio seleccionado posee deudas");
            } else {
                ss.agregarParametro("numPredio", predio.getNumPredio());
                ss.agregarParametro("idPredio", predio.getId());
                JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fusionarPredios.xhtml");
            }

        }
    }

    /**
     *
     */
    public void transferenciaDominio() {
        if (predio != null) {
            if (!this.predioActivo()) {
                return;
            }
            if (this.poseeDeudas(predio)) {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "El predio seleccionado posee deudas");
            } else {
                ss.agregarParametro("numPredio", predio.getNumPredio());
                ss.agregarParametro("idPredio", predio.getId());
                ss.agregarParametro("imprimir", true);
                JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/transferenciaDominio/transferenciaDominio.xhtml");
            }

        }
    }

    /**
     *
     */
    public void openDialogDividePredio() {
        try {
            if (this.predio == null) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info.", "Debe seleccionar el predio a dividir.");
                return;
            }
            if (!this.predioActivo()) {
                return;
            }
//            try {
//                GeoProcesoDivision diviones = geoService.getProcesoDivisionData(predio.getClaveCat());
//            } catch (Exception e) {
//                com.origami.common.util.JsfUtil.addErrorMessage("Info.", e.getMessage());
//                LOG.log(Level.SEVERE, "Dialog Division Predios", e);
//                JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/predios.xhtml");
//                return;
//            }

//            Lanza el evento com el predio pra proder recibirlo en el dialogo
//            event.fire(new FichaPredialOnLoadEvent(predio));
            Utils.openDialog("/vistaprocesos/catastro/bpm/division/iniciarDivisionPredio", null);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Dialog Division Predios", e);
        }
    }

    /**
     *
     */
    public void openDialogBPMActualizarConstrucciones() {
        try {
            if (this.predio == null) {
                com.origami.common.util.JsfUtil.addErrorMessage("Info.", "Debe seleccionar el predio a actualizar construcciones.");
                return;
            }
            if (!this.predioActivo()) {
                return;
            }

//            Lanza el evento com el predio pra proder recibirlo en el dialogo
//            event.fire(new FichaPredialOnLoadEvent(predio));
            Utils.openDialog("/vistaprocesos/catastro/bpm/actualizarConstrucciones/iniciarTramite", null);
        } catch (Exception ex) {

        }
    }

    /**
     *
     */
    public void verHistorial() {
        if (predio != null) {
            historico = new LazyModel<>(Predio.class);
            historico.addFilter("predio", predio.getNumPredio().longValue());
            historico.addSorted("fecCre", "DESC");
        }
    }

    /**
     * @param px
     */
    public void verFichaHistorico(Predio px) {
        if (px != null) {
            JsfUtil.redirectNewTab(SisVars.urlbase + "/faces/vistaprocesos/catastro/historicoPredio.xhtml?val=" + px.getId());
        } else {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "Debe seleccionar un predio del historico");
        }
    }

    /**
     * @return
     */
    public Boolean seleccionarContribuyente() {
        if (this.propietario != null) {
            if (this.propietario.getEstado().equalsIgnoreCase("A")) {
                this.setContribuyenteConsulta(this.propietario.getEnte());
//                this.getPredioModel().setNumPredio(this.propietario.getPredio().getNumPredio());
                return true;
            } else {
                com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "El propietario referenciado se encuentra inactivo");
                return false;
            }
        }
        return false;
    }

    /**
     *
     */
    public void consultar() {
        try {
//            predios.setSoloActivos(soloActivos);
            switch (optFiltro) {
                case 1:
//                    if (predioModel.getNumPredio() != null) {
//                        predios.setNumPredio(predioModel.getNumPredio());
//                    } else {
//                        com.origami.common.util.JsfUtil.addWarningMessage("Advertenia!", "La matricula inmobiliaria del predio es obligatoria");
//                    }
                    break;
                case 2:
//                    if (this.seleccionarContribuyente()) {
//                        predios.setModel(predioModel);
//                    } else {
//                        com.origami.common.util.JsfUtil.addWarningMessage("Advertenia!", "El contribuyente seleccionado no cuenta con predios registrados, o se encuentra inactivo");
//                    }
                    break;
                case 6:
                    predios.setEsPropiedadHorizontal(true);
                default:
//                    predios.setModel(predioModel);
            }
//            predioModel = new CatPredioModel();

        } catch (Exception e) {
            Logger.getLogger(GestionPredios.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    /**
     *
     */
    public void limpiarVariablesConsulta() {
        this.predios.getFilterss().remove("claveCat");
        this.predios.getFilterss().remove("predialant");
        this.predios.getFilterss().remove("predialantAnt");
        this.predios.getFilterss().remove("numPredio");
        this.predios.getFilterss().remove("propiedadHorizontal");
        this.predios.getFilterss().remove("catPredioPropietarioCollection.ciuCedRuc");
    }

    /**
     *
     */
    public void buscarRes() {
        Map<String, Object> options = new HashMap<>();
        options.put("resizable", false);
        options.put("draggable", false);
        options.put("modal", true);
        options.put("width", "75%");
        options.put("closable", true);
        options.put("contentWidth", "100%");
//        RequestContext. getCurrentInstance().openDialog("/resources/dialog/listadoPropietarios", options, null);
    }

    /**
     *
     */
    public void consultarPredios() {
        ss.instanciarParametros();
        if (parroquia == null) {
            ss.agregarParametro("PARROQUIA", null);
            ss.setNombreDocumento("Todas las Parroquia ");
        } else {
            ss.agregarParametro("PARROQUIA", parroquia.getCodigoParroquia());
            ss.setNombreDocumento("Parroquia " + parroquia.getDescripcion());
        }
        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.sisLogo));
        ss.agregarParametro("LOGO2", JsfUtil.getRealPath(SisVars.sisLogo1));
        ss.setNombreReporte("reportesPrediosUrbanizacion");
        String path = FacesContext.getCurrentInstance().getExternalContext().getRealPath("/");
        ss.agregarParametro("SUBREPORT_DIR", path + "reportes//");
        ss.setNombreSubCarpeta("catastro");
        ss.setTieneDatasource(true);
        JsfUtil.redirectNewTab(SisVars.urlbase + "Documento");
    }

    /**
     * @return
     */
    public List<CatParroquia> getParroquias() {
        Map<String, Object> paramt = new HashMap<>();
        paramt.put("idCanton", manager.find(Querys.getParroquiasByCanton, new String[]{"codigoNacional", "codNac"}, new Object[]{SisVars.CANTON, SisVars.PROVINCIA}));
        return manager.findObjectByParameterOrderList(CatParroquia.class, paramt, new String[]{"idCanton"}, true);
//        return serv.findAllEntCopy(CatParroquia.class) ;
    }

    /**
     * @param px
     * @return
     */
    public String claveCatastral(CatPredio px) {
        return Utils.claveCatastral(px);
    }

    /**
     * @return
     */
    public boolean predioActivo() {
        if (!predio.getEstado().equalsIgnoreCase(EstadosPredio.ACTIVO)) {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El predio no se encuentra Activo.");
            return false;
        }
        if (appconfig.isLocked(sess.getIpClient() + ":" + sess.getNameUser(), predio.getId())) {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia", "El predio está siendo editado por otro usuario");
            return false;
        }
        appconfig.lockPredio(sess.getIpClient() + ":" + sess.getNameUser(), predio.getId());
        return true;
    }

    /**
     * @param pre
     */
    public void continuar(CatPredio pre) {
        if (pre.getId() != null) {
            ss.instanciarParametros();
            ss.agregarParametro("idPredio", pre.getId());
            ss.agregarParametro("edit", true);
            ss.agregarParametro("numPredio", pre.getNumPredio());
            com.origami.common.util.JsfUtil.redirect("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
            predio = new CatPredio();
        } else {
            com.origami.common.util.JsfUtil.addWarningMessage("Advertencia!", "El predio no registra ninguna matricula inmobiliaria, revise que los datos ingresados sean correctos");
        }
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
    public UserSession getSess() {
        return sess;
    }

    /**
     * @param sess
     */
    public void setSess(UserSession sess) {
        this.sess = sess;
    }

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
    public int getOptFiltro() {
        return optFiltro;
    }

    /**
     * @param optFiltro
     */
    public void setOptFiltro(int optFiltro) {
        this.optFiltro = optFiltro;
    }

    /**
     * @return
     */
    public boolean getFiltro() {
        return filtro;
    }

    /**
     * @param filtro
     */
    public void setFiltro(boolean filtro) {
        this.filtro = filtro;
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
    public ServletSession getSs() {
        return ss;
    }

    /**
     * @param ss
     */
    public void setSs(ServletSession ss) {
        this.ss = ss;
    }

    /**
     * @return
     */
    public PdfReporte getReporte() {
        return reporte;
    }

    /**
     * @param reporte
     */
    public void setReporte(PdfReporte reporte) {
        this.reporte = reporte;
    }

    /**
     * @return
     */
    public LazyModel<Predio> getHistorico() {
        return historico;
    }

    /**
     * @param historico
     */
    public void setHistorico(LazyModel<Predio> historico) {
        this.historico = historico;
    }

    /**
     * @return
     */
    public CatCiudadela getCiudadela() {
        return ciudadela;
    }

    /**
     * @param ciudadela
     */
    public void setCiudadela(CatCiudadela ciudadela) {
        this.ciudadela = ciudadela;
    }

    /**
     * @return
     */
    public List<CatPredio> getPredSel() {
        return predSel;
    }

    /**
     * @param predSel
     */
    public void setPredSel(List<CatPredio> predSel) {
        this.predSel = predSel;
    }

    /**
     * @return
     */
    public Boolean getAct() {
        return act;
    }

    /**
     * @param act
     */
    public void setAct(Boolean act) {
        this.act = act;
    }

    /**
     * @return
     */
    public Integer getMinimo() {
        return minimo;
    }

    /**
     * @param minimo
     */
    public void setMinimo(Integer minimo) {
        this.minimo = minimo;
    }

    /**
     * @return
     */
    public Integer getMaximo() {
        return maximo;
    }

    /**
     * @param maximo
     */
    public void setMaximo(Integer maximo) {
        this.maximo = maximo;
    }

    /**
     * @return
     */
    public CatPredioPropietario getPropietario() {
        return propietario;
    }

    /**
     * @param propietario
     */
    public void setPropietario(CatPredioPropietario propietario) {
        this.propietario = propietario;
    }

    /**
     * @return
     */
    public CatEnte getContribuyenteConsulta() {
        return contribuyenteConsulta;
    }

    /**
     * @param contribuyenteConsulta
     */
    public void setContribuyenteConsulta(CatEnte contribuyenteConsulta) {
        this.contribuyenteConsulta = contribuyenteConsulta;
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
    public CatPredio getP() {
        return p;
    }

    /**
     * @param p
     */
    public void setP(CatPredio p) {
        this.p = p;
    }

    /**
     * @return
     */
    public Integer getAnio() {
        return anio;
    }

    /**
     * @param anio
     */
    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    /**
     * @return
     */
    public Integer getTipoReporte() {
        return tipoReporte;
    }

    /**
     * @param tipoReporte
     */
    public void setTipoReporte(Integer tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    /**
     * @return
     */
    public List<AclUser> getUsuarios() {
        if (usuarios == null) {
            usuarios = catas.getUserActivos();
        }
        return usuarios;
    }

    /**
     * @param usuarios
     */
    public void setUsuarios(List<AclUser> usuarios) {
        this.usuarios = usuarios;
    }

    /**
     * @return
     */
    public AclUser getUser() {
        return user;
    }

    /**
     * @param user
     */
    public void setUser(AclUser user) {
        this.user = user;
    }

    /**
     * @return
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * @param fecha
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * @return
     */
    public Long getCanton() {
        return canton;
    }

    /**
     * @param canton
     */
    public void setCanton(Long canton) {
        this.canton = canton;
    }

    /**
     *
     */
    public void gestionarAlicuotas() {
        if (predio != null) {
            ss.agregarParametro("numPredio", predio.getNumPredio());
            ss.agregarParametro("idPredio", predio.getId());
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/gestionarPH.xhtml");
        }
    }

    /**
     * @return
     */
    public boolean isAccionDivisionFusion() {
        return accionDivisionFusion;
    }

    /**
     * @param accionDivisionFusion
     */
    public void setAccionDivisionFusion(boolean accionDivisionFusion) {
        this.accionDivisionFusion = accionDivisionFusion;
    }

    /**
     *
     */
    public void checkEstado() {

        if (predio != null) {
            if (predio.getEstado().equals("I") || predio.getEstado().equals("H")) {
                accionDivisionFusion = false;
            } else {
                accionDivisionFusion = true;
            }
        }
    }

    /**
     * @return
     */
    public String getTipoPredio() {
        return tipoPredio;
    }

    /**
     * @param tipoPredio
     */
    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    /**
     *
     */
    public void consultaTipoPredio() {
        predios.setTipoPredio(tipoPredio);
    }

    /**
     * @return
     */
    public Date getFecha_hasta() {
        return fecha_hasta;
    }

    /**
     * @param fecha_hasta
     */
    public void setFecha_hasta(Date fecha_hasta) {
        this.fecha_hasta = fecha_hasta;
    }

    /**
     *
     */
    public void eliminarPredio() {
        if (!this.predioActivo()) {
            JsfUtil.update("frmPredios");
        } else {
            EliminacionPredioPost ev = new EliminacionPredioPost();
            ev.setCodPredio(predio.getClaveCat());
            ev.setNumPredio(predio.getNumPredio().longValue());
            ev.setPredio(predio);
            eventEliminarPredio.fire(ev);
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/predios.xhtml");
        }
    }

    /**
     *
     */
    public void cession() {
        if (!this.predioActivo()) {
            JsfUtil.update("frmPredios");
        } else {
            throw new RuntimeException("Opcion no se encuentra implementada.");
        }
    }

    /**
     *
     */
    public void loadResponsablesPredio() {
        try {
            Object object = predios.getFilterss().get("catPredioPropietarioCollection.ciuCedRuc");
            if (predios.getFilterss() != null) {
                if (object != null) {
                    if (object.toString().trim().length() > 0) {
                        Map<String, Object> paramt = new HashMap<>();
                        paramt.put("ciuCedRuc", object);
                        try {
                            responsable = manager.findObjectByParameter(CiuCiudadano.class, paramt);
                            if (responsable != null) {
                                predios.getFilterss().put("catPredioPropietarioCollection.ciuCedRuc", this.responsable.getCiuCedRuc());
                                JsfUtil.update("frmPredios:dtPredios");
                                return;
                            } else {
                                Utils.openDialog("/resources/dialog/Ciudadanos", null);
                            }
                        } catch (Exception e) {
                            System.out.println("Error al buscar responsable del predio " + e.getMessage());
                        }
                    }
                }
            }

            Utils.openDialog("/resources/dialog/Ciudadanos", null);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, null, e);
        }
    }

    /**
     * @param event
     */
    public void selectedResponsableCiudadano(SelectEvent event) {
        this.responsable = (CiuCiudadano) event.getObject();
        if (this.responsable != null) {
            predios.getFilterss().put("catPredioPropietarioCollection.ciuCedRuc", this.responsable.getCiuCedRuc());
        } else {
            com.origami.common.util.JsfUtil.addErrorMessage("Error", "Ciudadano no seleccionado.");
        }
    }

    /**
     * @return
     */
    public CiuCiudadano getResponsable() {
        return responsable;
    }

    /**
     * @param responsable
     */
    public void setResponsable(CiuCiudadano responsable) {
        this.responsable = responsable;
    }

    /**
     * @param opcion
     */
    public void imprimirReporte(int opcion) {
        switch (opcion) {
            case 1:
                this.reportePredioUsuario();
                break;
            case 2:
                this.reporteModificacionesxUsuario();
                break;
            case 3:
                this.reporteModificacionesxFecha();
                break;
            default:
                this.reporteModificacionesxFecha();
        }
    }

    /**
     * @param predialant
     * @return
     */
    public List<String> verificarRestriccion(String predialant) {
        List<RestricionPredio> rest = dataBaseIb.findRestriccionPredio(predialant);
        List<String> observacionRestricciones = null;
        if (rest != null) {
            observacionRestricciones = new ArrayList<>();
            for (RestricionPredio rt : rest) {
                observacionRestricciones.add("Tipo de Restricción " + rt.getRestricciones().getDescripcionRestriccion()
                        + ", " + Utils.isEmpty(rt.getComentario()));
            }
        }
        return observacionRestricciones;
    }

    /**
     * @return
     */
    public String getMessageConfirm() {
        return messageConfirm;
    }

    /**
     * @param messageConfirm
     */
    public void setMessageConfirm(String messageConfirm) {
        this.messageConfirm = messageConfirm;
    }

    /**
     * @param message
     */
    public void updateMessage(String message) {
        System.out.println("Entro al update message");
        this.messageConfirm = message;
    }

    /**
     * @return
     */
    public Long getNumPrediosActivos() {
        return numPrediosActivos;
    }

    /**
     * @param numPrediosActivos
     */
    public void setNumPrediosActivos(Long numPrediosActivos) {
        this.numPrediosActivos = numPrediosActivos;
    }

    /**
     * @return
     */
    public Long getNumPredios() {
        return numPredios;
    }

    /**
     * @param numPredios
     */
    public void setNumPredios(Long numPredios) {
        this.numPredios = numPredios;
    }

    /**
     * @return
     */
    public Long getNumPrediosInactivos() {
        return numPrediosInactivos;
    }

    /**
     * @param numPrediosInactivos
     */
    public void setNumPrediosInactivos(Long numPrediosInactivos) {
        this.numPrediosInactivos = numPrediosInactivos;
    }

    /**
     * @return
     */
    public Long getNumPrediosHistorico() {
        return numPrediosHistorico;
    }

    /**
     * @param numPrediosHistorico
     */
    public void setNumPrediosHistorico(Long numPrediosHistorico) {
        this.numPrediosHistorico = numPrediosHistorico;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluosTerrenos() {
        return avaluosTerrenos;
    }

    /**
     * @param avaluosTerrenos
     */
    public void setAvaluosTerrenos(BigDecimal avaluosTerrenos) {
        this.avaluosTerrenos = avaluosTerrenos;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluosConstruccion() {
        return avaluosConstruccion;
    }

    /**
     * @param avaluosConstruccion
     */
    public void setAvaluosConstruccion(BigDecimal avaluosConstruccion) {
        this.avaluosConstruccion = avaluosConstruccion;
    }

    /**
     * @return
     */
    public BigDecimal getAvaluosPropiedad() {
        return avaluosPropiedad;
    }

    /**
     * @param avaluosPropiedad
     */
    public void setAvaluosPropiedad(BigDecimal avaluosPropiedad) {
        this.avaluosPropiedad = avaluosPropiedad;
    }

    /**
     * @return
     */
    public Long getNumPrediosPrivados() {
        return numPrediosPrivados;
    }

    /**
     * @param numPrediosPrivados
     */
    public void setNumPrediosPrivados(Long numPrediosPrivados) {
        this.numPrediosPrivados = numPrediosPrivados;
    }

    /**
     * @return
     */
    public Long getNumPrediosPublicos() {
        return numPrediosPublicos;
    }

    /**
     * @param numPrediosPublicos
     */
    public void setNumPrediosPublicos(Long numPrediosPublicos) {
        this.numPrediosPublicos = numPrediosPublicos;
    }

    /**
     * @return
     */
    public Long getConteoPrediosUrbanos() {
        return conteoPrediosUrbanos;
    }

    /**
     * @param conteoPrediosUrbanos
     */
    public void setConteoPrediosUrbanos(Long conteoPrediosUrbanos) {
        this.conteoPrediosUrbanos = conteoPrediosUrbanos;
    }

    /**
     * @return
     */
    public Long getConteoPrediosRurales() {
        return conteoPrediosRurales;
    }

    /**
     * @param conteoPrediosRurales
     */
    public void setConteoPrediosRurales(Long conteoPrediosRurales) {
        this.conteoPrediosRurales = conteoPrediosRurales;
    }

}
