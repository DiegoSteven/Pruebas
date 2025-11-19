/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces.catastro;

import com.origami.catastro.extras.entities.ibarra.RestricionPredio;
import com.origami.sgm.entities.*;
import com.origami.sgm.enums.TipoProceso;

import java.math.BigInteger;
import java.util.Collection;
import java.util.List;

/**
 * Service que permite reaizar la clonacion y guardado de los predio fusioados y
 * divididos
 *
 * @author Xndy Sxnchez :v
 *
 */
public interface FusionDivisionServices {

    /**
     *
     * @param predioRaiz
     * @param predioResultante
     * @param tipo
     */
    public void savePredioFusionDivision(CatPredio predioRaiz, CatPredio predioResultante, String tipo);

    /**
     *
     * @param tipo
     * @return
     */
    public CtlgItem getTipoFraccionPredio(String tipo);

    /**
     *
     * @param px
     * @return
     */
    public CatPredio registrarPredio(CatPredio px);

    /**
     *
     * @param px
     * @return
     */
    public String claveCatastral(CatPredio px);

    /**
     *
     * @return
     */
    public BigInteger generarNumPredio();

    /**
     *
     * @param edificacion
     * @return
     */
    public CatPredioEdificacion registrarEdificacion(CatPredioEdificacion edificacion);

    /**
     *
     * @param edificacion
     * @param predio
     * @param nroEdificacion
     * @param save
     * @return
     */
    public CatPredioEdificacion clonarEdificacion(CatPredioEdificacion edificacion, CatPredio predio, Short nroEdificacion, boolean save);

    /**
     *
     * @param detalle
     * @return
     */
    public CatPredioEdificacionProp registrarEdificacionProp(CatPredioEdificacionProp detalle);

    /**
     *
     * @param detalle
     * @param edificacion
     * @param prop
     * @param save
     * @return
     */
    public CatPredioEdificacionProp clonarEdificacionProp(CatPredioEdificacionProp detalle, CatPredioEdificacion edificacion, CatEdfProp prop, boolean save);

    /**
     *
     * @param predioS4
     * @return
     */
    public CatPredioS4 registrarPredioS4(CatPredioS4 predioS4);

    /**
     *
     * @param predioS4
     * @param predio
     * @param save
     * @return
     */
    public CatPredioS4 clonarPredioS4(CatPredioS4 predioS4, CatPredio predio, boolean save);

    /**
     *
     * @param predioS6
     * @return
     */
    public CatPredioS6 registrarPredioS6(CatPredioS6 predioS6);

    /**
     *
     * @param predioS6
     * @param predio
     * @param vias
     * @param instalaciones
     * @param save
     * @return
     */
    public CatPredioS6 clonarPredioS6(CatPredioS6 predioS6, CatPredio predio, Collection<CtlgItem> vias, Collection<CtlgItem> instalaciones, boolean save);

    /**
     *
     * @param old
     * @param predio
     * @return
     */
    public Collection<FotoPredio> cambiarPredio(CatPredio old, CatPredio predio);

    /**
     *
     * @param propietario
     * @param predio
     * @return
     */
    public CatPredioPropietario clonarPropietario(CatPredioPropietario propietario, CatPredio predio);

    /**
     *
     * @param predio
     * @param predios
     * @param codLote
     * @param withEvent
     * @return
     */
    public CatPredio clonarPredioFusion(CatPredio predio, List<CatPredio> predios, Short codLote, boolean withEvent);

    /**
     *
     * @param idTramite
     * @param predio
     * @param estado
     * @param numero
     * @param tipo
     */
    public void actualizarDetalleTramite(Long idTramite, CatPredio predio, boolean estado, BigInteger numero, TipoProceso tipo, Boolean esTareaAp);

    /**
     *
     * @return
     */
    public CatastroServices getCatas();

    /**
     *
     * @param prediosGenerados
     * @param predioMatriz
     */
    public void registrarPredios(List<CatPredio> prediosGenerados, CatPredio predioMatriz);

    public RestricionPredio crearRestriccion(CatPredio predio, Integer tipoRestriccion, String comentario, String estado);

}
