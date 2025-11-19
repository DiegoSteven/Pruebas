package com.origami.sgm.events;

import java.io.Serializable;

/**
 *
 * @author AngelNavarro
 */
public class BloqueFusionData implements Serializable {

    private static final long serialVersionUID = 1L;

    private String codigoOld;
    private Short numOld;
    private Short numNew;

    /**
     *
     * @return
     */
    public String getCodigoOld() {
        return codigoOld;
    }

    /**
     *
     * @param codigoOld
     */
    public void setCodigoOld(String codigoOld) {
        this.codigoOld = codigoOld;
    }

    /**
     *
     * @return
     */
    public Short getNumOld() {
        return numOld;
    }

    /**
     *
     * @param numOld
     */
    public void setNumOld(Short numOld) {
        this.numOld = numOld;
    }

    /**
     *
     * @return
     */
    public Short getNumNew() {
        return numNew;
    }

    /**
     *
     * @param numNew
     */
    public void setNumNew(Short numNew) {
        this.numNew = numNew;
    }

}
