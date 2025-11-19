/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.Converter;
import org.apache.commons.beanutils.locale.converters.DateLocaleConverter;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.Locale;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ANGEL NAVARRO
 */
@WebListener()
public class ContextListener implements ServletContextListener {

    private static final Logger LOG = Logger.getLogger(ContextListener.class.getName());

    /**
     *
     * @param sce
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // timezone y locale default para el sistema
        try {
            TimeZone.setDefault(TimeZone.getTimeZone("America/Guayaquil"));
            Locale.setDefault(new Locale("es", "EC"));
            CONFIG.URL_APP = sce.getServletContext().getServletContextName() + "/";
            // timezone y locale default para el sistema
            TimeZone.setDefault(TimeZone.getTimeZone("America/Guayaquil"));
            Locale.setDefault(new Locale("es", "EC"));
            Converter dateConverter = new DateLocaleConverter(Locale.getDefault());
            ConvertUtils.register(dateConverter, java.util.Date.class);
            System.setProperty("org.apache.el.parser.COERCE_TO_ZERO", "false");
            SisVars.urlbase = sce.getServletContext().getContextPath() + "/";
            CONFIG.URL_APP = SisVars.urlbase;
            SisVars.urlbaseFaces = sce.getServletContext().getContextPath() + SisVars.facesUrl + "/";
            SisVars.urlbaseFacesSinBarra = sce.getServletContext().getContextPath() + SisVars.facesUrl;

            // carga de propiedades
            System.out.println("*******Cargando Sistema.prop");
            PropertiesLoader props1 = new PropertiesLoader(sce.getServletContext());
            props1.load();

        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

    /**
     *
     * @param sce
     */
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        Driver driver = null;
        // clear drivers
        while (drivers.hasMoreElements()) {
            try {
                driver = drivers.nextElement();
                DriverManager.deregisterDriver(driver);
            } catch (SQLException ex) {
                LOG.log(Level.SEVERE, "Error remover drivers. {0}", ex.getMessage());
            }
        }
        System.out.println("//// Close session factory!!!");
    }
}
