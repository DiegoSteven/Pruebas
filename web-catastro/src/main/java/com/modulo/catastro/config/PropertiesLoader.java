/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.config;

import com.modulo.catastro.utils.FilesUtil;
import com.modulo.catastro.utils.SisVars;
import jakarta.servlet.ServletContext;
import jodd.props.Props;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PropertiesLoader {

    protected ServletContext sc;

    public void load() {

        Props props1 = new Props();
        try {
            props1.load(sc.getResourceAsStream("/WEB-INF/sistema.props"));
            String zull = props1.getValue("sistema.ws");

            SisVars.apiContext = props1.getValueOrDefault("sistema.apiContext", "ibarra/api");
            SisVars.ws = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-catastro/" + SisVars.apiContext+"catastro/";
            SisVars.wsZull = System.getenv("servicios") != null ? System.getenv("servicios") : zull;
            SisVars.wsSeguridad = System.getenv("servicios") != null ? System.getenv("servicios") : zull + "/servicios/" + SisVars.apiContext;
            SisVars.wsBpmn = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-bpmn/" + SisVars.apiContext;
            SisVars.wsAdministrativo = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-administrativo/" + SisVars.apiContext + "adm/";
            SisVars.wsComprasPublicas = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-compras-publicas/" + SisVars.apiContext;
            SisVars.wsRecaudacion = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-catastro/" + SisVars.apiContext + "catastro/";
            SisVars.wsCoactiva = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-catastro/" + SisVars.apiContext + "catastro/";
            SisVars.wsDocs = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-docs/" + SisVars.apiContext;
            SisVars.wsPublic = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios/public/api/";
            SisVars.wsFirmaEC = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-firmaec/" + SisVars.apiContext;
            SisVars.wsFirmaECFile = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-archivos/" + SisVars.apiContext;
            SisVars.wsMail = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-mail/" + SisVars.apiContext;
            SisVars.wsLogs = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-logs/" + SisVars.apiContext;
            SisVars.wsMedia = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-archivos/" + SisVars.apiContext;
            SisVars.wsGestorContenido = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-contenido/" + SisVars.apiContext;
            SisVars.wsNotificaciones = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-notificaciones/" + SisVars.apiContext;
            SisVars.wsWebsocket = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-websocket/" + SisVars.apiContext;
            SisVars.wsPlanificacion = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-planificacion/" + SisVars.apiContext;
            SisVars.wsFacturacion = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-facturacion/" + SisVars.apiContext;
            SisVars.wsAguaPotable = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-agua-potable/" + SisVars.apiContext + "agua-potable/";

            SisVars.apiBoard = (System.getenv("servicios") != null ? System.getenv("servicios") : props1.getValue("sistema.apiBoard")) + "/public/dashboard/";
            SisVars.wsTalentoHumano = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-talentoHumano/" + SisVars.apiContext;
            SisVars.wsCatastro = props1.getValue("sistema.wsCatastro");

            SisVars.wsVentanillaInterna = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/ibarra/ventanilla/interna/";
            SisVars.wsVentanillaExterna = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/ibarra/ventanilla/externa/";
            SisVars.wsIbarraBddimi = (System.getenv("servicios") != null ? System.getenv("servicios") : zull) + "/servicios-bddimi/" + SisVars.apiContext;

            SisVars.rutaFirmasElectronicas = (System.getenv("rutaFirmasElectronicas") != null ? System.getenv("rutaFirmasElectronicas") : props1.getValue("sistema.rutaFirmasElectronicas"));
            SisVars.rutaRepositorioArchivo = (System.getenv("rutaRepositorioArchivo") != null ? System.getenv("rutaRepositorioArchivo") : props1.getValue("sistema.rutaRepositorioArchivo"));
            SisVars.rutaRepositorioFirmado = (System.getenv("rutaRepositorioFirmado") != null ? System.getenv("rutaRepositorioFirmado") : props1.getValue("sistema.rutaRepositorioFirmado"));
            SisVars.rutaRepositorioDocumental = (System.getenv("rutaRepositorioDocumental") != null ? System.getenv("rutaRepositorioDocumental") : props1.getValue("sistema.rutaRepositorioDocumental"));
            SisVars.rutaRepositorioNotas = (System.getenv("rutaRepositorioNotas") != null ? System.getenv("rutaRepositorioNotas") : props1.getValue("sistema.rutaRepositorioNotas"));
            SisVars.rutaRepositorioVentanilla = (System.getenv("rutaRepositorioVentanilla") != null ? System.getenv("rutaRepositorioVentanilla") : props1.getValue("sistema.rutaRepositorioVentanilla"));

            FilesUtil.createDirectory(SisVars.rutaFirmasElectronicas);
            FilesUtil.createDirectory(SisVars.rutaRepositorioArchivo);
            FilesUtil.createDirectory(SisVars.rutaRepositorioFirmado);
            FilesUtil.createDirectory(SisVars.rutaRepositorioDocumental);
            FilesUtil.createDirectory(SisVars.rutaRepositorioNotas);
            FilesUtil.createDirectory(SisVars.rutaRepositorioVentanilla);

        } catch (IOException ex) {
            Logger.getLogger(PropertiesLoader.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public PropertiesLoader(ServletContext sc) {
        this.sc = sc;
    }
}
