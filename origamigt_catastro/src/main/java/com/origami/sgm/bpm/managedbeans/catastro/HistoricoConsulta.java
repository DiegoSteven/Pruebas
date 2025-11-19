package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.common.lazy.LazyModel;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.JsonUtil;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.historic.Predio;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author AngelNavarro
 */
@Named
@ViewScoped
public class HistoricoConsulta implements Serializable {

    private static final Logger LOG = Logger.getLogger(HistoricoConsulta.class.getName());

    private static final long serialVersionUID = 8799656478674716638L;

    @Inject
    private UserSession sess;
    @EJB(beanName = "manager")
    private Entitymanager manager;
    private LazyModel<Predio> lazyData;
    private Predio historico;
    private CatPredio predio;
    private Date fechaDesde, fechaHasta;

    @PostConstruct
    public void doPreRenderView() {
        if (!JsfUtil.isAjaxRequest()) {
            iniView();
        }
    }

    private void iniView() {
        try {
            if (sess != null) {
                lazyData = new LazyModel<>(Predio.class);
                lazyData.addSorted("fecAct", "DESC");
            }
        } catch (Exception e) {
            Logger.getLogger(HistoricoConsulta.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    public void buscarFechas() {
        if (fechaDesde != null && fechaHasta != null) {
            if (lazyData.getFilterss().containsKey("usuario")) {
                String get = (String) lazyData.getFilterss().get("usuario");
                if (get == null) {
                    lazyData.getFilterss().remove("usuario");
                }
                if ("".equalsIgnoreCase(get)) {
                    lazyData.getFilterss().remove("usuario");
                }
            }
            lazyData.addFilter("fecAct:between", Arrays.asList(fechaDesde, fechaHasta));
            System.out.println("fecha " + lazyData.getFilterss());
        }
    }

    public void verDetalle(Predio historico) {
        try {
            this.historico = historico;
            predio = (CatPredio) new JsonUtil().fromJson(historico.getFichaAct(), CatPredio.class);
            System.out.println("Ver Detalle " + historico);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

    /**
     *
     * @return
     */
    public Predio getHistorico() {
        return historico;
    }

    /**
     *
     * @param historico
     */
    public void setHistorico(Predio historico) {
        this.historico = historico;
    }

    /**
     *
     * @return
     */
    public UserSession getSess() {
        return sess;
    }

    /**
     *
     * @param sess
     */
    public void setSess(UserSession sess) {
        this.sess = sess;
    }

    public LazyModel<Predio> getLazyData() {
        return lazyData;
    }

    public void setLazyData(LazyModel<Predio> lazyData) {
        this.lazyData = lazyData;
    }

    public CatPredio getPredio() {
        return predio;
    }

    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    public Date getFechaDesde() {
        return fechaDesde;
    }

    public void setFechaDesde(Date fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public Date getFechaHasta() {
        return fechaHasta;
    }

    public void setFechaHasta(Date fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

}
