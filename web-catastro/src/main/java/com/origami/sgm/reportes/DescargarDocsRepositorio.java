/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.reportes;

import com.origami.sgm.services.ejbs.censocat.OmegaUploader;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jodd.net.MimeTypes;
import org.apache.commons.lang3.math.NumberUtils;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Consulta el documento solicitado en la base documental y lo muestra si lo
 * encuentra
 *
 * @author AngelNavarro
 */
@WebServlet(name = "DescargarDocsRepositorio", urlPatterns = {"/DescargarDocsRepositorio"})
public class DescargarDocsRepositorio extends HttpServlet {

    private byte[] bytes = null;
    private int read = 0;

    @Inject
    private OmegaUploader omegaUploader;

    /**
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        OutputStream responseOutputStream = null;

        try {

            if (request.getParameter("idDoc") != null && NumberUtils.isNumber(request.getParameter("idDoc"))) {
                String type = null;
                if (request.getParameter("type") == null || request.getParameter("type").equalsIgnoreCase("pdf")) {
                    type = "application/pdf";
                } else {
                    type = request.getParameter("type");
                }

                Long fotoId = Long.valueOf(request.getParameter("idDoc"));
                String nombreArchivo = fotoId + "." + MimeTypes.findExtensionsByMimeTypes(type, false);
                if (request.getParameter("nm") != null) {
                    nombreArchivo = request.getParameter("nm");
                }
                response.addHeader("Content-Disposition", "attachment; filename=" + nombreArchivo);
                response.setContentType(type);
                bytes = omegaUploader.getByte(fotoId);
                response.setContentLength(bytes.length);
                responseOutputStream = response.getOutputStream();
                responseOutputStream.write(bytes, 0, bytes.length);
            }
        } catch (NumberFormatException e) {
            Logger.getLogger(DescargarDocsRepositorio.class.getName()).log(Level.SEVERE, null, e);
        } finally {
            if (responseOutputStream != null) {
                responseOutputStream.flush();
                responseOutputStream.close();
            }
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
        processRequest(request, response);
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
//        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
