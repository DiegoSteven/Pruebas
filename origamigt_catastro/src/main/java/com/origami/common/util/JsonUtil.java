/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.util;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.LongSerializationPolicy;
import com.origami.common.annot.GsonExcludeField;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.logging.Level;
import java.util.logging.Logger;
import jakarta.persistence.Transient;

/**
 *
 * @author AngelNavarro
 */
public class JsonUtil implements Serializable {

    private transient Gson gson2;
    private transient GsonBuilder builder;
    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(JsonUtil.class.getName());

    /**
     *
     * @param obj
     * @return
     */
    public String toJson(Object obj) {
        try {
            builder = new GsonBuilder();
            builder.excludeFieldsWithoutExposeAnnotation()
                    .setDateFormat("yyyy-MM-dd")
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    .registerTypeAdapter(Boolean.class, new BooleanSerializer())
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
     *
     * @param jsonVal
     * @param className
     * @return
     * @throws IOException
     */
    public Object fromJson(String jsonVal, Class className) throws IOException {
        try {
            builder = new GsonBuilder();
            builder.excludeFieldsWithoutExposeAnnotation()
                    .setDateFormat("yyyy-MM-dd")
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    .setLongSerializationPolicy(LongSerializationPolicy.DEFAULT)
                    //                    .registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY)
                    .registerTypeAdapter(Boolean.class, new BooleanSerializer())
                    .excludeFieldsWithModifiers(Modifier.STATIC)
                    .setPrettyPrinting();
            gson2 = builder.create();
            return gson2.fromJson(jsonVal, className);
        } catch (JsonSyntaxException e) {
            LOG.log(Level.SEVERE, "Json to Object", e);
        }
        return null;
    }

    public Object fromJsonWithoutExpose(String jsonVal, Class className) throws IOException {
        try {
            builder = new GsonBuilder();
            builder.setDateFormat("yyyy-MM-dd")
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    .setLongSerializationPolicy(LongSerializationPolicy.DEFAULT)
                    //                    .registerTypeAdapterFactory(HibernateProxyTypeAdapter.FACTORY)
                    .registerTypeAdapter(Boolean.class, new BooleanSerializer())
                    .excludeFieldsWithModifiers(Modifier.STATIC)
                    .setPrettyPrinting();
            gson2 = builder.create();
            return gson2.fromJson(jsonVal, className);
        } catch (JsonSyntaxException e) {
            LOG.log(Level.SEVERE, "Json to Object", e);
        }
        return null;
    }

    /**
     *
     * @param value
     * @return
     */
    public String toJsonNotSerializeNulls(Object value) {
        try {
            if (value == null) {
                return null;
            }
            GsonBuilder builder = new GsonBuilder();
            builder.excludeFieldsWithModifiers(Modifier.STATIC, Modifier.FINAL, Modifier.TRANSIENT);
            // Excluimos los campos que sean del mismo tipo de la clase a serializar
            // para evitar ciclo infinito
            builder.setExclusionStrategies(new ExclusionStrategy() {
                @Override
                public boolean shouldSkipField(FieldAttributes f) {
//                    System.out.println(" f " + f.getName() + " " + f.getAnnotation(GsonExcludeField.class));
                    if (f.getAnnotation(GsonExcludeField.class) != null || f.getAnnotation(Transient.class) != null) {
                        return true;
                    } else {
                        return f.getDeclaredType().equals(value.getClass());
                    }
                }

                @Override
                public boolean shouldSkipClass(Class<?> clazz) {
                    return false;
//                    return clazz.equals(value.getClass());
                }
            }).disableInnerClassSerialization()
                    .setPrettyPrinting().
                    setDateFormat("yyyy-MM-dd HH:mm:ss");
            Gson gson = builder.create();
            return gson.toJson(value);
        } catch (Exception e) {
            Logger.getLogger(JsonUtil.class.getName()).log(Level.SEVERE, "toJsonNotSerializeNulls", e);
        }
        return null;
    }

}
