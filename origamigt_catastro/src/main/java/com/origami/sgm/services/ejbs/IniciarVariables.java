
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs;

import com.origami.app.config.SisVars;
import com.origami.common.service.interfaces.BpmBaseEngine;
import com.origami.common.util.EntityBeanCopy;
import com.origami.common.util.Utils;
import com.origami.entitymanager.Entitymanager;
import com.origami.sgm.database.Querys;
import com.origami.sgm.entities.CatCanton;
import com.origami.sgm.entities.application.ApplEmpresa;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Initialized;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.activiti.engine.repository.ProcessDefinition;

import java.math.BigInteger;
import java.util.ArrayList;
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
    @Inject
    protected BpmBaseEngine engine;
    private static final Logger LOG = Logger.getLogger(IniciarVariables.class.getName());

    /**
     *
     * @param init
     */
    public void appinit(@Observes @Initialized(ApplicationScoped.class) Object init) {
        LOG.info(" @@@ Inicializando variables CDI way...");
        init();
        try {
            List<ProcessDefinition> allProcDef = engine.getAllProcessDesployedList();
            if (allProcDef == null) {
                allProcDef = new ArrayList<>();
            }
            LOG.log(Level.INFO, "All Process Desployed List {0}", allProcDef.size());
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "", e);
        }
    }

//    @PostConstruct
    /**
     *
     */
    public void init() {
        try {
            List<ApplEmpresa> emps = manager.findObjectByParameterList(ApplEmpresa.class, null);
            if (Utils.isNotEmpty(emps)) {
                ApplEmpresa emp1 = (ApplEmpresa) EntityBeanCopy.clone(emps.get(0));
                if (emp1 != null) {
                    SisVars.PROVINCIA = emp1.getCodigoProvincia() != null ? emp1.getCodigoProvincia().shortValue() : null;
                    SisVars.CANTON = emp1.getCodigoCanton() != null ? emp1.getCodigoCanton().shortValue() : null;
                    SisVars.NOMBREMUNICIPIO = emp1.getRazonSocial() != null ? emp1.getRazonSocial() : null;
                    SisVars.GADMUNICIPIO = emp1.getNombreComercial() != null ? emp1.getNombreComercial() : null;
                    CatCanton canton = (CatCanton) manager.find(Querys.getParroquiasByCanton, new String[]{"codigoNacional", "codNac"},
                            new Object[]{BigInteger.valueOf(SisVars.CANTON.longValue()), SisVars.PROVINCIA});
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
