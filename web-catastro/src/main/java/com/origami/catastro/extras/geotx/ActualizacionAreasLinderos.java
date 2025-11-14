package com.origami.catastro.extras.geotx;

import com.modulo.catastro.utils.JsfUtil;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.sgm.events.ActAreasLindPost;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

import java.util.ArrayList;
import java.util.List;

/**
 * Provee los metodos de consulta para la integracion con la basegráfica para el
 * proceso de Actualizacion de areas y linderos.
 *
 * @author Angel Navarro
 */
@Singleton
@Lock(LockType.READ)
@ApplicationScoped
public class ActualizacionAreasLinderos extends BpmServiceMaster {

    /**
     * @param codigos
     * @return
     */
    public List<PrediosTx> getPoligonosActualizados(List<String> codigos) {
        try {
            this.valid.checkPredioPolygonConflictos(codigos);
            return tempFac.getPolygons(codigos);
        } catch (Exception e) {
            JsfUtil.addErrorMessage("Error al validar intersección en polígono", e.getMessage());
        }
        return null;
    }

    /**
     * @param evt
     */
    public void asentar(@Observes ActAreasLindPost evt) {
        List<PrediosTx> l = new ArrayList<>();
        for (String cc : evt.getCodigos()) {
            PrediosTx c = new PrediosTx();
            c.setCodigo(cc);
            l.add(c);
        }
        Utils.httpConsumerServicePost(l, SisVars.getPathGeoApi().concat("predio/proceso/creacion/div/actualizar/codigo"), ResultadoProceso.class);
    }

}
