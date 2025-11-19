/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.filter;

import com.google.gson.Gson;
import com.modulo.catastro.models.session.FirmaElectronica;
import com.modulo.catastro.models.session.Token;
import com.modulo.catastro.models.session.UsuarioInicioSesion;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.session.UserSessionContainer;
import com.modulo.catastro.utils.SisVars;
import jakarta.faces.application.ViewExpiredException;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.primefaces.util.Constants;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ANGEL NAVARRO
 */
@WebFilter(filterName = "CORSFilter", urlPatterns = {"*.xhtml"}, dispatcherTypes = {DispatcherType.REQUEST, DispatcherType.FORWARD})
public class CORSFilter implements Filter {

    private static final String APP_KEY = "Application-Id";
    private static final String INIT_PAGE = "/procesos/tareasPendientes.xhtml";
    private static final String LOGIN_PAGE = "/iniciarSesion";
    private static final String CORS_ALLOW_ORIGIN = "Access-Control-Allow-Origin";
    private static final String CORS_ALLOW_HEADERS = "Access-Control-Allow-Headers";
    private static final String CORS_ALLOW_METHODS = "Access-Control-Allow-Methods";

    @Inject
    private UserSession userSession;
    @Inject
    private UserSessionContainer userSessionContainer;

    @Inject
    private RestService service;

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        request.setCharacterEncoding("UTF-8");
        setupCORSHeaders(response);

        String requestURI = request.getRequestURI();

        if (isResourceRequest(requestURI, request) || isDialogRequest(request)) {
            chain.doFilter(request, response);
            return;
        }

        Optional<Cookie> appKeyCookie = findAppKeyCookie(request.getCookies());

        // Si ya se redirigió por token inválido, cortar el flujo
        if (verifySessionToken(response, appKeyCookie, request, requestURI)) {
            return;
        }

        updateSessionToken(response, appKeyCookie);

        if (requestURI.contains("iniciarSesion")) {
            Cookie cookieToDelete = new Cookie(APP_KEY, "");
            cookieToDelete.setValue("");
            cookieToDelete.setPath("/");
            cookieToDelete.setMaxAge(0);
            response.addCookie(cookieToDelete);
        }

