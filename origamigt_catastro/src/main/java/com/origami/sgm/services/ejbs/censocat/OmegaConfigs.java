/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.services.ejbs.censocat;

import com.origami.app.config.SisVars;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Lock;
import jakarta.ejb.LockType;
import jakarta.ejb.Singleton;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;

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
    public void init(){
        dburl = SisVars.ccUrl;
        dbuser = SisVars.ccUserName;
        dbpass = SisVars.ccPassword;
        
    }
    
    /**
     *
     * @return
     */
    public String getDburl() {
        if (dburl == null) {
            dburl = SisVars.ccUrl;
        }
        return dburl;
    }

    /**
     *
     * @return
     */
    public String getDbuser() {
        if (dbuser == null) {
            dbuser = SisVars.ccUserName;
        }
        return dbuser;
    }

    /**
     *
     * @return
     */
    public String getDbpass() {
        if (dbpass == null) {
            dbpass = SisVars.ccPassword;
        }
        return dbpass;
    }

    /**
     *
     * @return
     */
    public String getTableName() {
        return tableName;
    }

    /**
     *
     * @param tableName
     */
    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    /**
     *
     * @return
     */
    public String getDburlTemp() {
        return dburlTemp;
    }

    /**
     *
     * @param dburlTemp
     */
    public void setDburlTemp(String dburlTemp) {
        this.dburlTemp = dburlTemp;
    }

    /**
     *
     * @return
     */
    public String getDbuserTemp() {
        return dbuserTemp;
    }

    /**
     *
     * @param dbuserTemp
     */
    public void setDbuserTemp(String dbuserTemp) {
        this.dbuserTemp = dbuserTemp;
    }

    /**
     *
     * @return
     */
    public String getDbpassTemp() {
        return dbpassTemp;
    }

    /**
     *
     * @param dbpassTemp
     */
    public void setDbpassTemp(String dbpassTemp) {
        this.dbpassTemp = dbpassTemp;
    }

    /**
     *
     * @return
     */
    public String getTableNameTemp() {
        return tableNameTemp;
    }

    /**
     *
     * @param tableNameTemp
     */
    public void setTableNameTemp(String tableNameTemp) {
        this.tableNameTemp = tableNameTemp;
    }

}
