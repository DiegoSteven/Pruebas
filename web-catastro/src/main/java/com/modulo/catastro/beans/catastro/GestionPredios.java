/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.beans.catastro;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.CatPredioPropietario;
import com.modulo.catastro.entities.PredioTotales;
import com.modulo.catastro.entities.historic.Predio;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.app.AcesosFicha;
import com.origami.app.AppConfig;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.geo.GeodataService;
import com.origami.sgm.lazymodels.CatPredioLazy;
import jakarta.annotation.PostConstruct;
import jakarta.faces.component.UIColumn;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.ValueHolder;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.TabChangeEvent;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.MenuModel;
import org.primefaces.util.ComponentUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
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
    protected static final long serialVersionUID = 1L;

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
    @Inject
    private AcesosFicha acesosFicha;
    /**
     *
     */
    protected int optFiltro;
    /**
     *
     */
    protected Boolean filtro;
    /**
     *
     */
    protected CatPredio predio;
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
    @Inject
    protected Entitymanager manager;
    /**
     *
     */
    protected CatPredioPropietario propietario;
    /**
     *
     */
    protected Integer anio = Utils.getAnio(new Date());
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
    @Inject
    protected GeodataService geodataService;
    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb dataBaseIb;
    /**
     *
     */
    protected String tipoPredio = null;
    /**
     *
     */
    protected String messageConfirm;
    private MenuModel model;
    private PredioTotales totales;

    /**
     *
     */
    @PostConstruct
    protected void load() {
        if (!JsfUtil.isAjaxRequest()) {
            messageConfirm = " ¿ Esta seguro que desea eliminar el predio seleccionado ? ";
            try {
                if (sess != null) {
                    optFiltro = 4;
                    filtro = true;
                    ss.instanciarParametros();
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
                        predios.addFilter("estado", BusquedaModel.WhereCondition.in(EstadosPredio.ACTIVOS_TEMPORALES, false, false));
                    }
                    predios.addSorted("estado", "ASC");
                    predios.addSorted("numPredio", "ASC");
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
        item.setValue(value);
        item.setTitle(title);
        item.setCommand(command);
        item.setIcon(icon);
        return item;
    }


///  Opciones dentro del click derecho
    /**
     *
     */
    public void transferenciaDominio() {
        if (predio != null) {
            if (!this.predioActivo()) {
                return;
            }
            if (this.poseeDeudas(predio)) {
                JsfUtil.addWarningMessage("Advertencia!", "El predio seleccionado posee deudas");
            } else {
                ss.agregarParametro("numPredio", predio.getNumPredio());
                ss.agregarParametro("idPredio", predio.getId());
                ss.agregarParametro("imprimir", true);
                JsfUtil.redirectFaces("/vistaprocesos/catastro/transferenciaDominio/transferenciaDominio.xhtml");
            }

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
            JsfUtil.redirectNewTab(SisVars.urlbase + "/vistaprocesos/catastro/historicoPredio.xhtml?val=" + px.getId());
        } else {
            JsfUtil.addWarningMessage("Advertencia", "Debe seleccionar un predio del historico");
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
            JsfUtil.redirectNewTab(SisVars.urlbase + "/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }
    }

    ///  Fin de opciones dentro del click derecho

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
        try {
            System.out.println("Carga de totales");
            totales = catas.totalesPredio();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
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
    public void consultar() {
        try {
            switch (optFiltro) {
                case 6:
                    predios.setEsPropiedadHorizontal(true);
                    break;
            }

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
            JsfUtil.addWarningMessage("Advertencia", "El predio no se encuentra Activo.");
            return false;
        }
        if (appconfig.isLocked(sess.getIpClient() + ":" + sess.getNameUser(), predio.getId())) {
            JsfUtil.addWarningMessage("Advertencia", "El predio está siendo editado por otro usuario");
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
            JsfUtil.redirect("/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
            predio = new CatPredio();
        } else {
            JsfUtil.addWarningMessage("Advertencia!", "El predio no registra ninguna matricula inmobiliaria, revise que los datos ingresados sean correctos");
        }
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
            JsfUtil.addErrorMessage("Error", "Ciudadano no seleccionado.");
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


    public PredioTotales getTotales() {
        return totales;
    }

    public void setTotales(PredioTotales totales) {
        this.totales = totales;
    }
}
