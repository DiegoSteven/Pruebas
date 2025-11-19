/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.util;

import java.io.Serializable;

/**
 *
 * @author AngelNavarro
 */
public class DataBaseParameters implements Serializable {

    private String driverClass;
    private String url;
    private String userName;
    private String password;
    private int minPoolSize = 1;
    private int maxPoolSize = 1;
    private int maxIdleTime = 1;
    private static final long serialVersionUDI = 1L;
    
    /**
     *
     */
    public DataBaseParameters() {
        
    }
    
    /**
     *
     * @param driverClass
     * @param url
     * @param userName
     * @param password
     */
    public DataBaseParameters(String driverClass, String url, String userName, String password) {
        this.driverClass = driverClass;
        this.url = url;
        this.userName = userName;
        this.password = password;
    }
    
    /**
     *
     * @return
     */
    public String getDriverClass() {
        return driverClass;
    }

    /**
     *
     * @param driverClass
     */
    public void setDriverClass(String driverClass) {
        this.driverClass = driverClass;
    }

    /**
     *
     * @return
     */
    public String getUrl() {
        return url;
    }

    /**
     *
     * @param url
     */
    public void setUrl(String url) {
        this.url = url;
    }

    /**
     *
     * @return
     */
    public String getUserName() {
        return userName;
    }

    /**
     *
     * @param userName
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     *
     * @return
     */
    public String getPassword() {
        return password;
    }

    /**
     *
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     *
     * @return
     */
    public int getMinPoolSize() {
        return minPoolSize;
    }

    /**
     *
     * @param minPoolSize
     */
    public void setMinPoolSize(int minPoolSize) {
        this.minPoolSize = minPoolSize;
    }

    /**
     *
     * @return
     */
    public int getMaxPoolSize() {
        return maxPoolSize;
    }

    /**
     *
     * @param maxPoolSize
     */
    public void setMaxPoolSize(int maxPoolSize) {
        this.maxPoolSize = maxPoolSize;
    }

    /**
     *
     * @return
     */
    public int getMaxIdleTime() {
        return maxIdleTime;
    }

    /**
     *
     * @param maxIdleTime
     */
    public void setMaxIdleTime(int maxIdleTime) {
        this.maxIdleTime = maxIdleTime;
    }
    
}
