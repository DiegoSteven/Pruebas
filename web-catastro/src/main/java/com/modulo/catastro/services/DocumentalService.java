package com.modulo.catastro.services;

import com.modulo.catastro.models.documental.*;
import com.modulo.catastro.services.interfaces.RestService;
import com.modulo.catastro.session.UserSession;
import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.Messages;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import jakarta.ejb.Stateless;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import org.primefaces.model.file.UploadedFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;

@Stateless
@Dependent
public class DocumentalService {

    @Inject
    private RestService service;
    @Inject
    private UserSession us;


    public Indexacion getIndice(String codigo) {
        return (Indexacion) service.methodGET(SisVars.wsDocs + "indexacion/consultar/" + codigo, Indexacion.class);
    }

    public ArchivoDocs guardarArchivo(UploadedFile archivo, ArchivoIndexDto archivoIndex) {
        return (ArchivoDocs) service.methodUploadFile(us.getUsuarioDocs(), archivoIndex, archivo.getContentType(), archivo.getFileName(),
                archivo.getContent(), SisVars.wsDocs + "archivo/cargarDocumento", ArchivoDocs.class);
    }

    public List<ArchivoDocs> consultarArchivosByReferencia(Long referencia, Class clazz) {
        try {
            ArchivoDocs archivoDocs = new ArchivoDocs();
            archivoDocs.setReferenciaId(referencia);
            archivoDocs.setReferencia(clazz.getName());
            List<ArchivoDocs> docs = (List<ArchivoDocs>) service.methodListPOST(archivoDocs, SisVars.wsDocs + "archivo/consultarXreferencia", ArchivoDocs[].class);
            if (Utils.isEmpty(docs)) {
                docs = new ArrayList<>();
            }
            return docs;
        } catch (Exception e) {
            System.out.println("Error al consultar datos de archivo: " + e.getMessage());
        }
        return null;
    }

    public ArchivoDocs guardarArchivos(UploadedFile archivo, String indexx, Class clazz, Long idReferencia, String nombreDoc) {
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
            System.out.println("archivo>>" + archivo.getFileName() + " archivo.path>>>" + archivo.getContentType());
            ArchivoDocs archi = guardarArchivo(archivo, archivoIndex);
            if (archi != null) {
                return archi;
            } else {
                JsfUtil.messageError(null, Messages.intenteNuevamente, "");
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(Level.SEVERE + " guardarArchivos()>>" + e.getMessage());
            return null;
        }
    }

    public List<HistoricoOrigamigtDto> historialOrigami(HistoricoOrigamigtDto data) {
        return (List<HistoricoOrigamigtDto>) service.methodListPOST(data, SisVars.wsDocs + "consultarHistorico", HistoricoOrigamigtDto[].class);
    }

    public ArchivoDocs consultarArchivo(ArchivoDocs archivo) {
        return (ArchivoDocs) service.methodPOST(archivo, SisVars.wsDocs + "archivo/consultar", ArchivoDocs.class);
    }

    public ArchivoDocs eliminarArchivo(ArchivoDocs archivoDocs) {
        return null;

    }

    public ArchivoDocs grabarGestorDocumental(Long referencia, String clazz, String motivo, String indexNotificacionDeuda, String archivoFirmado, Map<String, String> campos) {
        return null;
    }
}
