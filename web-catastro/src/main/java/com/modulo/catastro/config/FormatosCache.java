package com.modulo.catastro.config;

import com.modulo.catastro.entities.FormatoReporte;
import com.modulo.catastro.models.BusquedaModel;
import com.origami.entitymanager.Entitymanager;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Schedule;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.*;

@ApplicationScoped
public class FormatosCache {
    private List<FormatoReporte> cachedFormatos;
    private Date lastUpdate;
    private volatile boolean needsRefresh = true;

    @Inject
    protected Entitymanager manager;

    @Lock(LockType.READ)
    public List<FormatoReporte> getFormatos() {
        if (needsRefresh) {
            refreshCache();
        }
        return Collections.unmodifiableList(cachedFormatos);
    }

    @Lock(LockType.WRITE)
    public void refreshCache() {
        Map<String, Object> pm = new HashMap<>();
        pm.put("estado", Boolean.TRUE);
        cachedFormatos = manager.findObjectByParameterList(FormatoReporte.class, pm);
        lastUpdate = new Date();
        needsRefresh = false;
    }

    @Lock(LockType.WRITE)
    public void setNeedsRefresh() {
        needsRefresh = true;
    }

    @Schedule(hour = "7", minute = "0", persistent = false)
    public void periodicRefreshCheck() {
        // Mismo comportamiento pero sin usar JPQL en texto

        BusquedaModel bm = BusquedaModel.builder(FormatoReporte.class.getSimpleName())
                .functions("fecAct", "fecAct")
                .order("fecAct", "DESC")
                .build();
        List<Date> res = manager.findAll(bm, Date.class);
        Date lastDBChange = res.isEmpty() ? null : res.get(0);

        if (lastDBChange == null) {
            return;
        }
        if (lastUpdate == null || lastDBChange.after(lastUpdate)) {
            setNeedsRefresh();
        }
    }
}
