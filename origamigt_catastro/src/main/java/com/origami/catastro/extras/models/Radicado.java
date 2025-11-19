/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.models;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Angel Navarro
 */
public class Radicado implements Serializable {

    private String radiNumeText;
    private String radiAsunto;
    private Date radiFechOfic;
    private Date radiFechAsig;

    /**
     *
     * @return
     */
    public String getRadiNumeText() {
        return radiNumeText;
    }

    /**
     *
     * @param radiNumeText
     */
    public void setRadiNumeText(String radiNumeText) {
        this.radiNumeText = radiNumeText;
    }

    /**
     *
     * @return
     */
    public String getRadiAsunto() {
        return radiAsunto;
    }

    /**
     *
     * @param radiAsunto
     */
    public void setRadiAsunto(String radiAsunto) {
        this.radiAsunto = radiAsunto;
    }

    /**
     *
     * @return
     */
    public Date getRadiFechOfic() {
        return radiFechOfic;
    }

    /**
     *
     * @param radiFechOfic
     */
    public void setRadiFechOfic(Date radiFechOfic) {
        this.radiFechOfic = radiFechOfic;
    }

    /**
     *
     * @return
     */
    public Date getRadiFechAsig() {
        return radiFechAsig;
    }

    /**
     *
     * @param radiFechAsig
     */
    public void setRadiFechAsig(Date radiFechAsig) {
        this.radiFechAsig = radiFechAsig;
    }

    @Override
    public String toString() {
        return "NumTramite " + radiNumeText; //To change body of generated methods, choose Tools | Templates.
    }

}
