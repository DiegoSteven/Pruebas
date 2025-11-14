/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.servlets;

import com.modulo.catastro.models.DatosReporte;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.Utils;
import com.modulo.catastro.utils.enums.ReporteFormato;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.io.IOUtils;
import org.apache.hc.core5.http.io.entity.EmptyInputStream;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.ScratchFile;
import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.http.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Origami
 */
@WebServlet(name = "ReporteWS", urlPatterns = {"/ReporteWS"},
        smallIcon = "#{request.contextPath}/resources/paradise-layout/images/origami.ico",
        largeIcon = "#{request.contextPath}/resources/paradise-layout/images/origami.ico")
public class ReporteWS extends HttpServlet {

    @Inject
    private ServletSession ss;
    @Inject
    private UserSession us;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        try {
            response.addHeader("secure-av", "Secure");
            response.addHeader("httponly-av", "HttpOnly");
            response.addHeader("X-UA-Compatible", "IE=edge,chrome=1");
            request.setCharacterEncoding("UTF-8");
            ss.setGenerandoReporte(Boolean.TRUE);
            ReporteFormato formato = ReporteFormato.PDF;
            if (ss.getDatosReporte() != null) {
                formato = ReporteFormato.of(ss.getDatosReporte().getFormato());
            }

            if (formato == null) {
                formato = ReporteFormato.PDF;
            }
            if (ss.getNombreDocumento() == null) {
                ss.setNombreDocumento(Utils.dateFormatPattern("yyyyMMddhhmmss", new Date()));
            }
            String nombreArchivo = ss.getNombreDocumento();
            if (nombreArchivo != null) {
                int lastIndexOf = nombreArchivo.lastIndexOf(".");
                if (lastIndexOf > 0) {
                    nombreArchivo = nombreArchivo.substring(0, lastIndexOf).concat(".").concat(formato.getExtension());
                } else {
                    nombreArchivo = nombreArchivo.concat(".").concat(formato.getExtension());
                }
            }
            if (nombreArchivo == null) {
                nombreArchivo = "";
            }
            nombreArchivo = nombreArchivo.replace("..", ".");
            response.setContentType(formato.getAplicacion());
            response.setCharacterEncoding("UTF-8");
            response.setHeader("Content-Disposition", "inline; filename=" + nombreArchivo.replace("/", ""));
            response.setHeader("Content-Type", formato.getAplicacion());
            RestTemplate restTemplate = new RestTemplate();
            InputStream is = null;
            if (ss.getDatosReporte() != null) {
                //System.out.println("ss.getDatosReporte(): " + new Gson().toJson(ss.getDatosReporte()));
                List<DatosReporte> reportesAdc = null;
                if (Boolean.TRUE.equals(ss.getMergePdfOtherBack()) || Utils.isNotEmpty(ss.getDatosReporte().getReporteAgregadosAd())) {
                    if (Utils.isNotEmpty(ss.getDatosReporte().getReporteAgregadosAd())) {
                        reportesAdc = new ArrayList<>(ss.getDatosReporte().getReporteAgregadosAd());
                        ss.getDatosReporte().setReporteAgregadosAd(null);
                    }
                }
                HttpHeaders headers = new HttpHeaders();
                headers.setBearerAuth(us.getToken());
                headers.setContentType(MediaType.APPLICATION_JSON);
                HttpEntity<Object> requestEntity = new HttpEntity<>(ss.getDatosReporte(), headers);
                ResponseEntity<byte[]> exchange = restTemplate.exchange(new URI(ss.getUrlWebService()), HttpMethod.POST, requestEntity, byte[].class);
                if (exchange.hasBody()) {
                    is = new ByteArrayInputStream(exchange.getBody());
                }
                if (Boolean.TRUE.equals(ss.getMergePdfOtherBack()) && Utils.isNotEmpty(reportesAdc)) {
                    PDFMergerUtility ut = new PDFMergerUtility();
                    ByteArrayOutputStream out;
                    try (PDDocument load = Loader.loadPDF(is.readAllBytes())) {
                        for (DatosReporte dr : reportesAdc) {
                            System.out.println("Agregando reporte");
                            requestEntity = new HttpEntity<>(dr, headers);
                            exchange = restTemplate.exchange(new URI(dr.getUrlWebService()), HttpMethod.POST, requestEntity, byte[].class);
                            if (exchange.hasBody()) {
                                try (PDDocument document = Loader.loadPDF(exchange.getBody())) {
                                    ut.appendDocument(load, document);
                                }
                            }
                        }
                        out = new ByteArrayOutputStream();
                        load.save(out);
                        byte[] data = out.toByteArray();
                        is = new ByteArrayInputStream(data);
                    }
                    out.close();
                    ut.mergeDocuments(() -> ScratchFile.getMainMemoryOnlyInstance(5 * 1024 * 1024));
                }
            } else {
                //System.out.println("ss.getUrlWebService(): " + ss.getUrlWebService());
                try {
                    URL url = new URL(ss.getUrlWebService());
                    URI uri = new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef());
                    String decodedURLAsString = uri.toASCIIString();
                    System.out.println("ss.getUrlWebService() URL.ENCODE: " + decodedURLAsString);
                    HttpEntity<String> entity = Utils.headers(us.getToken());
                    ResponseEntity<byte[]> result = restTemplate.exchange(decodedURLAsString, HttpMethod.GET, entity, byte[].class);
                    if (result.hasBody()) {
                        is = new ByteArrayInputStream(result.getBody());
                    } else {
                        is = EmptyInputStream.INSTANCE;
                    }
                } catch (Exception e) {
                    System.out.println("ss.getUrlWebService(): " + ss.getUrlWebService());
                }
            }
            if (is != null) {
                System.out.println("// lee archivo.. " + is.available());
                try (OutputStream os = response.getOutputStream()) {
                    IOUtils.copy(is, os);
                    os.close();
                    os.flush();
                }
            } else {
                System.out.println("No hay bytes disponibles");
            }
            response.setStatus(org.apache.hc.core5.http.HttpStatus.SC_OK);
            ss.setGenerandoReporte(Boolean.FALSE);
        } catch (IOException | URISyntaxException | RestClientException e) {
            ss.setGenerandoReporte(Boolean.FALSE);
            System.out.println("Error al generar reporte: " + ss.getUrlWebService());
            e.printStackTrace();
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
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Envia a generar los reportes al backend";
    }// </editor-fold>

}
