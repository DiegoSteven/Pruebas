/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.censocat;

import com.origami.sgm.entities.GeDocumentos;
import com.origami.entitymanager.Entitymanager;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

/**
 * Guarda los archivo en la base de documentos.
 *
 * @author Xndy Sanchez
 */
@Stateless
public class DocumentoService {

    @jakarta.inject.Inject
    private Entitymanager manager;
    @Inject
    protected OmegaUploader fserv;

    /**
     * @param fecha
     * @param contentType
     * @param idEntity
     * @param nombre
     * @param identificacion
     * @param documentoId
     * @return
     */
    public GeDocumentos persistDocumento(Date fecha, String contentType, Long idEntity, String nombre, String identificacion, Long documentoId) {
        GeDocumentos doc = new GeDocumentos();//(fileId, nombre, contentType, null, predioId, idPredio);
        doc.setFechaCreacion(fecha);
        doc.setFechaHasta(fecha);
        doc.setReforma(Boolean.TRUE);
        doc.setEstado(Boolean.TRUE);
        doc.setVisible(Boolean.TRUE);
        doc.setDescripcion(contentType);
        doc.setRaiz(BigInteger.valueOf(idEntity));
        doc.setNombre(nombre);
        doc.setIdentificacion(identificacion);
        doc.setTipoLegal(BigInteger.valueOf(documentoId));
        doc = (GeDocumentos) manager.persist(doc);
        return doc;
    }

    /**
     * @param fecha
     * @param contentType
     * @param idEntity
     * @param nombre
     * @param identificacion
     * @param documentoId
     * @param identDocum
     * @return
     */
    public GeDocumentos persistDocumento(Date fecha, String contentType, Long idEntity, String nombre, String identificacion, Long documentoId, String identDocum) {
        GeDocumentos doc = new GeDocumentos();//(fileId, nombre, contentType, null, predioId, idPredio);
        doc.setFechaCreacion(fecha);
        doc.setFechaHasta(fecha);
        doc.setReforma(Boolean.TRUE);
        doc.setEstado(Boolean.TRUE);
        doc.setVisible(Boolean.TRUE);
        doc.setDescripcion(contentType);
        doc.setRaiz(BigInteger.valueOf(idEntity));
        doc.setNombre(nombre);
        doc.setIdentificacion(identificacion);
        doc.setTipoLegal(BigInteger.valueOf(documentoId));
        doc.setIdentDocum(identDocum);
        doc = (GeDocumentos) manager.persist(doc);
        return doc;
    }

    public GeDocumentos persistDocumento(Date fecha, String contentType, Long idEntity, String nombre, String identificacion, Long documentoId, String identDocum, Long inquilino) {
        GeDocumentos doc = new GeDocumentos();//(fileId, nombre, contentType, null, predioId, idPredio);
        doc.setFechaCreacion(fecha);
        doc.setFechaHasta(fecha);
        doc.setReforma(Boolean.TRUE);
        doc.setEstado(Boolean.TRUE);
        doc.setVisible(Boolean.TRUE);
        doc.setDescripcion(contentType);
        doc.setRaiz(BigInteger.valueOf(idEntity));
        doc.setNombre(nombre);
        doc.setIdentificacion(identificacion);
        doc.setTipoLegal(BigInteger.valueOf(documentoId));
        doc.setIdentDocum(identDocum);
        doc.setInquilino(BigInteger.valueOf(inquilino));
        doc = (GeDocumentos) manager.persist(doc);
        return doc;
    }

    /**
     * @param id
     * @return
     */
    public GeDocumentos loadDocumento(Long id) {
        return manager.find(GeDocumentos.class, id);
    }

    public boolean eliminar(List<GeDocumentos> fileIds) {
        try {
            if (fileIds != null) {
                for (GeDocumentos doc : fileIds) {
                    try {
                        fserv.deleteFile(doc.getTipoLegal().longValue());
                    } catch (Exception e) {
                        System.out.println("Error al eliminar el Documento: " + e.getMessage());
                    }
                    manager.delete(doc);
                }
            }
        } catch (Exception e) {
            System.out.println("Error al eliminar el Documento: " + e.getMessage());
        }
        return true;
    }

//    protected Boolean genFactory(HttpServletRequest r) {
//        DiskFileItemFactory factory = new DiskFileItemFactory();
//        ServletContext servletContext = r.getServletContext();
//        File repository = (File) servletContext.getAttribute(ServletContext.TEMPDIR);
//        factory.setRepository(repository);
//        uploadDocumentoBean.setFactory(factory);
//        return true;
//    }


}
