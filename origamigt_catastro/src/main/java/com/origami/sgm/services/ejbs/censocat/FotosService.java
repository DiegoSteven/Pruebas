/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.censocat;

import com.origami.sgm.entities.FotoPredio;
import com.origami.entitymanager.Entitymanager;
import java.math.BigInteger;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

/**
 * Realiza el guardado de los archivos en la base documetal.
 *
 * @author Fernando, AngelNavarro
 */
@Stateless
public class FotosService {

    @jakarta.inject.Inject
    private Entitymanager manager;
    @Inject
    private UploadFotoBean uploadFotoBean;

//    public Long persistFoto(Long fileId,
//            String nombre,
//            String contentType,
//            Long predioId) {
//        OrdenDet p1 = (OrdenDet) em.find(OrdenDet.class, predioId);
//        FotoPredio fp1 = new FotoPredio(fileId, nombre, contentType, p1);
//        fp1.setSisEnabled(Boolean.TRUE);
//        em.persist(fp1);
//        em.flush();
//        return fp1.getId();
//    }
    /**
     *
     * @param fileId
     * @param nombre
     * @param contentType
     * @param predioId
     * @return
     */
    public Long persistFoto(Long fileId, String nombre, String contentType, Long predioId) {

        FotoPredio fp1 = new FotoPredio(fileId, nombre, contentType, null, predioId);
        fp1.setSisEnabled(Boolean.TRUE);
        fp1 = (FotoPredio) manager.persist(fp1);
        return fp1.getId();
    }

    /**
     *
     * @param fileId
     * @param nombre
     * @param contentType
     * @param predioId
     * @param idPredio
     * @return
     */
    public Long persistFoto(Long fileId, String nombre, String contentType, Long predioId, Long idPredio, String descripcion) {
        FotoPredio fp1 = new FotoPredio(fileId, nombre, contentType, null, predioId, idPredio);
        fp1.setDescripcion(descripcion);
        fp1.setSisEnabled(Boolean.TRUE);
        fp1 = (FotoPredio) manager.persist(fp1);
        return fp1.getId();
    }

    public Long persistFotoInquilinato(Long fileId, String nombre, String contentType, Long predioId, Long idPredio, BigInteger idInquilino) {
        FotoPredio fp1 = new FotoPredio(fileId, nombre, contentType, null, null, null, idInquilino);
        fp1.setSisEnabled(Boolean.TRUE);
        fp1 = (FotoPredio) manager.persist(fp1);
        return fp1.getId();
    }

    /**
     *
     * @param fileId
     * @param nombre
     * @param contentType
     * @param predioId
     * @param idPredio
     * @param bloque
     * @return
     */
    public FotoPredio persistFoto(Long fileId, String nombre, String contentType, Long predioId, Long idPredio, Long bloque) {
        FotoPredio fp1 = new FotoPredio(fileId, nombre, contentType, null, predioId, idPredio, bloque);
        fp1.setSisEnabled(Boolean.TRUE);
        fp1 = (FotoPredio) manager.persist(fp1);
        return fp1;
    }

    /**
     *
     * @param id
     * @return
     */
    public FotoPredio loadFoto(Long id) {
        return manager.find(FotoPredio.class, id);
    }

//    protected Boolean genFactory(HttpServletRequest r) {
//        DiskFileItemFactory factory = new DiskFileItemFactory();
//        ServletContext servletContext = r.getServletContext();
//        File repository = (File) servletContext.getAttribute(ServletContext.TEMPDIR);
//        factory.setRepository(repository);
//        uploadFotoBean.setFactory(factory);
//        return true;
//    }
}
