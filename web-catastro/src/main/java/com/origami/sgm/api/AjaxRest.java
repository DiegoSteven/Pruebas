/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.api;

import com.modulo.catastro.entities.models.Imagenes;
import com.modulo.catastro.utils.SisVars;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.springframework.web.context.annotation.ApplicationScope;

import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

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
                /*try (final PDDocument document = PDDocument.load(file)) {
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

                } catch (IOException e) {
                    files.add(new Imagenes("Pagina # 1", getUrlApi(request) + "api/ajax/sin_resultados.png"));
                    System.err.println("Exception while trying to create pdf document - " + e);
                }*/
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

    private String getUrlApi(HttpServletRequest request) {
        return request.getScheme() + "://" + request.getHeader("Host") + SisVars.urlbase;
    }


}
