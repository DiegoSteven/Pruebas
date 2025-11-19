/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.servlet;

import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.io.IOUtils;

/**
 *
 * @author Fernando, Carlos Loor Vargas
 */
@WebServlet(name = "ViewDocs", urlPatterns = {"/ViewDocs"})
public class ViewImage extends HttpServlet {

    @Inject
    private ServletSession ss;


    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (ss.getTempData() == null) {
            System.out.println("No datos para mostrar.");
            return;
        }
        OutputStream outStream;
        request.setCharacterEncoding("UTF-8");
        response.setContentType(ss.getContentType());
        response.addHeader("Content-Disposition", "inline; filename=\"" + ss.getNombreDocumento()+"\"");
        InputStream input = (InputStream) ss.getTempData();
        try {
            outStream = response.getOutputStream();
            IOUtils.copy(input, outStream, 1024 * 10);
            outStream.flush();
            outStream.close();
            ss.borrarDatos();
        } catch (IOException e) {
            Logger.getLogger(ViewFileDoc.class.getName()).log(Level.SEVERE, null, e);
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
