package com.origami.sgm.servlets;

import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.procesos.ventanilla.models.ReporteFormato;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.io.IOUtils;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.client.RestTemplate;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Admin
 */
@WebServlet(name = "archivoWS", urlPatterns = {"/archivoWS"})
public class ArchivoWS extends HttpServlet {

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
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, URISyntaxException {

        Map parametros;
        response.addHeader("secure-av", "Secure");
        response.addHeader("httponly-av", "HttpOnly");
        response.addHeader("X-UA-Compatible", "IE=edge,chrome=1");
        request.setCharacterEncoding("UTF-8");

        parametros = ss.getParametros();
        if (parametros == null) {
            parametros = new HashMap();
        }
        if (Utils.isNotEmptyString(ss.getNombreDocumento())) {
            ss.setNombreDocumento(Utils.limpiarNombreArchivo(ss.getNombreDocumento()));
            response.setHeader("Content-Disposition", "inline; filename=\"" + ss.getNombreDocumento() + "\"; filename*=UTF-8''" + URLEncoder.encode(ss.getNombreDocumento(), "UTF-8"));
        }
        System.out.println("ss.getContentType() " + ss.getContentType());
        if (ss.getContentType() != null) {
            if (ss.getContentType().equalsIgnoreCase(ReporteFormato.PDF.getExtension())) {
                response.setContentType("application/pdf; filename=" + ss.getNombreDocumento() + "; filename*= UTF-8''" + ss.getNombreDocumento() + "");
            } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.EXCEL.getExtension())) {
                parametros.put("IS_ONE_PAGE_PER_SHEET", ss.getOnePagePerSheet());
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet; name=" + ss.getNombreDocumento());
                response.setHeader("Content-Disposition", "attachment; filename=\"" + ss.getNombreDocumento() + "\"; filename*=UTF-8''" + URLEncoder.encode(ss.getNombreDocumento(), "UTF-8"));
            } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.WORD.getExtension())) {
                response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document; name=" + ss.getNombreDocumento());
                response.setHeader("Content-Disposition", "attachment; filename=\"" + ss.getNombreDocumento() + "\"; filename*=UTF-8''" + URLEncoder.encode(ss.getNombreDocumento(), "UTF-8"));
            } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.PNG.getExtension())) {
                response.setContentType(MimeTypeUtils.IMAGE_PNG_VALUE + ";name=" + ss.getNombreDocumento());
            } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.JPG.getExtension())) {
                response.setContentType(MimeTypeUtils.IMAGE_JPEG_VALUE + ";name=" + ss.getNombreDocumento());
            } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.ALL.getExtension())) {
                response.setContentType(MimeTypeUtils.ALL_VALUE + ";name=" + ss.getNombreDocumento());
                response.setHeader("Content-Disposition", "attachment; filename=\"" + ss.getNombreDocumento() + "\"; filename*=UTF-8''" + URLEncoder.encode(ss.getNombreDocumento(), "UTF-8"));
            } else if (ss.getContentType().equalsIgnoreCase(ReporteFormato.ZIP.getExtension())) {
                response.setContentType("application/zip; name=" + ss.getNombreDocumento());
                response.setHeader("Content-Disposition", "attachment; filename=\"" + ss.getNombreDocumento() + "\"; filename*=UTF-8''" + URLEncoder.encode(ss.getNombreDocumento(), "UTF-8"));
            } else {
                response.setContentType(MimeTypeUtils.ALL_VALUE + ";name=" + ss.getNombreDocumento());
                response.setHeader("Content-Disposition", "attachment; filename=\"" + ss.getNombreDocumento() + "\"; filename*=UTF-8''" + URLEncoder.encode(ss.getNombreDocumento(), "UTF-8"));
            }
        } else {
            response.setContentType("application/pdf");
        }

        InputStream is = null;
        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<String> entity = Utils.headers(us.getToken());
        if (ss.getUrlWebService() != null) {
            is = new ByteArrayInputStream(restTemplate.exchange(new URI(ss.getUrlWebService()), HttpMethod.GET, entity, byte[].class).getBody());

        } else {
            is = new ByteArrayInputStream(ss.getReportePDF());
            ss.borrarDatos();
        }

        try (OutputStream os = response.getOutputStream()) {
            IOUtils.copy(is, os);
            os.flush();
        } catch (Exception ex) {
            ex.printStackTrace();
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
        } catch (URISyntaxException ex) {
            Logger.getLogger(ArchivoWS.class.getName()).log(Level.SEVERE, null, ex);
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
        } catch (URISyntaxException ex) {
            Logger.getLogger(ArchivoWS.class.getName()).log(Level.SEVERE, null, ex);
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
