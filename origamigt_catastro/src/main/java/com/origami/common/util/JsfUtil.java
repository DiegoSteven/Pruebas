package com.origami.common.util;

import com.origami.app.config.SisVars;
import org.primefaces.PrimeFaces;

import jakarta.el.ELContext;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
public class JsfUtil {

    public static String getCurrentPage() {
        try {
            HttpServletRequest req = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
            String uri = req.getRequestURI();
            return uri;
        } catch (Exception e) {
        }
        return null;
    }

    public static void redirectCurrentPage() {
        String currentPage = getCurrentPage();
        if (currentPage != null) {
            currentPage = currentPage.replace(SisVars.urlbase, "");
            currentPage = currentPage.replace("//", "/");
        }
        redirect(currentPage);
    }

    /**
     * @param entities
     * @return
     */
    public static SelectItem[] getSelectItems(List<?> entities) {
        int size = entities.size();
        SelectItem[] items = new SelectItem[size];
        int i = 0;
        for (Object x : entities) {
            items[i++] = new SelectItem(x, x.toString());
        }
        return items;
    }

    /**
     * @param title
     * @param msg
     */
    public static void addErrorMessage(final String title, final String msg) {
        final FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, title, msg);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);

    }

    public static void messageError(final String id, final String title, final String msg) {
        final FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, title, msg);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

    /**
     * @param title
     * @param msg
     */
    public static void addSuccessMessage(final String title, final String msg) {
        final FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, title, msg);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

    /**
     * @param summary
     * @param details
     */
    public static void addInformationMessage(String summary, String details) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, summary, details);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

    public static void messageInfo(String id, String summary, String details) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_INFO, summary, details);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

    /**
     * @param summary
     * @param details
     */
    public static void addWarningMessage(String summary, String details) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_WARN, summary, details);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

    public static void messageWarning(String id, String summary, String details) {
        FacesMessage facesMsg = new FacesMessage(FacesMessage.SEVERITY_WARN, summary, details);
        FacesContext.getCurrentInstance().addMessage(null, facesMsg);
    }

    /**
     * @param key
     * @return
     */
    public static String getRequestParameter(final String key) {
        return FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(key);
    }

    /**
     * @return
     */
    public static boolean isValidationFailed() {
        return FacesContext.getCurrentInstance().isValidationFailed();
    }

    /**
     * @return
     */
    public static Boolean isAjaxRequest() {
        FacesContext fc = FacesContext.getCurrentInstance();
        return fc.isPostback();
    }

    /**
     * @return
     */
    public static String getHostContextUrl() {
        HttpServletRequest req = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String url = req.getRequestURL().toString();
        return url.substring(0, url.length() - req.getRequestURI().length()) + req.getContextPath() + "/";
    }

    /**
     * @param sesionName
     * @return
     */
    public static Object getSessionBean(String sesionName) {
        return FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get(sesionName);
    }

    /**
     * @param sesionName
     * @param bean
     * @return
     */
    public static Object setSessionBean(String sesionName, Object bean) {
        return FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put(sesionName, bean);
    }

    /**
     * @param <T>
     * @param beanName
     * @return
     */
    public static <T> T getBean(final String beanName) {
        ELContext elContext = FacesContext.getCurrentInstance().getELContext();
        return (T) FacesContext.getCurrentInstance().getApplication().getELResolver().getValue(elContext, null, beanName);
    }

    /**
     * @param js
     */
    public static void executeJS(String js) {
        PrimeFaces.current().executeScript(js);
    }

    /**
     * @param url
     */
    public static void redirect(String url) {
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            if (url.startsWith("/")) {
                url = url.substring(1);
            }
            String urlFinal = SisVars.urlbase + url;
            if (urlFinal.contains(SisVars.urlbase + SisVars.urlbase)) {
                urlFinal = urlFinal.replace(SisVars.urlbase + SisVars.urlbase, "");
            }
            ec.redirect(urlFinal);
        } catch (IOException ex) {
            Logger.getLogger(JsfUtil.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * @param url
     */
    public static void redirectFaces(String url) {
        if (url == null) {
            System.out.println("No Existe url.");
            return;
        }
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();
        try {
            if (!url.startsWith("/")) {
                url = "/" + url;
            }
            ec.redirect(ec.getRequestContextPath() + url);
        } catch (IOException ex) {
            Logger.getLogger(JsfUtil.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * @param url
     */
    public static void redirectNewTab(String url) {
        PrimeFaces.current().executeScript("window.open('" + url + "', '_blank').focus();");
    }

    /**
     * @param update
     */
    public static void update(String update) {
        PrimeFaces.current().ajax().update(update);
    }

    /**
     * @param subpath
     * @return
     */
    public static String getRealPath(String subpath) {
        FacesContext facesContext = FacesContext.getCurrentInstance();
        return facesContext.getExternalContext().getRealPath(subpath);
    }

    public static String getRealPath(HttpServletRequest request, String subpath) {
        ServletContext servletContext = request.getServletContext();
        return servletContext.getRealPath(subpath);
    }

    /**
     * @param urlDlg
     * @param params
     * @param ancho
     * @param alto
     */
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

    /**
     * @param updates
     */
    public static void update(List<String> updates) {
        PrimeFaces.current().ajax().update(updates);
    }

    /**
     * @param url
     */
    public static void redirectFacesNewTab(String url) {
        PrimeFaces.current().executeScript("window.open('" + SisVars.urlbase + url + "', '_blank').focus();");
    }

    /**
     * @param obj
     */
    public static void closeDialog(Object obj) {
        org.primefaces.PrimeFaces.current().dialog().closeDynamic(obj);
    }

    public static void openDialogFrame(String urlFacelet, String width, String heigth) {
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
        options.put("closeOnEscape", true);
        options.put("contentWidth", "100%");
        options.put("contentHeigth", "100%");
        PrimeFaces.current().dialog().openDynamic(urlFacelet, options, null);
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
}
