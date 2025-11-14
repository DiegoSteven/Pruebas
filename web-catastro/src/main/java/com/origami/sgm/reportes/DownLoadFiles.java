/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.reportes;

import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.utils.Utils;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author AngelNavarro
 */
@WebServlet(name = "DownLoadFiles", urlPatterns = {"/DownLoadFiles"})
public class DownLoadFiles extends HttpServlet {

    @Inject
    private ServletSession ss;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        OutputStream os;
        try {
            String file1 = null;
            Boolean delete = false;
            String contentType = "application/pdf";
            if (ss.getNombreDocumento() != null) {
                file1 = ss.getNombreDocumento();
            }
            if (ss.getContentType() != null) {
                contentType = ss.getContentType();
            }
            String parameter = request.getParameter("f");
            if (parameter != null) {
                file1 = Utils.decode(parameter);
                contentType = "application/pdf";
                if (file1.endsWith("xlsx")) {
                    contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                }
            }

            String parameterd = request.getParameter("d");
            if (parameterd != null) {
                delete = Boolean.getBoolean(parameterd);
            }
            System.out.println("Descargar Archivo " + file1 + " eliminar " + delete);
            if (file1 != null) {
                File file = new File(file1);
                System.out.println("ss.getNombreDocumento : " + file1 + " file.exists : " + file.exists());
                if (file.exists()) {
                    String fileName = file.getName();
                    byte[] bytes;
                    try (FileInputStream fis = new FileInputStream(file)) {
                        bytes = new byte[fis.available()];
                        fis.read(bytes);
                    }
                    response.setContentType(contentType);
                    response.setCharacterEncoding("UTF-8");
                    response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
                    response.setContentLength(bytes.length);
                    os = response.getOutputStream();
                    os.write(bytes, 0, bytes.length);
                    os.flush();
                    os.close();
                    if (Boolean.TRUE.equals(delete)) {
                        file.delete();
                    }
                }
            } else {
                System.out.println("ss.getNombreDocumento : " + file1);
            }
            ss.borrarDatos();
        } catch (IOException e) {
            Logger.getLogger(DownLoadFiles.class.getName()).log(Level.SEVERE, null, e);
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
            Logger.getLogger(DownLoadFiles.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(DownLoadFiles.class.getName()).log(Level.SEVERE, null, ex);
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
    }

}
