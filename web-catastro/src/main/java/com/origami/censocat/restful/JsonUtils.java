/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.censocat.restful;

import com.fasterxml.jackson.databind.ser.std.BooleanSerializer;
import com.google.gson.*;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Angel Navarro
 */
public class JsonUtils implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Logger LOG = Logger.getLogger(JsonUtils.class.getName());

    private transient Gson gson2;
    private transient GsonBuilder builder;

    /**
     * @param obj
     * @return
     */
    public String generarJson(Object obj) {
        try {
            builder = new GsonBuilder();
            builder.excludeFieldsWithoutExposeAnnotation()
                    .setDateFormat("yyyy-MM-dd")
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    //                    .registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY)
                    .registerTypeAdapter(Boolean.class, new BooleanSerializer(false))
                    .excludeFieldsWithModifiers(Modifier.STATIC)
                    .setPrettyPrinting();
            gson2 = builder.create();
            return gson2.toJson(obj);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar Json.", e);
        }
        return null;
    }

    public String generarJsonWithoutExpose(Object obj) {
        try {
            builder = new GsonBuilder();
            builder.setDateFormat("yyyy-MM-dd HH:mm:ss")
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    //                    .registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY)
                    .registerTypeAdapter(Boolean.class, new BooleanSerializer(false))
                    .excludeFieldsWithModifiers(Modifier.STATIC)
                    .setPrettyPrinting();
            gson2 = builder.create();
            return gson2.toJson(obj);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar Json.", e);
        }
        return null;
    }

    /**
     * @param json
     * @param field
     * @return
     */
    public String getElementFromJson(String json, String field) {
        try {
            builder = new GsonBuilder();
            builder.excludeFieldsWithoutExposeAnnotation()
                    .setDateFormat("yyyy-MM-dd")
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    //                    .registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY)
                    .registerTypeAdapter(Boolean.class, new BooleanSerializer(false))
                    .excludeFieldsWithModifiers(Modifier.STATIC)
                    .setPrettyPrinting();
            gson2 = builder.create();
            JsonObject fromJson = gson2.fromJson(json, JsonObject.class);
            try {
                System.out.println("Get field data json >> " + field);
                return fromJson.get(field).toString();
            } catch (Exception e) {
                return null;
            }
        } catch (JsonSyntaxException e) {
            LOG.log(Level.SEVERE, "Json to Object", e);
        }
        return null;
    }

    /**
     * @param <T>
     * @param json
     * @param clazz
     * @return
     */
    public <T> T jsonToObject(String json, Class<T> clazz) {
        try {
            builder = new GsonBuilder();
            builder.excludeFieldsWithoutExposeAnnotation()
                    .setDateFormat("yyyy-MM-dd")
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    .setLongSerializationPolicy(LongSerializationPolicy.DEFAULT)
                    //                    .registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY)
                    .registerTypeAdapter(Boolean.class, new BooleanSerializer(false))
                    .excludeFieldsWithModifiers(Modifier.STATIC)
                    .setPrettyPrinting();
            gson2 = builder.create();
            return gson2.fromJson(json, clazz);
        } catch (JsonSyntaxException e) {
            LOG.log(Level.SEVERE, "Json to Object", e);
        }
        return null;
    }

    /**
     * @param obj
     * @return
     */
    public String generarJsonStaticModel(Object obj) {
        try {
            builder = new GsonBuilder();
            builder.excludeFieldsWithoutExposeAnnotation()
                    .setDateFormat("yyyy-MM-dd")
                    .setPrettyPrinting();
            gson2 = builder.create();
            return gson2.toJson(obj);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Generar Json.", e);
        }
        return null;
    }

    /**
     * @param <T>
     * @param json
     * @param clazz
     * @return
     */
    public <T> T jsonToObjectStaticModel(String json, Class<T> clazz) {
        try {
            builder = new GsonBuilder();
            builder.excludeFieldsWithoutExposeAnnotation()
                    .setDateFormat("yyyy-MM-dd")
                    .setPrettyPrinting();
            gson2 = builder.create();
            return gson2.fromJson(json, clazz);
        } catch (JsonSyntaxException e) {
            LOG.log(Level.SEVERE, "Json to Object", e);
        }
        return null;
    }

}
