/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.report.servlet;

import com.origami.common.util.MimeTypes;
import com.origami.report.cdi.ServletSessionReport;
import com.origami.report.model.ExportProgress;
import com.origami.report.model.Variables;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.xssf.streaming.SXSSFCell;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author ANGEL NAVARRO
 */
@WebServlet(name = "exporter", urlPatterns = {"/exporter/xlsx"}, largeIcon = "#{appConfig.urlbase}resources/images/favicon.ico",
        smallIcon = "#{appConfig.urlbase}resources/images/favicon.ico")
public class ExporterReport extends HttpServlet {

    @Inject
    private ServletSessionReport servletSession;
    @PersistenceContext(name = "persistence-sigef")
    private EntityManager manager;
    private String name = "hoja";
    @Inject
    private ExportProgress progressTracker;


    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {

        OutputStream outStream;

        try {
            long timeInit = System.currentTimeMillis();
            request.setCharacterEncoding("UTF-8");
            response.setContentType(MimeTypes.getMimeTypeForExtension("xlsx"));
            response.addHeader("Content-disposition", "filename=Informe(" + new Date().getTime() + ").xlsx");
            outStream = response.getOutputStream();
            // WRITE FILE
            processWorkBookStreaming(outStream, request);
            outStream.flush();
            outStream.close();
            if (servletSession.getReportes() != null) {
                servletSession.getReportes().clear();
            }
            servletSession.setAgregarReporte(Boolean.FALSE);
            servletSession.borrarDatos();
            System.out.print(" Done export: " + ((System.currentTimeMillis() - timeInit) / 1000) + " ms");
        } catch (IOException e) {
            if (servletSession.getReportes() != null) {
                servletSession.getReportes().clear();
            }
            servletSession.setAgregarReporte(Boolean.FALSE);
            Logger.getLogger(ExporterReport.class.getName()).log(Level.SEVERE, null, e);
            this.printerError(response, e.getMessage());
        }
    }

    private void processWorkBookStreaming(OutputStream outputStream, HttpServletRequest request
    ) {
        long timeInit = System.currentTimeMillis();
        PreparedStatement statement = null;
        ResultSet result = null;
        Connection conn = null;
        org.apache.poi.xssf.streaming.SXSSFWorkbook workbook = null;
        String sentencia = null;

        final int BATCH_SIZE = 200;

        try {
            conn = getConnection();
            conn.setAutoCommit(false);
            try (Statement setupStmt = conn.createStatement()) {
                setupStmt.execute("SET max_parallel_workers_per_gather = 0");
                setupStmt.execute("SET enable_parallel_append = off");
                setupStmt.execute("SET enable_parallel_hash = off");
            }

            sentencia = (String) servletSession.getParametro(Variables.SENTENCIA);

            String sentenciaLower = sentencia.toLowerCase();

            if (!sentenciaLower.contains("order by")) {
                sentencia = sentencia.trim() + " ORDER BY 1";
            }

            String paginatedQuery;

            if (sentenciaLower.contains(" limit ")) {
                paginatedQuery = "SELECT /*+ NO PARALLEL */ a.* FROM (" + sentencia + ") a LIMIT ? OFFSET ?";
            } else {
                paginatedQuery = sentencia + " LIMIT ? OFFSET ?";
                sentencia = sentencia.replace("SELECT", "SELECT /*+ NO PARALLEL */");
            }
            statement = conn.prepareStatement(paginatedQuery,
                    ResultSet.TYPE_FORWARD_ONLY,
                    ResultSet.CONCUR_READ_ONLY,
                    ResultSet.HOLD_CURSORS_OVER_COMMIT);
            statement.setFetchSize(BATCH_SIZE);


            workbook = new SXSSFWorkbook(10);
            workbook.setCompressTempFiles(true);

            SXSSFSheet sheet = workbook.createSheet(name);

            String counter = "SELECT COUNT(*) FROM " + sentencia.substring(sentencia.indexOf("FROM") + 5);
            if (counter.contains("ORDER BY")) {
                counter = counter.substring(0, counter.indexOf("ORDER BY")).trim();
            }
            System.out.println("Count query: " + counter);
            PreparedStatement countStmt = conn.prepareStatement(counter);
            ResultSet countRs = countStmt.executeQuery();
            countRs.next();
            int totalRows = countRs.getInt(1);
            System.out.println("Total rows: " + totalRows);
            countRs.close();
            countStmt.close();

            progressTracker.startExport(totalRows);

            int processedRows = 0;
            int rowNum = 0;
            System.out.println("Inicio de copia de datos");
            while (processedRows < totalRows) {
                statement.setInt(1, BATCH_SIZE);// Limit
                statement.setInt(2, processedRows); // firstRecord

                result = statement.executeQuery();
                int countColumns = result.getMetaData().getColumnCount();

                if (processedRows == 0) {
                    createHeaders(sheet, result.getMetaData());
                    rowNum = 1;
                }

                rowNum = createNewSheet(sheet, rowNum, countColumns, result, workbook);

                processedRows += BATCH_SIZE;
                progressTracker.updateProgress(
                        Math.min(processedRows, totalRows),
                        "Processed " + Math.min(processedRows, totalRows) + " of " + totalRows + " rows"
                );


                System.out.println("Processed " + Math.min(processedRows, totalRows) + " of " + totalRows + " rows");
                if (processedRows % 500 == 0) {
                    sheet.flushRows();
                    System.gc();
                }

                result.close();
            }
            progressTracker.updateProgress(totalRows, "Writing file...");

        } catch (SQLException ex) {
            System.out.println("Error en sentencia: " + sentencia);
            progressTracker.updateProgress(0, "Error: " + ex.getMessage());

        } catch (IOException e) {
            progressTracker.updateProgress(0, "Error: " + e.getMessage());
            System.out.println("Error en sentencia: " + sentencia);
        } finally {
            try {
                if (conn != null && !conn.isClosed()) {
                    try (Statement resetStmt = conn.createStatement()) {
                        resetStmt.execute("RESET max_parallel_workers_per_gather");
                        resetStmt.execute("RESET enable_parallel_append");
                        resetStmt.execute("RESET enable_parallel_hash");
                    }
                }

                if (statement != null) statement.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(ExporterReport.class.getName()).log(Level.SEVERE, null, ex);
            }

            try {
                if (workbook != null) {
                    workbook.write(outputStream);
                    workbook.dispose();
                    workbook.close();
                }

                System.out.println("Write Data...");
            } catch (IOException e) {
                Logger.getLogger(ExporterReport.class.getName()).log(Level.SEVERE, null, e);
            }

            System.out.print(" Done xhtml " + ((System.currentTimeMillis() - timeInit) / 1000) + " ms");
            progressTracker.completeExport();
        }
    }

