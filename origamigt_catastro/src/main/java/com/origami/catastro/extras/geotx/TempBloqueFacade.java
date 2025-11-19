package com.origami.catastro.extras.geotx;

import com.origami.common.util.Utils;
import com.origami.app.config.SisVars;
import com.origami.session.UserSession;
import com.origami.catastro.extras.geotx.model.BloquePredio;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

/**
 * Contiene los metodos transacionales para el procesamiento de bloques. table:
 * temp_bloque cols: ( gid, codigo, num, geom )
 *
 * @author Fernando
 */
@Singleton
@Lock(LockType.READ)
@ApplicationScoped
public class TempBloqueFacade extends GeoMasterBloqueFacade {

    private static final Logger LOG = Logger.getLogger(TempBloqueFacade.class.getName());

    /**
     *
     */
    @Inject
    protected UserSession user;

    /**
     * Obtiene todos los bloques dibujados
     *
     * @param codigo
     * @return
     */
    public List<BloquePredio> bloquesPredio(String codigo) {
        try {
            return Utils.httpConsumerServiceGetList(SisVars.getPathGeoApi() + "predio/proceso/bloques/" + codigo + "/false/", BloquePredio[].class);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getMessage());
        }
        return null;
    }

}
