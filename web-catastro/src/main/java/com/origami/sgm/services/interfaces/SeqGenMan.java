/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.interfaces;

import com.modulo.catastro.entities.CatEnte;
import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.HistoricoTramites;
import jakarta.ejb.Local;

/**
 * Interfaz con los metodos que generan las secuencias.
 *
 * @author AngelNavarro
 */
@Local
public interface SeqGenMan {


    /**
     * Genera la secuencia de los numero de segimiento del
     * {@link HistoricoTramites}
     *
     * @param app Para la aplicacion actual se envia 'SGM'
     * @return numero de segimiento(columna de {@link HistoricoTramites}).
     */
    public Long getSecuenciasTram(String app);

    /**
     * Consulta el ultimo Número de predio generado en CatPredio y lo incrementa
     * en uno, se asigna el número de predio al campo numPredio y envia a
     * persistir la entiti para retornar la misma entiti persistida.
     *
     * @param predio Entiti CatPredio
     * @return CatPredio
     */
    public CatPredio generarNumPredioAndGuardarCatPredio(CatPredio predio);

    public CatEnte guardarOActualizarEnte(CatEnte ente);

    public Long getSecuencia(String numero_tramite);

}
