package com.modulo.catastro.services.interfaces;

import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.models.documental.Documento;
import jakarta.ejb.Local;
import org.primefaces.model.file.UploadedFile;

import java.io.OutputStream;
import java.util.List;
//import org.primefaces.commons.file.UploadedFile;

/**
 * @author AngelNavarro
 */
@Local
public interface FileUploadDoc {

    /**
     * @param tramite
     * @param file
     */
    public void upload(HistoricoTramites tramite, UploadedFile file);

    /**
     * @param tramite
     * @param files
     */
    public void upload(HistoricoTramites tramite, List<UploadedFile> files);

    /**
     * @param outStream
     * @param oid
     * @return
     */
    public int viewDocumento(OutputStream outStream, Long oid);


    /**
     * @param entitiRelationFile
     * @param files
     */
    public void upload(Object entitiRelationFile, List<UploadedFile> files);

    /**
     * @param entiti
     * @return
     */
    public List<Documento> fileEntiti(Object entiti);

    /**
     * @param d
     * @return
     */
    public boolean eliminar(Documento d);

}
