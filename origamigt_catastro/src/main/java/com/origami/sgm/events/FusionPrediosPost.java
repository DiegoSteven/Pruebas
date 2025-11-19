package com.origami.sgm.events;

import java.math.BigInteger;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author Fernando
 */
public class FusionPrediosPost {

    private List<String> codPrediosFusion = new LinkedList<>();
    private String codPredioFinal;
    private List<BloqueFusionData> bloques;
    private String tipo;
    private BigInteger numPredio;

    /**
     *
     */
    public FusionPrediosPost() {
    }

    /**
     *
     * @return
     */
    public List<String> getCodPrediosFusion() {
        return codPrediosFusion;
    }

    /**
     *
     * @param codPrediosFusion
     */
    public void setCodPrediosFusion(List<String> codPrediosFusion) {
        this.codPrediosFusion = codPrediosFusion;
    }

    /**
     *
     * @return
     */
    public String getCodPredioFinal() {
        return codPredioFinal;
    }

    /**
     *
     * @param codPredioFinal
     */
    public void setCodPredioFinal(String codPredioFinal) {
        this.codPredioFinal = codPredioFinal;
    }

    /**
     *
     * @return
     */
    public List<BloqueFusionData> getBloques() {
        return bloques;
    }

    /**
     *
     * @param bloques
     */
    public void setBloques(List<BloqueFusionData> bloques) {
        this.bloques = bloques;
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

}
