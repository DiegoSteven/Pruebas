/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import jakarta.faces.FacesException;
import jakarta.faces.application.NavigationHandler;
import jakarta.faces.application.ViewExpiredException;
import jakarta.faces.context.ExceptionHandler;
import jakarta.faces.context.ExceptionHandlerWrapper;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ExceptionQueuedEvent;
import jakarta.faces.event.ExceptionQueuedEventContext;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ANGEL NAVARRO
 */
public class CustomExceptionHandler extends ExceptionHandlerWrapper {

    private final ExceptionHandler wrapped;
    private static final Logger LOG = Logger.getLogger(CustomExceptionHandler.class.getName());

    public CustomExceptionHandler(ExceptionHandler wrapped) {
        super(wrapped);
        this.wrapped = wrapped;
    }

    @Override
    public ExceptionHandler getWrapped() {
        return wrapped;
    }

    @Override
    public void handle() throws FacesException {
        Iterator iterator = getUnhandledExceptionQueuedEvents().iterator();
        String urlRedirect = "/error.xhtml";
        while (iterator.hasNext()) {
            ExceptionQueuedEvent event = (ExceptionQueuedEvent) iterator.next();
            ExceptionQueuedEventContext context = (ExceptionQueuedEventContext) event.getSource();
            Throwable throwable = context.getException();
            FacesContext fc = FacesContext.getCurrentInstance();
            Map<String, Object> requestMap = fc.getExternalContext().getRequestMap();
            ExternalContext ext = fc.getExternalContext();

            try {
                if (throwable instanceof ViewExpiredException) {
                    Map<String, String> requestHeader = ext.getRequestHeaderMap();
                    if (requestHeader != null && requestHeader.get("referer") != null) {
                        urlRedirect = requestHeader.get("referer");
                        if (urlRedirect.contains("://")) {
                            urlRedirect = urlRedirect.substring(urlRedirect.indexOf("/", urlRedirect.indexOf("://") + 3));
                        }
                    }

                    requestMap.put("javax.servlet.error.message", "Session expirada, Actualize la pagina!");
                    NavigationHandler nav = fc.getApplication().getNavigationHandler();
                    System.out.println("ViewExpiredException - Redirigiendo a: " + urlRedirect);
                    if (nav != null) {
                        nav.handleNavigation(fc, null, urlRedirect);
                        fc.renderResponse();
                    }
                    iterator.remove();
                    return;
                }

                Map<String, String> requestHeader = ext.getRequestHeaderMap();
                if (requestHeader != null) {
                    String id = context.getComponent() == null ? "" : context.getComponent().getFamily() + ":id " + context.getComponent().getId();
                    String urlRefered = requestHeader.get("referer");
                    urlRedirect = urlRefered;
                    LOG.log(Level.WARNING, "Url: " + urlRefered + " id componente " + id + " Error >>", throwable);
                } else {
                    LOG.log(Level.SEVERE, "Error >> " + throwable.getMessage(), throwable);
                }
                NavigationHandler nav = fc.getApplication().getNavigationHandler();
                if (nav != null) {
                    nav.handleNavigation(fc, null, urlRedirect);
                    fc.renderResponse();
                }
            } catch (ViewExpiredException e) {
                System.out.println("Vista expirada..!!!!");
            } catch (Exception e) {
                System.out.println("Error al redirigir a: " + urlRedirect);
                LOG.log(Level.SEVERE, "", e);
            } finally {
                iterator.remove();
            }
        }
        getWrapped().handle();

    }
}
