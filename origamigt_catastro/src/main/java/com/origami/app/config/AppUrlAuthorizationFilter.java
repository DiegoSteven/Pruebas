/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import com.origami.app.auth.services.CacheApp;
import com.origami.session.UserSession;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.primefaces.util.Constants;

import jakarta.faces.application.ResourceHandler;
import jakarta.faces.application.ViewExpiredException;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ANGEL NAVARRO
 */
@WebFilter(filterName = "AppUrlAuthorizationFilter")
public class AppUrlAuthorizationFilter implements Filter {

    private static final Logger LOG = Logger.getLogger(AppUrlAuthorizationFilter.class.getName());
    public static final String POLICY = "default-src 'self'";

    @Inject
    private CacheApp cacheApp;
    @Inject
    private UserSession session;

    /**
     * @param servletRequest
     * @param servletResponse
     * @param chain
     * @throws IOException
     * @throws ServletException
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain) throws IOException, ServletException {
        servletRequest.setCharacterEncoding("UTF-8");
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        request.setCharacterEncoding("UTF-8");
        // Authorize (allow) all domains to consume the content
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        response.addHeader("Access-Control-Allow-Origin", "*");
        response.addHeader("Access-Control-Allow-Methods", "POST, GET, PUT, DELETE, UPDATE, HEAD, OPTIONS");
        response.addHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With");
        response.addHeader("X-Frame-Options", "SAMEORIGIN");
        response.addHeader("X-Content-Type-Options", "nosniff");
//        response.addHeader("X-XSS-Protection", "1; mode=block");
        response.addHeader("Referrer-Policy", "same-origin");
        response.addHeader("X-UA-Compatible", "IE=edge,chrome=1");
        if (!request.getRequestURI().startsWith(request.getContextPath() + ResourceHandler.RESOURCE_IDENTIFIER)) { // Skip JSF resources (CSS/JS/Images/etc)
            response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1.
            response.setDateHeader("Expires", 0); // Proxies.
//            Integer cacheAge = 360000;
//            long expiry = new Date().getTime() + cacheAge * 1000;
//            response.setDateHeader("Expires", expiry);
//            response.setHeader("Cache-Control", "max-age=" + cacheAge);
        }
        // For HTTP OPTIONS verb/method reply with ACCEPTED status code -- per CORS handshake
        if (request.getMethod().equals("OPTIONS")) {
            response.setStatus(HttpServletResponse.SC_ACCEPTED);
            return;
        }
        HttpServletRequestWrapper wrapper = new HttpServletRequestWrapper((HttpServletRequest) request);
        try {
            String reqURI = request.getRequestURI();
            if (reqURI.contains("jakarta.faces.resource") || reqURI.contains("resource") || reqURI.contains("/api/")
                    || reqURI.contains("/rest/")
                    || reqURI.contains("/Documento") || reqURI.contains("contrasenia") || reqURI.contains("FotosServlet")
                    || reqURI.contains("resources/dialog")
                    || reqURI.contains("/verificarCertificado")) {
                chain.doFilter(request, response);
                return;
            }
            Subject subject = SecurityUtils.getSubject();
//            System.out.println("reqURI " + reqURI + " isRequestedSessionIdFromURL " + request.isRequestedSessionIdFromURL());
            RequestDispatcher dispatcher = wrapper.getRequestDispatcher("/login.xhtml");
            if (!subject.isAuthenticated()) {
                try {
//                    dispatcher.forward(request, response);
                    chain.doFilter(request, response);
                } catch (ViewExpiredException x) {
                    System.out.println("Ha expirado la vista " + reqURI);
                }
                return;
            }
            reqURI = reqURI.substring(request.getContextPath().length());
            // Chequeamos que si es dialog framework lo dejamos pasar
            String pfdlgcid = request.getParameter(Constants.DialogFramework.CONVERSATION_PARAM);
            if (pfdlgcid != null) {
                chain.doFilter(request, response);
                return;
            }
            if (reqURI.contains("/faces/")) {
                reqURI = reqURI.replaceAll("/faces/", "/");
            }
            if (reqURI.contains("//")) {
                reqURI = reqURI.replaceAll("//", "/");
            }
            if (session.getUsuario() != null) {
                if (session.getUsuario().getFormPrinc() != null) {
                    if (session.getUsuario().getFormPrinc().trim().length() > 0) {
                        reqURI = session.getUsuario().getFormPrinc().trim();
                    }
                }
            }
            if (session.getIsAdmin()) {
                try {
                    dispatcher = wrapper.getRequestDispatcher(reqURI);
                    dispatcher.forward(request, response);
                } catch (IOException | ServletException iOException) {
                    LOG.log(Level.SEVERE, reqURI, iOException);
                }
            } else {
                int hasUrlRoles = cacheApp.hasUrlRole(reqURI);
                switch (hasUrlRoles) {
                    case 0:
                        dispatcher = wrapper.getRequestDispatcher(reqURI.trim());
                        //System.out.println("///Codigo " + hasUrlRoles + " encontrado " + reqURI + "'");
                        break;
                    case 2:
                        dispatcher = wrapper.getRequestDispatcher(reqURI);
                        //System.out.println("///Codigo " + hasUrlRoles + " encontrado " + reqURI + "'");
                        break;
                    case 3:
//                        dispatcher = wrapper.getRequestDispatcher("/error/page");
                        dispatcher = wrapper.getRequestDispatcher(reqURI.trim());
                        //System.out.println("///Codigo " + hasUrlRoles + " Error en paguina " + reqURI + "'");
                        break;
                    default:
//                        dispatcher = wrapper.getRequestDispatcher("/access-denied");
                        //System.out.println("///Codigo " + hasUrlRoles + " access-denied " + reqURI + "'");
                        dispatcher = wrapper.getRequestDispatcher(reqURI);
                        break;
                }

                dispatcher.forward(request, response);
            }
        } catch (IOException | ServletException iOException) {
            LOG.log(Level.SEVERE, iOException.getLocalizedMessage(), iOException);
            RequestDispatcher dispatcher = wrapper.getRequestDispatcher(request.getRequestURI());
            dispatcher.forward(request, response);
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("Init Filter app...");
    }

    @Override
    public void destroy() {
        System.out.println("End Filter app...");
    }

}
