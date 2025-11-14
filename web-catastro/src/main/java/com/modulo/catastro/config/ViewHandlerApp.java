package com.modulo.catastro.config;

import com.modulo.catastro.models.menu.Menu;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Utils;
import jakarta.faces.FacesException;
import jakarta.faces.application.ViewHandler;
import jakarta.faces.application.ViewHandlerWrapper;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIViewRoot;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletRequest;
import org.primefaces.component.commandbutton.CommandButton;
import org.primefaces.component.commandlink.CommandLink;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ViewHandlerApp extends ViewHandlerWrapper {

    private static final Logger LOGGER = Logger.getLogger(ViewHandlerApp.class.getName());
    private static final String APP_BASE_PACKAGE = "com.latacunga.catastro";

    private UserSession userSession;
    private final ViewHandler wrapped;
    private Menu menu;

    public ViewHandlerApp(ViewHandler wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public UIViewRoot restoreView(FacesContext context, String viewId) {
        return super.restoreView(context, viewId);
    }

    @Override
    public void renderView(FacesContext context, UIViewRoot viewToRender) {
        try {
            if (context.isPostback()) {
                if (userSession == null) {
                    super.renderView(context, viewToRender);
                } else {
                    processView(context, viewToRender);
                }
            } else if (context.getPartialViewContext().isAjaxRequest()) {
                super.renderView(context, viewToRender);
            } else {
                if (userSession == null) {
                    userSession = (UserSession) JsfUtil.getSessionBean("userSession");
                }
                if (userSession == null) {
                    super.renderView(context, viewToRender);
                } else {
                    processView(context, viewToRender);
                }
            }
        } catch (Throwable ex) {
            logExceptionWithOrigin("Error al renderizar la vista", ex, context, viewToRender);
            throw (ex instanceof FacesException) ? (FacesException) ex : new FacesException(ex);
        }
    }

    @Override
    public ViewHandler getWrapped() {
        return wrapped;
    }

    public void processView(FacesContext context, UIViewRoot view) throws IOException {
        try {
            HttpServletRequest request = (HttpServletRequest) context.getExternalContext().getRequest();
            String requestURI = request.getRequestURI().replace(request.getContextPath() + "/", "");
            menu = userSession.getMenuRol(requestURI);
            processViewTree(view, requestURI);
            super.renderView(context, view);
        } catch (Throwable ex) {
            logExceptionWithOrigin("Error en processView", ex, context, view);
            if (ex instanceof IOException io) throw io;
            throw (ex instanceof FacesException) ? (FacesException) ex : new FacesException(ex);
        }
    }

    private List<String> processViewTree(UIComponent component, String url) {
        try {
            if (menu != null && Utils.isNotEmpty(component.getChildren())) {
                for (UIComponent child : component.getChildren()) {
                    addLogAction(child, url);
                    if (child.getChildCount() > 0) {
                        processViewTree(child, url);
                    }
                }
            }
            return null;
        } catch (Exception e) {
            logExceptionWithOrigin("Error al procesar el árbol de la vista (processViewTree)", e, FacesContext.getCurrentInstance(), null);
            return null;
        }
    }

    private void addLogAction(UIComponent child, String url) {
        if (child.getClientId() != null) {
            try {
                String value;
                if (CommandButton.class.isAssignableFrom(child.getClass())) {
                    CommandButton button = (CommandButton) child.findComponent(child.getClientId());
                    if (button != null) {
                        value = button.getValue() != null ? button.getValue().toString()
                                : button.getTitle() != null ? button.getTitle() : "";
                        button.setOnclick("btnLogFunction([{name:'name_', value:'" + "Menú: " + (menu != null ? menu.getNombre() : "") + " click: " + value + "'}, {name:'pagina_', value:'" + url + "'}]);");
                    }
                }
                if (CommandLink.class.isAssignableFrom(child.getClass())) {
                    CommandLink button = (CommandLink) child.findComponent(child.getClientId());
                    if (button != null) {
                        value = button.getValue() != null ? button.getValue().toString()
                                : button.getTitle() != null ? button.getTitle() : "";
                        button.setOnclick("btnLogFunction([{name:'name_', value:'" + "Menú: " + (menu != null ? menu.getNombre() : "") + " click: " + value + "'}, {name:'pagina_', value:'" + url + "'}]);");
                    }
                }
            } catch (Exception e) {
                logExceptionWithOrigin("Error en addLogAction", e, FacesContext.getCurrentInstance(), null);
            }
        }
    }

    private void logExceptionWithOrigin(String message, Throwable ex, FacesContext context, UIViewRoot view) {
        try {
            Throwable root = unwrap(ex);
            StackTraceElement origin = findAppOrigin(root);
            HttpServletRequest req = context != null && context.getExternalContext() != null
                    ? (HttpServletRequest) context.getExternalContext().getRequest() : null;
            String uri = req != null ? req.getRequestURI() : "N/D";
            String viewId = view != null ? view.getViewId() : (context != null && context.getViewRoot() != null ? context.getViewRoot().getViewId() : "N/D");
            String originInfo = origin != null
                    ? (origin.getClassName() + "#" + origin.getMethodName() + "(" + origin.getFileName() + ":" + origin.getLineNumber() + ")")
                    : "origen no identificado";

            LOGGER.log(Level.SEVERE, message + " | viewId=" + viewId + " | uri=" + uri + " | origen=" + originInfo, root);
        } catch (Exception loggingError) {
            LOGGER.log(Level.SEVERE, "Fallo al registrar el origen del error: " + loggingError.getMessage(), loggingError);
        }
    }

    private Throwable unwrap(Throwable t) {
        if (t == null) return null;
        Throwable root = t;
        while (root.getCause() != null && root.getCause() != root) {
            root = root.getCause();
        }
        return root;
    }

    private StackTraceElement findAppOrigin(Throwable t) {
        if (t == null || t.getStackTrace() == null) return null;
        for (StackTraceElement ste : t.getStackTrace()) {
            String cn = ste.getClassName();
            if (cn != null && cn.startsWith(APP_BASE_PACKAGE)) {
                return ste;
            }
        }

        return t.getStackTrace().length > 0 ? t.getStackTrace()[0] : null;
    }
}