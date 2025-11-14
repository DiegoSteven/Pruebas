/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.config;

import jakarta.faces.FacesException;
import jakarta.faces.component.UIViewRoot;
import jakarta.faces.context.ExceptionHandlerWrapper;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ExceptionQueuedEvent;
import jakarta.faces.event.ExceptionQueuedEventContext;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ANGEL NAVARRO
 */
public class ExceptionHandler extends ExceptionHandlerWrapper {

    private static final Logger LOG = Logger.getLogger(ExceptionHandler.class.getName());

    public ExceptionHandler(jakarta.faces.context.ExceptionHandler delegate) {
        super(delegate);
    }

    @Override
    public void handle() throws FacesException {
        if (getUnhandledExceptionQueuedEvents() == null) {
            getWrapped().handle();
            return;
        }
        Iterator iterator = getUnhandledExceptionQueuedEvents().iterator();
        while (iterator.hasNext()) {
            ExceptionQueuedEvent event = (ExceptionQueuedEvent) iterator.next();
            ExceptionQueuedEventContext context = (ExceptionQueuedEventContext) event.getSource();
            Throwable throwable = context.getException();
            if (throwable instanceof FacesException) {
                System.out.println("Error en la vista");
                FacesException facesException = (FacesException) throwable;
                facesException.printStackTrace();
            }
            if (throwable != null) {
                Throwable rootCause = throwable;
                while (rootCause.getCause() != null && rootCause.getCause() != rootCause) {
                    System.out.println("cause: " + rootCause.getCause().getMessage());
                    rootCause = rootCause.getCause();
                }
                throwable = rootCause;
            }

            FacesContext fc = FacesContext.getCurrentInstance();
            String viewID = null;
            try {
                UIViewRoot viewRoot = fc.getViewRoot();
                if (viewRoot != null) {
                    viewID = viewRoot.getId();
                }

                ExternalContext ext = fc.getExternalContext();
                Map<String, String> requestHeader = ext.getRequestHeaderMap();
                Map<String, Object> requestMap = ext.getRequestMap();
                if (requestHeader != null) {
                    requestMap.put("messageErrorAppms", throwable.getMessage());
                    requestMap.put("messageErrorApp", throwable.toString());
                    String id = context.getComponent() == null ? "" : context.getComponent().getFamily() + ":id " + context.getComponent().getId();
                    String urlRefered = requestHeader.get("referer");
                    if (Objects.nonNull(urlRefered)) {
//                        LOG.log(Level.WARNING, "Url: " + urlRefered + " componente " + id + " Error >>" + throwable.getMessage(), throwable);
                        System.out.println("Url: " + urlRefered + " componente " + id + " Error >>" + throwable.getMessage());
                        throwable.printStackTrace();
                    } else {
                        LOG.log(Level.SEVERE, "urlRefered null >> " + throwable.getMessage() + " - " + id, throwable);
                    }
                } else {
                    LOG.log(Level.SEVERE, "Error >> " + throwable.getMessage(), throwable);
                }
                fc.getExternalContext().getFlash().put("expiredViewId", viewID);
                fc.renderResponse();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                iterator.remove();
            }
        }
        getWrapped().handle();
    }


}
