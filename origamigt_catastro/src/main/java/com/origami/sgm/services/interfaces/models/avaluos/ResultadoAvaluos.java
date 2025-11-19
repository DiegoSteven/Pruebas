/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces.models.avaluos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;
import java.util.List;

/**
 * Almacena el resultado de todo el proceso de generacion de avaluo, en el que
 * contiene un alista de {@link DatosAvaluos} y {@link DatosNovedad}
 *
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class ResultadoAvaluos implements Serializable {

    private static final Long serialVersionUID = 1L;
    private List<DatosAvaluos> avaluos;
    private List<DatosNovedad> novedades;

    /**
     *
     */
    public ResultadoAvaluos() {
    }

    /**
     *
     * @param avaluos
     * @param novedades
     */
    public ResultadoAvaluos(List<DatosAvaluos> avaluos, List<DatosNovedad> novedades) {
        this.avaluos = avaluos;
        this.novedades = novedades;
    }

    /**
     *
     * @return
     */
    public List<DatosAvaluos> getAvaluos() {
        return avaluos;
    }

    /**
     *
     * @param avaluos
     */
    public void setAvaluos(List<DatosAvaluos> avaluos) {
        this.avaluos = avaluos;
    }

    /**
     *
     * @return
     */
    public List<DatosNovedad> getNovedades() {
        return novedades;
    }

    /**
     *
     * @param novedades
     */
    public void setNovedades(List<DatosNovedad> novedades) {
        this.novedades = novedades;
    }

}
