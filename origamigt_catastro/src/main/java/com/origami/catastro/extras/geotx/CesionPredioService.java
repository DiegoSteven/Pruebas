package com.origami.catastro.extras.geotx;

import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.sgm.events.CesionPredioPost;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;

import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import java.util.ArrayList;
import java.util.List;

/**
 * Contiene los metodos de integracion con la basegráfica para el proceso de
 * cesion.
 *
 * @author Fernando
 */
@ApplicationScoped
@Singleton
@Lock(LockType.READ)
public class CesionPredioService extends GeoServiceMaster {

    /**
     *
     */
    @Inject
    protected GeoProcesosService procServ;

    /**
     *
     * @param cod
     * @return
     */
    public PrediosTx getDataNuevoPolygon(String cod) {
        return getTempFac().getPolygon(cod);
    }

    /**
     *
     * @param cesEvt
     */
    public void ejecutarCesion(@Observes CesionPredioPost cesEvt) {
        List<PrediosTx> l = new ArrayList<>();
        PrediosTx c = new PrediosTx();
        c.setCodigo(cesEvt.getCodigoPredial());
        l.add(c);
        ResultadoProceso r = (ResultadoProceso) Utils.httpConsumerServicePost(l, SisVars.getPathGeoApi().concat("predio/proceso/tramite/verficar/colindantes"), ResultadoProceso.class);
        if(r.getCodigoerror().equalsIgnoreCase("CRE001")){
            throw new GeoProcesosException("Ocurrio un error el realizar ek proceso de actualizacion de claves en la base grafica " + r.getMensajeerror());
        }
//        PrediosTx pd = getDataNuevoPolygon(cesEvt.getCodigoPredial());
//        procServ.deshabilitarPredio(cesEvt.getCodigoPredial());
//        procServ.asentarPoligonoTx(pd.getGid(), cesEvt.getCodigoPredial());

    }

}
