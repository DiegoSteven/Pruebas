/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces.models;

import com.origami.sgm.entities.CatPredio;
import java.io.Serializable;
import java.util.List;

/**
 *
 * Modelo de datos para obtener el resultado del procesamiento de un lote de
 * predios
 *
 * @author AngelNavarro
 */
public class ResultData implements Serializable {

    private Short resultado;
    private List<CatPredio> predios;
    private Boolean estado;
    private String mensaje;
    private static final Long serialVersionUID = 1L;

    /**
     *
     */
    public ResultData() {
    }

    /**
     *
     * @return
     */
    public Short getResultado() {
        return resultado;
    }

    /**
     *
     * @param resultado
     */
    public void setResultado(Short resultado) {
        this.resultado = resultado;
    }

    /**
     *
     * @return
     */
    public List<CatPredio> getPredios() {
        return predios;
    }

    /**
     *
     * @param predios
     */
    public void setPredios(List<CatPredio> predios) {
        this.predios = predios;
    }

    /**
     *
     * @return
     */
    public Boolean getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     *
     * @param mensaje
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

}
