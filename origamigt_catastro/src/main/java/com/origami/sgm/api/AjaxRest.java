/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.api;

import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.sgm.entities.models.Imagenes;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.apache.pdfbox.tools.imageio.ImageIOUtil;
import org.springframework.web.context.annotation.ApplicationScope;

/**
 * REST Web Service
 *
 * @author jesus
 */
@Path(value = "/ajax/")
@Produces({"application/Json", "text/xml"})
@ApplicationScope
public class AjaxRest implements Serializable {

    @GET
    @Path("/resource/pdfImagenes/{archivo}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public List<Imagenes> pdfToImagen(@Context HttpServletRequest request, @Context HttpServletResponse response, @PathParam("archivo") String archivo) {

        List<Imagenes> files;
        files = new ArrayList<>();
        try {
            String filesTemp = SisVars.rutaRepotiorioArchivo + "/temp/";
            java.nio.file.Path path = Paths.get(filesTemp);
            Files.createDirectories(path);

            Float dpi = 25.4f;
            Float ot = 72f;

            String pathFile = new String(Base64.decodeBase64(archivo));
            System.out.println("pathFile " + pathFile + " " + request.getServletPath());
            if (pathFile != null) {
                String fileName, tempName;
                BufferedImage bim;
                File file = new File(pathFile);
                try (final PDDocument document = PDDocument.load(file)) {
                    PDFRenderer pdfRenderer = new PDFRenderer(document);
                    for (int page = 0; page < document.getNumberOfPages(); ++page) {
                        PDPage page1 = document.getPage(page);
                        int w = Float.valueOf(page1.getMediaBox().getWidth()).intValue();
                        int h = Float.valueOf(page1.getMediaBox().getHeight()).intValue();
                        bim = pdfRenderer.renderImageWithDPI(page, 291, ImageType.RGB);
                        bim = Utils.resize(bim, w, h);
                        tempName = file.getName().replace(".pdf", "") + "_" + page + ".png";
                        fileName = filesTemp + tempName.replace(" ", "_");
                        files.add(new Imagenes("Pagina # " + page, getUrlApi(request) + "api/ajax/imagenTEMP/" + tempName));
                        ImageIOUtil.writeImage(bim, fileName, 291);
                    }
                    document.close();

                } catch (IOException e) {
                    files.add(new Imagenes("Pagina # 1", getUrlApi(request) + "api/ajax/sin_resultados.png"));
                    System.err.println("Exception while trying to create pdf document - " + e);
                }
            } else {
                files.add(new Imagenes("Pagina # 1", getUrlApi(request) + "api/ajax/images/sin_resultados.png"));
            }
            return files;
        } catch (IOException ex) {
            Logger.getLogger(AjaxRest.class.getName()).log(Level.SEVERE, null, ex);
        }
        return files;
    }

    @GET
    @Path("/imagenTEMP/{name}")
    @Produces("image/png")
    public byte[] getImageTem(@PathParam("name") String name) throws FileNotFoundException, IOException {
        String filesTemp = SisVars.rutaRepotiorioArchivo + "/temp/";
        System.out.println("Get file name " + (filesTemp + name));
        java.nio.file.Path path = Paths.get(filesTemp);
        Files.createDirectories(path);
        File initialFile = new File(filesTemp + name);
        InputStream targetStream = new FileInputStream(initialFile);
        return IOUtils.toByteArray(targetStream);
    }

    int qrWidth = 290;
    int qrHeight = 260;

    int barcodeWidth = 510;
    int barcodeHeight = 100;

    int posicionQrX = 525; //A LOS LADOS
    int posicionQrY = 15;  //ARRIBA Y ABAJO

    int posicionBarcodeX = 150; //A LOS LADOS
    int posicionBarcodeY = 440;  //ARRIBA Y ABAJO

    int posicionIdX = 260; //A LOS LADOS
    int posicionIdY = 570;  //ARRIBA Y ABAJO

    int positionBodegaX = 40; //A LOS LADOS
    int positionBodegaY = 275; //ARRIBA Y ABAJO

    int lineWidth = 650;

    private String getUrlApi(HttpServletRequest request) {
        return request.getScheme() + "://" + request.getHeader("Host") + SisVars.urlbase;
    }

    public enum Colors {

        BLUE(0xFF40BAD0),
        RED(0xFFE91C43),
        PURPLE(0xFF8A4F9E),
        ORANGE(0xFFF4B13D),
        WHITE(0xFFFFFFFF),
        BLACK(0xFF000000);

        private final int argb;

        Colors(final int argb) {
            this.argb = argb;
        }

        public int getArgb() {
            return argb;
        }
    }

    public int positionHorizontal(BufferedImage image, FontMetrics fm, String text) {
        return ((image.getWidth() - fm.stringWidth(text)) / 2);
    }

    public int positionVertical(BufferedImage image, FontMetrics fm) {
        return ((image.getHeight() - fm.getHeight()) / 2);
    }

    private void drawString(Graphics2D g, String text, int x, int y) {
        int res = y;
        boolean primero = true;
        for (String line : text.split("\n")) {
            res = drawStringMultiLine(g, line, lineWidth, x, res) + 40;
        }
    }

    public int drawStringMultiLine(Graphics2D g, String text, int lineWidth, int x, int y) {
        FontMetrics m = g.getFontMetrics();
        if (m.stringWidth(text) < lineWidth) {
            g.drawString(text, x, y);
        } else {
            String[] words = text.split(" ");
            String currentLine = words[0];
            for (int i = 1; i < words.length; i++) {
                if (m.stringWidth(currentLine + words[i]) < lineWidth) {
                    currentLine += " " + words[i];
                } else {
                    g.drawString(currentLine, x, y);
                    y += m.getHeight();
                    currentLine = words[i];
                }
            }
            if (currentLine.trim().length() > 0) {
                g.drawString(currentLine, x, y);
            }
        }
        return y;
    }

    public static String convertToTitleCaseSplitting(String text) {
        String WORD_SEPARATOR = " ";
        if (text == null || text.isEmpty()) {
            return text;
        }

        return Arrays
                .stream(text.split(WORD_SEPARATOR))
                .map(word -> word.isEmpty()
                ? word
                : (word.length() > 4 ? Character.toTitleCase(word.charAt(0)) + word
                .substring(1)
                .toLowerCase() : word.toLowerCase()))
                .collect(Collectors.joining(WORD_SEPARATOR));
    }

}
