/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.entity;

import com.origami.catastro.extras.geotx.model.PredioAllService;
import com.origami.common.util.Utils;
import com.origami.sgm.database.SchemasConfig;
import jakarta.persistence.SequenceGenerator;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;

/**
 * Permite almacenar las claves que estan en proceso de fracionamiento.
 *
 * @author Fernando
 */



public class GeoProcesoDivision implements Serializable {

    private static final long serialVersionUID = 1L;

    
    
    
    private Long id;

    
    private String codigo;

    
    private BigInteger processId;

    
    
    private List<GeoPrediosDivididos> predios;

    
    private Boolean activo;
    
    
    private PredioAllService poly;

    /**
     *
     */
    public GeoProcesoDivision() {
    }

    public GeoProcesoDivision(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public Long getId() {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     *
     * @param codigo
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     *
     * @return
     */
    public List<GeoPrediosDivididos> getPredios() {
        return predios;
    }

    /**
     *
     * @param predios
     */
    public void setPredios(List<GeoPrediosDivididos> predios) {
        this.predios = predios;
    }

    /**
     *
     * @return
     */
    public BigInteger getProcessId() {
        return processId;
    }

    /**
     *
     * @param processId
     */
    public void setProcessId(BigInteger processId) {
        this.processId = processId;
    }

    /**
     *
     * @return
     */
    public Boolean getActivo() {
        return activo;
    }

    /**
     *
     * @param activo
     */
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    /**
     *
     * @param clavecat
     * @return
     */
    public GeoPrediosDivididos findClaveCatPredio(String clavecat) {
        if (Utils.isNotEmpty(predios)) {
            for (GeoPrediosDivididos predio : predios) {
                if (clavecat != null) {
                    if (predio.getCodigoNuevo() != null) {
                        if (predio.getCodigoNuevo().equalsIgnoreCase(clavecat)) {
                            return predio;
                        }
                    }
                } else {
                    System.out.println("Clave es nula");
                }
            }
        }
        return null;
    }

    public PredioAllService getPoly() {
        return poly;
    }

    public void setPoly(PredioAllService poly) {
        this.poly = poly;
    }
    
    

}
