/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

/**
 * @author Origami
 */
public abstract class SisVars {

    /**
     *
     */
    public static String urlbase = "sgmEE";

    /**
     *
     */
    public static String facesUrl = "/faces";

    /**
     *
     */
    public static String urlbaseFaces;// = "/asdf/geoPortalSni/faces/";

    /**
     *
     */
    public static String urlbaseFacesSinBarra;// = "/asdf/geoPortalSni/faces";

    /**
     *
     */
    public static String ejbRuta;// = "java:global/JavaServerFaces/";

    /**
     *
     */
    public static String formatoArchivos;// ="/(\\.|\\/)(gif|jpe?g|png|pdf|xlsx|docx|xlsm|dwg|shp|doc|xls|ppt|pptx|tif|txt)$/";

    /**
     *
     */
    public static String geoserverUrl;

    /**
     *
     */
    public static String geoserverProxyUrl;

    /**
     *
     */
    public static String correoClienteGenerico;

    /**
     *
     */
    public static String rutaReportesDinardap;

    /**
     *
     */
    public static String rutaRepotiorioArchivo;

    /**
     *
     */
    public static String rutaRepotiorioFichas;//= "C:\\servers_files\\cmbFlow\\repo\\";

    /**
     *
     */
    public static String rutaRepositorioUsuarios;

    /**
     *
     */
    public static String rutaRepositorioUsuariosInternos;

    /**
     *
     */
    public static String SERVICE_USER = "admin";

    /**
     *
     */
    public static String SERVICE_PASS = "admin";

    /**
     *
     */
    public static String ipSqlServer;

    /**
     *
     */
    public static String nameDBSqlServer;

    /**
     *
     */
    public static String userSqlServer;

    /**
     *
     */
    public static String passwordSqlServer;

    /**
     *
     */
    public static String smtp_Host;

    /**
     *
     */
    public static String smtp_Port;

    /**
     *
     */
    public static String correo;

    /**
     *
     */
    public static String pass;

    /**
     *
     */
    public static boolean ssl;

    /**
     *
     */
    public static String carpetaAdministrativaAlfresco;

    /**
     *
     */
    public static String sqlServerDriverClass;

    /**
     *
     */
    public static String sqlServerUrl;

    /**
     *
     */
    public static String logoReportes;

    /**
     *
     */
    public static String sisLogo;

    /**
     *
     */
    public static String sisLogo1;

    /**
     *
     */
    public static String varbackground;

    //variables rutas archivos de propiedades
    /**
     *
     */
    public static String driverClass;

    /**
     *
     */
    public static String url;

    /**
     *
     */
    public static String userName;

    /**
     *
     */
    public static String password;

    /**
     *
     */
    public static int minPoolSize = 1;

    /**
     *
     */
    public static int maxPoolSize = 1;

    /**
     *
     */
    public static int maxIdleTime = 1;

    //variables  sgmdoc
    /**
     *
     */
    public static String driverClassSgmDocs;

    /**
     *
     */
    public static String urlSgmDocs;

    /**
     *
     */
    public static String userNameSgmDocs;

    /**
     *
     */
    public static String passwordSgmDocs;

    /**
     *
     */
    public static int minPoolSizeSgmDocs = 1;

    /**
     *
     */
    public static int maxPoolSizeSgmDocs = 1;

    /**
     *
     */
    public static int maxIdleTimeSgmDocs = 1;

    //variables nuevas de SGM
    /**
     *
     */
    public static String urlPublica;

    /**
     *
     */
    public static String urlServidorPublica;

    /**
     *
     */
    public static String urlServidorCompleta;

    //JNDI EJB
    /**
     *
     */
    public static String entityManager;

    /**
     *
     */
    public static String bpmBaseEngine;

    /**
     *
     */
    public static String bpmProcessEngine;

    /**
     *
     */
    public static String datasource;

    /**
     *
     */
    public static String solicitud;

    //zoning
    /**
     *
     */
    public static String region;

    //conexion a base postgresql anterior smbcatas
    /**
     *
     */
    public static String driverClassDbOld;

    /**
     *
     */
    public static String urlDbOld;

    /**
     *
     */
    public static String userNameDbOld;

    /**
     *
     */
    public static String passwordDbOld;

    /**
     *
     */
    public static int minPoolSizeDbOld = 1;

    /**
     *
     */
    public static int maxPoolSizeDbOld = 1;

