/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.arriendo;

import com.modulo.catastro.entities.TarifasArriendo;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.services.AbstractService;
import jakarta.persistence.NoResultException;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ORIGAMI
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class TarifaArriendoService extends AbstractService<TarifasArriendo> {

    private static final long serialVersionUID = 1L;

    public TarifaArriendoService() {
        super(TarifasArriendo.class);
    }


    public List<TarifasArriendo> getTarifasList() {
        try {
            BusquedaModel bm = BusquedaModel.builder("TarifasArriendo")
                    .where("estado", true)
                    .order("codigo", "ASC")
                    .unicoResultado(false)
                    .build();
            return findAll(bm);
        } catch (NoResultException e) {
            return new ArrayList<>();
        }
    }

}
