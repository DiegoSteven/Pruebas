/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.modulo.catastro.entities.CatEscrituraPropietario;
import com.modulo.catastro.entities.CatPredioPropietario;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.lazymodels.BaseLazyDataModel;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Controlador del facelet de transferecniasDominios, donde se visualiza las que
 * ha sido ingresadas y las acentadas
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class TransferenciasDominios implements Serializable {

    private static final Logger LOG = Logger.getLogger(TransferenciasDominios.class.getName());

    /**
     *
     */
    protected CatEscrituraPropietario cep;

    /**
     *
     */
    protected BaseLazyDataModel<CatEscrituraPropietario> lazy;

    /**
     *
     */
    @Inject
    protected ServletSession ss;

    /**
     *
     */
    @Inject
    protected UserSession sess;

    /**
     *
     */
    @Inject
    protected Entitymanager manager;

    /**
     * Inicializa los datos del formulario
     */
    @PostConstruct
    public void load() {
        try {
            lazy = new BaseLazyDataModel<>(CatEscrituraPropietario.class, "id", "DESC");
        } catch (Exception ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
    }

    /**
     * @param trans
     */
    public void acentarTransferecnia(CatEscrituraPropietario trans) {
        if (trans.getEscritura() != null) {
            if (trans.getEscritura().getEstado().equalsIgnoreCase(EstadosPredio.TEMPORAL)
                    || trans.getPropietario().getEstado().equalsIgnoreCase(EstadosPredio.TEMPORAL)) {
                ss.agregarParametro("numPredio", trans.getPropietario().getPredio().getNumPredio());
                ss.agregarParametro("idPredio", trans.getPropietario().getPredio().getId());
                ss.agregarParametro("idTranferecnia", trans.getId());
                ss.agregarParametro("imprimir", false);
                JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/transferenciaDominio/transferenciaDominio.xhtml");
            } else {
                JsfUtil.addErrorMessage("Error", "Registro no esta en estado temporal.");
            }
        } else {
            JsfUtil.addErrorMessage("Error", "Registro no esta en estado temporal.");
        }
    }

    /**
     * Reimprime la actualizacion catastral
     *
     * @param trans CatEscrituraPropietario a reimprimir
     */
    public void imprimir(CatEscrituraPropietario trans) {
        if (trans == null) {
            JsfUtil.addErrorMessage("Error", "Registro no esta en estado temporal.");
            return;
        }
        String OTORGADO_POR = "";
        int count = 0;
        for (CatPredioPropietario pt : trans.getEscritura().getPredio().getCatPredioPropietarioCollection()) {
            if (count == 0) {
                OTORGADO_POR += pt.getExtras().getNombresCompletos();
            } else {
                OTORGADO_POR += " - " + pt.getExtras().getNombresCompletos();
            }
        }
        ss.instanciarParametros();
        ss.setNombreDocumento("actualizacionCatastral" + trans.getEscritura().getExtras().getNumeroActualizacion());
        ss.setNombreSubCarpeta("/catastro/certificados/");
        ss.setNombreReporte("certificadoActualizacionCatastral");
        ss.agregarParametro("LOGO", JsfUtil.getRealPath(SisVars.logoReportes));
        ss.agregarParametro("LOGO_1", JsfUtil.getRealPath(SisVars.sisLogo1));
        String footer = SisVars.sisLogo1.substring(0, SisVars.sisLogo1.length() - 6) + "-footer.png";
        ss.agregarParametro("LOGO_FOOTER", JsfUtil.getRealPath(footer));
        ss.agregarParametro("TITULO", SisVars.NOMBREMUNICIPIO);
        ss.agregarParametro("SUBREPORT_DIR", JsfUtil.getRealPath(SisVars.REPORTES + "/"));
        ss.agregarParametro("NOMBRE_CERTIFICADO", "CERTIFICADO DE ACTUALIZACION CATASTRAL");
        ss.agregarParametro("FUNCIONARIO", sess.getNombrePersonaLogeada());
        ss.agregarParametro("OTORGADO_POR", OTORGADO_POR);
        ss.setTieneDatasource(Boolean.FALSE);
        ss.setDataSource(Arrays.asList(trans));
        JsfUtil.redirectFacesNewTab("/Documento");
    }

    /**
     * @param trans
     */
    public void eliminar(CatEscrituraPropietario trans) {
        this.manager.delete(trans);
        this.manager.delete(trans.getEscritura());
        this.manager.delete(trans.getPropietario());
    }

    /**
     * Variable para almacenar el CatEscrituraPropietario seleccionado
     *
     * @return
     */
    public CatEscrituraPropietario getCep() {
        return cep;
    }

    /**
     * Metodo de asignacion de CatEscrituraPropietario seleccionado
     *
     * @param cep
     */
    public void setCep(CatEscrituraPropietario cep) {
        this.cep = cep;
    }

    /**
     * Lazy de CatEscrituraPropietario
     *
     * @return listado paginado
     */
    public BaseLazyDataModel<CatEscrituraPropietario> getLazy() {
        return lazy;
    }

    /**
     * Metodo de asignacion de Lazy de CatEscrituraPropietario
     *
     * @param lazy
     */
    public void setLazy(BaseLazyDataModel<CatEscrituraPropietario> lazy) {
        this.lazy = lazy;
    }

}
