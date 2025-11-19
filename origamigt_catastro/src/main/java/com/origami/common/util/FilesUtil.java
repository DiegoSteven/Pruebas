/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.util;

import com.origami.app.config.SisVars;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import javax.imageio.ImageIO;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.file.UploadedFile;
//import org.primefaces.commons.file.UploadedFile;

/**
 *
 * @author Angel Navarro
 */
public class FilesUtil implements Serializable {

    private static final Logger LOG = Logger.getLogger(FilesUtil.class.getName());

    /**
     * Copia el archivo en el servidor y de vualve el archivo guardado
     *
     * @param event FileUploadEvent de primefaces
     * @return File del archivo guardado en el servidor.
     * @throws java.io.IOException
     */
    public static File copyFileServer(FileUploadEvent event) throws IOException {
        try {
            Date d = new Date();
            Path path = Paths.get(SisVars.rutaRepotiorioArchivo);
            Files.createDirectories(path);
            File file = new File(SisVars.rutaRepotiorioArchivo + d.getTime() + "-" + event.getFile().getFileName());
            InputStream is;
            is = event.getFile().getInputStream();
            try (OutputStream out = new FileOutputStream(file)) {
                byte buf[] = new byte[1024];
                int len;
                while ((len = is.read(buf)) > 0) {
                    out.write(buf, 0, len);
                }
            }
            is.close();
            return file;
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Copiar Archivo al servidor", e);
        }
        return null;
    }

    /**
     * Return Copia el archivo en el servidor y de vualve el archivo guardado
     *
     * @param event FileUploadEvent de primefaces
     * @return InputStream
     * @throws java.io.IOException
     */
    public static InputStream copyFileServer1(FileUploadEvent event) throws IOException {
        try {
            Date d = new Date();
            Path path = Paths.get(SisVars.rutaRepotiorioArchivo);
            Files.createDirectories(path);
            File file = new File(SisVars.rutaRepotiorioArchivo + d.getTime() + "-" + event.getFile().getFileName());
            InputStream is;
            is = event.getFile().getInputStream();
            try (OutputStream out = new FileOutputStream(file)) {
                byte buf[] = new byte[4096];
                int len;
                while ((len = is.read(buf)) > 0) {
                    out.write(buf, 0, len);
                }
            }
            is.close();
            return new FileInputStream(file);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Copiar Archivo al servidor", e);
        }
        return null;
    }

    /**
     * Return Copia el archivo en el servidor y de vualve el archivo guardado
     *
     * @param event FileUploadEvent de primefaces
     * @param ruta RUTA_FIRMA_ELECTRONICA => C:\servers_files\fd
     * @return InputStream
     * @throws java.io.IOException
     */
    public static File copyFileServer(UploadedFile event, String ruta) throws IOException {
        try {
            String archivo = new String(event.getFileName().getBytes(Charset.defaultCharset()), "UTF-8");
            String nombreArchivo = new Date().getTime() + "_" + StringUtils.stripAccents(archivo).replace(" ", "_").replace("-", "_");
            Path path = Paths.get(ruta);
            Files.createDirectories(path);
            File file = new File(ruta + nombreArchivo);

            InputStream is;
            is = event.getInputStream();
            try (OutputStream out = new FileOutputStream(file)) {
                byte buf[] = new byte[1024];
                int len;
                while ((len = is.read(buf)) > 0) {
                    out.write(buf, 0, len);
                }
            }
            is.close();
            return file;
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Copiar Archivo al servidor", e);
        }
        return null;
    }

    /**
     * Copia los archivos en la ruta prederminata de archivos y los pone en
     * directorio que se recive como parametro.
     *
     * @param event FileUploadEvent de primefaces
     * @param directorio Directorio donde se guardaran las fotos.
     * @return
     * @throws IOException
     */
    public static File copyFileServer(FileUploadEvent event, String directorio) throws IOException {
        try {
            Date d = new Date();
            Path path = Paths.get(SisVars.rutaRepotiorioArchivo + "/" + directorio + "/");
            Files.createDirectories(path);
            File file = new File(SisVars.rutaRepotiorioArchivo + "/" + directorio + "/" + d.getTime() + "-" + event.getFile().getFileName());
            System.out.println("file" + file.length());
            InputStream is = event.getFile().getInputStream();
            try (OutputStream out = new FileOutputStream(file)) {
                byte buf[] = new byte[1024];
                int len;
                while ((len = is.read(buf)) > 0) {
                    out.write(buf, 0, len);
                }
            }
            is.close();
            return file;
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Copiar Archivo al servidor", e);
        }
        return null;
    }

