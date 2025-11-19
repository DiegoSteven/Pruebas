package com.origami.catastro.extras.geotx;

import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.events.FusionPrediosPost;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.entitymanager.Entitymanager;
import java.util.List;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

/**
 * Contiene los metodos para la validacion de los poligonos que se van fusiones
 * y la ves los metodos para procesos los predios fusionados.
 *
 * @author Fernando
 *
 */
@ApplicationScoped
@Singleton
@Lock(LockType.READ)
public class FusionServ extends BpmServiceMaster {

    @Inject
    private CatastroServices catastroServices;
    /**
     *
     * @param codigos
     */
    public void checkValidPolygons(List<String> codigos) {
        List<PrediosTx> pls = tempFac.getPolygons(codigos);
        ResultadoProceso res = tempFac.checkAdjacentPolygons(pls);
        if (res.getCodigoerror().equalsIgnoreCase("CRE001")) {
            throw new GeoProcesosException("Los polígonos no son adyacentes " + res.getMensajeerror());
        }
    }

    /**
     *
     * @param codigos
     * @return
     */
    public PrediosTx detectCodigoFusionado(List<String> codigos) {
        List<PrediosTx> result = this.tempFac.getPolygons(codigos);
        // si hay mas de un resultado, exception
        if (Utils.isNotEmpty(result)) {
            if (result.size() > 1) {
                throw new GeoProcesosException("Los códigos no están fusionados en un polígono.");
            }
        }
        if (result.isEmpty()) {
            throw new GeoProcesosException("No se encontró polígono alguno.");
        }
        return result.get(0);
    }

    /**
     *
     * @param fpevent
     */
    public void fusionar(@Observes FusionPrediosPost fpevent) {
        CatPredio p = catastroServices.getPredioByClaveCat(fpevent.getCodPredioFinal());
        CatPredio pr = catastroServices.getPredioId(p.getPredioRaiz().longValue());
        PrediosTx pd = new PrediosTx();
        pd.setCodigo(fpevent.getCodPredioFinal());
        pd.setNroPredio(fpevent.getNumPredio());
        pd.setClaveAnte(pr.getClaveCat());
        pd.setTipo("FUSION");
        ResultadoProceso post = (ResultadoProceso) Utils.httpConsumerServicePost(pd, SisVars.getPathGeoApi().concat("predio/proceso/creacion/actualizar/codigo"), ResultadoProceso.class);
        if(post.getCodigoerror().equalsIgnoreCase("CRE001")){
            throw new RuntimeException(post.getCodigoerror().concat(": \n").concat(post.getMensajeerror()));
        } else {
            this.dataBaseIb.eliminarPoligono(fpevent.getCodPrediosFusion());
        }
    }

}
