/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.control;

import com.origami.app.config.SisVars;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.common.lazy.LazyModel;
import com.origami.common.lazy.LazyModelWSAnt;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.entities.CatPredio;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import org.primefaces.model.SortMeta;
import org.primefaces.model.SortOrder;

import java.io.Serializable;
import java.util.List;

/**
 * @author AngelNAvarro
 */
@Named
@ViewScoped
public class ControlPredioView implements Serializable {

    /**
     *
     */
    public static final long serialVersionUID = 1l;

    @jakarta.inject.Inject
    private Entitymanager manager;
    private LazyModelWSAnt<PrediosTx> poligonoSinAlfanumerico;
    private LazyModel<CatPredio> prediosSinGrafico;

    private LazyModelWSAnt<PrediosTx> poligonsoDuplicado;
    private LazyModel<CatPredio> prediosDuplicado;

    private PrediosTx polsinAlf;
    private CatPredio predioSinPol;
    private String tipoPolSinAlf = "";

    /**
     *
     */
    @PostConstruct
    public void init() {
        try {
            poligonoSinAlfanumerico = new LazyModelWSAnt<>(SisVars.getPathGeoApi().concat("predio/proceso/control/sin-alfanumerico-page" + tipoPolSinAlf), PrediosTx[].class, null);

            poligonoSinAlfanumerico.getOrderBy().put("codigo", SortMeta.builder().field("codigo").order(SortOrder.ASCENDING).build());
            poligonsoDuplicado = new LazyModelWSAnt<>(SisVars.getPathGeoApi().concat("predio/proceso/control/duplicados-page-div"), PrediosTx[].class, null);
            poligonsoDuplicado.getOrderBy().put("codigo", SortMeta.builder().field("codigo").order(SortOrder.ASCENDING).build());

            prediosSinGrafico = new LazyModel<>(CatPredio.class);
            List<String> claveSinGraf = manager.nativeQuery1("SELECT cp.clave_cat FROM sgm_app.cat_predio cp LEFT JOIN geodata.predios_tx p ON (cp.clave_cat = p.codigo) WHERE p.gid IS NULL AND cp.propiedad_horizontal = false AND cp.estado = 'A'"
                    , null, null);
            if (Utils.isNotEmpty(claveSinGraf)) {
                prediosSinGrafico = new LazyModel<>(CatPredio.class);
                prediosSinGrafico.addFilter("estado", "A");
                prediosSinGrafico.addFilter("propiedadHorizontal", false);
                prediosSinGrafico.addFilter("claveCat", claveSinGraf);
            }
            List<String> claveDupli = manager.findAll("SELECT claveCat FROM CatPredio GROUP BY claveCat, estado HAVING COUNT(claveCat) > 1 AND estado = 'A'");
            if (Utils.isNotEmpty(claveDupli)) {
                prediosDuplicado = new LazyModel<>(CatPredio.class);
                prediosDuplicado.addFilter("claveCat", claveDupli);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void actualizarPolSinAlf() {
        try {
            poligonoSinAlfanumerico = new LazyModelWSAnt<>(SisVars.getPathGeoApi().concat("control/sin-alfanumerico-page" + tipoPolSinAlf), PrediosTx[].class, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void verPoligono(PrediosTx polsinAlf) {
        this.polsinAlf = polsinAlf;
    }

    public void verInfPredioSinPolg(CatPredio predioSinPol) {
        this.predioSinPol = predioSinPol;
    }

    public LazyModelWSAnt<PrediosTx> getPoligonoSinAlfanumerico() {
        return poligonoSinAlfanumerico;
    }

    public void setPoligonoSinAlfanumerico(LazyModelWSAnt<PrediosTx> poligonoSinAlfanumerico) {
        this.poligonoSinAlfanumerico = poligonoSinAlfanumerico;
    }

    public LazyModel<CatPredio> getPrediosSinGrafico() {
        return prediosSinGrafico;
    }

    public void setPrediosSinGrafico(LazyModel<CatPredio> prediosSinGrafico) {
        this.prediosSinGrafico = prediosSinGrafico;
    }

    public LazyModelWSAnt<PrediosTx> getPoligonsoDuplicado() {
        return poligonsoDuplicado;
    }

    public void setPoligonsoDuplicado(LazyModelWSAnt<PrediosTx> poligonsoDuplicado) {
        this.poligonsoDuplicado = poligonsoDuplicado;
    }

    public LazyModel<CatPredio> getPrediosDuplicado() {
        return prediosDuplicado;
    }

    public void setPrediosDuplicado(LazyModel<CatPredio> prediosDuplicado) {
        this.prediosDuplicado = prediosDuplicado;
    }

    public PrediosTx getPolsinAlf() {
        return polsinAlf;
    }

    public void setPolsinAlf(PrediosTx polsinAlf) {
        this.polsinAlf = polsinAlf;
    }

    public String getTipoPolSinAlf() {
        return tipoPolSinAlf;
    }

    public void setTipoPolSinAlf(String tipoPolSinAlf) {
        this.tipoPolSinAlf = tipoPolSinAlf;
    }

    public CatPredio getPredioSinPol() {
        return predioSinPol;
    }

    public void setPredioSinPol(CatPredio predioSinPol) {
        this.predioSinPol = predioSinPol;
    }
}
