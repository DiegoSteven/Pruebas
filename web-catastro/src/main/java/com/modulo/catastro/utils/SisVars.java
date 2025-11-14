package com.modulo.catastro.utils;

public class SisVars {

    public static String ESTADO_FIRMA_FINALIZADA;
    public static String REPORTES;
    public static String URLPLANOIMAGENPREDIO_COL;
    public static String GADMUNICIPIO;
    public static String NOMBREMUNICIPIO = "Gad Ibarra";
    public static Short PROVINCIA = 10;
    public static Short CANTON = 1;
    public static String apiContext;
    public static String app = "ORIGAMIGT-WEB";
    public static String MISION;
    public static String VISION;
    public static String eventMenu = "Acceso al menu";
    public static String eventClick = "Events";
    public static String urlbase;
    public final static String tipoInicioSesionGT = "ORIGAMI_GT";
    public final static String tipoInicioSesionAD = "ACTIVE_DIRECTORY";
    public static String urlInicioSesion = "/iniciarSesion";
    public static String ubicacion = "Ibarra, Ecuador";

    public static String urlDominioValidacion;

    /**
     *
     */
    public static String entityManager;


    public static Boolean habilitarFirma;
    public static Boolean habilitarFirmaAutomatica;

    public static Boolean enviarCertificado;

    public static String ws;
    public static String wsBpmn;
    public static String wsAdministrativo;
    public static String wsDocs;
    public static String wsPublic;
    public static String wsZull;
    public static String wsSeguridad;
    public static String wsFirmaEC;
    public static String wsFirmaECFile;
    public static String wsMail;
    public static String wsMedia;
    public static String wsLogs;
    public static String urlCorreoZimbra;
    public static String wsGestorContenido;
    public static String wsNotificaciones;
    public static String wsComprasPublicas;
    public static String wsRecaudacion;
    public static String wsCoactiva;
    public static String wsAguaPotable;

    public static String wsFacturacion;
    public static String wsWebsocket;
    public static String wsPlanificacion;
    public static String wsTalentoHumano;
    public static String wsCatastro;
    public static String wsVentanillaInterna;
    public static String wsVentanillaExterna;
    public static String wsIbarraBddimi;
    public static String apiBoard;
    public static String rutaFirmasElectronicas;
    public static String rutaRepositorioArchivo;
    public static String rutaRepositorioFirmado;
    public static String rutaRepositorioDocumental;
    public static String rutaRepositorioNotas;
    public static String rutaRepositorioVentanilla;

    public static String estadoActivo = "ACTIVO";
    public static String estadoInactivo = "INACTIVO";
    public static String estadoAnulado = "ANULADO";
    public static String estadoTemporalServidor = "TEMPORAL";

    //*Estado titulos*/
    public static String ESTADO_PENDIENTE_PAGO = "PENDIENTE";
    public static String ESTADO_PAGADO = "PAGADO";
    public static String ESTADO_BAJA = "BAJA";

    public static String DOWNLOAD_DOC = "DOWNLOAD";
    public static String wsInterna;
    public static String rutaRepotiorioArchivo;
    public static String NOMBRECANTON;
    public static String NOMBREPROVINCIA;
    public static String sitioWebMunicipio;

    public static String formatoClaveMZ;
    public static String sisLogo;
    public static String formatoClaveAntMZ;
    public static String urlPublica;
    /**
     *
     */
    public static String ccUrl;

    /**
     *
     */
    public static String ccUserName;
    /**
     *
     */
    public static String ccPassword;

    public static String URLPLANOIMAGENPREDIO;
    public static String wsBddimi;
    public static String PDF = "pdf";
    public static String serviceCorreo;
    public static String formatoClaveAct;
    public static String logoReportes;
    public static String sisLogo1;
    public static String wsSms;
    public static String ESTADO_FIRMA_PENDIENTE;

    public static String getPathGeoApi() {
        String cp = SisVars.URLPLANOIMAGENPREDIO;
        return cp.substring(0, cp.indexOf("/predio/") + 1);
    }


    public static String getApp() {
        return app;
    }

    public static String getUrlbase() {
        return urlbase;
    }

    public static String getUrlInicioSesion() {
        return urlInicioSesion;
    }

    public static String getWs() {
        return ws;
    }

    public static String getWsBpmn() {
        return wsBpmn;
    }

    public static String getWsAdministrativo() {
        return wsAdministrativo;
    }

    public static String getWsDocs() {
        return wsDocs;
    }

    public static String getWsPublic() {
        return wsPublic;
    }

    public static String getWsZull() {
        return wsZull;
    }

    public static String getWsFirmaEC() {
        return wsFirmaEC;
    }

    public static String getWsFirmaECFile() {
        return wsFirmaECFile;
    }

    public static String getWsMail() {
        return wsMail;
    }

    public static String getWsMedia() {
        return wsMedia;
    }

    public static String getWsLogs() {
        return wsLogs;
    }

    public static String getUrlCorreoZimbra() {
        return urlCorreoZimbra;
    }

    public static String getWsGestorContenido() {
        return wsGestorContenido;
    }

    public static String getWsNotificaciones() {
        return wsNotificaciones;
    }

    public static String getWsComprasPublicas() {
        return wsComprasPublicas;
    }

    public static String getWsRecaudacion() {
        return wsRecaudacion;
    }

    public static String getWsWebsocket() {
        return wsWebsocket;
    }

    public static String getWsPlanificacion() {
        return wsPlanificacion;
    }

    public static String getWsTalentoHumano() {
        return wsTalentoHumano;
    }

    public static String getWsCatastro() {
        return wsCatastro;
    }

    public static String getWsVentanillaInterna() {
        return wsVentanillaInterna;
    }

    public static String getWsVentanillaExterna() {
        return wsVentanillaExterna;
    }

    public static String getWsIbarraBddimi() {
        return wsIbarraBddimi;
    }

    public static String getApiBoard() {
        return apiBoard;
    }

    public static String getRutaFirmasElectronicas() {
        return rutaFirmasElectronicas;
    }

    public static String getRutaRepositorioArchivo() {
        return rutaRepositorioArchivo;
    }

    public static String getRutaRepositorioFirmado() {
        return rutaRepositorioFirmado;
    }

    public static String getRutaRepositorioDocumental() {
        return rutaRepositorioDocumental;
    }

    public static String getRutaRepositorioNotas() {
        return rutaRepositorioNotas;
    }

    public static String getRutaRepositorioVentanilla() {
        return rutaRepositorioVentanilla;
    }

    public static String getEstadoActivo() {
        return estadoActivo;
    }

    public static void setEstadoActivo(String estadoActivo) {
        SisVars.estadoActivo = estadoActivo;
    }

    public static String getEstadoInactivo() {
        return estadoInactivo;
    }

    public static void setEstadoInactivo(String estadoInactivo) {
        SisVars.estadoInactivo = estadoInactivo;
    }


    public static String getLogoFooter() {
        return SisVars.sisLogo1.substring(0, SisVars.sisLogo1.length() - 6) + "-footer.png";
    }

}


