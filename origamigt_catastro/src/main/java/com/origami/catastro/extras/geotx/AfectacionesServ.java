package com.origami.catastro.extras.geotx;

import com.origami.common.util.Utils;
import com.origami.sgm.entities.models.Tipo;
import com.origami.sgm.events.AfectacionPost;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;

/**
 * Contiene los metodos de integracion con la basegráfica para el proceso de
 * Afectacion
 *
 * @author Angel Navarro
 */
@Singleton
@Lock(LockType.READ)
@ApplicationScoped
public class AfectacionesServ extends BpmServiceMaster {

    /**
     *
     * @param codigo
     * @return
     */
    public PrediosTx getPoligonoAfectado(String codigo) {
        PrediosTx pd = tempFac.getPolygon(codigo);
        if (pd == null) {
            throw new GeoProcesosException("No se encontró polígono para afectación.");
        }
        return pd;
    }

    /**
     * Retorna el poligono afectado y la lista de los nuevos poligonos con el
     * campo numeracion
     *
     * @param codigo Clave catastral del poligono afectado
     * @return
     */
    public List<PrediosTx> getPoligonosAfectacion(String codigo) {
        List<PrediosTx> pd = tempFac.getPolygons(Arrays.asList(codigo));
        if (Utils.isEmpty(pd)) {
            throw new GeoProcesosException("No se encontró polígono para afectación.");
        }
        return pd;
    }

    /**
     * Obtiene el evento cuando es lanzado por la tarea y envia a eliminar el
     * predio afectado y acentar los predios resultantes de la afectacion
     *
     * @param evt
     */
    public void asentar(@Observes AfectacionPost evt) {
        List<PrediosTx> pds = this.getPoligonosAfectacion(evt.getCodigo());
        predioFac.deleteByCodigo(evt.getCodigo());
        for (PrediosTx pd : pds) {
            if (pd.getNumeracion().equals(Short.valueOf("0"))) {
                // acentamos el predio afectado
                geoServ.asentarPoligonoTx(pd.getGid(), evt.getCodigo());
            }
        }

        evt.getCodigos().remove(evt.getCodigo());
        short numeracion = 1;
        for (Map.Entry<String, Tipo> en : evt.getCodigos().entrySet()) {
            PrediosTx up = null;
            for (PrediosTx pd : pds) {
                if (pd.getNumeracion().equals(numeracion)) {
                    up = pd;
                }
            }
            if (up != null) {
                if (en.getValue().getId() == null) {
                    geoServ.asentarPoligonoTx(up.getGid(), en.getKey(), en.getValue().getIdb(), evt.getTipo());
                } else {
                    geoServ.asentarPoligonoTx(up.getGid(), en.getKey(), en.getValue().getIdb(), evt.getTipo());
                }
            }

            numeracion++;
        }

    }

}
