/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.session;

import com.modulo.catastro.models.DatosReporte;
import com.modulo.catastro.models.FirmaDocumento;
import com.modulo.catastro.utils.Utils;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

@Named
@SessionScoped
public class ServletSession implements Serializable {

    private List<Map> reportes;
    private Map parametros = null;
    private Boolean tieneDatasource;
    private String nombreReporte;
    private String nombreDocumento;
    private String nombreSubCarpeta;
    private String contentType;
    private byte[] reportePDF;
    private List dataSource;
    private Object data;
    private Boolean agregarReporte = Boolean.FALSE;
    private Boolean fondoBlanco = Boolean.TRUE;
    private Boolean onePagePerSheet = Boolean.FALSE;
    private Boolean imprimir = Boolean.FALSE;
    private Boolean firmarDoc = Boolean.FALSE;
    private String urlSaveFile;


    private Boolean imprimeRuta = Boolean.FALSE;
    private Object tempData;
    private Boolean saveFile = false;
    private DatosReporte datosReporte;
    private Boolean generandoReporte;
    private Boolean mergePdfOtherBack = false;

    private String urlWebService;
    private List<FirmaDocumento> documentosFirmaRelacionado;
    private List<String> rutaDocumentos;


    public void addRutaDocumentos(String data) {
        if (rutaDocumentos == null) {
            rutaDocumentos = new ArrayList<>();
        }
        rutaDocumentos.add(data);
    }


    public List<String> getRutaDocumentos() {
        return rutaDocumentos;
    }

    public void setRutaDocumentos(List<String> rutaDocumentos) {
        this.rutaDocumentos = rutaDocumentos;
    }

    public Boolean getImprimeRuta() {
        return imprimeRuta;
    }

    public void setImprimeRuta(Boolean imprimeRuta) {
        this.imprimeRuta = imprimeRuta;
    }

    public void instanciarParametros() {
        parametros = new HashMap();
    }

    public void agregarParametro(String nombre, Object value) {
        if (parametros == null) {
            instanciarParametros();
        }
        parametros.put(nombre, value);
    }

    public boolean tieneParametro(Object parametro) {
        if (parametros == null) {
            return false;
        }
        return parametros.containsKey(parametro);
    }

    public void borrarDosFirmaRelacionados() {
        documentosFirmaRelacionado = null;
    }

    public List<Map> getReportes() {
        return reportes;
    }

    public void setReportes(List<Map> reportes) {
        this.reportes = reportes;
    }

    /**
     * En el <code>Map</code> debe esta incluido un parametro con
     * <code>nombreReporte</code> donde se va tomar el nombre del reporte que se
     * va agregar al final del primero.
     * <p>
     * Si el reporte seencuentra en la misma carpeta tomara en el nombre de la
     * variable <code>nombreSubCarpeta</code> para el caso que se encuentre en
     * otra carpeta se debe incluir otro parametro <code>nombreSubCarpeta</code>
     *
     * @param map Object
     */
    public void addParametrosReportes(Map map) {
        if (reportes == null) {
            reportes = new ArrayList<>();
        }
        reportes.add(map);
    }

    public void addParametro(String nombre, Object value) {
        if (parametros == null) {
            instanciarParametros();
        }
        parametros.put(nombre, value);
    }


    public boolean estaVacio() {
        if (parametros != null) {
            return parametros.isEmpty();
        } else {
            return true;
        }
    }

    public Object retornarValor(Object parametro) {
        return parametros.get(parametro);
    }

    public void borrarDatos() {
        parametros = null;
        tieneDatasource = null;
        nombreReporte = null;
        nombreDocumento = null;
        nombreSubCarpeta = null;
        contentType = null;
        reportePDF = null;
        agregarReporte = Boolean.FALSE;
        reportes = null;
        imprimeRuta = Boolean.FALSE;
        urlWebService = null;
        dataSource = null;
        data = null;
        rutaDocumentos = null;
        documentosFirmaRelacionado = null;
    }

    public void borrarParametros() {
        parametros = null;
        reportes = null;
        tieneDatasource = null;
    }

