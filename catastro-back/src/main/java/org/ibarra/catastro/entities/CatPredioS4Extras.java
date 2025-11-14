/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entities;

import com.google.gson.annotations.Expose;
import com.origami.annotations.ReportField;
import com.origami.enums.FieldType;
import jakarta.persistence.*;
import org.ibarra.catastro.entity.CtlgItem;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author Angel Navarro
 */
@Embeddable
public class CatPredioS4Extras implements Serializable {

    @Column(name = "area_acceso_priv", precision = 10, scale = 3)
    @Expose
    @ReportField(description = "Área acceso privado")
    private BigDecimal areaAccesoPriv;

    @JoinColumn(name = "rodadura", referencedColumnName = "id")
    @ManyToOne(fetch = FetchType.LAZY)
    @Expose
    @ReportField(description = "Material de Rodadura", type = FieldType.COLLECTION_ONE_TO_ONE)
    private CtlgItem rodadura;
    @Column(name = "recursos_propios")
    @Expose
    private Boolean recursosPropios;

    /**
     * @return
     */
    public BigDecimal getAreaAccesoPriv() {
        return areaAccesoPriv;
    }

    /**
     * @param areaAccesoPriv
     */
    public void setAreaAccesoPriv(BigDecimal areaAccesoPriv) {
        this.areaAccesoPriv = areaAccesoPriv;
    }

    /**
     * @return
     */
    public CtlgItem getRodadura() {
        return rodadura;
    }

    /**
     * @param rodadura
     */
    public void setRodadura(CtlgItem rodadura) {
        this.rodadura = rodadura;
    }

    /**
     * @return
     */
    public Boolean getRecursosPropios() {
        return recursosPropios;
    }

    /**
     * @param recursosPropios
     */
    public void setRecursosPropios(Boolean recursosPropios) {
        this.recursosPropios = recursosPropios;
    }

}