    /**
     *
     */
    public static int maxIdleTimeDbOld = 1;

    //conexion a base postgresql anterior activiti
    /**
     *
     */
    public static String driverClassDbOldAct;

    /**
     *
     */
    public static String urlDbOldAct;

    /**
     *
     */
    public static String userNameDbOldAct;

    /**
     *
     */
    public static String passwordDbOldAct;

    /**
     *
     */
    public static int minPoolSizeDbOldAct = 1;

    /**
     *
     */
    public static int maxPoolSizeDbOldAct = 1;

    /**
     *
     */
    public static int maxIdleTimeDbOldAct = 1;

    //conexion a base postgresql censoCat
    /**
     *
     */
    public static String ccdriverClass;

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

    /**
     *
     */
    public static int ccMinPoolSize = 1;

    /**
     *
     */
    public static int ccMaxPoolSize = 1;

    /**
     *
     */
    public static int ccMaxIdleTime = 1;

    //PPLICATION EMPRESA
    /**
     *
     */
    public static Short PROVINCIA;

    /**
     *
     */
    public static Short CANTON;

    /**
     *
     */
    public static String NOMBREMUNICIPIO;

    /**
     *
     */
    public static String GADMUNICIPIO;

    /**
     *
     */
    public static String URLPLANOIMAGENPREDIO;
    /**
     *
     */
    public static String URLPLANOIMAGENPREDIO_COL;

    /**
     *
     */
    public static String NOMBRECANTON;

    /**
     *
     */
    public static String NOMBREPROVINCIA;

    /**
     *
     */
    public static String REPORTES = "reportes";
    /**
     *
     */
    public static String URL_REPORTES;

    /**
     *
     */
    public static String sitioWebMunicipio;
    public static String wsFirmaEC;
    public static String formatoClaveAct;
    public static String formatoClaveAnt;
    public static String formatoClaveMZ;
    public static String formatoClaveAntMZ;
    public static Boolean habilitarFirma;
    public static Boolean habilitarFirmaAutomatica;
    public static Boolean enviarCertificado;
    public static String serviceCorreo;
    public static String wsZull;
    public static String wsBpmn;
    public static String wsInterna;
    public static String wsBddimi;
    // poner las respectivas url
    public static String wsNotificaciones;
    public static String wsTalentoHumano;
    public static String wsAdministrativo;
    public static String wsSeguridad;
    public static String wsComprasPublicas;
    public static String wsDocs;
    public static String wsMedia;
    public static String wsMail;
    public static String wsSms;

    public static String ubicacion = "Ibarra, Ecuador";
    public static String DOWNLOAD_DOC = "DOWNLOAD";

    public static String estadoActivo = "ACTIVO";
    public static String estadoInactivo = "INACTIVO";

    //estado de Firma de Memos Documental
    public static String ESTADO_FIRMA_FINALIZADA = "ESTADO_FIRMA_FINALIZADA";
    public static String ESTADO_FIRMA_PENDIENTE = "ESTADO_FIRMA_PENDIENTE";

    public static String getPathGeoApi() {
        String cp = SisVars.URLPLANOIMAGENPREDIO;
        return cp.substring(0, cp.indexOf("/predio/") + 1);
    }

    public static String DEFAULT_THEME_LAYOUT = "lata";

    public static String PDF = "pdf";

    public static String getLogoFooter() {
        return SisVars.sisLogo1.substring(0, SisVars.sisLogo1.length() - 6) + "-footer.png";
    }

    /**
     * Si va s a agregar una nueva ruta debes tambein agregarla en Utils ...
     * getFilterRuta en ese metodo para poder hacer el reemplazo al moneto d
     * obtener el archivo y agregar en asgar media la condicion todo esto es
     * para que no se vea la ruta del servidor en la url
     */
    public static String rutaRepositorioArchivo; //= "C:/servers_files/archivos/ ";
    public static String rutaFirmasElectronicas; //= "C:/servers_files/firmasElectronicas/";  RECUERDA QUE SI CAMBIAS ESTA RUTA TAMBIEN DEBES CAMBIARLA EN EL SERVICIO DE FIRMA EC
    public static String rutaRepositorioFirmado; //= "C:/servers_files/firmasElectronicas/";
    public static String rutaRepositorioDocumental; //= "C:/servers_files/firmasElectronicas/";
    public static String rutaRepositorioNotas; //= "C:/servers_files/notas/";

    public static String urlDominioValidacion;
}