    public Boolean validarCantidadDeParametrosDelServlet() {
        return parametros != null && parametros.size() > 0;
    }

    public Map getParametros() {
        return parametros;
    }

    public void setParametros(Map parametros) {
        this.parametros = parametros;
    }

    public Boolean getTieneDatasource() {
        return tieneDatasource;
    }

    public void setTieneDatasource(Boolean tieneDatasource) {
        this.tieneDatasource = tieneDatasource;
    }

    public String getNombreReporte() {
        return nombreReporte;
    }

    public void setNombreReporte(String nombreReporte) {
        this.nombreReporte = nombreReporte;
    }

    public String getNombreDocumento() {
        return nombreDocumento;
    }

    public void setNombreDocumento(String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
    }

    public String getNombreSubCarpeta() {
        return nombreSubCarpeta;
    }

    public void setNombreSubCarpeta(String nombreSubCarpeta) {
        this.nombreSubCarpeta = nombreSubCarpeta;
    }

    public byte[] getReportePDF() {
        return reportePDF;
    }

    public void setReportePDF(byte[] reportePDF) {
        this.reportePDF = reportePDF;
    }

    public List getDataSource() {
        return dataSource;
    }

    public void setDataSource(List dataSource) {
        this.dataSource = dataSource;
    }

    public Boolean getAgregarReporte() {
        return agregarReporte;
    }

    public void setAgregarReporte(Boolean agregarReporte) {
        this.agregarReporte = agregarReporte;
    }

    public Boolean getFondoBlanco() {
        return fondoBlanco;
    }

    public void setFondoBlanco(Boolean fondoBlanco) {
        this.fondoBlanco = fondoBlanco;
    }

    public Boolean getOnePagePerSheet() {
        return onePagePerSheet;
    }

    public void setOnePagePerSheet(Boolean onePagePerSheet) {
        this.onePagePerSheet = onePagePerSheet;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public Boolean getImprimir() {
        return imprimir;
    }

    public void setImprimir(Boolean imprimir) {
        this.imprimir = imprimir;
    }

    public Object getTempData() {
        return tempData;
    }

    public void setTempData(Object tempData) {
        try {
            Object newInstance = tempData.getClass().newInstance();
            newInstance = Utils.cloneClass(tempData);
            this.tempData = newInstance;
        } catch (Exception ex) {
            Logger.getLogger(ServletSession.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public String getUrlWebService() {
        return urlWebService;
    }

    public void setUrlWebService(String urlWebService) {
        this.urlWebService = urlWebService;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public DatosReporte getDatosReporte() {
        return datosReporte;
    }

    public void setDatosReporte(DatosReporte datosReporte) {
        this.datosReporte = datosReporte;
    }

    public List<FirmaDocumento> getDocumentosFirmaRelacionado() {
        return documentosFirmaRelacionado;
    }

    public void setDocumentosFirmaRelacionado(List<FirmaDocumento> documentosFirmaRelacionado) {
        this.documentosFirmaRelacionado = documentosFirmaRelacionado;
    }

    public Boolean getGenerandoReporte() {
        return generandoReporte;
    }

    public void setGenerandoReporte(Boolean generandoReporte) {
        this.generandoReporte = generandoReporte;
    }

    public Boolean getMergePdfOtherBack() {
        return mergePdfOtherBack;
    }

    public void setMergePdfOtherBack(Boolean mergePdfOtherBack) {
        this.mergePdfOtherBack = mergePdfOtherBack;
    }

    public Object getParametro(Object parametro) {
        if (parametros == null) {
            return null;
        }
        return parametros.get(parametro);
    }

    public Boolean getFirmarDoc() {
        return firmarDoc;
    }

    public void setFirmarDoc(Boolean firmarDoc) {
        this.firmarDoc = firmarDoc;
    }

    public boolean existeParametro(String parametro) {
        if (parametros == null) {
            return false;
        }
        return parametros.containsKey(parametro);
    }

    public void setSaveFile(Boolean saveFile) {
        this.saveFile = saveFile;
    }

    public void setUrlSaveFile(String urlSaveFile) {
        this.urlSaveFile = urlSaveFile;
    }
}
