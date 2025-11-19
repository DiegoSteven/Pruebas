/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.censocat.restful.JsonUtils;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.app.config.MainConfig;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatEscritura;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.entities.CatPredioPropietario;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.entities.FinanPrestamoPredio;
import com.origami.sgm.entities.historic.Predio;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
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
public class Historico implements Serializable {

    /**
     *
     */
    protected MainConfig mainConfig;

    private static final long serialVersionUID = 8799656478674716638L;
    private Long val = null;
    private Predio historico;
    @Inject
    private UserSession sess;
    @EJB(beanName = "manager")
    private Entitymanager manager;
    private CatPredio pant, pact;
    private List<CatPredioPropietario> propietarioAnt;
    private List<CatPredioPropietario> propietarioAct;
    private List<CatEscritura> escrituraAct, escrituraAnt;
    private CatEscritura escriAct, escriAnt;
    private List<CtlgItem> instalacionesEspecialesAnt, instalacionesEspecialesAct;
    private FinanPrestamoPredio prestamoPredioAct;
    private FinanPrestamoPredio prestamoPredioAnt;

    private static final Logger log = Logger.getLogger(Historico.class.getName());

    /**
     *
     */
    public void doPreRenderView() {
        if (!JsfUtil.isAjaxRequest()) {
            iniView();
        }
    }

    private void iniView() {
        try {
            if (sess != null) {
                if (val != null) {
                    this.mainConfig = new MainConfig();
                    instalacionesEspecialesAnt = new ArrayList<>();
                    instalacionesEspecialesAct = new ArrayList<>();
                    historico = manager.find(Predio.class, val);
                    if (historico != null) {
                        JsonUtils js = new JsonUtils();
                        if (historico.getFichaAnt() != null) {//
                            pant = js.jsonToObject(historico.getFichaAnt(), CatPredio.class);
                        }
                        if (historico.getFichaAct() != null) {
                            pact = js.jsonToObject(historico.getFichaAct(), CatPredio.class);
                        }
                        loadPropietario();
                        listarViaseInstalacionesEspeciales();
                        loadEscrituras();
                        loadprestamo();
                        cargarEdificacionesAct();
                    }
                }
            }
        } catch (Exception e) {
            Logger.getLogger(Historico.class.getName()).log(Level.SEVERE, null, e);
        }

    }

    /**
     *
     */
    public void loadPropietario() {
        CatPredioPropietario propietario;
        propietarioAnt = new ArrayList<CatPredioPropietario>();
        propietarioAct = new ArrayList<CatPredioPropietario>();
        if (pant != null) {
            if (pant.getCatPredioPropietarioCollection() != null && !pant.getCatPredioPropietarioCollection().isEmpty()) {
                for (CatPredioPropietario p : pant.getCatPredioPropietarioCollection()) {
                    propietario = new CatPredioPropietario();
                    if (p.getId() != null) {
                        if (p.getTipo() == null) {
                            propietario = (CatPredioPropietario) manager.find(CatPredioPropietario.class, p.getId());
                            if (propietario != null) {
                                propietarioAnt.add(propietario);
                            }
                        } else {
                            propietarioAnt.add(p);
                        }
                    }
                    if (p.getId() != null && p.getTipo() != null) {
                        propietarioAnt.add(p);
                    }
                }
            }
        }
        if (pact != null) {
            if (pact.getCatPredioPropietarioCollection() != null && !pact.getCatPredioPropietarioCollection().isEmpty()) {
                for (CatPredioPropietario p : pact.getCatPredioPropietarioCollection()) {
                    propietario = new CatPredioPropietario();
                    if (p.getId() != null) {
                        if (p.getTipo() == null) {
                            propietario = (CatPredioPropietario) manager.find(CatPredioPropietario.class, p.getId());
                            if (propietario != null) {
                                propietarioAct.add(propietario);
                            }
                        } else {
                            propietarioAct.add(p);
                        }
                    }
                    if (p.getId() != null && p.getTipo() != null) {
                        if (p.getEnte() != null) {
                            if (p.getEnte().getCiRuc() != null) {
                                propietarioAct.add(p);
                            }
                        }
                    }

                }
            }
        }
    }

