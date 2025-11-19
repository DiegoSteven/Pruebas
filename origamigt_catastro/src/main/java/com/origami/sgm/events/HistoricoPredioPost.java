package com.origami.sgm.events;

import com.origami.sgm.entities.CatPredio;

/**
 *
 * @author Fernando
 */
public class HistoricoPredioPost {

    private String codPredio;

    private Long numPredio;

    private CatPredio predio;

    /**
     *
     */
    public HistoricoPredioPost() {
    }

    /**
     *
     * @param predio
     */
    public HistoricoPredioPost(CatPredio predio) {
        this.predio = predio;
    }

    /**
     *
     * @param numPredio
     */
    public HistoricoPredioPost(Long numPredio) {
        this.numPredio = numPredio;
    }

    /**
     *
     * @param codPredio
     */
    public HistoricoPredioPost(String codPredio) {
        this.codPredio = codPredio;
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
    public Long getNumPredio() {
        return numPredio;
    }

    /**
     *
     * @param numPredio
     */
    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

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
