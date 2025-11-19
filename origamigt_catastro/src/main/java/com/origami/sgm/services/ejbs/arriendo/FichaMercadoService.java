/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.arriendo;

import com.origami.app.config.CONFIG;
import com.origami.catastro.extras.entities.ibarra.CiuCiudadano;
import com.origami.common.service.AbstractService;
import com.origami.common.util.Utils;
import com.origami.sgm.entities.CatPredio;
import com.origami.sgm.entities.FichaMercado;
import com.origami.sgm.entities.Mercado;
import com.origami.sgm.entities.models.TipoTarifaArriendo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ORIGAMI
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class FichaMercadoService extends AbstractService<FichaMercado> {

    private static final Logger LOG = Logger.getLogger(FichaMercadoService.class.getName());
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = CONFIG.PERSISTENCE_UNIT)
    private EntityManager em;

    public FichaMercadoService() {
        super(FichaMercado.class);
    }

    

    public CiuCiudadano buscarCiudadano(String cedula) {
        List<CiuCiudadano> ciudadanos = new ArrayList<>();
        CiuCiudadano ciu = new CiuCiudadano();
        try {
            ciudadanos = em.createQuery("select a from CiuCiudadano as a where a.ciuCedRuc like ?1 ").setParameter(1, cedula).getResultList();
            if (!ciudadanos.isEmpty()) {
                ciu = ciudadanos.get(0);
            } else {
                ciu = null;
            }
        } catch (Exception ex) {
            ciu = null;
            LOG.log(Level.SEVERE, "ERROR :", ex);
        }
        return ciu;
    }

    public CiuCiudadano buscarCiudadanoId(BigInteger id) {
        if(id == null){
            return null;
        }
        List<CiuCiudadano> ciudadanos = new ArrayList<>();
        CiuCiudadano ciu = new CiuCiudadano();
        try {
            ciudadanos = em.createQuery("select a from CiuCiudadano as a where a.ciuCodigo=?1").setParameter(1, id.intValue()).getResultList();
            if (!ciudadanos.isEmpty()) {
                ciu = ciudadanos.get(0);
            } else {
                ciu = null;
            }
        } catch (Exception ex) {
            ciu = null;
            LOG.log(Level.SEVERE, "ERROR :", ex);
        }
        return ciu;
    }

    public List<FichaMercado> fichasMercado(Mercado mercado) {
        List<FichaMercado> fichas = new ArrayList<>();
        try {
            fichas = em.createQuery("select a from FichaMercado as a where a.mercado = ?1 and a.estado=true").setParameter(1, mercado).getResultList();
        } catch (Exception ex) {
            System.out.println("error al traer fichas por mercado" + ex.getMessage());
            fichas = new ArrayList<>();
        }
        return fichas;
    }

    public TipoTarifaArriendo traerTarifa(String codigo) {
        TipoTarifaArriendo tarifa = new TipoTarifaArriendo();
        TipoTarifaArriendo item = new TipoTarifaArriendo();
        try {
            List<Object[]> result = em.createNativeQuery("SELECT ac_codigo, ac_descripcion_corta,ac_descripcion FROM core.adm_actividad_eco ae where ae.ac_estado ='V' and ae.ac_codigo like ?1 ").setParameter(1, codigo).getResultList();
            for (Object[] data : result) {
                item = new TipoTarifaArriendo();
                item.setAc_codigo((String) data[0]);
                item.setAc_descripcion_corta((String) data[1]);
                item.setAc_descripcion((String) data[2]);
                tarifa = item;
            }
        } catch (Exception ex) {
            System.out.println("error al traer fichas por mercado" + ex.getMessage());
        }
        return tarifa;
    }

    public BigInteger ultimoAnioPatente(String identificacion) {
        BigInteger anio = BigInteger.ZERO;
        try {
            List<BigInteger> result = em.createNativeQuery("select  cast(max(ep_i_anio) as bigint) as ultimo_anio_pagado "
                    + "from ren_operacion inner join ae_emision_patente_pn_pj on (op_operacion=ep_operacion) where op_contribuyente= ?1 and op_estado=2").setParameter(1, identificacion).getResultList();
            if (Utils.isNotEmpty(result)) {
//                for (Object[] data : result) {
                anio = result.get(0);
//                }
//            } else {
//                System.out.println("SIN RESULTADOS: ");
//                anio = BigInteger.ZERO;
            } else {
                anio = BigInteger.ZERO;
                System.out.println("SIN RESULTADOS: ");
            }

        } catch (Exception ex) {
            System.out.println("error al traer anio patente" + ex.getMessage());
            anio = BigInteger.ZERO;
        }
        return anio;
    }

    public List<TipoTarifaArriendo> traerTarifasAnteriores() {
        List<TipoTarifaArriendo> tarifas = new ArrayList<>();
        TipoTarifaArriendo item = new TipoTarifaArriendo();
        try {
            List<Object[]> result = em.createNativeQuery("select ac_codigo, ac_descripcion_corta,ac_descripcion from adm_actividad_eco where ac_codigo in (select distinct ae_codigociiu from ae_Actividad_contribuyente a where ae_actividad_mercado = 'S' and ae_estado = 'A')").getResultList();
            System.out.println("TAMAÑO LISTA: " + tarifas.toString());
            if (Utils.isNotEmpty(result)) {
                for (Object[] data : result) {
                    item = new TipoTarifaArriendo();
                    item.setAc_codigo((String) data[0]);
                    item.setAc_descripcion_corta((String) data[1]);
                    item.setAc_descripcion((String) data[2]);
                    tarifas.add(item);
                }
            }
        } catch (Exception ex) {
            System.out.println("error al traer fichas por mercado" + ex.getMessage());
            tarifas = new ArrayList<>();
            System.out.println("TAMAÑO LISTA: " + tarifas.size());
        }
        return tarifas;
    }

    public FichaMercado buscarSecuencia(String cadena) {
        List<FichaMercado> fichas = new ArrayList<>();
        FichaMercado ficha = new FichaMercado();
        try {
            fichas = em.createQuery("select a from FichaMercado as a where a.secuenciaCenso = ?1 ").setParameter(1, cadena).getResultList();
            if (!fichas.isEmpty()) {
                ficha = fichas.get(0);
            } else {
                ficha = null;
            }
        } catch (Exception ex) {
            System.out.println("error al traer fichas por mercado" + ex.getMessage());
            ficha = null;
        }
        return ficha;
    }

    public Boolean predioRegistrado(CatPredio predio) {
        try {
            FichaMercado ficha = (FichaMercado) em.createQuery("select a from FichaMercado as a where a.predio.id = ?1").setParameter(1, predio.getId()).getSingleResult();
            return ficha != null;
        } catch (Exception ex) {
            System.out.println("error al traer fichas por mercado" + ex.getMessage());
        }
        return false;
    }
}
