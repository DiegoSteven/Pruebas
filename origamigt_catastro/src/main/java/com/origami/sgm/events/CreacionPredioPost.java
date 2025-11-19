/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.events;

import com.origami.catastro.extras.geotx.model.PrediosTx;
import java.math.BigInteger;

/**
 *
 * @author Fernando
 */
public class CreacionPredioPost {

    private String codPredio;
    private String numTramite;
    private String tipo;
    private BigInteger numPredio;
    private PrediosTx predio;

    /**
     *
     */
    public CreacionPredioPost() {
    }

    /**
     *
     * @return
     */
    public String getCodPredio() {
        return codPredio;
    }

    /**
     *
     * @param codPredio
     */
    public void setCodPredio(String codPredio) {
        this.codPredio = codPredio;
    }

    /**
     *
     * @return
     */
    public String getNumTramite() {
        return numTramite;
    }

    /**
     *
     * @param numTramite
     */
    public void setNumTramite(String numTramite) {
        this.numTramite = numTramite;
    }

    /**
     *
     * @return
     */
    public String getTipo() {
        return tipo;
    }

    /**
     *
     * @param tipo
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     *
     * @return
     */
    public BigInteger getNumPredio() {
        return numPredio;
    }

    /**
     *
     * @param numPredio
     */
    public void setNumPredio(BigInteger numPredio) {
        this.numPredio = numPredio;
    }

    public PrediosTx getPredio() {
        return predio;
    }

    public void setPredio(PrediosTx predio) {
        this.predio = predio;
    }

}
