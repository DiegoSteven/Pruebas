package com.origami.catastro.extras.procesos.ventanilla.services;

import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.procesos.ventanilla.models.*;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import org.apache.commons.io.FileUtils;
import org.primefaces.model.file.UploadedFile;

import java.io.File;
import java.io.Serializable;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

@Stateless
@Dependent
public class DocumentalService implements Serializable {
    private static final long serialVersionUID = 1L;

    @Inject
    private RestService service;
    @Inject
    private UserSession us;

    /**
     * Busca el archivo en el documental dependiendo de los parametros que se pase al modelo
     *
     * @param archivo
     * @return
     */
    public ArchivoDocs consultarArchivo(ArchivoDocs archivo) {
        return (ArchivoDocs) service.methodPOST(archivo, SisVars.wsDocs + "archivo/consultar", ArchivoDocs.class);
    }

    /**
     * Obtiene el archivo que se encuentra en documental en byte[]
     *
     * @param archivo
     * @return
     */
    public byte[] obtenerArchivo(ArchivoDocs archivo) {
        return (byte[]) service.methodGET(SisVars.wsDocs + "archivo/consultarDocumento/" + archivo.getId(), byte[].class);
    }

    public Indexacion getIndice(String codigo) {
        return (Indexacion) service.methodGET(SisVars.wsDocs + "indexacion/consultar/" + codigo, Indexacion.class);
    }

    public ArchivoDocs guardarArchivo(File archivo, ArchivoIndexDto archivoIndex) {
        String contentType;
        byte[] bytes = null;
        try {
            contentType = Files.probeContentType(archivo.toPath());
            bytes = FileUtils.readFileToByteArray(archivo);
        } catch (Exception e) {
            contentType = "";
            e.printStackTrace();
        }
        if (bytes != null) {
            return (ArchivoDocs) service.methodUploadFile(us.getUsuarioDocs(), archivoIndex, contentType, archivo.getName(), bytes, SisVars.wsDocs + "archivo/cargarDocumento", ArchivoDocs.class);
        } else {
            return null;
        }
    }

    public ArchivoDocs guardarArchivo(byte[] bytes, ArchivoIndexDto archivoIndex, String nombreArchivo, String contentType) {
        if (bytes != null) {
            return (ArchivoDocs) service.methodUploadFile(us.getUsuarioDocs(), archivoIndex, contentType, nombreArchivo, bytes, SisVars.wsDocs + "archivo/cargarDocumento", ArchivoDocs.class);
        } else {
            return null;
        }
    }

    public ArchivoDocs guardarArchivo(UploadedFile archivo, ArchivoIndexDto archivoIndex) {
        return (ArchivoDocs) service.methodUploadFile(us.getUsuarioDocs(), archivoIndex, archivo.getContentType(), archivo.getFileName(), archivo.getContent(), SisVars.wsDocs + "archivo/cargarDocumento", ArchivoDocs.class);
    }


