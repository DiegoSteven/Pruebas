package com.modulo.catastro.utils;

import org.apache.commons.lang3.StringUtils;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.file.UploadedFile;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FilesUtil {

    public static void createDirectory(String newDirectory) {
        try {
            if (newDirectory != null) {
                Path path = Paths.get(newDirectory.endsWith("/") ? newDirectory : newDirectory.concat("/"));
                Path parent = path.getParent();
                if (parent != null) {
                    if (parent.toFile().exists()) {
                        if (!path.toFile().exists()) {
                            Files.createDirectory(path);
                            System.out.println("create directory:" + path);
                        } else {
                            System.out.println("Exists directory " + newDirectory);
                        }
                    } else {
                        Files.createDirectories(path);
                    }
                } else {
                    Files.createDirectories(path);
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(FilesUtil.class.getName()).log(Level.INFO, "No se pudo crear el directorio: {0}", ex.getMessage());
        }
    }

    public static File copyFileServer(UploadedFile event, String ruta) throws IOException {
        try {
            if (ruta == null) {
                ruta = SisVars.rutaRepositorioArchivo;
            }
            String archivo = new String(event.getFileName().getBytes(Charset.defaultCharset()), "UTF-8");
            String nombreArchivo = new Date().getTime() + "_" + StringUtils.stripAccents(archivo).replace(" ", "_").replace("-", "_");
            String rutaNombreArchivo = ruta + nombreArchivo;
            File file = new File(rutaNombreArchivo);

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
            return new File(rutaNombreArchivo);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Throwable ex) {
            ex.printStackTrace();
        }
        return null;
    }


    public static InputStream copyFileServer1(FileUploadEvent event) throws IOException {
        try {
            String nombreArchivo = obtenerRutaArchivo(event);
            File file = new File(nombreArchivo);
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
            e.printStackTrace();
        }
        return null;
    }

    public static String obtenerRutaArchivo(FileUploadEvent event) {
        String directorioOrdenado = Utils.ordenarDirectioFecha(SisVars.rutaRepotiorioArchivo);
        String nombreArchivo = Utils.dateFormatPattern("yyyyMMddHHmmss", new Date()) + "_" + event.getFile().getFileName();
        return new File(directorioOrdenado + nombreArchivo).getAbsolutePath();
    }
}
