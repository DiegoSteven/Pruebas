package com.modulo.catastro.utils;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.context.PartialViewContext;
import jakarta.servlet.http.HttpServletRequest;
import org.primefaces.PrimeFaces;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JsfUtil {

    public static String getRealPath(String subpath) {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        return facesContext.getExternalContext().getRealPath(subpath);
    }

    public static void openDialogFrame(String viewId, String width, String height, Map<String, List<String>> params) {
        if (!viewId.startsWith("/")) {
            viewId = "/" + viewId;
        }
        Map<String, Object> options = new HashMap<>();
        options.put("modal", true);
        options.put("resizable", true);
        options.put("draggable", false);
        options.put("positionType", "absolute");
        options.put("closable", true);
        options.put("closeOnEscape", true);
        options.put("width", width);
        options.put("height", height);
        options.put("contentWidth", "100%");
        options.put("contentHeight", "100%");

        PrimeFaces.current().dialog().openDynamic(viewId, options, params);
    }

    public static void addInformationMessage(String summary, String details) {
        messageInfo(null, summary, details);
        update("@obs(growEvent_)");
    }

    public static void addWarningMessage(String summary, String details) {
        messageWarning(null, summary, details);
        update("@obs(growEvent_)");
    }

    public static void messageWarning(String summary, String details) {
        messageWarning(null, summary, details);
        update("@obs(growEvent_)");
    }

    public static void messageWarning(String id, String main, String desc) {
        FacesContext context = FacesContext.getCurrentInstance();
        context.addMessage(id, new FacesMessage(FacesMessage.SEVERITY_WARN, main, desc));
    }

    public static void addErrorMessage(final String title, final String msg) {
        messageError(null, title, msg);
        update("@obs(growEvent_)");
    }

    public static void messageInfo(String summary, String details) {
        messageInfo(null, summary, details);
        update("@obs(growEvent_)");
    }

    public static void messageError(final String title, final String msg) {
        messageError(null, title, msg);
        update("@obs(growEvent_)");
    }

    public static void messageError(String id, String main, String desc) {
        FacesContext context = FacesContext.getCurrentInstance();
        context.addMessage(id, new FacesMessage(FacesMessage.SEVERITY_ERROR, main, desc));
    }

    public static void messageInfo(String id, String main, String desc) {
        FacesContext context = FacesContext.getCurrentInstance();
        context.addMessage(id, new FacesMessage(FacesMessage.SEVERITY_INFO, main, desc));
    }

    public static void addSuccessMessage(String summary, String details) {
        messageInfo(null, summary, details);
    }

    public static Object getSessionBean(String sesionName) {
        return FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get(sesionName);
    }

    public static Object setSessionBean(String sesionName, Object obj) {
        return FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put(sesionName, obj);
    }

    public static void redirect(String url) {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(url);
        } catch (IOException ex) {
            Logger.getLogger(JsfUtil.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void redirectFaces(String url) {
        if (!url.startsWith("/")) {
            url = "/" + url;
        }
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            ec.redirect(ec.getRequestContextPath() + url);
        } catch (IOException ex) {
            Logger.getLogger(JsfUtil.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static void redirectNewTab(String url) {
        PrimeFaces.current().executeScript("window.open('" + url + "', '_blank');");
    }

    public static String getCurrentPage() {
        HttpServletRequest req = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String uri = req.getRequestURI();
        return uri;
    }

    public static void executeJS(String js) {
        try {
            PrimeFaces.current().executeScript(js);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void update(String target) {
        try {
            PrimeFaces.current().ajax().update(target);
            FacesContext context = FacesContext.getCurrentInstance();
            if (context != null) {
                PartialViewContext pvc = context.getPartialViewContext();
                pvc.getRenderIds().add(target);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void update(Collection<String> targets) {
        PrimeFaces.current().ajax().update(targets);
        FacesContext context = FacesContext.getCurrentInstance();
        if (context != null) {
            PartialViewContext pvc = context.getPartialViewContext();
            pvc.getRenderIds().addAll(targets);
        }
    }

    public static Boolean isAjaxRequest() {
        FacesContext fc = FacesContext.getCurrentInstance();
        return fc.isPostback();
    }

    public static void redirectCurrentPage() {
        redirect(getCurrentPage());
    }

    /**
     * @param url
     */
    public static void redirectFacesNewTab(String url) {
        PrimeFaces.current().executeScript("window.open('" + SisVars.urlbase + url + "', '_blank').focus();");
    }


    public static void openDialogFrameCloseEscape(String urlFacelet, String width, String heigth, Boolean closeOnEscape) {
        if (!urlFacelet.startsWith("/")) {
            urlFacelet = "/" + urlFacelet;
        }
        Map<String, Object> options = new HashMap<>();
        options.put("resizable", true);
        options.put("draggable", false);
        options.put("positionType", "absolute");
        options.put("modal", true);
        options.put("width", width);
        options.put("heigth", heigth);
        options.put("closable", true);
        options.put("closeOnEscape", closeOnEscape);
        options.put("contentWidth", "100%");
        options.put("contentHeight", "100%");
        PrimeFaces.current().dialog().openDynamic(urlFacelet, options, null);
    }

    public static void closeDialog(Object obj) {
        PrimeFaces.current().dialog().closeDynamic(obj);
    }

    public static String getHostContextUrl() {
        HttpServletRequest req = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String url = req.getRequestURL().toString();
        return url.substring(0, url.length() - req.getRequestURI().length()) + req.getContextPath() + "/";
    }

    public static void openDialog(String urlDlg, Map<String, List<String>> params, String ancho, String alto) {
        Map<String, Object> options = new HashMap<>();
        if (ancho == null || ancho.trim().length() == 0) {
            options.put("width", "75%");
        } else {
            options.put("width", ancho);
        }
        if (alto == null || alto.trim().length() == 0) {
            options.put("height", "100%");
        } else {
            options.put("height", alto);
        }
        options.put("closable", true);
        options.put("contentHeight", "100%");
        options.put("contentWidth", "100%");
        options.put("resizable", false);
        options.put("draggable", false);
        options.put("modal", true);
        org.primefaces.PrimeFaces.current().dialog().openDynamic(urlDlg, options, params);
    }

    public static String getRequestParameter(final String key) {
        return FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(key);
    }


}
