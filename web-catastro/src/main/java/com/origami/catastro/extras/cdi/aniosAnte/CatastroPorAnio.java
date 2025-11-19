/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.cdi.aniosAnte;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.entities.ibarra.PredioAnio;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletResponse;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author PC
 */
@Named
@ViewScoped
public class CatastroPorAnio implements Serializable {

    private static final Logger LOG = Logger.getLogger(CatastroPorAnio.class.getName());
    public static final long serialVersionUID = 1l;

    /**
     *
     */
    @Inject
    protected ServiceDataBaseIb services;
    @Inject
    private CatastroServices catastroService;

    /**
     *
     */
    protected String anio;

    /**
     *
     */
    protected List<String> anios;

    private LazyModel<PredioAnio> prediosAnios;
    private String claveCastastral;
    private String claveAnterior;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        try {
            if (anio == null) {
                anio = (Utils.getAnio(new Date()) - 1) + "";
            }
            anios = services.findAniosPredio(null);
            // Cambia la inicialización para usar arreglo de PredioAnio si usas LazyModelWS
            prediosAnios = new LazyModel<>(PredioAnio.class); // Si usas LazyModelWS, sería:
            // prediosAnios = new LazyModelWS<>(PredioAnio[].class, ...);
            prediosAnios.addFilter("prePh", 0);
            prediosAnios.addSorted("codCatastralPredio", "ASC");
            prediosAnios.addSorted("anioInt", "ASC");
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "initView", e);
        }
    }

    public SelectItem[] getAniosOptions() {
        int cantRegis = anios.size();
        SelectItem[] options = new SelectItem[cantRegis + 1];
        options[0] = new SelectItem("", "Seleccione");
        for (int i = 0; i < cantRegis; i++) {
            options[i + 1] = new SelectItem(anios.get(i), anios.get(i));
        }
        return options;
    }

    public void buscarPredio() {
        try {
            String claveActual = claveCastastral != null ? claveCastastral.trim() : null;
            String claveAnt = claveAnterior != null ? claveAnterior.trim() : null;

            prediosAnios = new LazyModel<>(PredioAnio.class);
            prediosAnios.addSorted("codCatastralPredio", "ASC");
            prediosAnios.addSorted("anioInt", "ASC");

            Long idPredio = null;
            if (Utils.isNotEmptyString(claveActual)) {
                CatPredio predio = catastroService.getPredioByClaveCat(claveActual);
                if (predio != null) {
                    idPredio = predio.getId();
                }
            } else if (Utils.isNotEmptyString(claveAnt)) {
                CatPredio predio = catastroService.getPredioByClaveCatAnt(claveAnt);
                if (predio != null) {
                    idPredio = predio.getId();
                }
            }

            if (idPredio != null) {
                prediosAnios.addFilter("idPredio", idPredio);
            }

            org.primefaces.PrimeFaces.current().ajax().update("dtCatastroPorAnio");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al buscar predio por clave catastral", e);
        }
    }
    /**
     * @return
     */
    public String getAnio() {
        return anio;
    }

    /**
     * @param anio
     */
    public void setAnio(String anio) {
        this.anio = anio;
    }

    /**
     * @return
     */
    public List<String> getAnios() {
        return anios;
    }

    /**
     * @param anios
     */
    public void setAnios(List<String> anios) {
        this.anios = anios;
    }

    /**
     * @return
     */
    public LazyModel<PredioAnio> getPrediosAnios() {
        return prediosAnios;
    }

    /**
     * @param prediosAnios
     */
    public void setPrediosAnios(LazyModel<PredioAnio> prediosAnios) {
        this.prediosAnios = prediosAnios;
    }

    public String getClaveCastastral() {
        return claveCastastral;
    }

    public void setClaveCastastral(String claveCastastral) {
        this.claveCastastral = claveCastastral;
    }

    public String getClaveAnterior() {
        return claveAnterior;
    }

    public void setClaveAnterior(String claveAnterior) {
        this.claveAnterior = claveAnterior;
    }
    private String nullSafe(Object value) {
        return value == null ? "" : value.toString();
    }


    // Java
    public void exportarPrediosAnios() {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        try {
            // Asegura que el LazyModel esté inicializado con los filtros actuales
            if (prediosAnios == null) {
                initView();
            }

            // Obtiene TODOS los registros aplicando filtros y orden del LazyModel
            List<PredioAnio> predios;
            try {
                predios = prediosAnios.getAllDataTyped();
            } catch (Exception ex) {
                LOG.log(Level.SEVERE, "Error al obtener datos de prediosAnios", ex);
                predios = null;
            }

            if (predios == null || predios.isEmpty()) {
                facesContext.addMessage(
                        null,
                        new jakarta.faces.application.FacesMessage(
                                jakarta.faces.application.FacesMessage.SEVERITY_WARN,
                                "No hay datos para exportar", null
                        )
                );
                return;
            }

            HttpServletResponse response = (HttpServletResponse) facesContext
                    .getExternalContext()
                    .getResponse();

            // Prepara respuesta como Excel (Excel abre bien TSV / CSV)
            response.reset();
            response.setContentType("application/vnd.ms-excel");
            response.setHeader("Content-Disposition", "attachment; filename=\"catastro_por_anio.xls\"");

            StringBuilder sb = new StringBuilder();

            // ENCABEZADOS (todas las columnas del dataTable)
            sb.append("Clave Catastral").append('\t')
                    .append("Clave Catastral Anterior").append('\t')
                    .append("Año").append('\t')
                    .append("Nombres").append('\t')
                    .append("Cédula").append('\t')
                    .append("Barrio").append('\t')
                    .append("Calle").append('\t')
                    .append("Número de Predio").append('\t')
                    .append("Área del Predio").append('\t')
                    .append("Área de Construcción").append('\t')
                    .append("Avalúo Solar").append('\t')
                    .append("Avalúo Construcción").append('\t')
                    .append("Valor Valorizable").append('\t')
                    .append("Valor Comercial").append('\n');

            // FILAS (mapea 1 a 1 lo que ves en la tabla)
            for (PredioAnio pa : predios) {
                sb.append(nullSafe(pa.getCodCatastralPredio())).append('\t');
                sb.append(nullSafe(pa.getCodAnteriorPredio())).append('\t');
                sb.append(nullSafe(pa.getAnioInt())).append('\t');
                sb.append(nullSafe(pa.getNombreCompleto())).append('\t');
                sb.append(nullSafe(pa.getCedIdentProp())).append('\t');
                sb.append(nullSafe(pa.getBarrioPredio())).append('\t');
                sb.append(nullSafe(pa.getCallePredio())).append('\t');
                sb.append(nullSafe(pa.getNumeroPredio())).append('\t');
                sb.append(nullSafe(pa.getAreaTotalPredio())).append('\t');
                sb.append(nullSafe(pa.getAreaConstPredio())).append('\t');
                sb.append(nullSafe(pa.getValorTerrenoPredio())).append('\t');
                sb.append(nullSafe(pa.getValorEdificPredio())).append('\t');
                sb.append(nullSafe(pa.getValorElementoValorizable())).append('\t');
                sb.append(nullSafe(pa.getValorComercialPredio())).append('\n');
            }

            byte[] bytes = sb.toString().getBytes("ISO-8859-1");
            response.getOutputStream().write(bytes);
            response.getOutputStream().flush();

            facesContext.responseComplete();
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Error al exportar predios anios", e);
            facesContext.addMessage(
                    null,
                    new jakarta.faces.application.FacesMessage(
                            jakarta.faces.application.FacesMessage.SEVERITY_ERROR,
                            "Error al exportar", e.getMessage()
                    )
            );
        }
    }


}
