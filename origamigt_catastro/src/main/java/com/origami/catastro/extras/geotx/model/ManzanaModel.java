/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import com.google.gson.annotations.Expose;
import com.origami.common.util.Utils;
import com.origami.sgm.annotations.GreaterThan;

import java.io.Serializable;

/**
 *
 * @author Dairon Freddy
 */
public class ManzanaModel implements Serializable {

    @GreaterThan
    
    @Expose
    private short codProvincia;

    @GreaterThan
    
    @Expose
    private short codCanton;

    
    @GreaterThan
    @Expose
    private short codParroquia;

    
    @GreaterThan
    @Expose
    private short codZona;

    
    @GreaterThan
    @Expose
    private short codSector;

    
    @GreaterThan
    @Expose
    private short codManzana;

    @GreaterThan
    @Expose
    private short codSolarNuevo;

    /**
     *
     */
    public ManzanaModel() {
    }

    /**
     *
     * @param codProvincia
     * @param codCanton
     * @param codParroquia
     * @param codZona
     * @param codSector
     * @param codManzana
     * @param codSolarNuevo
     */
    public ManzanaModel(short codProvincia, short codCanton, short codParroquia, short codZona, short codSector, short codManzana, short codSolarNuevo) {
        this.codProvincia = codProvincia;
        this.codCanton = codCanton;
        this.codParroquia = codParroquia;
        this.codZona = codZona;
        this.codSector = codSector;
        this.codManzana = codManzana;
        this.codSolarNuevo = codSolarNuevo;
    }

    /**
     *
     * @return
     */
    public short getCodProvincia() {
        return codProvincia;
    }

    /**
     *
     * @param codProvincia
     */
    public void setCodProvincia(short codProvincia) {
        this.codProvincia = codProvincia;
    }

    /**
     *
     * @return
     */
    public short getCodCanton() {
        return codCanton;
    }

    /**
     *
     * @param codCanton
     */
    public void setCodCanton(short codCanton) {
        this.codCanton = codCanton;
    }

    /**
     *
     * @return
     */
    public short getCodParroquia() {
        return codParroquia;
    }

    /**
     *
     * @param codParroquia
     */
    public void setCodParroquia(short codParroquia) {
        this.codParroquia = codParroquia;
    }

    /**
     *
     * @return
     */
    public short getCodZona() {
        return codZona;
    }

    /**
     *
     * @param codZona
     */
    public void setCodZona(short codZona) {
        this.codZona = codZona;
    }

    /**
     *
     * @return
     */
    public short getCodSector() {
        return codSector;
    }

    /**
     *
     * @param codSector
     */
    public void setCodSector(short codSector) {
        this.codSector = codSector;
    }

    /**
     *
     * @return
     */
    public short getCodManzana() {
        return codManzana;
    }

    /**
     *
     * @param codManzana
     */
    public void setCodManzana(short codManzana) {
        this.codManzana = codManzana;
    }

    /**
     *
     * @return
     */
    public short getCodSolarNuevo() {
        return codSolarNuevo;
    }

    /**
     *
     * @param codSolarNuevo
     */
    public void setCodSolarNuevo(short codSolarNuevo) {
        this.codSolarNuevo = codSolarNuevo;
    }

    /**
     *
     * @return
     */
    public String getClaveCatastralMz() {
        return Utils.claveCatastralMz(this.codProvincia + "", this.codCanton + "", this.codParroquia + "", this.codZona + "", this.codSector + "", this.codManzana + "");
    }
}
