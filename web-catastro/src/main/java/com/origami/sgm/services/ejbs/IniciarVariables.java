
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs;

import com.modulo.catastro.entities.CatCanton;
import com.modulo.catastro.entities.application.ApplEmpresa;
import com.modulo.catastro.models.BusquedaModel;
import com.modulo.catastro.utils.SisVars;
import com.modulo.catastro.utils.Utils;
import com.origami.entitymanager.Entitymanager;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Inicilaza los datos que se encuentran en la appEmpresa
 *
 * @author Angel Navarro
 */
@Singleton(name = "iniciarVariables")
@Startup
@ApplicationScoped
public class IniciarVariables {

    /**
     *
     */
    @Inject
    protected Entitymanager manager;
    private static final Logger LOG = Logger.getLogger(IniciarVariables.class.getName());

    /**
     * @param init
     */
    public void appinit(@Observes @Initialized(ApplicationScoped.class) Object init) {
        LOG.info(" @@@ Inicializando variables CDI way...");
        init();
    }

//    @PostConstruct

    /**
     *
     */
    public void init() {
        try {
            List<ApplEmpresa> emps = manager.findObjectByParameterList(ApplEmpresa.class, null);
            if (Utils.isNotEmpty(emps)) {
                ApplEmpresa emp1 = (ApplEmpresa) Utils.cloneClass(emps.get(0));
                if (emp1 != null) {
                    SisVars.PROVINCIA = emp1.getCodigoProvincia() != null ? emp1.getCodigoProvincia().shortValue() : null;
                    SisVars.CANTON = emp1.getCodigoCanton() != null ? emp1.getCodigoCanton().shortValue() : null;
                    SisVars.NOMBREMUNICIPIO = emp1.getRazonSocial() != null ? emp1.getRazonSocial() : null;
                    SisVars.GADMUNICIPIO = emp1.getNombreComercial() != null ? emp1.getNombreComercial() : null;

                    BusquedaModel model = BusquedaModel.builder("CatCanton")
                            .where("codigoNacional", SisVars.CANTON.longValue())
                            .where("idProvincia.codNac", SisVars.PROVINCIA.longValue())
                            .build();

                    CatCanton canton = (CatCanton) manager.findModel(CatCanton.class, model);
                    if (canton != null) {
                        SisVars.NOMBRECANTON = canton.getNombre();
                        SisVars.NOMBREPROVINCIA = canton.getIdProvincia().getDescripcion();
                    }
                    SisVars.sitioWebMunicipio = emp1.getSitioWeb() != null ? emp1.getSitioWeb() : "";
                    emp1 = null;
                }
                emps = null;
            }
            System.out.println("|||||||||| Context Path " + SisVars.urlbase);
        } catch (Exception e) {
            Logger.getLogger(IniciarVariables.class.getName()).log(Level.SEVERE, null, e);
        }
    }

}
