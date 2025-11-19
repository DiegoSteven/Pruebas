/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.procesos;

import com.origami.censocat.restful.JsonUtils;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.sgm.bpm.managedbeans.BpmManageBeanBaseRoot;
import com.origami.sgm.entities.CatEdificacionPisosDet;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.entities.HistoricoTramiteDet;
import com.origami.sgm.entities.HistoricoTramites;
import com.origami.entitymanager.Entitymanager;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.primefaces.event.SelectEvent;

/**
 *
 * @author dfcalderio
 */
@Named(value = "procesarActualizarConstruccion")
@ViewScoped
public class ProcesarTramite extends BpmManageBeanBaseRoot implements Serializable {

    private static final Logger LOG = Logger.getLogger(ProcesarTramite.class.getName());

    @Inject
    private ServletSession ss;

    @EJB
    private Entitymanager manager;

    /**
     *
     */
    protected HistoricoTramites ht;

    private CatPredio predio;
    private List<CatPredioEdificacion> edificaciones;

    private JsonUtils jsonUtil;

    private Long tempID;

    /**
     *
     */
    @PostConstruct
    public void init() {
        tempID = Long.MIN_VALUE;
        jsonUtil = new JsonUtils();
        edificaciones = new LinkedList<>();
        if (session != null && session.getTaskID() != null) {
            ht = new HistoricoTramites();
            setTaskId(session.getTaskID());
            ht = this.getHistoricoTramiteById(Long.valueOf(this.getVariable(session.getTaskID(), "tramite").toString()));
            for (HistoricoTramiteDet detalle : ht.getHistoricoTramiteDetCollection()) {

                CatPredioEdificacion edf = jsonUtil.jsonToObject(detalle.getJson(), CatPredioEdificacion.class);
                edf.setIdDetalleTramite(detalle.getId());
                edificaciones.add(edf);
                if (edf.getId() < 0) {
                    if (edf.getId() > tempID) {
                        tempID = edf.getId();
                    }
                }
                predio = detalle.getPredio();
            }
        } else {
            this.continuar();
        }
    }

    /**
     *
     * @param edificacion
     */
    public void formEdificacion(CatPredioEdificacion edificacion) {
        Map<String, List<String>> params = new HashMap<>();
        List<String> p = new ArrayList<>();
        p.add(predio.getId().toString());
        params.put("idPredio", p);
        p = new ArrayList<>();
        if (edificacion != null && edificacion.getId() != null) {
            p.add(edificacion.getId().toString());
            params.put("idCatPredioBloq", p);
        }
        Boolean nuevo = edificacion == null;
        p = new ArrayList<>();
        p.add(Boolean.toString((nuevo)));
        params.put("nuevo", p);
        p = new ArrayList<>();
        p.add("false");
        params.put("ver", p);
        p = new ArrayList<>();
        p.add("1");
        params.put("transitorio", p);
        if (!nuevo) {
            p = new ArrayList<>();
            p.add(edificacion.getIdDetalleTramite().toString());
        }
        Utils.openDialog("/resources/dialog/edificacionesPredio", params, "500");
    }

    /**
     *
     * @param event
     */
    public void procesarEdificacion(SelectEvent event) {
        CatPredioEdificacion bloque = (CatPredioEdificacion) event.getObject();

        if (bloque != null) {
            if (bloque.getId() == null) {
                System.out.println("Nuevo bloque");
                bloque.setId(++tempID);
                System.out.println("Id temporal: " + bloque.getId());
            }
            BigDecimal areaTotal = BigDecimal.ZERO;
            for (CatEdificacionPisosDet p : bloque.getCatEdificacionPisosDetCollection()) {
                areaTotal = areaTotal.add(p.getArea());
            }
            bloque.setAreaBloque(areaTotal);

            if (!edificaciones.contains(bloque)) {
                System.out.println("No contiene al bloque: " + bloque.getId());

                HistoricoTramiteDet det = new HistoricoTramiteDet();
                det.setTramite(ht);
                det.setPredio(predio);
                det.setJson(jsonUtil.generarJson(bloque));
                det.setFecCre(new Date());
                det.setCartaAdosamiento(Boolean.FALSE);
                det = (HistoricoTramiteDet) super.manager.persist(det);

                bloque.setIdDetalleTramite(det.getId());

                det.setJson(jsonUtil.generarJson(bloque));
                super.manager.update(det);
                edificaciones.add(bloque);
            } else {
                for (int i = 0; i < edificaciones.size(); i++) {
                    if (edificaciones.get(i).getId().equals(bloque.getId())) {
                        edificaciones.remove(i);
                        edificaciones.add(i, bloque);
                        HistoricoTramiteDet dt = super.manager.find(HistoricoTramiteDet.class, bloque.getIdDetalleTramite());
                        dt.setJson(jsonUtil.generarJson(bloque));
                        super.manager.update(dt);
                    }
                }
            }

            com.origami.common.util.JsfUtil.addInformationMessage("Nota!", "Bloques actualizados satisfactoriamente");

        }
    }

    /**
     *
     * @param edificacion
     */
    public void eliminarEdificacion(CatPredioEdificacion edificacion) {
        HistoricoTramiteDet det = null;
        for (HistoricoTramiteDet dt : ht.getHistoricoTramiteDetCollection()) {
            if (dt.getId().equals(edificacion.getIdDetalleTramite())) {
                det = dt;
                break;
            }
        }
        super.manager.delete(det);
        edificaciones.remove(edificacion);
    }

    /**
     *
     * @param edificacion
     */
    public void revisionEdificacionAlfanumerica(CatPredioEdificacion edificacion) {
        if (edificacion.getId() != null) {
            ss.instanciarParametros();
            ss.agregarParametro("idEdificacion", edificacion.getId());
            ss.agregarParametro("idPredio", edificacion.getPredio().getId());
            ss.agregarParametro("edit", true);
            ss.agregarParametro("taskId", this.getTaskId());
            ss.agregarParametro("idTramite", this.ht.getIdTramite());
            ss.agregarParametro("formEdicion", this.getVariable(this.getTaskId(), "formEdicion"));
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/fichaPredial/fichaPredial.xhtml");
        }
    }

    /**
     *
     * @param geografica
     */
    public void completarEdicion(boolean geografica) {

        HashMap<String, Object> paramt = new HashMap<>();
        paramt.put("prioridad", 50);
        this.completeTask(session.getTaskID(), paramt);

        this.continuar();
    }

    /**
     *
     */
    public void completarRevision() {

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
    public HistoricoTramites getHt() {
        return ht;
    }

    /**
     *
     * @param ht
     */
    public void setHt(HistoricoTramites ht) {
        this.ht = ht;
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
    public Collection<CatPredioEdificacion> getEdificaciones() {
        return edificaciones;
    }

    /**
     *
     * @param edificaciones
     */
    public void setEdificaciones(List<CatPredioEdificacion> edificaciones) {
        this.edificaciones = edificaciones;
    }

    /**
     *
     * @return
     */
    public JsonUtils getJsonUtil() {
        return jsonUtil;
    }

    /**
     *
     * @param jsonUtil
     */
    public void setJsonUtil(JsonUtils jsonUtil) {
        this.jsonUtil = jsonUtil;
    }

}