    /**
     *
     */
    public void loadprestamo() {
//        prestamoPredioAnt = new FinanPrestamoPredio();
//        prestamoPredioAct = new FinanPrestamoPredio();
//        if (pant != null) {
//            if (this.pant.getId() != null) {
//                prestamoPredioAnt = (FinanPrestamoPredio) manager.find(Querys.getFinanciamientoPredio, new String[]{"predio"}, new Object[]{pant.getId()});
//            }
//        }
//        if (pact != null) {
//            if (this.pact.getId() != null) {
//                prestamoPredioAct = (FinanPrestamoPredio) manager.find(Querys.getFinanciamientoPredio, new String[]{"predio"}, new Object[]{pact.getId()});
//            }
//        }
    }

    /**
     *
     * @param argumento
     * @return
     */
    public List<CtlgItem> getListado(String argumento) {
//
        return manager.findAllEntCopy(Querys.getCtlgItemaASC, new String[]{"catalogo"}, new Object[]{argumento});
    }

    /**
     *
     */
    protected void listarViaseInstalacionesEspeciales() {
        Collection<CtlgItem> xinstalacionesAnt, xinstalacionesAct;
        if (pant != null) {
            if (pant.getCatPredioS6() != null) {
                xinstalacionesAnt = pant.getCatPredioS6().getCtlgItemCollectionInstalacionEspecial();
                if (xinstalacionesAnt != null && !xinstalacionesAnt.isEmpty()) {
                    for (CtlgItem v : xinstalacionesAnt) {
                        instalacionesEspecialesAnt.add(v);
                    }
                }
            }
        }
        if (pact != null) {
            if (pact.getCatPredioS6() != null) {
                xinstalacionesAct = pact.getCatPredioS6().getCtlgItemCollectionInstalacionEspecial();
                if (xinstalacionesAct != null && !xinstalacionesAct.isEmpty()) {
                    for (CtlgItem v : xinstalacionesAct) {
                        instalacionesEspecialesAct.add(v);
                    }
                }
            }
        }
    }

    /**
     *
     */
    public void loadEscrituras() {
        escrituraAnt = new ArrayList<>();
        escrituraAct = new ArrayList<>();

        if (pant != null && pant.getId() != null) {
            Object idant = manager.find(Querys.getIdEscrituraAnt, new String[]{"predio", "predio1"}, new Object[]{pant, pant});
            if (pant.getCatEscrituraCollection() != null) {
                escrituraAnt = (List<CatEscritura>) pant.getCatEscrituraCollection();
                if (idant != null && Utils.isNotEmpty(escrituraAnt)) {
                    int index = escrituraAnt.indexOf(new CatEscritura(Long.valueOf(idant.toString())));
                    if (index > -1) {
                        escriAnt = escrituraAnt.get(index);
                    }
                }
            }
        }
        if (pact != null && pact.getId() != null) {
            Object idactual = manager.find(Querys.getIdEscrituraActual, new String[]{"predio"}, new Object[]{pact});
            if (pact.getCatEscrituraCollection() != null) {
                escrituraAct = (List<CatEscritura>) pact.getCatEscrituraCollection();
                if (idactual != null && Utils.isNotEmpty(escrituraAct)) {
                    int index = escrituraAct.indexOf(new CatEscritura(Long.valueOf(idactual.toString())));
                    if (index > -1) {
                        escriAct = escrituraAct.get(index);
                    }
                }

            }
        }

    }

    /**
     *
     * @param n
     * @param numCaracteres
     * @return
     */
    public String completarCeros(Number n, Integer numCaracteres) {
        try {
            return Utils.completarCadenaConCeros(n.toString(), numCaracteres);
        } catch (Exception e) {
            log.log(Level.SEVERE, "Completar con ceros", e);
        }
        return "";
    }

    /**
     *
     * @return
     */
    public List<CatEscritura> getEscrituraAct() {
        return escrituraAct;
    }

    /**
     *
     * @param escrituraAct
     */
    public void setEscrituraAct(List<CatEscritura> escrituraAct) {
        this.escrituraAct = escrituraAct;
    }

