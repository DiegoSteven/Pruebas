/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.catastro.services.impl;

import com.modulo.catastro.session.UserSession;
import com.origami.catastro.extras.geotx.GeoPredioFacade;
import com.origami.catastro.extras.geotx.ModelPrediosTarea;
import com.origami.sgm.events.ValorarPredioPost;
import com.origami.sgm.services.interfaces.catastro.CatastroServices;
import jakarta.ejb.Stateless;
import jakarta.enterprise.event.Event;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

/**
 * Verifica Los predios que se editaron en el momento de realizar la tarea
 * gráfica, y los envia actualizar.
 *
 * @author Angel Navarro
 */
@Stateless(name = "predioEditadosMz")
public class VerificarPredioEditadosMZ {

    @Inject
    private UserSession userSess;

    @Inject
    private GeoPredioFacade geoPredio;

    @Inject
    private CatastroServices services;
    @Inject
    protected ServiceDataBaseIb dataBaseIb;

    /**
     *
     */
    @Inject
    protected Event<ValorarPredioPost> eventValoracion;

    /**
     * Verificamos todos los predios de manzana modificados para actualizar el
     * area del solar
     *
     * @param verificar
     */
    public void verificarMz(@Observes ModelPrediosTarea verificar) {
        /*if (Utils.isNotEmpty(verificar.getCodigos())) {
            Map<String, String> checkMz = new HashMap<>();
            try {
                for (String codigo : verificar.getCodigos()) {
                    if (checkMz.get(codigo.substring(0, 13)) == null) {
                        checkMz.put(codigo.substring(0, 13), codigo.substring(0, 13));
                        System.out.println("Verificando Manzana >> " + checkMz.get(codigo.substring(0, 13)) + " Tecnico >> " + verificar.getTecnico());
                        if (verificar.getTecnico() == null) {
                            System.out.println("Tecnico es nullo");
                            return;
                        }
                        List<PredioAllService> poligonosModif = dataBaseIb.getDatosGraficosPredio(codigo, Arrays.asList("*"));
                        if (Utils.isNotEmpty(poligonosModif)) {
                            System.out.println("Predios Modificados >> " + poligonosModif.size());
                            geoPredio.actualizarEstadoPredioTx(poligonosModif);
                            // Recorremos todos los predios encontrados
                            for (PredioAllService pd : poligonosModif) {
                                // Verificacmos que el predio no sea el que esta en la tarea
                                if (!pd.getCodigo().equals(codigo)) {
                                    System.out.println("Verificando Clave >> " + pd.getCodigo() + " con areagráfica >> " + pd.getArea());
                                    CatPredio pm = services.getPredioByClaveCat(pd.getCodigo());
                                    if (pm != null) {
                                        if (!pm.getEstado().equalsIgnoreCase(EstadosPredio.PENDIENTE)
                                                && !pm.getEstado().equalsIgnoreCase(EstadosPredio.INACTIVO)) {
                                            if (pm.getTipoPredio().equalsIgnoreCase("U")) {
                                                pm.setAreaSolar(pd.getArea());
                                            } else {
                                                pm.setAreaSolar(pd.getArea().divide(BigDecimal.valueOf(10000.00)));
                                            }
                                            CatPredioS4 s4 = pm.getCatPredioS4();
                                            if (s4 != null) {
                                                s4.setAreaGraficaLote(pd.getArea());
                                                services.guardarPredioS4(s4);
                                            }
                                            services.guardarPredio(pm);
                                            eventValoracion.fire(new ValorarPredioPost(pm.getClaveCat(), pm.getPredialant(), 1, pm.getTipoPredio()));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                Logger.getLogger(VerificarPredioEditadosMZ.class.getName()).log(Level.SEVERE,
                        "Ocurrio un error al verificar los predios modificados en la manzana", e);
            }

        }*/
    }
}
