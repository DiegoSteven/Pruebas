/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.managedbeans;

import com.origami.sgm.entities.ordentrabajo.OrdenDet;
import com.origami.censocat.restful.EstadoMovil;
import com.origami.censocat.restful.JsonUtils;
import com.origami.censocat.service.catastro.PredioEjb;
import com.origami.censocat.service.ordenes.OrdenService;
import com.origami.common.util.JsfUtil;
import com.origami.common.util.Utils;
import com.origami.session.ServletSession;
import com.origami.session.UserSession;
import com.origami.sgm.entities.CatEscritura;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.entities.CatPredioObraInterna;
import com.origami.sgm.entities.models.FotosModel;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import org.primefaces.component.accordionpanel.AccordionPanel;
import org.primefaces.event.TabChangeEvent;
import org.springframework.beans.BeansException;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Angel Navarro
 */
@Named
@ViewScoped
public class RevisionPredioCenso implements Serializable {

    private static final Logger LOG = Logger.getLogger(RevisionPredioCenso.class.getName());

    /**
     *
     */
    @Inject
    protected ServletSession ss;

    /**
     *
     */
    @Inject
    protected UserSession session;

    /**
     *
     */
    @Inject
    protected PredioEjb preds;

    /**
     *
     */
    @jakarta.inject.Inject
    protected OrdenService ots;

    /**
     *
     */
    @jakarta.inject.Inject
    protected CatastroServices catastroServices;

    /**
     *
     */
    protected CatPredio predioCenso;

    /**
     *
     */
    protected CatPredio predioAct;

    /**
     *
     */
    protected CatEscritura escritura;

    /**
     *
     */
    protected List<FotosModel> fotosModel;

    /**
     *
     */
    protected OrdenDet ordenDet;

    /**
     *
     */
    protected JsonUtils jsUtils;

    /**
     *
     */
    protected Integer index = 0;

    /**
     *
     */
    protected FotosModel fotoModel;

    /**
     *
     */
    protected CatPredioEdificacion bloq;

    /**
     *
     */
    protected CatPredioObraInterna obra;

    /**
     *
     */
    @PostConstruct
    public void initView() {
        try {
            if (!JsfUtil.isAjaxRequest()) {
                if (ss.getParametros() == null) {
                    com.origami.common.util.JsfUtil.redirect("/faces/vistaprocesos/catastro/ordenes/revision.xhtml");
                    return;
                }
                if (ss.getParametros().get("idDetOrden") != null) {
                    ordenDet = ots.getOrdenDet(Long.valueOf(ss.getParametros().get("idDetOrden").toString()));
                    if (ordenDet != null) {
                        if (ordenDet.getPredio() != null) {
                            Long idPredio = ordenDet.getPredio().getId();
                            ordenDet.setPredio(null);
                            predioAct = catastroServices.getPredioId(idPredio);
                        } else {
                            predioAct = catastroServices.getPredioNumPredio(ordenDet.getNumPredio());
                        }
                        escritura = Utils.get(predioAct.getCatEscrituraCollection(), 0);
                        jsUtils = new JsonUtils();
                        predioCenso = jsUtils.jsonToObject(ordenDet.getDatoAct(), CatPredio.class);
                        predioCenso.setId(predioAct.getId());
                        if (ordenDet.getOrden().getObservaciones() != null) {
                            fotosModel = Arrays.asList(jsUtils.jsonToObject(ordenDet.getOrden().getObservaciones(), FotosModel[].class));
                        }
                        predioCenso.setSolar(predioAct.getSolar());
                        predioCenso.setLote(predioAct.getSolar());
                    } else {
                        com.origami.common.util.JsfUtil.redirect("/faces/vistaprocesos/catastro/ordenes/revision.xhtml");
                    }
                } else {
                    com.origami.common.util.JsfUtil.redirect("/faces/vistaprocesos/catastro/ordenes/revision.xhtml");
                }
            }
        } catch (NumberFormatException e) {
            LOG.log(Level.SEVERE, "Init View", e);
        }
    }

    /**
     *
     * @param event
     */
    public void tabChange(TabChangeEvent event) {
        AccordionPanel tv = (AccordionPanel) event.getComponent();
        this.setIndex(Integer.valueOf(tv.getActiveIndex()));
    }

