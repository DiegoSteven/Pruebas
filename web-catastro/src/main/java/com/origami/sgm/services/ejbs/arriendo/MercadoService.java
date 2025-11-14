/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.arriendo;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.entities.Mercado;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.services.AbstractService;
import com.origami.entitymanager.Entitymanager;
import jakarta.inject.Inject;

import java.util.List;
import java.util.logging.Logger;

/**
 * @author ORIGAMI
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class MercadoService extends AbstractService<Mercado> {

    private static final Logger LOG = Logger.getLogger(MercadoService.class.getName());
    private static final long serialVersionUID = 1L;

    @Inject
    private Entitymanager em;

    public MercadoService() {
        super(Mercado.class);
    }


    public List<Mercado> getMercadosActivos() {
        BusquedaModel model = BusquedaModel.builder("Mercado")
                .where("estado", true)
                .build();
        return findAll(model);
    }

    public CatPredio buscarPredioClaveCatastral(String claveCatastral) {
        CatPredio mercado = new CatPredio();
        BusquedaModel model = BusquedaModel.builder("CatPredio")
                .unicoResultado(true)
                .where("claveCat", claveCatastral)
                .where("propiedadHorizontal", false)
                .where("estado", "A")
                .build();
        mercado = (CatPredio) em.findModel(CatPredio.class, model);
        return mercado;
    }
}
