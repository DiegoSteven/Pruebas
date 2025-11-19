/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.servlet;

import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.catastro.extras.procesos.ventanilla.models.ReporteFormato;
import org.apache.commons.io.IOUtils;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Origami
 */
@WebServlet(name = "ReporteWS", urlPatterns = {"/ReporteWS"})
public class ReporteWS extends HttpServlet {

    @Inject
    private ServletSession ss;
    @Inject
    private UserSession us;

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     * @throws SQLException     Exception
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        Map parametros;
        try {
            response.addHeader("secure-av", "Secure");
            response.addHeader("httponly-av", "HttpOnly");
            response.addHeader("X-UA-Compatible", "IE=edge,chrome=1");
            request.setCharacterEncoding("UTF-8");
            parametros = ss.getParametros();
            if (parametros == null) {
                parametros = new HashMap();
            }

            // Para evitar problemas con los nombres de los archivos
            if (ss.getDatosReporte() != null) {
                if (Utils.isNotEmptyString(ss.getDatosReporte().getNombreArchivo())) {
                    ss.getDatosReporte().setNombreArchivo(Utils.limpiarNombreArchivo(ss.getDatosReporte().getNombreArchivo()));
                    response.setHeader("Content-Disposition", "inline; filename=\"" +
                            ss.getDatosReporte().getNombreArchivo() + "\"; filename*=UTF-8''" + URLEncoder.encode(ss.getDatosReporte().getNombreArchivo(), "UTF-8"));
                }
            } else {
                if (Utils.isNotEmptyString(ss.getNombreDocumento())) {
                    ss.setNombreDocumento(Utils.limpiarNombreArchivo(ss.getNombreDocumento()));
                    response.setHeader("Content-Disposition", "inline; filename=\"" +
                            ss.getNombreDocumento()+ "\"; filename*=UTF-8''" + URLEncoder.encode(ss.getNombreDocumento(), "UTF-8"));
                }
            }

            if (ss.getContentType() != null) {
                if (ss.getContentType().equalsIgnoreCase(ReporteFormato.PDF.getExtension())) {
                    if (ss.getDatosReporte() != null) {
                        response.setContentType("application/pdf; filename=" + ss.getDatosReporte().getNombreArchivo() + "; filename*= UTF-8''" + ss.getDatosReporte().getNombreArchivo() + "");
                        ss.getDatosReporte().setFormato("01");
                    } else {
                        response.setContentType("application/pdf; filename=" + ss.getNombreDocumento() + "; filename*= UTF-8''" + ss.getNombreDocumento() + "");
                    }
                } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.EXCEL.getExtension())) {
                    parametros.put("IS_ONE_PAGE_PER_SHEET", ss.getOnePagePerSheet());
//                    ss.getDatosReporte().setParametros(parametros);
                    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet; name=" + ss.getDatosReporte().getNombreArchivo());
                    ss.getDatosReporte().setFormato("02");
                } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.WORD.getExtension())) {
                    response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document; name=" + ss.getDatosReporte().getNombreArchivo());
                    ss.getDatosReporte().setFormato("03");
                } else if (ss.getContentType().equalsIgnoreCase(MimeTypeUtils.IMAGE_PNG_VALUE)) {
                    response.setContentType(MimeTypeUtils.IMAGE_PNG_VALUE + ";name=" + ss.getDatosReporte().getNombreArchivo());
                } else if (ss.getContentType().equalsIgnoreCase(MimeTypeUtils.IMAGE_JPEG_VALUE)) {
                    response.setContentType(MimeTypeUtils.IMAGE_JPEG_VALUE + ";name=" + ss.getDatosReporte().getNombreArchivo());
                } else if (ss.getContentType().equalsIgnoreCase("pdf")) {
                    response.setContentType("application/pdf");
                } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.ZIP.getExtension())) {
//                    response.setContentType(ReporteFormato.ZIP.getAplicacion() + "; name=" + ss.getDatosReporte().getNombreArchivo());
                    try {
                        response.setContentType("application/zip; name=" + ((ss.getNombreDocumento() != null) ? ss.getNombreDocumento() : ss.getDatosReporte().getNombreArchivo()));
                    } catch (Exception e) {
                        response.setContentType("application/zip; name=" + "Documento.zip");
                    }
                } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.RAR.getExtension())) {
                    response.setContentType(ReporteFormato.RAR.getAplicacion() + "; name=" + ss.getDatosReporte().getNombreArchivo());
                    try {
                        response.setContentType("application/zip; name=" + ((ss.getNombreDocumento() != null) ? ss.getNombreDocumento() : ss.getDatosReporte().getNombreArchivo()));
                    } catch (Exception e) {
                        response.setContentType("application/zip; name=" + "Documento.zip");
                    }
                } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.ALL.getExtension())) {
                    response.setContentType(MimeTypeUtils.ALL_VALUE + ";name=" + ss.getDatosReporte().getNombreArchivo());
                } else {
                    response.setContentType(MimeTypeUtils.ALL_VALUE + ";name=" + ss.getDatosReporte().getNombreArchivo());
                }
            }
            RestTemplate restTemplate = new RestTemplate();
            InputStream is = null;
            if (ss.getDatosReporte() != null) {
                //ss.getDatosReporte().setParametros(parametros);
                HttpHeaders headers = new HttpHeaders();
                headers.setBearerAuth(us.getToken());
                headers.setContentType(MediaType.APPLICATION_JSON);
                System.out.println("datos reporte:" + ss.getDatosReporte().toString());
                HttpEntity<Object> requestEntity = new HttpEntity<>(ss.getDatosReporte(), headers);
                is = new ByteArrayInputStream(restTemplate.exchange(new URI(ss.getUrlWebService()),
                        HttpMethod.POST, requestEntity, byte[].class).getBody());
                System.out.println("ss.getUrlWebService(): " + ss.getUrlWebService());

            } else if (ss.getReportePDF() != null) {
                is = new ByteArrayInputStream(ss.getReportePDF());
            } else if (ss.getUrlWebService() != null) {
                System.out.println("ss.getUrlWebService(): " + ss.getUrlWebService());
                URL url = new URL(ss.getUrlWebService());
                URI uri = new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef());
                String decodedURLAsString = uri.toASCIIString();
                System.out.println("ss.getUrlWebService() URL.ENCODE: " + decodedURLAsString);
                System.out.println("ss.parametros(): " + ss.getParametros());
                HttpEntity<String> entity = Utils.headers(us.getToken());
                is = new ByteArrayInputStream(restTemplate.exchange(new URI(decodedURLAsString), HttpMethod.POST, entity, byte[].class).getBody());
            }

            try (OutputStream os = response.getOutputStream()) {
                IOUtils.copy(is, os);
                os.flush();
            }
        } catch (IOException | URISyntaxException | RestClientException e) {
            e.printStackTrace();
            System.out.println(e);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(ReporteWS.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(ReporteWS.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
