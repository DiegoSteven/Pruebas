/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.session;

import com.origami.catastro.extras.procesos.ventanilla.models.DatosReporte;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

/**
 *
 * @author origami-idea
 */
@Named
@SessionScoped
public class ServletSession implements Serializable {

    /**
     * Lista de {@link Map} para agregar un nuevo reporte al reporte principal.
     */
    private List<Map> reportes;
    /**
     * Parametros para el reporte principal tambien usado para pasar parametros
     * a otros facelet.
     */
    private Map parametros = null;
    private Boolean tieneDatasource;
    private String nombreReporte;
    private String nombreDocumento;
    private String nombreSubCarpeta;
    private byte[] reportePDF;
    private Boolean encuadernacion = Boolean.FALSE;
    private List dataSource;
    private Boolean agregarReporte = Boolean.FALSE;
    private Boolean fondoBlanco = Boolean.TRUE;
    private Boolean onePagePerSheet = Boolean.FALSE;
    private String contentType = "pdf";
    private Integer margen;
    private Boolean firmarDoc = Boolean.FALSE;
    private Boolean imprimir = Boolean.FALSE;
    private Object tempData = null;
    private Boolean saveFile = false;
    private String urlSaveFile;


    private DatosReporte datosReporte;
    private String urlWebService;


    /**
     * Inicializa el mapa de parametros.
     */
    public void instanciarParametros() {
        parametros = new HashMap();
    }

    /**
     * Permite agregar un parametro para generar el reporte.
     *
     * @param nombre Nombre del parametro
     * @param value Valor del parametro
     */
    public void agregarParametro(String nombre, Object value) {
        if (parametros == null) {
            this.instanciarParametros();
        }
        parametros.put(nombre, value);
    }

    /**
     * Verifica si existe el parametro agregado.
     *
     * @param parametro
     * @return
     */
    public boolean tieneParametro(Object parametro) {
        if (parametros == null) {
            return false;
        }
        return parametros.containsKey(parametro);
    }

    /**
     * Obtiene el valor que tiene un parametro sis existe.
     *
     * @param parametro
     * @return
     */
    public Object getParametro(Object parametro) {
        if (parametros == null) {
            return null;
        }
        return parametros.get(parametro);
    }

    /**
     * Obtiene todos la lista de mapas
     *
     * @return
     */
    public List<Map> getReportes() {
        return reportes;
    }

    /**
     * Permite setear una lista de parametros.
     *
     * @param reportes
     */
    public void setReportes(List<Map> reportes) {
        this.reportes = reportes;
    }

    /**
     * <p>
     * En el {@link Map} debe esta incluido un parametro con
     * <code>nombreReporte</code> donde se va tomar el nombre del reporte que se
     * va agregar al final del primero.</p>
     * <p>
     * Si el reporte seencuentra en la misma carpeta tomara en el nombre de la
     * variable <code>nombreSubCarpeta</code> para el caso que se encuentre en
     * otra carpeta se debe incluir otro parametro
     * <code>nombreSubCarpeta</code>.<p>
     * @param map Mapa con los parametros a insertar para agregar un nuevo
     * reporte al reporte incial.
     */
    public void addParametrosReportes(Map map) {
        if (reportes == null) {
            reportes = new ArrayList<>();
        }
        reportes.add(map);
    }

    /**
     * Verifica si la lista de parametros esta vacia.
     *
     * @return True si esta vacia, caso contrario false.
     */
    public boolean estaVacio() {
        if (parametros != null) {
            return parametros.isEmpty();
        } else {
            return true;
        }
    }

    /**
     * Obtiene el valor que tiene un parametro sis existe.
     *
     * @param parametro
     * @return
     */
    public Object retornarValor(Object parametro) {
        return parametros.get(parametro);
    }

    /**
     * Borra los datos esta bean de session.
     */
    public void borrarDatos() {
        parametros = null;
        tieneDatasource = null;
        nombreReporte = null;
        nombreDocumento = null;
        nombreSubCarpeta = null;
        reportePDF = null;
        encuadernacion = Boolean.FALSE;
        agregarReporte = Boolean.FALSE;
        reportes = null;
        firmarDoc = Boolean.FALSE;
        imprimir = Boolean.FALSE;
        tempData = null;
        dataSource = null;
        urlWebService = null;
    }

    /**
     * Borra los datos de reportes.
     */
    public void borrarParametros() {
        parametros = null;
        reportes = null;
        tieneDatasource = null;
    }

    /**
     * Obtiene el valor de parametros.
     *
     * @param parametro
     * @return
     */
    public Object getValor(String parametro) {
        return parametros.get(parametro);
    }

    /**
     *
     * @return
     */
    public Boolean validarCantidadDeParametrosDelServlet() {
        return parametros != null && parametros.size() > 0;
    }

    /**
     *
     * @return
     */
    public Map getParametros() {
        return parametros;
    }

    /**
     *
     * @param parametros
     */
    public void setParametros(Map parametros) {
        this.parametros = parametros;
    }

