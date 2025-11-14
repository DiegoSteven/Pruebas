/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.censocat;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.*;

/**
 * Datos de conexion hacia la base documental.
 *
 * @author Fernando
 */
@Singleton
@TransactionAttribute(TransactionAttributeType.SUPPORTS)
@Lock(LockType.READ)
public class OmegaConfigs {

    //    @Resource
    private String dburl, dburlTemp;
    //    @Resource
    private String dbuser, dbuserTemp;
    //    @Resource
    private String dbpass, dbpassTemp;
    //    @Resource
    private String tableName = "archivos.doc_file", tableNameTemp;

    @PostConstruct
    public void init() {
//        dburl = SisVars.ccUrl;
//        dbuser = SisVars.ccUserName;
//        dbpass = SisVars.ccPassword;

    }


    /**
     * @return
     */
    public String getTableName() {
        return tableName;
    }

    /**
     * @param tableName
     */
    public void setTableName(String tableName) {
        this.tableName = tableName;
    }


}
