/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.bpm.managedbeans.catastro;

import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import com.origami.sgm.services.interfaces.catastro.FusionDivisionServices;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.FlowEvent;
import org.primefaces.event.SelectEvent;
import org.primefaces.event.UnselectEvent;

/**
 *
 * @author dfcalderio
 */
@Named(value = "fusionarPredioView")
@ViewScoped
public class FusionarPredio implements Serializable {

    @jakarta.inject.Inject
    private FusionDivisionServices fusionDivisionEjb;
    @Inject
    private UserSession sess;
    @jakarta.inject.Inject
    private CatastroServices catastroService;
    @jakarta.inject.Inject
    private Entitymanager manager;
    @Inject
    private ServletSession ss;

    private List<CatPredio> prediosEnManzana;
    private List<CatPredio> predioFiltrados;
    private List<CatPredio> prediosSeleccionados;
    private Collection<CatPredioEdificacion> edificaciones;
    private CatPredio predio;
    private Long idPredio;
    private Short nuevoCodigo;

//<editor-fold defaultstate="collapsed" desc="LOAD">

    /**
     *
     */
    @PostConstruct
    public void init() {
        nuevoCodigo = (short) 1;
        try {
            if (sess != null) {
                prediosSeleccionados = new ArrayList<>();
                prediosEnManzana = new ArrayList<>();
                edificaciones = new ArrayList<>();
                if (ss.getParametros().get("idPredio") != null) {
                    idPredio = Long.parseLong(ss.getParametros().get("idPredio").toString());
                    predio = catastroService.getPredioId(idPredio);
                    if (predio != null) {
                        String[] param = {"parroquia", "zona", "sector", "mz"};
                        Object[] values = {predio.getParroquia(), predio.getZona(), predio.getSector(), predio.getMz()};
                        prediosEnManzana = manager.findAllEntCopy(Querys.getLisPrediosByManzana, param, values);

                        for (int i = 0; i < prediosEnManzana.size(); i++) {
                            if (i == 0) {
                                nuevoCodigo = prediosEnManzana.get(i).getSolar();
                            } else {
                                if (nuevoCodigo < prediosEnManzana.get(i).getSolar()) {
                                    nuevoCodigo = prediosEnManzana.get(i).getSolar();
                                }
                            }
                        }
                        List<CatPredio> tempPredio = new ArrayList<>();
                        for (CatPredio p : prediosEnManzana) {
                            if (p.getEstado().equals("A") && !p.equals(predio)) {
                                tempPredio.add(p);
                            }
                        }
                        prediosEnManzana = tempPredio;
                        if (prediosEnManzana.isEmpty()) {
                            nuevoCodigo = predio.getSolar();
                        }

                        ++nuevoCodigo;

//                        List<FichaModel> modelFicha = catastroService.getDatosFicha(idPredio);
//
//                        GsonBuilder builder = new GsonBuilder();
//                        builder.excludeFieldsWithoutExposeAnnotation()
//                                .registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY)
//                                .excludeFieldsWithModifiers(Modifier.STATIC)
//                                .serializeNulls().setPrettyPrinting();
//                        Gson gson2 = builder.create();
//                        System.out.println("Print commons: " + gson2.toJson(modelFicha));
                    } else {
                        JsfUtil.redirect("/vistaprocesos/catastro/predios.xhtml");
                    }
                } else {
                    JsfUtil.redirect("/vistaprocesos/catastro/predios.xhtml");
                }
            }

        } catch (NumberFormatException e) {
            Logger.getLogger(FusionarPredio.class.getName()).log(Level.SEVERE, null, e);
        }
    }
//</editor-fold>

    /**
     *
     */
    public void fusionar() {

        CatPredio nuevo = fusionDivisionEjb.clonarPredioFusion(predio, prediosSeleccionados, nuevoCodigo, true);

        if (nuevo.getId() != null) {
            ss.agregarParametro("numPredio", nuevo.getNumPredio());
            ss.agregarParametro("idPredio", nuevo.getId());
            ss.agregarParametro("edit", true);
            JsfUtil.redirect("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }

    }

    /**
     *
     * @param p
     * @return
     */
    public BigDecimal areaTotalEdificacion(CatPredio p) {
        BigDecimal area = BigDecimal.ZERO;
        edificaciones = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{p.getId()});
        for (CatPredioEdificacion e : edificaciones) {
            if (e.getAreaConsCenso() != null) {
                area = area.add(e.getAreaConsCenso());
            }
        }
        return area;
    }

    /**
     *
     * @param p
     * @return
     */
    public Integer cantidadEdificaciones(CatPredio p) {

        Collection<CatPredioEdificacion> eds = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{p.getId()});
        return eds.size();
    }

