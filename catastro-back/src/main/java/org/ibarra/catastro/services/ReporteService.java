package org.ibarra.catastro.services;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.*;
import org.ibarra.catastro.config.AppProps;
import org.ibarra.catastro.config.JasperreportsObjectInputStream;
import org.ibarra.catastro.dto.DatosReporte;
import org.ibarra.catastro.dto.documental.ArchivoDocs;
import org.ibarra.catastro.dto.documental.UsuarioDocs;
import org.ibarra.catastro.util.Constantes;
import org.ibarra.catastro.util.ReporteFormato;
import org.ibarra.catastro.util.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.*;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class ReporteService {
    private final static Logger LOG = Logger.getLogger(ReporteService.class.getName());

    @Autowired
    private AppProps appProps;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private DocumentalService documentalService;

    private final ConcurrentMap<String, CachedReport> reportCache = new ConcurrentHashMap<>();

    private static final class CachedReport {
        final JasperReport report;
        final long lastModified;

        CachedReport(JasperReport report, long lastModified) {
            this.report = report;
            this.lastModified = lastModified;
        }
    }

    private JasperReport loadCompiledReport(File file) throws IOException, ClassNotFoundException {
        final String key = file.getAbsolutePath();
        final long lm = file.lastModified();
        CachedReport cached = reportCache.get(key);
        if (cached != null && cached.lastModified == lm && cached.report != null) {
            return cached.report;
        }
        try (FileInputStream fis = new FileInputStream(file);
             JasperreportsObjectInputStream ois = new JasperreportsObjectInputStream(fis)) {
            JasperReport report = (JasperReport) ois.readObject();
            reportCache.put(key, new CachedReport(report, lm));
            return report;
        }
    }

    public byte[] generarReporte(DatosReporte datosReporte) {
        try {
            Map<String, Object> par = datosReporte.getParametros();
            if (par == null) {
                par = new HashMap<>();
            }
            if (appProps.getImagenes() != null) {
                par.putAll(Utils.getUrlsImagenesSolicitud(appProps.getImagenes(), appProps.getUrlDominioCodigoValidacion()));
            }
            if (!par.containsKey("SUBREPORT_DIR")) {
                par.put("SUBREPORT_DIR", appProps.getReportes());
            }
            byte[] bytes = new byte[0];

            if (Boolean.FALSE.equals(datosReporte.getDataSource()) && bytes.length == 0) {
                bytes = generarJasperXConexion(Utils.armarRutaJasper(appProps.getReportes(),
                        datosReporte.getNombreReporte()), par, datosReporte);
            } else if (Boolean.TRUE.equals(datosReporte.getDataSource()) && Utils.isEmptyString(datosReporte.getDocumentoId()) && bytes.length == 0) {
                bytes = generarJasperXModelo(Utils.armarRutaJasper(appProps.getReportes(),
                        datosReporte.getNombreReporte()), par, datosReporte);
            } else if (bytes.length == 0) {
                bytes = documentalService.consultarDocumento(datosReporte.getDocumentoId());
            }
            if (Boolean.TRUE.equals(datosReporte.getGestorDocumental())) {
                try {
                    ArchivoDocs docs = documentalService.guardarGestorDocumental(null, null, datosReporte.getNombreReporte(),
                            datosReporte.getNombreArchivo(), Constantes.ANEXO, null, bytes, false);
                    if (docs != null)
                        datosReporte.setDocumentoId(docs.getId());
                } catch (Exception e) {
                    System.out.println("ReporteServices.generarReporte Error al guardar en gesto documental: " + e.getMessage());
                }

            }
            return bytes;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
            return null;
        }
    }

    private byte[] generarJasperXConexion(String resourceLocation, Map<String, Object> parameters, DatosReporte datosReporte) {
        try (Connection con = jdbcTemplate.getDataSource().getConnection()) {
            File file = ResourceUtils.getFile(resourceLocation);
            if (!file.exists()) {
                System.out.println("resourceLocation " + file.getAbsolutePath() + " No existe reporte " + file.exists() + " parameters " + parameters);
                return null;
            }
            try {
                con.setReadOnly(true);
            } catch (SQLException ignored) {

            }
            if (parameters != null && !parameters.containsKey("net.sf.jasperreports.jdbc.fetch.size")) {
                parameters.put("net.sf.jasperreports.jdbc.fetch.size", Integer.valueOf(1000));
            }
            System.out.println("resourceLocation " + file.getAbsolutePath() + " Existe reporte " + file.exists() + " parameters " + parameters);
            JasperReport report = loadCompiledReport(file);
            JasperPrint jasperPrint = JasperFillManager.fillReport(report, parameters, con);
            byte[] b = bytesReporte(datosReporte, jasperPrint);
            try {
                con.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
            return b;
        } catch (FileNotFoundException | SQLException | JRException e) {
            LOG.log(Level.SEVERE, "", e);
            return null;
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "", e);
        } catch (ClassNotFoundException e) {
            LOG.log(Level.SEVERE, "ClassNotFoundException ", e);
        }
        return null;
    }

    private byte[] generarJasperXModelo(String resourceLocation, Map<String, Object> parameters,
                                        DatosReporte datosReporte) {
        try {
            JRBeanCollectionDataSource jrBeanCollectionDataSource = new JRBeanCollectionDataSource(datosReporte.getDataList());
            JasperPrint jasperPrint;
            File file = ResourceUtils.getFile(resourceLocation);
            JasperReport report = loadCompiledReport(file);
            jasperPrint = JasperFillManager.fillReport(report, parameters,
                    jrBeanCollectionDataSource);
            return bytesReporte(datosReporte, jasperPrint);
        } catch (FileNotFoundException | JRException e) {
            LOG.log(Level.SEVERE, "", e);
            return null;
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private byte[] bytesReporte(DatosReporte datosReporte, JasperPrint jasperPrint) {
        byte[] arr = null;
        try {
            switch (getByCodigo(datosReporte.getFormato())) {
                case PDF:
                    arr = JasperExportManager.exportReportToPdf(jasperPrint);
                    break;
                case EXCEL:
                    SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                    Map<String, Object> par = datosReporte.getParametros();
                    if (par == null) {
                        par = new HashMap<>();
                    }
                    configuration.setOnePagePerSheet((Boolean) par.get("IS_ONE_PAGE_PER_SHEET"));
                    configuration.setIgnoreGraphics(false);
                    String f = appProps.getReportes() + datosReporte.getNombreArchivo();
                    File outputFile = File.createTempFile(f, "xlsx");
                    try (ByteArrayOutputStream out = new ByteArrayOutputStream(64 * 1024)) {
                        Exporter<ExporterInput, XlsxReportConfiguration, XlsxExporterConfiguration, OutputStreamExporterOutput> exporter = new JRXlsxExporter();
                        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(out));
                        exporter.setConfiguration(configuration);
                        exporter.exportReport();
                        arr = out.toByteArray();
                    }
                    if (outputFile.exists()) {
                        outputFile.delete();
                    }
                    break;
                case WORD:
                    break;
            }
        } catch (IOException | JRException e) {
            LOG.log(Level.SEVERE, "", e);
        }
        return arr;
    }

    public ReporteFormato getByCodigo(String codigo) {
        for (ReporteFormato value : ReporteFormato.values()) {
            if (value.getCodigo().equals(codigo)) {
                return value;
            }
        }
        return ReporteFormato.PDF;
    }

    private byte[] bytesReporte(DatosReporte datosReporte, JasperPrint jasperPrint, OutputStream outputStream, List<byte[]> repAdd) {
        byte[] arr = null;
        try {
            switch (getByCodigo(datosReporte.getFormato())) {
                case PDF:
                    if (outputStream == null) {
                        arr = JasperExportManager.exportReportToPdf(jasperPrint);
                    } else {
                        if (repAdd != null) {
                            byte[] pdfPrin = JasperExportManager.exportReportToPdf(jasperPrint);
                            List<byte[]> pdfs = new LinkedList<>();
                            pdfs.add(pdfPrin);
                            pdfs.addAll(repAdd);
                            doMerge(pdfs, outputStream);
                        } else {
                            JasperExportManager.exportReportToPdfStream(jasperPrint, outputStream);
                        }
                    }
                    break;
                case EXCEL:
                    SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                    configuration.setOnePagePerSheet(datosReporte.getOnePagePerSheet());
                    configuration.setWhitePageBackground(datosReporte.getWhitePageBackground());
                    configuration.setIgnoreTextFormatting(datosReporte.getIgnoreTextFormatting());
                    configuration.setAutoFitRow(datosReporte.getAutoFitRow());
                    configuration.setIgnoreGraphics(datosReporte.getIgnoreGraphics());
                    configuration.setFontSizeFixEnabled(datosReporte.getFontSizeFixEnabled());

                    configuration.setIgnoreCellBackground(datosReporte.getIgnoreCellBackground());
                    configuration.setShowGridLines(datosReporte.getShowGridLines());
                    configuration.setWrapText(datosReporte.getWrapText());
                    configuration.setFitHeight(datosReporte.getFitHeight());
                    configuration.setFitWidth(datosReporte.getFitHeight());
                    configuration.setDetectCellType(true);
                    configuration.setFontSizeFixEnabled(Boolean.FALSE);
                    configuration.setCollapseRowSpan(false);
                    configuration.setMaxRowsPerSheet(1048000);
                    configuration.setRemoveEmptySpaceBetweenColumns(true);
                    //configuration.setRemoveEmptySpaceBetweenRows(true);
                    configuration.setRemoveEmptySpaceBetweenRows((Boolean) ((datosReporte.getParametros().get("REMOVE_EMPTY_SPACE_BETWEEN_ROWS")) == null ? Boolean.TRUE : datosReporte.getParametros().get("REMOVE_EMPTY_SPACE_BETWEEN_ROWS")));
                    configuration.setAutoFitPageHeight(false);
                    configuration.setIgnoreAnchors(true);
                    configuration.setIgnorePageMargins(true);
//                    ExporterFilter filter = new JRXlsxExporterNature();
//                    filter.
//                    configuration.setExporterFilter(filter);
                    //configuration.setIgnoreCellBorder(true);
                    //configuration.setIgnoreTextFormatting(true);
                    //configuration.setShrinkToFit(true);
                    if (outputStream == null) {
                        LOG.info("bytesReporte excel byte");
                        File outputFile = File.createTempFile(datosReporte.getNombreArchivo(), "xlsx");
                        try (OutputStream fileOutputStream = new FileOutputStream(outputFile)) {
                            Exporter<ExporterInput, XlsxReportConfiguration, XlsxExporterConfiguration, OutputStreamExporterOutput> exporter = new JRXlsxExporter();
                            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(fileOutputStream));
                            exporter.setConfiguration(configuration);
                            exporter.exportReport();
                            if (outputFile.exists()) {
                                arr = Files.readAllBytes(outputFile.toPath());
                                outputFile.delete();
                            }
                        }
//                    if (outputFile.exists()) {
//                        arr = Files.readAllBytes(outputFile.toPath());
//                        outputFile.delete();
//                    }
                    } else {
//                        LOG.info("bytesReporte excel outputStream");
                        Exporter<ExporterInput, XlsxReportConfiguration, XlsxExporterConfiguration, OutputStreamExporterOutput> exporter = new JRXlsxExporter();
                        SimpleReportContext cx = new SimpleReportContext();
                        cx.setParameterValue("net.sf.jasperreports.xpath.executer.factory", "net.sf.jasperreports.engine.util.xml.JaxenXPathExecuterFactory");
                        cx.setParameterValue("net.sf.jasperreports.export.xls.exclude.origin.band.1", "pageHeader");
                        exporter.setReportContext(cx);
                        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
                        exporter.setConfiguration(configuration);
                        exporter.exportReport();
                    }
                    break;
                case WORD:
                    if (outputStream != null) {
                        JRDocxExporter exporter = new JRDocxExporter();
                        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outputStream));
                        exporter.exportReport();
                    } else {
                        Exporter exporter = new JRDocxExporter();
                        final ByteArrayOutputStream out = new ByteArrayOutputStream();
                        exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(out));
                        exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                        exporter.exportReport();
                        arr = out.toByteArray();
                    }
                    System.out.println("//EL REPORTE ES WORD");
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
        //LOG.info("Finalizacion de exportacion");
        return arr;
    }

    public static void doMerge(List<byte[]> list, OutputStream outputStream) throws IOException {
        //crear un nuevo documento PDF
//        Document document = new Document();
//        //crear un escritor del PDF
//        PdfWriter writer = PdfWriter.getInstance(document, outputStream);
//        document.open();
//        PdfContentByte cb = writer.getDirectContent();
//        //para cada PDF en la lista
//        //leer su contenido por página e ir agregando
//        //cada página en el PDF de la variable document
//        for (byte[] in : list) {
//            PdfReader reader = new PdfReader(in);
//            for (int i = 1; i <= reader.getNumberOfPages(); i++) {
//                document.newPage();
//                //import the page from source pdf
//                PdfImportedPage page = writer.getImportedPage(reader, i);
//                //add the page to the destination pdf
//                cb.addTemplate(page, 0, 0);
//            }
//        }
//        //cerrar streams para liberar recursos
//        //y cualquier bloqueo de archivo
//        outputStream.flush();
//        document.close();
//        outputStream.close();
    }

    public String generarReporteDocumentalPDF(Map<String, Object> parametrosReporte, String nombreReporte, String nombreArchivo, Long referenciaId, String referenciaClazz, String detalle, String indexTipo, UsuarioDocs usuarioDocs, Map<String, String> campos) {

        DatosReporte datosReporte = new DatosReporte();
        datosReporte.setDataSource(Boolean.FALSE);
        datosReporte.setFormato(ReporteFormato.PDF.getCodigo());
        datosReporte.setNombreReporte(nombreReporte);
        datosReporte.setNombreArchivo(nombreArchivo + ReporteFormato.PDF.getExtension());
        datosReporte.setParametros(parametrosReporte);
        byte[] reporte = generarReporte(datosReporte);
        if (reporte != null) {
            String archivo = documentalService.guardarGestorDocumental(referenciaId, referenciaClazz, nombreArchivo, detalle, indexTipo, usuarioDocs, reporte, campos);
            return archivo;
        }
        return "";
    }

}