        boolean authenticated = (isPublicAccess(requestURI) || isAuthenticated());
        System.out.println("CORSFilter, isPublicAccess: " + isPublicAccess(requestURI) + " isAuthenticated: " + isAuthenticated() + " authenticated: " + authenticated + " requestURI " + requestURI);
        if (authenticated) {
            handleAuthenticatedRequest(request, response, chain, requestURI);
        } else {
            handleUnauthenticatedRequest(request, response, appKeyCookie.orElse(null), requestURI);
        }
    }

    private void setupCORSHeaders(HttpServletResponse response) {
        response.addHeader(CORS_ALLOW_ORIGIN, "*");
        response.addHeader(CORS_ALLOW_HEADERS,
                "Access-Control-Allow-Headers, Origin, Accept, X-Requested-With, Content-Type, "
                        + "Access-Control-Request-Method, Access-Control-Request-Headers, faces-request");
        response.addHeader(CORS_ALLOW_METHODS, "POST, GET, PUT, DELETE, UPDATE, HEAD, OPTIONS");
    }

    private boolean isResourceRequest(String uri, HttpServletRequest request) {
        return (uri.matches(".*(css|jpg|png|gif|js|ttf|ico|woff2|svg|properties).*$") && uri.contains("resource"));
    }

    private boolean isDialogRequest(HttpServletRequest request) {
        return request.getParameter(Constants.DialogFramework.CONVERSATION_PARAM) != null;
    }

    private boolean isAjaxRequest(HttpServletRequest request) {
        String facesReq = request.getHeader("Faces-Request");
        return "partial/ajax".equalsIgnoreCase(facesReq)
                || "true".equalsIgnoreCase(request.getParameter("javax.faces.partial.ajax"))
                || "XMLHttpRequest".equalsIgnoreCase(request.getHeader("X-Requested-With"));
    }

    private Optional<Cookie> findAppKeyCookie(Cookie[] cookies) {
        if (cookies == null) {
            return Optional.empty();
        }
        return java.util.Arrays.stream(cookies)
                .filter(c -> APP_KEY.equalsIgnoreCase(c.getName()) && !c.getValue().trim().isEmpty())
                .findFirst();
    }

    private void updateSessionToken(HttpServletResponse response, Optional<Cookie> appKeyCookie) {
        if (userSession != null && userSession.getToken() != null) {
            if (appKeyCookie.isEmpty()) {
                Cookie newCookie = new Cookie(APP_KEY, userSession.getToken());
                newCookie.setMaxAge(60 * 60); // 1 hora
                newCookie.setHttpOnly(true);
                newCookie.setPath("/");
                response.addCookie(newCookie);
            }
        }
    }

    // true si ya se redirigió y hay que cortar el flujo
    private boolean verifySessionToken(HttpServletResponse response, Optional<Cookie> appKeyCookie, HttpServletRequest request, String requestURI) throws IOException {
        if (userSession != null && userSession.getToken() != null && appKeyCookie.isPresent()) {
            boolean diferente = !appKeyCookie.get().getValue().equalsIgnoreCase(userSession.getToken());
            System.out.println("verifySessionToken, Tiene sesiones diferentes " + diferente);
            if (diferente) {
                System.out.println("Se ha cerrado la sesion, se ha deslogueado " + userSession.getNameUser());
                if (Boolean.FALSE.equals(userSession.getTemp())) {
                    userSession.logout(response, request, null);
                    redirectSessionExpired(request, response, LOGIN_PAGE);
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isPublicAccess(String uri) {
        return uri.contains("iniciarSesion")
                || uri.contains("activarUsuario")
                || uri.contains("actualizarClave")
                || uri.contains("api/session")
                || uri.contains("/session/")
                || uri.contains("visualizarTramite")
                || uri.contains("imagenCP")
                || uri.contains("reloadMenu");
    }

    private boolean isAuthenticated() {
        return userSession != null && userSession.getNameUser() != null;
    }
    private boolean isViewExpiredException(Throwable t) {
        while (t != null) {
            if (t instanceof ViewExpiredException) {
                return true;
            }
            t = t.getCause();
        }
        return false;
    }


    private void handleAuthenticatedRequest(HttpServletRequest request, HttpServletResponse response,
                                            FilterChain chain, String requestURI) throws IOException, ServletException {
        String context = request.getContextPath();

        if (isRootRequest(requestURI, context)) {
            redirect(request, response, INIT_PAGE);
            return;
        }

        try {
            chain.doFilter(request, response);
        } catch (Exception e) {
            // Si la causa real es una ViewExpiredException, redirigir SIEMPRE al login
            if (isViewExpiredException(e)) {
                Logger.getLogger(CORSFilter.class.getName())
                        .log(Level.WARNING, "Vista expirada en {0}, redirigiendo a login.", requestURI);

                if (isAjaxRequest(request)) {
                    redirectSessionExpired(request, response, LOGIN_PAGE);
                } else {
                    redirect(request, response, LOGIN_PAGE);
                }
                return;
            }

            // Para otros errores mantenemos el comportamiento anterior
            Logger.getLogger(CORSFilter.class.getName()).log(Level.SEVERE, "Error en request", e);
            throw new ServletException(e);
        }
    }


    private boolean isRootRequest(String uri, String context) {
        return uri.equals("/") || uri.equals(context + "/") || uri.equals(context);
    }

    private void handleUnauthenticatedRequest(HttpServletRequest request, HttpServletResponse response,
                                              Cookie appKey, String requestURI) throws IOException {
        String finalURI = appKey != null
                ? validateToken(appKey, requestURI, request.getContextPath(), response, request)
                : handleNoAppKey(request);

        // Si vamos a login y es AJAX, tratar como sesión expirada
        if (LOGIN_PAGE.equals(finalURI)) {
            redirectSessionExpired(request, response, finalURI);
        } else {
            redirect(request, response, finalURI);
        }
    }

    private String validateToken(Cookie appKey, String reqURI, String context, HttpServletResponse response, HttpServletRequest request) {
        if (appKey.getValue().trim().isEmpty()) {
            return LOGIN_PAGE;
        }

        try {
            reqURI = reqURI.replaceFirst(context + "/", "/");
            Token token = service.autenticateToken(appKey);

            if (Boolean.TRUE.equals(token.getEstado())) {
                HttpSession session = request.getSession(true);
                return processValidToken(token, response, session);
            }
        } catch (Exception e) {
            Logger.getLogger(CORSFilter.class.getName()).log(Level.SEVERE, null, e);
        }
        return LOGIN_PAGE;
    }

    private String processValidToken(Token token, HttpServletResponse response, HttpSession session) {
        UsuarioInicioSesion user = new Gson().fromJson(token.getResponse(), UsuarioInicioSesion.class);
        if (user == null || userSession == null) {
            return LOGIN_PAGE;
        }

        updateUserSession(user, token);
        userSessionContainer.addUserSession(userSession.getNameUser(), user.getId(), session);
        updateSessionCookie(response, token);
        return INIT_PAGE;
    }

    private void updateUserSession(UsuarioInicioSesion user, Token token) {
        userSession.setToken(token.getToken());
        userSession.setUserId(user.getId());
        userSession.setNameUser(user.getUsuario());
        userSession.setTemp(true);
        if (user.getServidor() != null) {
            updateServerInfo(user);
        }

        updateUserSignature(user);
    }

    private void updateServerInfo(UsuarioInicioSesion user) {
        userSession.setServidor(user.getServidor());
        userSession.setNombrePersonaLogeada(user.getServidor().getServidor());
        userSession.setNombres(user.getServidor().getNombres());
        userSession.setApellidos(user.getServidor().getApellidos());
        userSession.setDepartamento(Optional.ofNullable(user.getServidor().getUnidadAdministrativa()).orElse(""));
        userSession.setCargo(Optional.ofNullable(user.getServidor().getCargo()).orElse(""));
    }

    private void updateUserSignature(UsuarioInicioSesion user) {
        FirmaElectronica firma = (FirmaElectronica) service.methodGET(
                SisVars.wsDocs + "firmaElectronica/find?usuario.referenceId=" + user.getId().toString(),
                FirmaElectronica.class
        );
        userSession.setFirmaElectronica(firma);
    }

    private void updateSessionCookie(HttpServletResponse response, Token token) {
        if (userSession != null && Boolean.TRUE.equals(userSession.getTemp())) {
            Cookie appKeyCookie = new Cookie(APP_KEY, token.getToken());
            appKeyCookie.setMaxAge(60 * 60);
            appKeyCookie.setHttpOnly(true);
            appKeyCookie.setPath("/");
            response.addCookie(appKeyCookie);
            userSession.setTemp(false);
        }
    }

    private String handleNoAppKey(HttpServletRequest request) {
        String context = request.getContextPath();
        String referer = request.getHeader("referer");

        if (referer == null) {
            return LOGIN_PAGE;
        }

        try {
            return handleSameContextRequest(request.getRequestURI(), context);

        } catch (Exception e) {
            Logger.getLogger(CORSFilter.class.getName()).log(Level.SEVERE, null, e);
            return LOGIN_PAGE;
        }
    }

    private String handleSameContextRequest(String requestURI, String context) {
        if (requestURI.equals("/") || requestURI.equals(context + "/")) {
            return LOGIN_PAGE;
        }

        if (requestURI.contains("/rest/")) {
            return requestURI.replace(context + "/", "");
        }

        return LOGIN_PAGE;
    }

    private void redirect(HttpServletRequest request, HttpServletResponse response, String path) throws IOException {
        String url = buildContextUrl(request, response, path);

        if (isAjaxRequest(request)) {
            // Redirección JSF para AJAX
            writeAjaxRedirect(response, url, HttpServletResponse.SC_OK, false);
        } else {
            response.sendRedirect(url);
        }
    }

    // Redirección con código 401 para que el front trate como sesión expirada
    private void redirectSessionExpired(HttpServletRequest request, HttpServletResponse response, String path) throws IOException {
        String url = buildContextUrl(request, response, path);

        if (isAjaxRequest(request)) {
            // Código 401 + cabeceras útiles + partial-response redirect
            writeAjaxRedirect(response, url, HttpServletResponse.SC_UNAUTHORIZED, true);
        } else {
            response.sendRedirect(url);
        }
    }

    private String buildContextUrl(HttpServletRequest request, HttpServletResponse response, String path) {
        String context = request.getContextPath();
        String normalized = path.startsWith("/") ? path : "/" + path;
        return response.encodeRedirectURL(context + normalized);
    }

    private void writeAjaxRedirect(HttpServletResponse response, String url, int status, boolean expired) throws IOException {
        if (response.isCommitted()) {
            return;
        }
        response.reset();
        response.setStatus(status);
        response.setHeader("Location", url);
        response.setHeader("Faces-Request", "partial/ajax"); // <-- Agregado para PrimeFaces
        if (expired) {
            response.setHeader("X-Session-Expired", "true");
        }
        response.setContentType("text/xml");
        response.setCharacterEncoding("UTF-8");
        String xml = "<?xml version='1.0' encoding='UTF-8'?>" +
                "<partial-response><redirect url=\"" + url + "\"></redirect></partial-response>";
        try (PrintWriter out = response.getWriter()) {
            out.write(xml);
            out.flush();
        }
    }
}