    /**
     *
     * @return
     */
    public BigDecimal areaTotalTerrenoNueva() {
        BigDecimal areaTotal = BigDecimal.ZERO;
        for (CatPredio p : prediosSeleccionados) {
            if (p.getAreaSolar() != null) {
                areaTotal = areaTotal.add(p.getAreaSolar());
            }
        }

        return areaTotal;
    }

    /**
     *
     * @return
     */
    public BigDecimal areaTotalConstruccionNueva() {
        BigDecimal areaTotal = BigDecimal.ZERO;
        for (CatPredio p : prediosSeleccionados) {
            Collection<CatPredioEdificacion> eds = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{p.getId()});
            for (CatPredioEdificacion e : eds) {
                if (e.getAreaConsCenso() != null) {
                    areaTotal = areaTotal.add(e.getAreaConsCenso());
                }
            }

        }
        return areaTotal;
    }

    /**
     *
     * @return
     */
    public BigDecimal areaTotalEdificacionInicial() {
        BigDecimal area = BigDecimal.ZERO;
        if (ss.getParametros().get("idPredio") != null) {
            Collection<CatPredioEdificacion> eds = manager.findAll(Querys.edificacionesByPredio, new String[]{"idPredio"}, new Object[]{predio.getId()});
            if (Utils.isNotEmpty(eds)) {
                for (CatPredioEdificacion e : eds) {
                    if (e.getAreaConsCenso() != null) {
                        area = area.add(e.getAreaConsCenso());
                    }
                }
            }
        }
        return area;
    }

//<editor-fold defaultstate="collapsed" desc="Getter and Setter">

    /**
     *
     * @param event
     * @return
     */
    public String onFlowProcess(FlowEvent event) {

        return event.getNewStep();
    }

    /**
     *
     * @param event
     */
    public void onRowSelect(SelectEvent event) {

    }

    /**
     *
     * @param event
     */
    public void onRowUnselect(UnselectEvent event) {

    }

    /**
     *
     * @return
     */
    public Short getNuevoCodigo() {
        return nuevoCodigo;
    }

    /**
     *
     * @param nuevoCodigo
     */
    public void setNuevoCodigo(Short nuevoCodigo) {
        this.nuevoCodigo = nuevoCodigo;
    }

    /**
     *
     * @return
     */
    public Collection<CatPredioEdificacion> getEdificaciones() {
        return edificaciones;
    }

    /**
     *
     * @param edificaciones
     */
    public void setEdificaciones(Collection<CatPredioEdificacion> edificaciones) {
        this.edificaciones = edificaciones;
    }

    /**
     *
     * @return
     */
    public List<CatPredio> getPrediosEnManzana() {
        return prediosEnManzana;
    }

    /**
     *
     * @param prediosEnManzana
     */
    public void setPrediosEnManzana(List<CatPredio> prediosEnManzana) {
        this.prediosEnManzana = prediosEnManzana;
    }

    /**
     *
     * @return
     */
    public List<CatPredio> getPredioFiltrados() {
        return predioFiltrados;
    }

    /**
     *
     * @param predioFiltrados
     */
    public void setPredioFiltrados(List<CatPredio> predioFiltrados) {
        this.predioFiltrados = predioFiltrados;
    }

    /**
     *
     * @return
     */
    public List<CatPredio> getPrediosSeleccionados() {
        return prediosSeleccionados;
    }

    /**
     *
     * @param prediosSeleccionados
     */
    public void setPrediosSeleccionados(List<CatPredio> prediosSeleccionados) {
        this.prediosSeleccionados = prediosSeleccionados;
    }

    /**
     *
     * @return
     */
    public CatastroServices getCatastroService() {
        return catastroService;
    }

    /**
     *
     * @param catastroService
     */
    public void setCatastroService(CatastroServices catastroService) {
        this.catastroService = catastroService;
    }

    /**
     *
     * @return
     */
    public Long getIdPredio() {
        return idPredio;
    }

    /**
     *
     * @param idPredio
     */
    public void setIdPredio(Long idPredio) {
        this.idPredio = idPredio;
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
    public ServletSession getSs() {
        return ss;
    }

    /**
     *
     * @param ss
     */
    public void setSs(ServletSession ss) {
        this.ss = ss;
    }

    /**
     *
     * @return
     */
    public CatPredio getPredio() {
        return predio;
    }

    /**
     *
     * @param predio
     */
    public void setPredio(CatPredio predio) {
        this.predio = predio;
    }

    /**
     *
     * @return
     */
    public FusionDivisionServices getFusionDivisionEjb() {
        return fusionDivisionEjb;
    }

    /**
     *
     * @param fusionDivisionEjb
     */
    public void setFusionDivisionEjb(FusionDivisionServices fusionDivisionEjb) {
        this.fusionDivisionEjb = fusionDivisionEjb;
    }

    /**
     *
     * @return
     */
    public Entitymanager getManager() {
        return manager;
    }

    /**
     *
     * @param manager
     */
    public void setManager(Entitymanager manager) {
        this.manager = manager;
    }
//</editor-fold>

}