    /**
     *
     * @return
     */
    public List<CatEscritura> getEscrituraAnt() {
        return escrituraAnt;
    }

    /**
     *
     * @param escrituraAnt
     */
    public void setEscrituraAnt(List<CatEscritura> escrituraAnt) {
        this.escrituraAnt = escrituraAnt;
    }

    /**
     *
     * @return
     */
    public Long getVal() {
        return val;
    }

    /**
     *
     * @param val
     */
    public void setVal(Long val) {
        this.val = val;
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

    /**
     *
     * @return
     */
    public CatPredio getPant() {
        return pant;
    }

    /**
     *
     * @param pant
     */
    public void setPant(CatPredio pant) {
        this.pant = pant;
    }

    /**
     *
     * @return
     */
    public CatPredio getPact() {
        return pact;
    }

    /**
     *
     * @param pact
     */
    public void setPact(CatPredio pact) {
        this.pact = pact;
    }

    /**
     *
     * @return
     */
    public List<CatPredioPropietario> getPropietarioAnt() {
        return propietarioAnt;
    }

    /**
     *
     * @param propietarioAnt
     */
    public void setPropietarioAnt(List<CatPredioPropietario> propietarioAnt) {
        this.propietarioAnt = propietarioAnt;
    }

    /**
     *
     * @return
     */
    public List<CatPredioPropietario> getPropietarioAct() {
        return propietarioAct;
    }

    /**
     *
     * @param propietarioAct
     */
    public void setPropietarioAct(List<CatPredioPropietario> propietarioAct) {
        this.propietarioAct = propietarioAct;
    }

    /**
     *
     * @return
     */
    public List<CtlgItem> getInstalacionesEspecialesAnt() {
        return instalacionesEspecialesAnt;
    }

    /**
     *
     * @param instalacionesEspecialesAnt
     */
    public void setInstalacionesEspecialesAnt(List<CtlgItem> instalacionesEspecialesAnt) {
        this.instalacionesEspecialesAnt = instalacionesEspecialesAnt;
    }

    /**
     *
     * @return
     */
    public List<CtlgItem> getInstalacionesEspecialesAct() {
        return instalacionesEspecialesAct;
    }

    /**
     *
     * @param instalacionesEspecialesAct
     */
    public void setInstalacionesEspecialesAct(List<CtlgItem> instalacionesEspecialesAct) {
        this.instalacionesEspecialesAct = instalacionesEspecialesAct;
    }

    /**
     *
     * @return
     */
    public CatEscritura getEscriAct() {
        return escriAct;
    }

    /**
     *
     * @param escriAct
     */
    public void setEscriAct(CatEscritura escriAct) {
        this.escriAct = escriAct;
    }

    /**
     *
     * @return
     */
    public CatEscritura getEscriAnt() {
        return escriAnt;
    }

    /**
     *
     * @param escriAnt
     */
    public void setEscriAnt(CatEscritura escriAnt) {
        this.escriAnt = escriAnt;
    }

    /**
     *
     * @return
     */
    public MainConfig getMainConfig() {
        return mainConfig;
    }

    /**
     *
     * @param mainConfig
     */
    public void setMainConfig(MainConfig mainConfig) {
        this.mainConfig = mainConfig;
    }

    private void cargarEdificacionesAct() {
        try {
            Map<String, Object> paramt = new HashMap<>();
            paramt.put("predio", new CatPredio(pact.getId()));
            paramt.put("estado", "A");
            pact.setCatPredioEdificacionCollection(manager.findObjectByParameterOrderList(CatPredioEdificacion.class, paramt, new String[]{"noEdificacion"}, true));
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public FinanPrestamoPredio getPrestamoPredioAct() {
        return prestamoPredioAct;
    }

    public void setPrestamoPredioAct(FinanPrestamoPredio prestamoPredioAct) {
        this.prestamoPredioAct = prestamoPredioAct;
    }

    public FinanPrestamoPredio getPrestamoPredioAnt() {
        return prestamoPredioAnt;
    }

    public void setPrestamoPredioAnt(FinanPrestamoPredio prestamoPredioAnt) {
        this.prestamoPredioAnt = prestamoPredioAnt;
    }

}
