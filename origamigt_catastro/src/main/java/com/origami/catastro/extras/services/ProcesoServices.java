/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.extras.services;

import com.origami.sgm.entities.CatEdfProp;
import com.origami.sgm.entities.CatEscritura;
import com.origami.sgm.entities.CatEscrituraPropietario;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.CatPredioAlicuotaComponente;
import com.origami.sgm.entities.CatPredioEdificacion;
import com.origami.sgm.entities.CatPredioEdificacionProp;
import com.origami.sgm.entities.CatPredioPropietario;
import com.origami.sgm.entities.CatPredioS4;
import com.origami.sgm.entities.CatPredioS6;
import com.origami.sgm.entities.CtlgItem;
import com.origami.sgm.entities.FotoPredio;
import com.origami.sgm.entities.HistoricoTramiteDet;
import com.origami.sgm.entities.Observaciones;
import com.origami.catastro.extras.geotx.entity.GeoPrediosDivididos;
import com.origami.catastro.extras.geotx.model.PrediosTx;
import com.origami.catastro.extras.util.CatPredioS6Uso;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.List;

/**
 * provee metodos para las tareas e integracion con la basegráfica.
 *
 * @author Dairon Freddy
 */
public interface ProcesoServices {

    /**
     * @param px
     * @return
     */
    public CatPredio registrarPredio(CatPredio px);

    /**
     * @param px
     * @return
     */
    public String claveCatastral(CatPredio px);

    /**
     * @return
     */
    public BigInteger generarNumPredio();

    /**
     * @param edificacion
     * @return
     */
    public CatPredioEdificacion registrarEdificacion(CatPredioEdificacion edificacion);

    /**
     * @param edificacion
     * @param predio
     * @param nroEdificacion
     * @param save
     * @return
     */
    public CatPredioEdificacion clonarEdificacion(CatPredioEdificacion edificacion, CatPredio predio, Short nroEdificacion, boolean save);

    /**
     * @param detalle
     * @return
     */
    public CatPredioEdificacionProp registrarEdificacionProp(CatPredioEdificacionProp detalle);

    /**
     * @param detalle
     * @param edificacion
     * @param prop
     * @param save
     * @return
     */
    public CatPredioEdificacionProp clonarEdificacionProp(CatPredioEdificacionProp detalle, CatPredioEdificacion edificacion, CatEdfProp prop, boolean save);

    /**
     * @param predioS4
     * @return
     */
    public CatPredioS4 registrarPredioS4(CatPredioS4 predioS4);

    /**
     * @param predioS4
     * @param predio
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    public CatPredioS4 clonarPredioS4(CatPredioS4 predioS4, CatPredio predio, boolean save, Long id, String... ignore);

    /**
     * @param predioS4
     * @param predio
     * @param accesibilidad
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    public CatPredioS4 clonarPredioS4(CatPredioS4 predioS4, CatPredio predio, Collection<CtlgItem> accesibilidad, boolean save, Long id, String... ignore);

    /**
     * @param predioS6
     * @return
     */
    public CatPredioS6 registrarPredioS6(CatPredioS6 predioS6);

    /**
     * @param predioS6
     * @param vias
     * @param instalaciones
     * @return
     */
    public CatPredioS6 registrarPredioS6(CatPredioS6 predioS6, Collection<CtlgItem> vias, Collection<CtlgItem> instalaciones);

    /**
     * @param predioS6
     * @param predio
     * @param vias
     * @param instalaciones
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    public CatPredioS6 clonarPredioS6(CatPredioS6 predioS6, CatPredio predio, Collection<CtlgItem> vias, Collection<CtlgItem> instalaciones, boolean save, Long id, String... ignore);

    /**
     * @param predioS6
     * @param predio
     * @param vias
     * @param instalaciones
     * @param usos
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    public CatPredioS6 clonarPredioS6(CatPredioS6 predioS6, CatPredio predio, Collection<CtlgItem> vias, Collection<CtlgItem> instalaciones, List<CatPredioS6Uso> usos, boolean save, Long id, String... ignore);

    /**
     * @param old
     * @param predio
     * @return
     */
    public Collection<FotoPredio> cambiarPredio(CatPredio old, CatPredio predio);

    /**
     * @param predioRaiz
     * @param predioResultante
     */
    public void saveEdificacionesPredio(CatPredio predioRaiz, CatPredio predioResultante);

    /**
     * @param predioRaiz
     * @param predioResultante
     */
    public void saveFotosPredio(CatPredio predioRaiz, CatPredio predioResultante);

    /**
     * @param propietario
     * @param predio
     * @return
     */
    public CatPredioPropietario clonarPropietario(CatPredioPropietario propietario, CatPredio predio);

    /**
     * @param predio
     * @param codProv
     * @param ingnore
     * @return
     */
    public CatPredio clonarPredio(CatPredio predio, Short codProv, String[] ingnore);

    /**
     * @param actualizado
     * @param propertyIgnores
     * @return
     */
    public CatPredio asentarCambiosData(CatPredio actualizado, String[] propertyIgnores);

    /**
     * @param actualizado
     */
    public void prepararUsosPredio(CatPredio actualizado);

    /**
     * @param predio
     * @param actualizado
     * @return
     */
    public CatPredio asentarCambiosConstruccion(CatPredio predio, CatPredio actualizado);

    /**
     * @param alicuota
     * @return
     */
    public CatPredioAlicuotaComponente registrarAlicuotaComponente(CatPredioAlicuotaComponente alicuota);

    /**
     * @param alicuota
     * @param predio
     * @param save
     * @param id
     * @param ignore
     * @return
     */
    public CatPredioAlicuotaComponente clonarAlicuotaComponente(CatPredioAlicuotaComponente alicuota, CatPredio predio, boolean save, Long id, String... ignore);

    /**
     * @param predio
     * @return
     */
    public String generarClaveCatastral(CatPredio predio);

    /**
     * @param predio
     * @return
     */
    public boolean eliminarPredioCompleto(CatPredio predio);

    /**
     * Realiza la Creqcion de los nuevos predios en el alfanumerico
     *
     * @param predio     Predio matriz en proceso de division
     * @param geoPredios Predios Divididos
     * @param ordenarNumeracion
     * @return Lista de nuevas claves Creadas.
     */
    public List<CatPredio> dividirPredios(CatPredio predio, List<GeoPrediosDivididos> geoPredios, boolean ordenarNumeracion);

    /**
     * @param predio   Predios seleccionado como principal
     * @param frente   Suma de todos los frentes
     * @param codLote  Ultimo codigo de lote
     * @param poligono Poligono resultante de la fusion
     * @return
     */
    public CatPredio clonarPredioFusion(CatPredio predio, BigDecimal frente, Short codLote, PrediosTx poligono, List<CatPredio> predios);

    /**
     * @param detalle
     * @return
     */
    public HistoricoTramiteDet updateDetalle(HistoricoTramiteDet detalle);

    /**
     * @param escritura
     * @param predio
     * @param escrituraPropietarioList
     * @param id
     * @param ignore
     * @return
     */
    public CatEscritura clonarEscrituras(CatEscritura escritura, CatPredio predio, List<CatEscrituraPropietario> escrituraPropietarioList, Long id, String... ignore);

    /**
     * @param escritura
     * @return
     */
    public CatEscritura registrarEscritura(CatEscritura escritura);

    /**
     * @param idTramite
     * @param nameUser
     * @param observaciones
     * @param taskName
     * @param idPredio
     * @return
     */
    public Observaciones guardarObservaciones(Long idTramite, String nameUser, String observaciones, String taskName, Long idPredio);
}
