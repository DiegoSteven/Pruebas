/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces;

import com.origami.common.service.interfaces.BpmBaseEngine;
import com.origami.entitymanager.Entitymanager;
import java.util.concurrent.Future;
import jakarta.servlet.http.HttpServletRequest;

/**
 * Interfaz con los metodos para la activacion de la cuenta desde la ventanilla
 * publica.
 *
 * @author Anyelo
 */
//@Local
public interface VentanillaPublica {

    /**
     *
     * @param id
     * @param codigo
     * @return
     */
    public Boolean activarCuenta(Long id, String codigo);

    /**
     *
     * @param request
     * @param carpetaTramite
     * @param carpetaRepo
     * @param id
     * @param idProcess
     * @return
     */
    public Future<Integer> uploadFile(HttpServletRequest request, String carpetaTramite, String carpetaRepo, Long id, String idProcess);

    /**
     *
     * @return
     */
    public BpmBaseEngine getEngine();

    /**
     *
     * @return
     */
    public Entitymanager getManager();

}
