package com.origami.sgm.events;

import com.origami.sgm.entities.CatPredio;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Fernando
 */
public class EliminacionPredioPost {

    private String codPredio;

    private Long numPredio;

    private CatPredio predio;
    private List<String> codigos;
    private List<Long> predios;

    /**
     *
     */
    public EliminacionPredioPost() {
    }

    /**
     *
     * @param predio
     */
    public EliminacionPredioPost(CatPredio predio) {
        this.predio = predio;
    }

    /**
     *
     * @param numPredio
     */
    public EliminacionPredioPost(Long numPredio) {
        this.numPredio = numPredio;
    }

    /**
     *
     * @param codPredio
     */
    public EliminacionPredioPost(String codPredio) {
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

    public List<String> getCodigos() {
        return codigos;
    }

    public void setCodigos(List<String> codigos) {
        this.codigos = codigos;
    }

    public List<Long> getPredios() {
        return predios;
    }

    public void setPredios(List<Long> predios) {
        this.predios = predios;
    }

    public void addPredio(Long idPredio){
        if(predios == null){
            predios = new ArrayList<>();
        }
        predios.add(idPredio);
    }
    public void addCodigoPredio(String codigo){
        if(codigos == null){
            codigos = new ArrayList<>();
        }
        codigos.add(codigo);
    }
}
