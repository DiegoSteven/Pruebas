/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.geotx.model;

import com.origami.sgm.geo.CtEjesValor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author AngelNavarro
 */
public class PredioAllService implements Serializable {

    private PrediosTx predio;
    private List<BloquePredio> bloques;
    private List<CtInfoLinderos> linderos;
    private List<GeoVias> vias;
    private List<CtCalidadSueloRuralPredio> clSueloRural;
    private CtSectoresValor ctSectoresValor;
    private CtEjesValor ejeC;
    private BigDecimal frente;
    private BigDecimal area;
    private String tipo;
    private List<CtObrasInternasModel> obrasInternasModels;

    public PredioAllService() {
        frente = BigDecimal.ZERO;
    }

    public PrediosTx getPredio() {
        return predio;
    }

    public void setPredio(PrediosTx predio) {
        this.predio = predio;
    }

    public List<BloquePredio> getBloques() {
        return bloques;
    }

    public void setBloques(List<BloquePredio> bloques) {
        this.bloques = bloques;
    }

    public List<CtInfoLinderos> getLinderos() {
        return linderos;
    }

    public void setLinderos(List<CtInfoLinderos> linderos) {
        this.linderos = linderos;
    }

    public List<GeoVias> getVias() {
        return vias;
    }

    public void setVias(List<GeoVias> vias) {
        this.vias = vias;
    }

    public BigDecimal getFrente() {
        if (frente == null) {
            frente = BigDecimal.ZERO;
        }

        return frente;
    }

    public void setFrente(BigDecimal frente) {
        this.frente = frente;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public String getTipo() {
        if (predio != null) {
            tipo = predio.getTipo();
        }
        return tipo;
    }

    public Long getGid() {
        if (predio != null) {
            return predio.getGid();
        }
        return null;
    }

    public String getCodigo() {
        if (predio != null) {
            return predio.getCodigo();
        }
        return null;
    }

    public List<CtCalidadSueloRuralPredio> getClSueloRural() {
        return clSueloRural;
    }

    public void setClSueloRural(List<CtCalidadSueloRuralPredio> clSueloRural) {
        this.clSueloRural = clSueloRural;
    }

    public CtSectoresValor getCtSectoresValor() {
        return ctSectoresValor;
    }

    public void setCtSectoresValor(CtSectoresValor ctSectoresValor) {
        this.ctSectoresValor = ctSectoresValor;
    }

    public CtEjesValor getEjeC() {
        return ejeC;
    }

    public void setEjeC(CtEjesValor ejeC) {
        this.ejeC = ejeC;
    }

    public BloquePredio getBloque(int numEdf) {
        if (bloques != null) {
            for (BloquePredio b : bloques) {
                if (b.getNumBloq() == numEdf) {
                    return b;
                }
            }
        }
        return null;
    }

    public List<CtObrasInternasModel> getObrasInternasModels() {
        return obrasInternasModels;
    }

    public void setObrasInternasModels(List<CtObrasInternasModel> obrasInternasModels) {
        this.obrasInternasModels = obrasInternasModels;
    }

    @Override
    public String toString() {
        return "PredioAllService{" + "predio=" + predio + ", bloques=" + bloques + ", linderos=" + linderos + ", vias=" + vias + ", clSueloRural=" + clSueloRural + ", ctSectoresValor=" + ctSectoresValor + ", ejeC=" + ejeC + ", frente=" + frente + ", area=" + area + ", tipo=" + tipo + '}';
    }

    public Short getNumeracion() {
        if (this.predio != null) {
            return this.predio.getNumeracion();
        }

        return null;
    }

    public Integer getManzana() {
        if (this.predio != null) {
            return this.predio.getManzana();
        }

        return null;
    }

    public List<BloquePredio> bloqueNuevos() {
        if (bloques == null) {
            return null;
        }
        try {
            List<BloquePredio> result = this.bloques.stream().filter(b -> b.getEdificacion() == null).collect(Collectors.toList());
            return result;
        } catch (Exception e) {
        }
        return null;
    }
}
