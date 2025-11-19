/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.entities;

import com.origami.sgm.entities.CatPredioS6;

import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author Dairon Freddy
 */

public class CtlgItemExtras implements Serializable {

    
    private Collection<CatPredioS6> catPredioS6UsosCollection;

    /**
     *
     */
    public CtlgItemExtras() {
    }

    /**
     *
     * @return
     */
    public Collection<CatPredioS6> getCatPredioS6UsosCollection() {
        return catPredioS6UsosCollection;
    }

    /**
     *
     * @param catPredioS6UsosCollection
     */
    public void setCatPredioS6UsosCollection(Collection<CatPredioS6> catPredioS6UsosCollection) {
        this.catPredioS6UsosCollection = catPredioS6UsosCollection;
    }

}
