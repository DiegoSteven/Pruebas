package com.origami.catastro.extras.geotx;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.HistoricoTramites;
import com.modulo.catastro.entities.models.EstadosPredio;
import com.modulo.catastro.session.UserSession;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.geotx.model.ResultadoProceso;
import com.origami.catastro.services.impl.ServiceDataBaseIb;
import com.origami.sgm.events.EliminacionPredioPost;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Contiene los metodos necesarios para la eliminacion de un predio.
 *
 * @author Angel Navarro
 */
@ApplicationScoped
@Singleton
@Lock(LockType.READ)
public class EliminacionServ extends GeoServiceMaster {
    private static final Logger LOG = Logger.getLogger(EliminacionServ.class.getName());
    @Inject
    private UserSession userSession;
    @Inject
    private ServiceDataBaseIb dataBaseIb;

    /**
     * @param codigo
     * @return
     */
    public Boolean checkPoligonoEliminado(String codigo) {
        List<PrediosTx> result = this.tempFac.getPolygons(Arrays.asList(codigo));
        if (result.isEmpty()) {
            return true;
        } else {
            throw new GeoProcesosException("No se ha eliminado el polígono.");
        }
    }

    /**
     * @param elimEvt
     */
    public void eliminarPoligono(@Observes EliminacionPredioPost elimEvt) {
//        String cod = elimEvt.getCodPredio();
//        geoServ.deshabilitarPredio(cod);
        for (Long idPredio : elimEvt.getPredios()) {
            CatPredio p = this.manager.find(CatPredio.class, idPredio);
            p.setEstado(EstadosPredio.INACTIVO);
            p.setFecMod(new Date());
            p.setUsrMod(this.userSession.getNameUser());
            manager.persist(p);
        }
        dataBaseIb.eliminarPoligono(elimEvt.getCodigos());
    }

    public ResultadoProceso eliminarPoligonoGraf(CatPredio p, HistoricoTramites ht) {
        try {
            ResultadoProceso r = dataBaseIb.eliminarPoligono(p, ht);
            return r;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
        return null;
    }

    public void restaurarPoligonoGraf(List<PrediosTx> prediosGraf) {
        try {
            ResultadoProceso r = dataBaseIb.restaurarPoligono(prediosGraf);
            System.out.println("Poligono restaurados: " + r);
//            return r;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }
}
