/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.servlet.ServletContext;
import java.util.logging.Logger;

/**
 *
 * @author AngelNavarro
 */
@ApplicationScoped
public class RutasSystemContr {

    @Inject
    private ServletContext ctx;

    /**
     *
     * @return
     */
    public String getRootPath() {
        return ctx.getRealPath("/");
    }

    private Logger logger() {
        return Logger.getLogger(this.getClass().getName());
    }

}
