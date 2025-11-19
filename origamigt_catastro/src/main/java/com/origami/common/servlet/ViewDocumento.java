/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.servlet;

import com.origami.app.config.CONFIG;
import com.origami.catastro.extras.procesos.ventanilla.models.ArchivoDocs;
import com.origami.catastro.extras.procesos.ventanilla.services.DocumentalService;
import com.origami.session.ServletSession;
import com.origami.sgm.entities.CatCertificadoAvaluo;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.*;
import org.springframework.util.MimeTypeUtils;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author origami-idea
 */
@WebServlet(name = "Documento", urlPatterns = {"/Documento"})
public class ViewDocumento extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(ViewDocumento.class.getName());

    @Inject
    private ServletSession ss;
    @Inject
    private DocumentalService documentalService;

    /**
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     * @throws SQLException
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        Boolean mostrarFechaImpr = true;
        String filename = null;
        Map parametros;
        JasperPrint jasperPrint;
        OutputStream outStream;
        Connection conn = null;
        try {
            response.addHeader("secure-av", "Secure");
            response.addHeader("httponly-av", "HttpOnly");
            response.addHeader("X-UA-Compatible", "IE=edge,chrome=1");
            if (ss.estaVacio() && ss.getNombreReporte() == null) {
                System.out.println("Sin parametros **" + ss.getNombreReporte());
                printError(response, null);
                return;
            }
            request.setCharacterEncoding("UTF-8");
            parametros = ss.getParametros();
            if (parametros == null) {
                parametros = new HashMap();
            }
            System.out.println("ss.getNombreDocumento(): " + ss.getNombreDocumento());
            filename = ss.getNombreDocumento().concat(".").concat(ss.getContentType());
            filename = filename.replace(" ", "_");

            if (ss.getContentType().equalsIgnoreCase("pdf")) {
                response.setContentType("application/pdf; filename=\"" + filename + "\"; filename*= UTF-8''" + filename + "");
            } else if (ss.getContentType().equalsIgnoreCase("xlsx")) {
                response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet; name=\"" + filename + "\"");
//                parametros.put("IS_IGNORE_PAGINATION", ss.getIsIgnorePaginator());
            } else if (ss.getContentType().equalsIgnoreCase("docx")) {
                response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document; name=\"" + filename + "\"");
            } else if (ss.getContentType().equalsIgnoreCase("png")) {
                response.setContentType(MimeTypeUtils.IMAGE_PNG_VALUE + ";name=" + filename);
            } else if (ss.getContentType().equalsIgnoreCase("jpg")) {
                response.setContentType(MimeTypeUtils.IMAGE_JPEG_VALUE + ";name=" + filename);
            } else {
                response.setContentType(MimeTypeUtils.ALL_VALUE + ";name=" + filename);
            }
            String contentDisposition = "inline; filename=\"" + filename + "\"; filename*=UTF-8''" + filename;
            response.addHeader("Content-Disposition", contentDisposition);
            String ruta = getServletContext().getRealPath(rutaReporte(ss.getNombreReporte(), ss.getNombreSubCarpeta()));
            parametros.put("MOSTRAR_FECHA_IMPRESION", mostrarFechaImpr);
            if (!parametros.containsKey("SUBREPORT_DIR")) {
                parametros.put("SUBREPORT_DIR", getServletContext().getRealPath("/reportes/"));
            }
            if (ss.getDataSource() == null) {
//                conn = service.getConnection();
                jasperPrint = JasperFillManager.fillReport(ruta, parametros, conn);
            } else {
                JRDataSource dataSource = new JRBeanCollectionDataSource(ss.getDataSource());
                jasperPrint = JasperFillManager.fillReport(ruta, parametros, dataSource);
            }
            if (ss.getAgregarReporte()) {
//                if (conn == null) {
//                    conn = service.getConnection();
//                }
                if (ss.getReportes() != null) {
                    for (Map<String, Object> reporte : ss.getReportes()) {
                        ruta = getServletContext().getRealPath(rutaReporte((String) reporte.get("nombreReporte"), (String) reporte.get("nombreSubCarpeta")));
                        JasperPrint jasperPrint2 = null;
                        System.out.println("Generando reporte adiconal tamaño de parametros: " + reporte.size());
                        if (reporte.containsKey("DATASOURCE")) {
                            jasperPrint2 = JasperFillManager.fillReport(ruta, reporte, new JRBeanCollectionDataSource((Collection<?>) reporte.get("DATASOURCE")));
                        } else {
//                            if (conn == null) {
//                                conn = service.getConnection();
//                                reporte.put("REPORT_CONNECTION", conn);
//                            }
                            jasperPrint2 = JasperFillManager.fillReport(ruta, reporte, conn);
                        }
                        if (jasperPrint2.getPages() != null && jasperPrint2.getPages().size() > 0) {
                            jasperPrint2.getPages().forEach(pg -> {
                                jasperPrint.addPage(pg);
                            });
                        }
                    }
                }
            }
            if (ss.getEncuadernacion() != null && ss.getEncuadernacion()) {
                encuadernar(jasperPrint, ss.getMargen());
            }
            if (!ss.getFondoBlanco()) {
//                waterMarkPdf(jasperPrint);
            }
            outStream = response.getOutputStream();
            exportDoc(outStream, jasperPrint, ss.getImprimir(), ss.getContentType());
            outStream.flush();
            outStream.close();
            ss.borrarDatos();
        } catch (Exception ex) {
            if (conn != null) {
                conn.close();
            }
            Logger.getLogger(ViewDocumento.class.getName()).log(Level.SEVERE, "Error el ejecutar reporte " + ss.getNombreReporte(), ex);
            printError(response, ex);
        } finally {
            if (conn != null) {
                conn.close();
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
        try {
            processRequest(request, response);
        } catch (Exception ex) {
            Logger.getLogger(ViewDocumento.class.getName()).log(Level.SEVERE, "Get", ex);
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
//        try {
//            processRequest(request, response);
//        } catch (SQLException ex) {
//            Logger.getLogger(ViewDocumento.class.getName()).log(Level.SEVERE, null, ex);
//        }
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

    //<editor-fold defaultstate="collapsed" desc="Method Utils">
    private void printError(HttpServletResponse response, Exception ex) throws IOException {
        response.setContentType("text/html");
        try (PrintWriter salida = response.getWriter()) {
            salida.println("<!DOCTYPE html>\n"
                    + "<html xmlns=\"http://www.w3.org/1999/xhtml\" xmlns:p=\"http://primefaces.org/ui\" >"
                    + "<head id=\"j_id_3\">\n"
                    + "<meta http-equiv=\"X-UA-Compatible\" content=\"IE=edge\" />\n"
                    + "<meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\" />\n"
                    + "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=0\" />\n"
                    + "<meta name=\"apple-mobile-web-app-capable\" content=\"yes\" />"
                    + "<link type=\"text/css\" rel=\"stylesheet\" href=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/theme.css.xhtml?ln=primefaces-barcelona-green\" />"
                    + "<link type=\"text/css\" rel=\"stylesheet\" href=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/fa/font-awesome.css.xhtml?ln=primefaces&amp;v=7.0\" />"
                    + "<link rel=\"stylesheet\" type=\"text/css\" href=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/components.css.xhtml?ln=primefaces&amp;v=7.0\" />"
                    + "<link rel=\"stylesheet\" type=\"text/css\" href=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/css/layout-blue.css.xhtml?ln=barcelona-layout\" />"
                    + "<link rel=\"stylesheet\" type=\"text/css\" href=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/css/layout-blue.css.xhtml?ln=barcelona-layout\" />"
                    + "<script type=\"text/javascript\" src=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/jquery/jquery.js.xhtml?ln=primefaces&amp;v=7.0\"></script>"
                    + "<script type=\"text/javascript\" src=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/jquery/jquery-plugins.js.xhtml?ln=primefaces&v=7.0\" ></script>"
                    + "<script type=\"text/javascript\" src=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/core.js.xhtml?ln=primefaces&amp;v=7.0\" ></script>"
                    + "<script type=\"text/javascript\" src=\"" + CONFIG.URL_APP + "/jakarta.faces.resource/components.js.xhtml?ln=primefaces&amp;v=7.0\" ></script>"
                    + "<title>Documento</title>"
                    + "</head>"
                    + "<body class=\"exception-body\">\n"
                    + "  <div class=\"exception-panel\"><img style=\"width: 100% !important;background: lavender; padding: 20px;\" id=\"j_id_89\" src=\"" + CONFIG.URL_APP + "/resources/barcelona-layout/images/landing/landing-main.png\" alt=\"\" />\n"
                    + "    <div class=\"line\"></div>\n"
                    + (ex == null ? "    <h1>Documento no encontrado</h1>\n" : (ex + "\n"))
                    + "    <p>Documento no se ecuentra disponible, contacte al administrador.</p>"
                    //                    + "<p:commandLink value=\"INICIO\" onclick=\"window.open('" + CONFIG.URL_APP + "/inicio','_self')\" /> "
                    + "    <button id=\"j_id_a9\" name=\"j_id_a9\" type=\"button\" class=\"ui-button ui-widget ui-state-default ui-corner-all ui-button-text-only\" "
                    + "            onclick=\"window.open('" + CONFIG.URL_APP + "/inicio','_self')\">"
                    + "     <span class=\"ui-button-text ui-c\" style=\"color: black;\">INICIO</span>"
                    + "    </button> <br/><br/><br/><br/>"
                    //                                        + "    <script id=\"j_id_a_s\" type=\"text/javascript\">$(function(){PrimeFaces.ab(\"Button\",\"widget_j_id_a\",{id:\"j_id_a\"});});</script>\n"
                    + "  </div>"
                    + "</body>\n"
                    + "</html>");
        }
    }

    private void encuadernar(JasperPrint jasperPrint, Integer margen) {
        if (margen == null) {
            margen = 30;
        }
        List<JRPrintPage> pages = jasperPrint.getPages();
        JRPrintPage page;
        List<JRPrintElement> elements;
        for (int i = 1; i < pages.size() + 1; i++) {
            page = (JRPrintPage) pages.get(i - 1);
            elements = page.getElements();
            if (i % 2 != 0) {//IMPAR
                for (JRPrintElement temp : elements) {
                    temp.setX(temp.getX() + margen);
                }
            } else {//PAR
                for (JRPrintElement temp : elements) {
                    temp.setX(temp.getX() - margen);
                }
            }
        }
    }

    private String rutaReporte(String nombreReporte, String nombreSubCarpeta) {
        if (nombreSubCarpeta == null) {
            return "//reportes//" + nombreReporte + ".jasper";
        } else {
            return "//reportes//" + nombreSubCarpeta + "//" + nombreReporte + ".jasper";
        }
    }

    private void exportDoc(OutputStream outStream, JasperPrint jasperPrint, Boolean imprimir, String contentType) throws JRException {
        try {
            if (contentType.equalsIgnoreCase("pdf")) {
                JRPdfExporter pdfExporter = new JRPdfExporter();
                pdfExporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                pdfExporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                SimplePdfExporterConfiguration pdfConfiguration = new SimplePdfExporterConfiguration();
                if (imprimir) {
                    pdfConfiguration.setPdfJavaScript("this.print({bUI: true, bSilent: false, bShrinkToFit: true});\r");
                }
                pdfConfiguration.setOverrideHints(Boolean.TRUE);
                pdfExporter.setConfiguration(pdfConfiguration);
                System.out.println("Firmar documento " + ss.getFirmarDoc() + " SaveFile: " + ss.getSaveFile() + " Imprimir: " + imprimir);
                if (ss.getFirmarDoc()) {
                    try {
                        String file = ss.getUrlSaveFile().substring(0, ss.getUrlSaveFile().lastIndexOf(File.separator));
                        System.out.println("directorio certificado: " + file + " Archivo " + ss.getUrlSaveFile());
                        Path pathc = Paths.get(file);
                        Files.createDirectories(pathc);
                    } catch (IOException ieo) {
                        LOG.log(Level.SEVERE, contentType, ieo);
                    }
                    JasperExportManager.exportReportToPdfFile(jasperPrint, ss.getUrlSaveFile());
                } else {
                    if (Boolean.TRUE.equals(ss.getSaveFile())) {
                        // Obetenemos el documento previo a la exportacion
                        byte[] pdf = JasperExportManager.exportReportToPdf(jasperPrint);
                        // Solo para certificado
                        if (ss.getParametro("CODIGO") != null) {
                            Long idCertificado = Long.parseLong(ss.getParametro("CODIGO").toString());
                            ArchivoDocs archivoDoc = documentalService.guardarArchivo(pdf, "CERTIFICADOS", CatCertificadoAvaluo.class, idCertificado, ss.getNombreDocumento().concat(".pdf"));
                        }
                        ss.setSaveFile(false);
                    }
                    pdfExporter.exportReport();

                }
            } else if (contentType.equalsIgnoreCase("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                // Configuraciones del Reporte
                SimpleXlsxReportConfiguration xlsxConf = new SimpleXlsxReportConfiguration();
                xlsxConf.setRemoveEmptySpaceBetweenRows(true);
                xlsxConf.setDetectCellType(true);
                xlsxConf.setWrapText(true);
                xlsxConf.setRemoveEmptySpaceBetweenColumns(true);
                xlsxConf.setCollapseRowSpan(Boolean.TRUE);
                xlsxConf.setIgnoreAnchors(Boolean.TRUE);
                xlsxConf.setMaxRowsPerSheet(1045000);
                xlsxConf.setIgnoreGraphics(Boolean.TRUE);
                xlsxConf.setOverrideHints(Boolean.TRUE);
                xlsxConf.setOnePagePerSheet(ss.getOnePagePerSheet());
                xlsxConf.setWhitePageBackground(ss.getFondoBlanco());
                exporter.setConfiguration(xlsxConf);
                exporter.exportReport();
            } else if (contentType.equalsIgnoreCase("docx")) {
                JRDocxExporter exporter = new JRDocxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                // Configuraciones del Reporte
                SimpleDocxReportConfiguration docxConf = new SimpleDocxReportConfiguration();
                docxConf.setFlexibleRowHeight(true);
                exporter.setConfiguration(docxConf);
                exporter.exportReport();
            } else {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
//            if (ss.getFirmarDoc()) {
//                this.firmar(outStream);
//            }
        } catch (JRException je) {
            Logger.getLogger(ViewDocumento.class.getName()).log(Level.SEVERE, null, je);
        }
    }
//</editor-fold>


}
