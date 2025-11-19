/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.bpm;

import com.origami.app.config.ApplicationContextUtils;
import org.activiti.engine.ProcessEngine;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;

/**
 * IMplementacion de {@link BpmProcessEngine}. Service que permite obtener los
 * datos de configuracion para el api de activiti y conexion a la base.
 *
 * @author AngelNavarro
 */
@Singleton(name = "bpmProcessEngine")
//@Startup
@Lock(LockType.READ)
public class BpmProcessEngineEjb implements BpmProcessEngine {

//    @Inject
    private ProcessEngine processEngine;

    /**
     * Obtiene las propiedades de confiracion para la base activiti bpmn
     *
     */
    @PostConstruct
    protected void init() {
        processEngine = (ProcessEngine) ApplicationContextUtils.getBean("processEngine");
        //processEngine.getProcessEngineConfiguration()
    }

    /**
     * Devuelve {@link ProcessEngine} con los datos de configuracion de
     * activiti.
     *
     * @return {@link ProcessEngine}
     */
    @Override
    public ProcessEngine getProcessEngine() {
        return this.processEngine;
    }

}
