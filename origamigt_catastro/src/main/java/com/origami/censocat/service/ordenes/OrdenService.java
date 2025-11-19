/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.service.ordenes;

import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.models.FotosModel;
import com.origami.sgm.entities.models.ResumenOrdenes;
import com.origami.sgm.entities.ordentrabajo.OrdenDet;
import com.origami.sgm.entities.ordentrabajo.OrdenTrabajo;

import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author AngelNavarro
 */
@Local
public interface OrdenService {

    /**
     *
     * @param ot
     * @param dt
     * @return
     */
    public OrdenTrabajo guardarOrden(OrdenTrabajo ot, List<OrdenDet> dt);

    /**
     *
     * @param d
     * @return
     */
    public OrdenDet guardarDetOrden(OrdenDet d);

    /**
     *
     * @param query
     * @param tipo
     * @return
     */
    public List<ResumenOrdenes> getResumenGeneral(String query, int tipo);

    /**
     *
     * @param idOrdenDet
     * @return
     */
    public OrdenDet getOrdenDet(Long idOrdenDet);

    /**
     * Si el id de la orden es nulo envia persister la orden, caso contrario
     * solo realiza el update
     *
     * @param orden
     * @return
     */
    public OrdenTrabajo guardarOrden(OrdenTrabajo orden);

    /**
     *
     * @param predioCenso
     * @param predioAct
     * @param fotosModel
     * @return
     */
    public Boolean procesarPredio(CatPredio predioCenso, CatPredio predioAct, List<FotosModel> fotosModel);

    public OrdenTrabajo buscarOrder(String carpetaRep, Long idPredio);

    public OrdenTrabajo buscarOrder(String procInstId);
}
