package com.origami.common.util;

import java.io.Serializable;

/**
 * @author AngelNavarro
 * @Date 28/10/2013
 * @version 1.0
 */
public class TipoEntidadUtils implements Serializable {

    private boolean natural = false;
    private boolean juridica = false;
    private boolean nacExt = false;
    private int tPersona;
    private String tDocumento;

    /**
     *
     */
    public static final Long serialVersionUID = 1L;

    /**
     *
     */
    public TipoEntidadUtils() {
    }

    /**
     *
     * @return
     */
    public boolean getNatural() {
        return natural;
    }

    /**
     *
     * @param natural
     */
    public void setNatural(boolean natural) {
        this.natural = natural;
        this.settPersona(1);
    }

    /**
     *
     * @return
     */
    public boolean getJuridica() {
        return juridica;
    }

    /**
     *
     * @param juridica
     */
    public void setJuridica(boolean juridica) {
        this.juridica = juridica;
        this.settPersona(2);
    }

    /**
     *
     * @return
     */
    public boolean getNacExt() {
        return nacExt;
    }

    /**
     *
     * @param nacExt
     */
    public void setNacExt(boolean nacExt) {
        this.nacExt = nacExt;
    }

    /**
     *
     * @return
     */
    public int gettPersona() {
        return tPersona;
    }

    /**
     *
     * @param tPersona
     */
    public void settPersona(int tPersona) {
        this.tPersona = tPersona;
    }

    /**
     *
     * @return
     */
    public String gettDocumento() {
        return tDocumento;
    }

    /**
     *
     * @param tDocumento
     */
    public void settDocumento(String tDocumento) {
        this.tDocumento = tDocumento;
    }

}