    /**
     *
     * @param files
     * @param directorio
     * @return
     * @throws IOException
     */
    public static File copyFileServer(List<UploadedFile> files, String directorio) throws IOException {
        try {
            Path path = Paths.get(SisVars.rutaRepotiorioArchivo + "/" + directorio);
            Files.createDirectories(path);
            for (UploadedFile uFile : files) {
                File file = new File(SisVars.rutaRepotiorioArchivo + "/" + directorio + "/" + uFile.getFileName());
//                System.out.println(file.getName() + " >> " + file.length()); // tamanio de foto.
                try (InputStream is = uFile.getInputStream(); OutputStream out = new FileOutputStream(file)) {
                    byte buf[] = new byte[2048];
                    int len;
                    while ((len = is.read(buf)) > 0) {
                        out.write(buf, 0, len);
                    }
                }
                return path.toFile();
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Copiar Archivo al servidor", e);
        }
        return null;
    }

    /**
     *
     * @param files
     * @param directorio
     * @return
     * @throws IOException
     */
    public static File copyFileServer1(List<UploadedFile> files, String directorio) throws IOException {
        try {
            Path path = Paths.get(SisVars.rutaRepotiorioArchivo + "/" + directorio);
            Files.createDirectories(path);
            for (UploadedFile uFile : files) {
                File file = new File(SisVars.rutaRepotiorioArchivo + "/" + directorio + "/" + uFile.getFileName());
//                System.out.println(file.getName() + " >> " + file.length()); // tamanio de foto.
                try (InputStream is = uFile.getInputStream(); OutputStream out = new FileOutputStream(file)) {
                    byte buf[] = IOUtils.toByteArray(is);
                    if (buf.length > 0) {
                        out.write(buf);
                    }
                }
                return path.toFile();
            }
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Copiar Archivo al servidor", e);
        }
        return null;
    }

    /**
     *
     * @param base64
     * @param fileName
     * @return
     * @throws IOException
     */
    public static InputStream copyFileServerBybase64(String base64, String fileName) throws IOException {
        try {
            Date d = new Date();
            BufferedImage img = null;
            File file = new File(replaceSeparatorFile(SisVars.rutaRepotiorioArchivo) + d.getTime() + "-" + fileName);
            byte imgBytes[] = Base64.decodeBase64(base64);
            try (ByteArrayInputStream bis = new ByteArrayInputStream(imgBytes)) {
                img = ImageIO.read(bis);
            }
            ImageIO.write(img, "jpg", file);

            return new FileInputStream(file);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Copiar Archivo al servidor", e);
        }
        return null;
    }

    /**
     *
     * @param path
     * @return
     */
    public static String replaceSeparatorFile(String path) {
        OS os = getOS();
        String replaceAll = path.replaceAll("/", Matcher.quoteReplacement(File.separator));
        if (os == OS.WINDOWS) {
            return "C:" + replaceAll;
        }
        return replaceAll;
    }

    /**
     *
     */
    public enum OS {

        /**
         *
         */
        WINDOWS,
        /**
         *
         */
        LINUX,
        /**
         *
         */
        MAC,
        /**
         *
         */
        SOLARIS
    };// Operating systems.// Operating systems.

    /**
     *
     * @return
     */
    public static OS getOS() {
        OS os = null;
        String operSys = System.getProperty("os.name").toLowerCase();
        if (operSys.contains("win")) {
            os = OS.WINDOWS;
        } else if (operSys.contains("nix") || operSys.contains("nux")
                || operSys.contains("aix")) {
            os = OS.LINUX;
        } else if (operSys.contains("mac")) {
            os = OS.MAC;
        } else if (operSys.contains("sunos")) {
            os = OS.SOLARIS;
        }
        return os;
    }

}
