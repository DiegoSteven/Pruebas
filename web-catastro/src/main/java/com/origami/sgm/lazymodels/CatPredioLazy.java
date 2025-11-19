/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.lazymodels;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.CatPredioPropietario;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.lazy.LazyModel;
import com.modulo.catastro.models.BusquedaModel;

import java.math.BigInteger;
import java.util.Collection;
import java.util.List;

/**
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
        busqueda.setGson(true);
        obtenerPropietario();
    }

    /**
     * @param estado
     */
    public CatPredioLazy(String estado) {
        super(CatPredio.class);
        this.estado = estado;
    }

    /**
     * @param tieneAvaluoPropiedad
     */
    public CatPredioLazy(Boolean tieneAvaluoPropiedad) {
        super(CatPredio.class);
        this.tieneAvaluoPropiedad = tieneAvaluoPropiedad;
    }

    /**
     * @param numPredio
     * @param estado
     */
    public CatPredioLazy(BigInteger numPredio, String estado) {
        super(CatPredio.class);
        this.estado = estado;
        this.numPredio = numPredio;
    }


    private void obtenerPropietario() {
        setLoadFunction((CatPredio predio) -> {
            BusquedaModel busqueda = BusquedaModel.builder(CatPredioPropietario.class.getSimpleName())
                    .where("predio.id", predio.getId())
                    .where("estado", EstadosPredio.ACTIVO)
                    .ignoreFiled("predio")
                    .gson(true)
                    .build();
            predio.setCatPredioPropietarioCollection((Collection<CatPredioPropietario>) post(CatPredioPropietario[].class, null, busqueda));
            return predio;
        });
    }

    /**
     * @return
     */
    public String getEstado() {
        return estado;
    }

    /**
     * @param estado
     */
    public void setEstado(String estado) {
        this.estado = estado;
        if (estado != null) {
            busqueda.addFilter("estado", BusquedaModel.WhereCondition.eq(estado));
        }else {
            if(busqueda.getFilters() != null){
                busqueda.getFilters().remove("estado");
            }
        }
    }

    /**
     * @return
     */
    public String getTipoPredio() {
        return tipoPredio;
    }

    /**
     * @param tipoPredio
     */
    public void setTipoPredio(String tipoPredio) {
        this.tipoPredio = tipoPredio;
        if (tipoPredio != null) {
            busqueda.addFilter("tipoPredio", BusquedaModel.WhereCondition.eq(tipoPredio));
        } else {
            if(busqueda.getFilters() != null){
                busqueda.getFilters().remove("tipoPredio");
            }
        }
    }


    public void setEsPropiedadHorizontal(Boolean esPropiedadHorizontal) {
        this.esPropiedadHorizontal = esPropiedadHorizontal;
        if (esPropiedadHorizontal != null) {
            busqueda.addFilter("esPropiedadHorizontal", BusquedaModel.WhereCondition.eq(esPropiedadHorizontal));
        }else {
            if(busqueda.getFilters() != null){
                busqueda.getFilters().remove("esPropiedadHorizontal");
            }
        }
    }
}
