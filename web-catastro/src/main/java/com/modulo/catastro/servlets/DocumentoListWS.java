/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.modulo.catastro.servlets;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.modulo.catastro.session.ServletSession;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsonDateDeserializer;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.core5.http.HttpResponse;
import org.apache.hc.core5.http.io.entity.StringEntity;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.sql.SQLException;
import java.util.Date;
import java.util.concurrent.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author CRISTHIAN
 */
@WebServlet(name = "DocumentoListWS", urlPatterns = {"/ViewDocumento"})
public class DocumentoListWS extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(DocumentoListWS.class.getName());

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
        try {
            Date fecha = new Date();
            String url = ss.getUrlWebService();
            System.out.println("DocumentoWS url: " + url);
            GsonBuilder builder = new GsonBuilder().setDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz")
                    .registerTypeAdapter(Date.class, new JsonDateDeserializer());
            Gson gson = builder.create();

            String auth = "Bearer " + us.getToken();

            HttpClient httpClient = HttpClientBuilder.create().build();
            HttpPost httpPost = new HttpPost(url);
            httpPost.setEntity(new StringEntity(gson.toJson(ss.getData()), Charset.forName("UTF-8")));
            httpPost.setHeader("Content-type", "application/json; charset=utf-8");
            httpPost.setHeader("Authorization", auth);

            ExecutorService executorService = Executors.newSingleThreadExecutor();
            Future<HttpResponse> futureResponse = executorService.submit(() -> httpClient.execute(httpPost));
            try {
                HttpResponse httpResponse = futureResponse.get(30, TimeUnit.SECONDS);
                if (httpResponse != null) {
                    response.setContentType("application/pdf");
                    response.setCharacterEncoding("UTF-8");
                    response.setHeader("Content-Disposition", "inline; filename=\"" + ss.getNombreDocumento() + "\".pdf");
                    try (OutputStream os = response.getOutputStream()) {
//                        IOUtils.copy(httpResponse.getEntity().getContent(), os);
                        os.flush();
                    }
                }
            } catch (InterruptedException | ExecutionException | TimeoutException | IOException ex) {
                Logger.getLogger(DocumentoWS.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (Exception e) {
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
            Logger.getLogger(DocumentoWS.class.getName()).log(Level.SEVERE, null, ex);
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
