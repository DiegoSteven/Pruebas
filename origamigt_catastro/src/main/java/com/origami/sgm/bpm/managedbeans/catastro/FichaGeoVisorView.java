/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import java.io.Serializable;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author Fernando
 */
@Named("fichaGeoVisorView")
@ViewScoped
public class FichaGeoVisorView extends FichaGeoVisor implements Serializable {

    @Inject
    private FichaPredial fichaPredial;

    /**
     *
     * @return
     */
    public String getCodigoPredio() {
        return fichaPredial.getPredio().getClaveCat();
    }

}
