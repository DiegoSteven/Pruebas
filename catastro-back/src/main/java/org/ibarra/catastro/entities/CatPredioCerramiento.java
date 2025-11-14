/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entities;

import jakarta.persistence.Embeddable;
import org.ibarra.catastro.entity.CatPredio;

import java.io.Serializable;

/**
 * @author Angel Navarro
 */
@Embeddable
public class CatPredioCerramiento implements Serializable {

    private CatPredio predio;

    /**
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }
}