    /**
     *
     */
    public void procesarDatos() {
        try {
            System.out.println("Procesando...");
//            String[] ignoreProperties = new String[]{"numPredio", "id", "clave_cat", "instCreacion",
//                "predialant", "catPredios6.predio", "catPredios4.predio"};
//            BeanUtils.copyProperties(predioCenso, predioAct, ignoreProperties);
            Boolean status = ots.procesarPredio(predioCenso, predioAct, fotosModel);
            if (status) {
                ordenDet.setPredio(predioAct);
                ordenDet.setFecAct(new Date());
                ordenDet.setUsrAct(session.getNameUser());
                ordenDet.setEstadoDet(EstadoMovil.FINALIZADO);
                ots.guardarDetOrden(ordenDet);
                com.origami.common.util.JsfUtil.addInformationMessage("Información", "Detalle de la orden fue procesada correctamente.");
                JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/ordenes/revision.xhtml");
            } else {
                JsfUtil.addErrorMessage("Error", "Ocurrio un error al procesar el detalle de la orden.");
            }
        } catch (BeansException e) {
            LOG.log(Level.SEVERE, "procesarDatos", e);
        }
    }

    /**
     *
     */
    public void rechazar() {
        try {
            ordenDet.setEstadoDet(EstadoMovil.PENDIENTE);
            ots.guardarDetOrden(ordenDet);
            ordenDet.getOrden().setEstadoOt(EstadoMovil.PENDIENTE);
            ots.guardarOrden(ordenDet.getOrden());
            com.origami.common.util.JsfUtil.addInformationMessage("Información", "Detalle de la orden # " + ordenDet.getOrden().getNumOrden() + " rechazada correctamente.");
            JsfUtil.redirectFaces("/faces/vistaprocesos/catastro/ordenes/revision.xhtml");
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "rechazar", e);
            JsfUtil.addErrorMessage("Error", "Ocurrio un error al rechazar el detalle de la orden.");
        }
    }

    /**
     *
     * @param fts
     * @return
     */
    public List<FotosModel> fotos(List<String> fts) {
        if (Utils.isEmpty(fts)) {
            System.out.println("No hay ids de fotos...");
            return null;
        }
        List<FotosModel> model = new ArrayList<>();
        for (String foto : fts) {
            System.out.println("Foto: " + foto);
            int indexOf = fotosModel.indexOf(new FotosModel(foto));
            if (indexOf > -1) {
                FotosModel get = fotosModel.get(fotosModel.indexOf(new FotosModel(foto)));
                if (get != null) {
                    model.add(get);
                }
            }
        }
        return model;
    }

//<editor-fold defaultstate="collapsed" desc="Getter and Setter">

    /**
     *
     * @return
     */
    public CatPredio getPredioCenso() {
        return predioCenso;
    }

    /**
     *
     * @param predioCenso
     */
    public void setPredioCenso(CatPredio predioCenso) {
        this.predioCenso = predioCenso;
    }

    /**
     *
     * @return
     */
    public CatPredio getPredioAct() {
        return predioAct;
    }

    /**
     *
     * @param predioAct
     */
    public void setPredioAct(CatPredio predioAct) {
        this.predioAct = predioAct;
    }

    /**
     *
     * @return
     */
    public OrdenDet getOrdenDet() {
        return ordenDet;
    }

    /**
     *
     * @param ordenDet
     */
    public void setOrdenDet(OrdenDet ordenDet) {
        this.ordenDet = ordenDet;
    }

    /**
     *
     * @return
     */
    public Integer getIndex() {
        return index;
    }

    /**
     *
     * @param index
     */
    public void setIndex(Integer index) {
        this.index = index;
    }

    /**
     *
     * @return
     */
    public CatEscritura getEscritura() {
        return escritura;
    }

    /**
     *
     * @param escritura
     */
    public void setEscritura(CatEscritura escritura) {
        this.escritura = escritura;
    }

    /**
     *
     * @return
     */
    public List<FotosModel> getFotosModel() {
        return fotosModel;
    }

    /**
     *
     * @param fotosModel
     */
    public void setFotosModel(List<FotosModel> fotosModel) {
        this.fotosModel = fotosModel;
    }

    /**
     *
     * @return
     */
    public FotosModel getFotoModel() {
        return fotoModel;
    }

    /**
     *
     * @param fotoModel
     */
    public void setFotoModel(FotosModel fotoModel) {
        this.fotoModel = fotoModel;
    }

    /**
     *
     * @return
     */
    public CatPredioEdificacion getBloq() {
        return bloq;
    }

    /**
     *
     * @param bloq
     */
    public void setBloq(CatPredioEdificacion bloq) {
        this.bloq = bloq;
    }

    /**
     *
     * @return
     */
    public CatPredioObraInterna getObra() {
        return obra;
    }

    /**
     *
     * @param obra
     */
    public void setObra(CatPredioObraInterna obra) {
        this.obra = obra;
    }
//</editor-fold>

}
