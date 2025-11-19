/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import com.origami.app.auth.services.MenuEjb;
import com.origami.sgm.entities.PubGuiMenu;
import jakarta.inject.Inject;
import jakarta.servlet.ServletContext;
import org.ocpsoft.rewrite.annotation.RewriteConfiguration;
import org.ocpsoft.rewrite.config.Configuration;
import org.ocpsoft.rewrite.config.ConfigurationBuilder;
import org.ocpsoft.rewrite.servlet.config.HttpConfigurationProvider;
import org.ocpsoft.rewrite.servlet.config.rule.Join;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ANGEL NAVARRO
 */
@RewriteConfiguration
public class UrlConfigurationProvider extends HttpConfigurationProvider {

    private static final Logger LOG = Logger.getLogger(UrlConfigurationProvider.class.getName());
    @Inject
    private MenuEjb menuEjb;

    /**
     *
     * @param context
     * @return
     */
    @Override
    public Configuration getConfiguration(ServletContext context) {
        if (CONFIG.URL_APP == null) {
            CONFIG.URL_APP = context.getServletContextName();
        }
        ConfigurationBuilder begin = ConfigurationBuilder.begin();
        try {
            List<PubGuiMenu> menus = menuEjb.findAll();
            if (menus != null) {
                menus.forEach((menu) -> {
                    if (menu.getPrettyPattern() != null && menu.getPrettyPattern().trim().length() > 0) {
                            System.out.println("//********* binding " + menu.getPrettyPattern() + " >>> " + menu.getHrefUrl());
                            begin.addRule(Join.path(menu.getPrettyPattern()).to(menu.getHrefUrl().trim()).withInboundCorrection()).withId(menu.getId().toString());
                    } else {
                        if (menu.getHrefUrl() != null && menu.getHrefUrl().trim().length() > 0) {
                            String patterUrl = menu.getHrefUrl().trim().substring(0, menu.getHrefUrl().trim().lastIndexOf("."));
                            begin.addRule(Join.path(patterUrl).to(menu.getHrefUrl().trim()).withInboundCorrection()).withId(menu.getId().toString());
                        }
                    }
                });
            }
            begin.addRule(Join.path("/").to("/procesos/tareasPendientes.xhtml"));
            begin.addRule(Join.path("/error/404").to("/404.xhtml"));
            begin.addRule(Join.path("/error/expired-page").to("/expired.xhtml"));
            begin.addRule(Join.path("/error/page").to("/error.xhtml"));
            begin.addRule(Join.path("/error/general").to("/empty.xhtml"));
            begin.addRule(Join.path("/recuperar/contrasenia").to("/facelet/recover/recoverPassword.xhtml")).withPriority(100);
            begin.addRule(Join.path("/admin/ayuda").to("/vistaprocesos/ayuda/manuales.xhtml"));
            begin.addRule(Join.path("/user/account").to("/facelet/admin/cuenta.xhtml"));
//            begin.addRule(Join.path("/login").to("/login.xhtml"));
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
        return begin;
    }

    /**
     *
     * @return
     */
    @Override
    public int priority() {
        return 100;
    }

}
