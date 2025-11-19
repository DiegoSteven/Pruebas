/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities;

import com.google.gson.annotations.Expose;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author dfcalderio
 */

public class CatPredioEdificacionPropExtras implements Serializable {

    
    @Expose
    private BigDecimal valor;
    
    @Expose
    private String modificado;

    /**
     *
     * @return
     */
    public BigDecimal getValor() {
        return valor;
    }

    /**
     *
     * @param valor
     */
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    /**
     *
     * @return
     */
    public String getModificado() {
        return modificado;
    }

    /**
     *
     * @param modificado
     */
    public void setModificado(String modificado) {
        this.modificado = modificado;
    }

}
