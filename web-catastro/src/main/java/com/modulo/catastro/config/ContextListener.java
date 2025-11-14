/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.config;

import com.modulo.catastro.utils.SisVars;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.util.Locale;
import java.util.TimeZone;
import java.util.logging.Logger;

/**
 * @author ANGEL NAVARRO
 */
@WebListener()
public class ContextListener implements ServletContextListener {

    private static final Logger LOG = Logger.getLogger(ContextListener.class.getName());


    @Override
    public void contextInitialized(ServletContextEvent sce) {
        TimeZone.setDefault(TimeZone.getTimeZone("America/Guayaquil"));
        Locale.setDefault(new Locale("es", "EC"));
        SisVars.urlbase = sce.getServletContext().getContextPath() + "/";
//        DateConverter dateConverter = new DateConverter();
//        dateConverter.setPattern("dd MM yyyy HH mm ss");
//        ConvertUtils.register(dateConverter, java.util.Date.class);
        System.out.println("//// DATE CONVERTER REGISTERED");
//        sce.getServletContext().setAttribute("dateConverter", dateConverter);
        sce.getServletContext().setResponseCharacterEncoding("UTF-8");
        sce.getServletContext().setRequestCharacterEncoding("UTF-8");

        PropertiesLoader props1 = new PropertiesLoader(sce.getServletContext());
        props1.load();

    }


}
