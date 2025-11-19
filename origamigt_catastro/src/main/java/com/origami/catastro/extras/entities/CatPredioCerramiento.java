/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities;

import com.origami.sgm.entities.CatPredio;

import java.io.Serializable;

/**
 *
 * @author Angel Navarro
 */

public class CatPredioCerramiento implements Serializable {

    private CatPredio predio;

    /**
     *
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     *
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }
}
