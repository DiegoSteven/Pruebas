package com.origami.app.config;

import jodd.props.Props;

import jakarta.servlet.ServletContext;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author fernando
 */
public class PropertiesLoader {

    /**
     *
     */
    protected ServletContext sc;

    /**
     *
     */
    public void load() {
        try {
            Props props1 = new SgmeeProps();
            props1.load(sc.getResourceAsStream("/WEB-INF/sistema.props"), "UTF-8");
            SisVars.rutaRepotiorioArchivo = props1.getValue("sistema.rutaRepotiorioArchivo");
            SisVars.rutaRepotiorioFichas = props1.getValue("sistema.rutaRepotiorioFichas");
            SisVars.rutaRepositorioUsuarios = props1.getValue("sistema.rutaRepositorioUsuarios");
            SisVars.rutaRepositorioUsuariosInternos = props1.getValue("sistema.rutaRepositorioUsuariosInternos");
            SisVars.rutaReportesDinardap = props1.getValue("sistema.rutaReportesDinardap");
            SisVars.formatoArchivos = props1.getValue("sistema.formatoArchivos");
            SisVars.correo = props1.getValue("sistema.correo");
            SisVars.pass = props1.getValue("sistema.pass");
            SisVars.smtp_Host = props1.getValue("sistema.smtp_Host");
            SisVars.smtp_Port = props1.getValue("sistema.smtp_Port");
            SisVars.ssl = Boolean.parseBoolean(props1.getValue("sistema.ssl"));
            SisVars.carpetaAdministrativaAlfresco = props1.getValue("sistema.carpetaAdministrativaAlfresco");
            SisVars.logoReportes = props1.getValue("sistema.logoReportes");
            SisVars.sisLogo = props1.getValue("sistema.sisLogo");
            SisVars.sisLogo1 = props1.getValue("sistema.sisLogo1");
            SisVars.varbackground = props1.getValue("sistema.varbackground");
//variables nuevas de SGM
            SisVars.correoClienteGenerico = props1.getValue("sistema.correoClienteGenerico");
//variables catdb
            SisVars.driverClass = props1.getValue("catdb.driverClass");
            SisVars.url = props1.getValue("catdb.url");
            SisVars.userName = props1.getValue("catdb.username");
            SisVars.password = props1.getValue("catdb.password");
            SisVars.maxIdleTime = Integer.parseInt(props1.getValue("catdb.maxIdleTime"));
            SisVars.maxPoolSize = Integer.parseInt(props1.getValue("catdb.maxPoolConsize"));
            SisVars.minPoolSize = Integer.parseInt(props1.getValue("catdb.minPoolConSize"));
//variables sgmdocs
            SisVars.driverClassSgmDocs = props1.getValue("sgmdocsdb.driverClass");
            SisVars.urlSgmDocs = props1.getValue("sgmdocsdb.url");
            SisVars.userNameSgmDocs = props1.getValue("sgmdocsdb.username");
            SisVars.passwordSgmDocs = props1.getValue("sgmdocsdb.password");
            SisVars.maxIdleTimeSgmDocs = Integer.parseInt(props1.getValue("sgmdocsdb.maxIdleTime"));
            SisVars.maxPoolSizeSgmDocs = Integer.parseInt(props1.getValue("sgmdocsdb.maxPoolConsize"));
            SisVars.minPoolSizeSgmDocs = Integer.parseInt(props1.getValue("sgmdocsdb.minPoolConSize"));
//ejbs
            SisVars.entityManager = props1.getBaseValue("ejbs.entityManager");
            SisVars.bpmBaseEngine = props1.getBaseValue("ejbs.bpmBaseEngine");
            SisVars.bpmProcessEngine = props1.getBaseValue("ejbs.bpmProcessEngine");
            SisVars.solicitud = props1.getBaseValue("ejbs.solicitud");
            SisVars.datasource = props1.getBaseValue("ejbs.datasource");
            SisVars.formatoClaveAct = props1.getBaseValue("sistema.formatoClaveAct");
            SisVars.formatoClaveAnt = props1.getBaseValue("sistema.formatoClaveAnt");
            SisVars.formatoClaveMZ = props1.getBaseValue("sistema.formatoClaveMZ");
            SisVars.formatoClaveAntMZ = props1.getBaseValue("sistema.formatoClaveAntMZ");
//zoning
            SisVars.region = props1.getBaseValue("zoning.region");
//Censocat Integation
            SisVars.ccdriverClass = props1.getBaseValue("censocat.driverClass");
            SisVars.ccUrl = props1.getBaseValue("censocat.url");
            SisVars.ccUserName = props1.getBaseValue("censocat.username");
            SisVars.ccPassword = props1.getBaseValue("censocat.password");
            SisVars.ccMinPoolSize = Integer.parseInt(props1.getValue("censocat.minPoolConSize"));
            SisVars.ccMaxPoolSize = Integer.parseInt(props1.getBaseValue("censocat.maxPoolConsize"));
            SisVars.ccMaxIdleTime = Integer.parseInt(props1.getBaseValue("censocat.maxIdleTime"));

            SisVars.URLPLANOIMAGENPREDIO = props1.getBaseValue("geoapi.predio");
            SisVars.URLPLANOIMAGENPREDIO_COL = props1.getBaseValue("geoapi.predioCol");

            SisVars.wsFirmaEC = props1.getBaseValue("firma.wsfirma");
            SisVars.habilitarFirma = props1.getBooleanValue("firma.habilitarFirma");
            SisVars.habilitarFirmaAutomatica = props1.getBooleanValue("firma.habilitarFirmaAutomatica");
            SisVars.enviarCertificado = props1.getBooleanValue("firma.enviarCertificado");

            SisVars.serviceCorreo = props1.getBaseValue("sistema.serviceCorreo");
            SisVars.wsZull = props1.getBaseValue("sistema.wsZull");
            SisVars.wsBpmn = props1.getBaseValue("sistema.wsBpmn");
            SisVars.wsInterna = props1.getBaseValue("sistema.wsInterna");
            SisVars.wsBddimi = props1.getBaseValue("sistema.wsBddimi");

            SisVars.wsNotificaciones = props1.getBaseValue("sistema.wsNotificaciones");
            SisVars.wsTalentoHumano = props1.getBaseValue("sistema.wsTalentoHumano");
            SisVars.wsAdministrativo = props1.getBaseValue("sistema.wsAdministrativo");
            SisVars.wsSeguridad = props1.getBaseValue("sistema.wsSeguridad");
            SisVars.wsComprasPublicas = props1.getBaseValue("sistema.wsComprasPublicas");
            SisVars.wsDocs = props1.getBaseValue("sistema.wsDocs");
            SisVars.wsMedia = props1.getBaseValue("sistema.wsMedia");
            SisVars.wsMail = props1.getBaseValue("sistema.wsMail");
            SisVars.wsSms = props1.getBaseValue("sistema.wsSms");
            SisVars.urlDominioValidacion = props1.getBaseValue("sistema.urlDominioValidacion");

        } catch (IOException | NumberFormatException e) {
            Logger.getLogger(PropertiesLoader.class.getName()).log(Level.SEVERE, null, e);
        }

    }

    /**
     * @param sc
     */
    public PropertiesLoader(ServletContext sc) {
        this.sc = sc;
    }
}
