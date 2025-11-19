package com.origami.catastro.extras.geotx;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.sgm.events.IntegracionParcelariaPost;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import java.util.ArrayList;
import java.util.List;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

/**
 * Contine los metodos transacionales para el proceso de integracion parcelaria.
 *
 * @author Angel Navarro
 */
@Singleton
@ApplicationScoped
@Lock(LockType.READ)
public class IntegracionParcelariaServ extends BpmServiceMaster {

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
//        if (!tempFac.checkAdjacentPolygons(tempFac.getPolygons(codigos))) {
//            throw new GeoProcesosException("Los polígonos no son adyacentes.");
//        }
    }

    /**
     * Trae los polígonos en edicion
     *
     * @param codigos
     * @return
     */
    public List<PrediosTx> detectPoligonos(List<String> codigos) {
        return this.tempFac.getPolygons(codigos);
    }

    /**
     *
     * @param evt
     */
    public void asentarIntegracion(@Observes IntegracionParcelariaPost evt) {
//        predioFac.deletePolygons(evt.getCodigos());
//        for (String cc : evt.getCodigos()) {
//            geoServ.asentarPoligonoTx(tempFac.getPolygon(cc).getGid(), cc);
//        }
        List<PrediosTx> l = new ArrayList<>();
        for (String cc : evt.getCodigos()) {
            PrediosTx c = new PrediosTx();
            c.setCodigo(cc);
            l.add(c);
        }
        ResultadoProceso r = (ResultadoProceso) Utils.httpConsumerServicePost(l, SisVars.getPathGeoApi().concat("predio/proceso/creacion/div/actualizar/codigo"), ResultadoProceso.class);
        if(r.getCodigoerror().equalsIgnoreCase("CRE001")){
            JsfUtil.addErrorMessage(r.getCodigoerror(), r.getMensajeerror());
            throw new GeoProcesosException("Ocurrio un error el realizar el proceso de actualizacion de claves en la base grafica " + r.getMensajeerror());
        }
    }

}