    public ArchivoDocs guardarDocumentoProyecto(String informacionDocumento, String proyecto, String rutaArchivo,
                                                Long referencia, String referenciaDetalle, String index) {
        try {
            Indexacion indice = getIndice(index);
            ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
            archivoIndex.setDetalleDocumento("Comunicacion: " + proyecto + " - " + informacionDocumento);
            archivoIndex.setEstado(Boolean.TRUE);

            List<ArchivoIndexCampoDto> detalles = new ArrayList<>();
            if (indice != null) {
                archivoIndex.setTipoIndexacion(indice.getDescripcion());
                for (IndexacionCampo ic : indice.getCampos()) {
                    if (ic.getDescripcion().contains("Codigo del proyecto")) {
                        ic.setDetalle(proyecto);
                        detalles.add(new ArchivoIndexCampoDto(ic.getTipoDato(), ic.getDescripcion(),
                                ic.getCategorias(), ic.getDetalle(), ic.getObligatorio()));
                    }
                }
            } else {
                archivoIndex.setTipoIndexacion(index);
            }

            archivoIndex.setDetalles(detalles);
            ArchivoDocs archivo = guardarArchivo(new File(rutaArchivo), archivoIndex);
            if (archivo != null) {
                if (Utils.isEmpty(archivo.getImagenes())) {
                    JsfUtil.messageError(null, "Error de comunicación intente nuevamente.", "");
                    return null;
                }
                return archivo;
            } else {
                JsfUtil.messageError(null, "Error de comunicación intente nuevamente.", "");
                return null;
            }
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }

    public String guardarGestorDocumental(Long referenciaId, Class clazz, String detalle,
                                          String indexTipo, String archivo, Map<String, String> campos) {

        Indexacion indice = this.getIndice(indexTipo);

        ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
        archivoIndex.setReferenciaId(referenciaId);
        archivoIndex.setReferencia(clazz.getName());
        archivoIndex.setDetalleDocumento(detalle);
        archivoIndex.setEstado(Boolean.TRUE);
        archivoIndex.setTipoIndexacion(indice != null ? indice.getDescripcion() : indexTipo);
        archivoIndex.setFormatoUpload(ReporteFormato.PDF.getDescripcion());
        List<ArchivoIndexCampoDto> detalles = new ArrayList<>();
        if (indice != null) {
            for (IndexacionCampo ic : indice.getCampos()) {
                if (campos.containsKey(ic.getDescripcion())) {
                    ic.setDetalle(campos.get(ic.getDescripcion()));
                }
                detalles.add(new ArchivoIndexCampoDto(ic.getTipoDato(), ic.getDescripcion(),
                        ic.getCategorias(), ic.getDetalle(), ic.getObligatorio()));
            }
        }
        archivoIndex.setDetalles(detalles);
        ArchivoDocs archivoDocs = guardarArchivo(new File(archivo), archivoIndex);
        if (archivoDocs != null) {
            return archivoDocs.getId();
        }
        return "";

    }

    public ArchivoDocs guardarArchivo(String contentType, String nameFile, byte[] content, ArchivoIndexDto archivoIndex) {
        try {
            return (ArchivoDocs) service.methodUploadFile(us.getUsuarioDocs(), archivoIndex, contentType, nameFile, content, SisVars.wsDocs + "archivo/cargarDocumento", ArchivoDocs.class);
        } catch (Exception e) {
            System.out.println("Error de comunicación con el servidor de documentos.");
        }
        return null;
    }

    public ArchivoDocs guardarArchivo(byte[] archivo, String indexx, Class clazz, Long idReferencia, String nombreDoc) {
        try {
            Indexacion indice = this.getIndice(indexx);
            ArchivoIndexDto archivoIndex = new ArchivoIndexDto();
            archivoIndex.setReferenciaId(idReferencia);
            archivoIndex.setReferencia(clazz.getName());
            archivoIndex.setDetalleDocumento(nombreDoc);
            archivoIndex.setEstado(Boolean.TRUE);
            List<ArchivoIndexCampoDto> detalles = new ArrayList<>();
            if (indice != null) {
                archivoIndex.setTipoIndexacion(indice.getDescripcion());
                for (IndexacionCampo ic : indice.getCampos()) {
                    detalles.add(new ArchivoIndexCampoDto(ic.getTipoDato(), ic.getDescripcion(), ic.getCategorias(), ic.getDetalle(), ic.getObligatorio()));
                }
            } else {
                archivoIndex.setTipoIndexacion(indexx);
            }
            archivoIndex.setDetalles(detalles);
            ArchivoDocs archi = guardarArchivo(ReporteFormato.PDF.getAplicacion(), nombreDoc, archivo, archivoIndex);
            if (archi != null) {
                return archi;
            } else {
                System.out.println("Error al guardar archivo");
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(Level.SEVERE + " guardarArchivos()>>" + e.getMessage());
            return null;
        }
    }
}
