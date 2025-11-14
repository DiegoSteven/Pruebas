/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.origami.sgm.services.ejbs.arriendo;

import com.modulo.catastro.entities.CatPredio;
import com.modulo.catastro.services.AbstractService;

import java.util.logging.Logger;

/**
 * @author ORIGAMI
 */
@jakarta.ejb.Stateless
@jakarta.enterprise.context.Dependent
public class CatPredioService extends AbstractService<CatPredio> {

    private static final Logger LOG = Logger.getLogger(FichaMercadoService.class.getName());
    private static final long serialVersionUID = 1L;

    public CatPredioService() {
        super(CatPredio.class);
    }


}
