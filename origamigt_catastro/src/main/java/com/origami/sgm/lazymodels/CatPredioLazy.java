/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.lazymodels;

import com.origami.common.lazy.LazyModel;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioPropietario;

import java.math.BigInteger;
import java.util.List;

/**
 *
 * @author Angel Navarro
 */
public class CatPredioLazy extends LazyModel<CatPredio> {

    private String estado;
    private Boolean tieneAvaluoPropiedad = false;
    private BigInteger numPredio;
    private List<CatPredioPropietario> propietarios;
    private Boolean esPropiedadHorizontal = false;
    private String tipoPredio = null;
    private Boolean soloActivos = false;

    /**
     *
     */
    public CatPredioLazy() {
        super(CatPredio.class, "claveCat", "ASC");
    }
//

    /**
     *
     * @param estado
     */
    public CatPredioLazy(String estado) {
        super(CatPredio.class);
        this.estado = estado;
    }

    /**
     *
     * @param tieneAvaluoPropiedad
     */
    public CatPredioLazy(Boolean tieneAvaluoPropiedad) {
        super(CatPredio.class);
        this.tieneAvaluoPropiedad = tieneAvaluoPropiedad;
    }

    /**
     *
     * @param numPredio
     * @param estado
     */
    public CatPredioLazy(BigInteger numPredio, String estado) {
        super(CatPredio.class);
        this.estado = estado;
        this.numPredio = numPredio;
    }

   /* @Override
    public List<Predicate> criteriaFilterSetup(CriteriaQuery crit, Map<String, FilterMeta> filters) throws Exception {
        List<Predicate> findPropertyFilter = this.findPropertyFilter(root, filterss);
        if (findPropertyFilter == null) {
            findPropertyFilter = new ArrayList<>();
        }
        if (tieneAvaluoPropiedad == true) {
            addFilter("avaluoMunicipal:notEqual", null);
        }
        if (numPredio != null) {
            addFilter("numPredio", numPredio);
        }
        if (this.tipoPredio != null) {
            addFilter("tipoPredio", "%" + this.tipoPredio + "%");
        }
        if (this.estado != null) {
            addFilter("estado", estado);
        }
        if (esPropiedadHorizontal == true) {
            addFilter("propiedadHorizontal", true);
        }
        findPropertyFilter.addAll(findPropertyFilter1(root, filters));
        return findPropertyFilter;
    }
*/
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
    public List<CatPredioPropietario> getPropietarios() {
        return propietarios;
    }

    /**
     *
     * @param propietarios
     */
    public void setPropietarios(List<CatPredioPropietario> propietarios) {
        this.propietarios = propietarios;
    }

    /**
     *
     * @return
     */
    public Boolean getEsPropiedadHorizontal() {
        return esPropiedadHorizontal;
    }

    /**
     *
     * @param esPropiedadHorizontal
     */
    public void setEsPropiedadHorizontal(Boolean esPropiedadHorizontal) {
        this.esPropiedadHorizontal = esPropiedadHorizontal;
    }

    /**
     *
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     *
     * @return
     */
    public String getTipoPredio() {
        return tipoPredio;
    }

    /**
     *
     * @param tipoPredio
     */
    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
    }

    /**
     *
     * @return
     */
    public Boolean getSoloActivos() {
        return soloActivos;
    }

    /**
     *
     * @param soloActivos
     */
    public void setSoloActivos(Boolean soloActivos) {
        this.soloActivos = soloActivos;
    }
}
