/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.service.catastro;

import com.origami.sgm.entities.CatEnte;
import com.origami.sgm.entities.CatEscritura;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioS6;
import java.util.List;
import jakarta.ejb.Local;

/**
 *
 * @author AngelNavarro
 */
@Local
public interface PredioService {

    /**
     *
     * @param p
     * @param ref
     * @return
     */
    public CatPredio guardarPredio(CatPredio p, String ref);

    /**
     *
     * @param json
     * @return
     */
    public CatPredio getDatosPredio(String json);

    /**
     *
     * @param p
     * @return
     */
    public boolean editarPredio(CatPredio p);

    /**
     *
     * @param c
     * @param p
     * @param usuario
     * @return
     */
    public boolean guardarPropietario(List<CatEnte> c, CatPredio p, String usuario);

    /**
     *
     * @param pe
     * @return
     */
    public CatEscritura guardarEscritura(CatEscritura pe);

    /**
     *
     * @param p
     * @param ps
     * @return
     */
    public CatPredioS6 guardarServicio(CatPredio p, CatPredioS6 ps);

    /**
     *
     * @param p
     * @return
     */
    public CatPredio guardarPredioNuevo(CatPredio p);

}
