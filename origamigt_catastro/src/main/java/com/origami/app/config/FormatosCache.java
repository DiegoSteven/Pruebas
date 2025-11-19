package com.origami.app.config;

import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.entities.FormatoReporte;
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
//        Date lastDBChange = manager.getEntityManager().createQuery(
//                        "SELECT MAX(f.fecAct) FROM FormatoReporte f", Date.class)
//                .getSingleResult();

//        if (lastDBChange == null) {
//            needsRefresh = false;
//            return;
//        }
//        if (lastUpdate == null || lastDBChange.after(lastUpdate)) {
//            setNeedsRefresh();
//        }
    }
}
