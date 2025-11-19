/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces.models.avaluos;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 * Registra las novedades de un predio en el procesos de generacion de avaluos.
 *
 * @author AngelNavarro
 */

@XmlAccessorType(XmlAccessType.FIELD)
public class DatosNovedad implements Serializable {

    private static final Long serialVersionUID = 1L;
    private Long id;
    private BigInteger numPredio;
    private String novedad;
    private String usrCre;
    private Date fecCre;

    /**
     *
     */
    public DatosNovedad() {
    }

    /**
     *
     * @param id
     * @param numPredio
     * @param novedad
     * @param usrCre
     * @param fecCre
     */
    public DatosNovedad(Long id, BigInteger numPredio, String novedad, String usrCre, Date fecCre) {
        this.id = id;
        this.numPredio = numPredio;
        this.novedad = novedad;
        this.usrCre = usrCre;
        this.fecCre = fecCre;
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

    /**
     *
     * @return
     */
    public String getNovedad() {
        return novedad;
    }

    /**
     *
     * @param novedad
     */
    public void setNovedad(String novedad) {
        this.novedad = novedad;
    }

    /**
     *
     * @return
     */
    public String getUsrCre() {
        return usrCre;
    }

    /**
     *
     * @param usrCre
     */
    public void setUsrCre(String usrCre) {
        this.usrCre = usrCre;
    }

    /**
     *
     * @return
     */
    public Date getFecCre() {
        return fecCre;
    }

    /**
     *
     * @param fecCre
     */
    public void setFecCre(Date fecCre) {
        this.fecCre = fecCre;
    }

}
