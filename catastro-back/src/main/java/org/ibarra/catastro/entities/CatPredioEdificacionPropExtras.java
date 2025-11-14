/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entities;

import com.google.gson.annotations.Expose;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author dfcalderio
 */
@Embeddable
public class CatPredioEdificacionPropExtras implements Serializable {

    @Column(name = "valor", precision = 19, scale = 2)
    @Expose
    private BigDecimal valor;
    @Column(name = "modificado", length = 40)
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
