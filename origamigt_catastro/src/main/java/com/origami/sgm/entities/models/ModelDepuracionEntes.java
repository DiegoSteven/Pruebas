package com.origami.sgm.entities.models;

import com.origami.sgm.entities.CatEnte;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Almacena temporalmente un {@link CatEnte} con cada una de las lista de
 * entites que estan asociadas.
 *
 * @author Angel Navarro
 */
public class ModelDepuracionEntes implements Serializable {

    private CatEnte enteElemento = new CatEnte();
    private List<ListCollectionsReff> elementosAsociados = new ArrayList<>();

    /**
     *
     * @return
     */
    public CatEnte getEnteElemento() {
        return enteElemento;
    }

    /**
     *
     * @param enteElemento
     */
    public void setEnteElemento(CatEnte enteElemento) {
        this.enteElemento = enteElemento;
    }

    /**
     *
     * @return
     */
    public List<ListCollectionsReff> getElementosAsociados() {
        return elementosAsociados;
    }

    /**
     *
     * @param elementosAsociados
     */
    public void setElementosAsociados(List<ListCollectionsReff> elementosAsociados) {
        this.elementosAsociados = elementosAsociados;
    }

    /**
     *
     */
    public ModelDepuracionEntes() {
    }

    /**
     *
     * @param elemento
     * @param elementosAsociados
     */
    public ModelDepuracionEntes(CatEnte elemento, List<ListCollectionsReff> elementosAsociados) {
        this.enteElemento = elemento;
        this.elementosAsociados = elementosAsociados;
    }

}
