/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.censocat;

import java.io.Serializable;

/**
 * Modelos de datos que recepta es estado de un archivo.
 *
 * @author Fernando
 */
public class FotoUploadRespMod implements Serializable {

    private Boolean ok;
    private Long fotoId;

    /**
     *
     */
    public FotoUploadRespMod() {
    }

    /**
     *
     * @param ok
     * @param fotoId
     */
    public FotoUploadRespMod(Boolean ok, Long fotoId) {
        this.ok = ok;
        this.fotoId = fotoId;
    }

    /**
     *
     * @return
     */
    public Boolean getOk() {
        return ok;
    }

    /**
     *
     * @param ok
     */
    public void setOk(Boolean ok) {
        this.ok = ok;
    }

    /**
     *
     * @return
     */
    public Long getFotoId() {
        return fotoId;
    }

    /**
     *
     * @param fotoId
     */
    public void setFotoId(Long fotoId) {
        this.fotoId = fotoId;
    }

}
