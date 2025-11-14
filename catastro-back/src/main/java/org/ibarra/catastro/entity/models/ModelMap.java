/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.ibarra.catastro.entity.models;

import jakarta.persistence.Transient;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Angel Navarro
 * @Date 11/06/2016
 */
public abstract class ModelMap {

    /**
     *
     */
    @Transient
    protected Map<String, Object> transients = new HashMap<>();

    /**
     *
     * @return
     */
    public Map<String, Object> getTransients() {
        if (transients == null) {
            setTransients(new HashMap<>());
        }
        return transients;
    }

    /**
     *
     * @param transients
     */
    public void setTransients(Map<String, Object> transients) {
        this.transients = transients;
    }

    /**
     *
     * @param key
     * @param value
     */
    public void add(String key, Object value) {
        transients.put(key, value);
    }

    /**
     *
     * @param <T>
     * @param key
     * @return
     */
    public <T> T get(String key) {
        return (T) transients.get(key);
    }

}