    /**
     *
     * @return
     */
    public Boolean getTieneDatasource() {
        return tieneDatasource;
    }

    /**
     *
     * @param tieneDatasource
     */
    public void setTieneDatasource(Boolean tieneDatasource) {
        this.tieneDatasource = tieneDatasource;
    }

    /**
     *
     * @return
     */
    public String getNombreReporte() {
        return nombreReporte;
    }

    /**
     *
     * @param nombreReporte
     */
    public void setNombreReporte(String nombreReporte) {
        this.nombreReporte = nombreReporte;
    }

    /**
     *
     * @return
     */
    public String getNombreDocumento() {
        if (nombreReporte != null) {
            nombreDocumento = nombreReporte;
        }
        return nombreDocumento;
    }

    /**
     *
     * @param nombreDocumento
     */
    public void setNombreDocumento(String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
    }

    /**
     *
     * @return
     */
    public String getNombreSubCarpeta() {
        return nombreSubCarpeta;
    }

    /**
     *
     * @param nombreSubCarpeta
     */
    public void setNombreSubCarpeta(String nombreSubCarpeta) {
        this.nombreSubCarpeta = nombreSubCarpeta;
    }

    /**
     *
     * @return
     */
    public byte[] getReportePDF() {
        return reportePDF;
    }

    /**
     *
     * @param reportePDF
     */
    public void setReportePDF(byte[] reportePDF) {
        this.reportePDF = reportePDF;
    }

    /**
     *
     * @return
     */
    public Boolean getEncuadernacion() {
        return encuadernacion;
    }

    /**
     *
     * @param encuadernacion
     */
    public void setEncuadernacion(Boolean encuadernacion) {
        this.encuadernacion = encuadernacion;
    }

    /**
     *
     * @return
     */
    public List getDataSource() {
        return dataSource;
    }

    /**
     *
     * @param dataSource
     */
    public void setDataSource(List dataSource) {
        this.dataSource = dataSource;
    }

    /**
     *
     * @return
     */
    public Boolean getAgregarReporte() {
        return agregarReporte;
    }

    /**
     *
     * @param agregarReporte
     */
    public void setAgregarReporte(Boolean agregarReporte) {
        this.agregarReporte = agregarReporte;
    }

    /**
     *
     * @return
     */
    public Boolean getFondoBlanco() {
        return fondoBlanco;
    }

    /**
     *
     * @param fondoBlanco
     */
    public void setFondoBlanco(Boolean fondoBlanco) {
        this.fondoBlanco = fondoBlanco;
    }

    /**
     *
     * @return
     */
    public Boolean getOnePagePerSheet() {
        return onePagePerSheet;
    }

    /**
     *
     * @param onePagePerSheet
     */
    public void setOnePagePerSheet(Boolean onePagePerSheet) {
        this.onePagePerSheet = onePagePerSheet;
    }

    /**
     *
     * @return
     */
    public String getContentType() {
        return contentType;
    }

    /**
     *
     * @param contentType
     */
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    /**
     *
     * @return
     */
    public Integer getMargen() {
        return margen;
    }

    /**
     *
     * @param margen
     */
    public void setMargen(Integer margen) {
        this.margen = margen;
    }

    /**
     *
     * @return
     */
    public Boolean getFirmarDoc() {
        return firmarDoc;
    }

    /**
     *
     * @param firmarDoc
     */
    public void setFirmarDoc(Boolean firmarDoc) {
        this.firmarDoc = firmarDoc;
    }

    /**
     *
     * @return
     */
    public Boolean getImprimir() {
        return imprimir;
    }

    /**
     *
     * @param imprimir
     */
    public void setImprimir(Boolean imprimir) {
        this.imprimir = imprimir;
    }

    /**
     *
     * @return
     */
    public Object getTempData() {
        return tempData;
    }

    /**
     *
     * @param tempData
     */
    public void setTempData(Object tempData) {
        this.tempData = tempData;
    }

    /**
     *
     * @param parametro
     * @return
     */
    public boolean existeParametro(String parametro) {
        if (parametros == null) {
            return false;
        }
        return parametros.containsKey(parametro);
    }

    /**
     *
     * @param nombre
     * @param value
     */
    public void addParametro(String nombre, Object value) {
        if (parametros == null) {
            instanciarParametros();
        }
        parametros.put(nombre, value);
    }

    public Boolean getSaveFile() {
        return saveFile;
    }

    public void setSaveFile(Boolean saveFile) {
        this.saveFile = saveFile;
    }

    public String getUrlSaveFile() {
        return urlSaveFile;
    }

    public void setUrlSaveFile(String urlSaveFile) {
        this.urlSaveFile = urlSaveFile;
    }

    public DatosReporte getDatosReporte() {
        return datosReporte;
    }

    public void setDatosReporte(DatosReporte datosReporte) {
        this.datosReporte = datosReporte;
    }

    public String getUrlWebService() {
        return urlWebService;
    }

    public void setUrlWebService(String urlWebService) {
        this.urlWebService = urlWebService;
    }

}