    private void createHeaders(SXSSFSheet sheet, ResultSetMetaData metaData) throws SQLException {
        SXSSFRow header = sheet.createRow(0);
        for (int colHeader = 1; colHeader <= metaData.getColumnCount(); colHeader++) {
            SXSSFCell cellHeader = header.createCell(colHeader - 1);
            cellHeader.setCellValue(metaData.getColumnName(colHeader).toUpperCase());
        }
    }

    private int createNewSheet(SXSSFSheet sheet, int startRowNum, int countColumns, ResultSet result, SXSSFWorkbook workbook) throws SQLException {
        int rowNum = startRowNum;
        ResultSetMetaData metaDataColumns = result.getMetaData();

        while (result.next()) {
            SXSSFRow data = sheet.createRow(rowNum);
            for (int rowdata = 1; rowdata <= countColumns; rowdata++) {
                SXSSFCell cellData = data.createCell(rowdata - 1);
                Object object = result.getObject(rowdata);
                setCellValue(cellData, object, metaDataColumns.getColumnType(rowdata));
            }
            rowNum++;

            if ((rowNum % 1048570) == 0) {
                sheet = workbook.createSheet(name + (workbook.getNumberOfSheets() + 1));
                createHeaders(sheet, metaDataColumns);
                rowNum = 1;
            }
        }
        return rowNum;
    }

    private void setCellValue(SXSSFCell cell, Object value, int type) {
        if (value == null) {
            cell.setCellValue("");
            return;
        }

        switch (type) {
            case Types.BOOLEAN:
                cell.setCellValue((boolean) value);
                break;
            case Types.DATE:
            case Types.TIMESTAMP_WITH_TIMEZONE:
                cell.setCellValue((Date) value);
                break;
            case Types.NUMERIC:
                cell.setCellValue(((BigDecimal) value).doubleValue());
                break;
            case Types.FLOAT:
                cell.setCellValue(((Float) value).doubleValue());
                break;
            case Types.INTEGER:
            case Types.SMALLINT:
                cell.setCellValue(((Integer) value).doubleValue());
                break;
            case Types.BIGINT:
                cell.setCellValue(((Long) value).doubleValue());
                break;
            default:
                cell.setCellValue(value.toString());
                break;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //request.getRequestDispatcher("/WEB-INF/export-progress.html").forward(request, response);
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(ExporterReport.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void printerError(HttpServletResponse response, String mensaje) throws IOException {
        try {
            response.setContentType("text/html");
            PrintWriter pw = response.getWriter();
            pw.println("");
            pw.println("<center><p><h1>" + mensaje + "</h1></p></center>");
            pw.println("");
        } catch (IOException ex) {
            Logger.getLogger(ExporterReport.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Connection getConnection() {
        try {
//            return manager.unwrap(SessionImpl.class).connection();
        } catch (Exception ex) {
            Logger.getLogger(ExporterReport.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
}
