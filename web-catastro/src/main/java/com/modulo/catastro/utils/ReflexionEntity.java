/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.modulo.catastro.utils;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.sql.Timestamp;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * @author Angel Navarro
 */
public class ReflexionEntity implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Busca la clave primaria de la Clase lo busca por la anotación
     * <p>
     * Obtiene el valor del id de la {@code entity}
     *
     * @param entity Clase a obtener a el id
     * @return Valor del campo
     */
    public static Object getIdFromEntity(Object entity) {
        if (entity != null) {
            Field fiel[] = entity.getClass().getDeclaredFields();
            for (Field f : fiel) {
                if (f.getName().equals("id")) {
                    try {
                        f.setAccessible(true);
                        Object value = f.get(entity);
                        if (value != null) {
                            return f.get(entity);
                        } else {
                            return null;
                        }
                    } catch (IllegalArgumentException | IllegalAccessException ex) {
                        Logger.getLogger(ReflexionEntity.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }
        return null;
    }

    /**
     * Compara si existe la annotation de tipo class.
     *
     * @param field campoAsoc a verificar la annotation.
     * @param clazz Id.class
     * @return true si esta presente la annotation caso contrario false.
     */
    @SuppressWarnings({"rawtypes", "unchecked"})
    public static Boolean isAnnotationType(Field field, Class clazz) {
        return field.isAnnotationPresent(clazz);
    }

    /**
     * @param <T>
     * @param e
     * @param campo
     * @return
     */
    @SuppressWarnings("unchecked")
    public static <T> T getCampo(T e, String campo) {
        try {
            Field campoAsoc = e.getClass().getDeclaredField(campo);
            campoAsoc.setAccessible(true);
            Object l = campoAsoc.get(e);
            if (l != null) {
                return (T) l;
            }
        } catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException ex) {
            Logger.getLogger(ReflexionEntity.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    /**
     * Buscar en {@code e} el campo que se le pasa como parametro {@code campo}
     * y se setea el valor {@code value},
     *
     * @param e     Entity.
     * @param campo Campo al que de se va realizar El cambio del valor
     * @param value Valor que se asignara al campo.
     * @return true cuando el cambio se realizo correctamente caso contrario
     * false.
     */
    public static Boolean setCampo(Object e, String campo, Object value) {
        try {
            Field campoAsoc = e.getClass().getDeclaredField(campo);
            campoAsoc.setAccessible(true);
            if (value == null) {
                campoAsoc.set(e, value);
            } else {
                if (campoAsoc.getType() == value.getClass()) {
                    campoAsoc.set(e, value);
                } else {
                    if (value.getClass().equals(Timestamp.class)) {
                        campoAsoc.set(e, new Date(((Timestamp) value).getTime()));
                    } else {
                        campoAsoc.set(e, ReflexionEntity.getIdFromEntity(value));
                    }
                }
            }
            return true;
        } catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException ex) {
            Logger.getLogger(ReflexionEntity.class.getName()).log(Level.SEVERE, campo + " " + e.getClass().getName(), ex);
        }
        return false;
    }

    /**
     * @param obj
     * @param nameField
     * @return
     */
    @SuppressWarnings({"rawtypes", "unused"})
    public static Object getValueObject(Object obj, String nameField, boolean usedGet) {
        Field fieldT = null;
        Class clazz = obj.getClass();
        Class clazzPrev = null;
        Object dt = obj;
        Object dtPrev = null;
        String maneFM = null;
        String methodName = null;
        try {
            if (nameField.contains(".")) {
                String[] split = nameField.split("\\.");
                int count = 0;
                int size = split.length;
                size--;
                for (String sp : split) {
                    count++;
                    maneFM = sp;
                    if (clazz == null) {
                        return null;
                    }
                    fieldT = clazz.getDeclaredField(sp);
                    if (size > 0) {
                        fieldT.setAccessible(true);
                        dt = fieldT.get(dt);
                    }
                    if (fieldT.getType().equals(Collection.class)
                            || fieldT.getType().equals(List.class)) {
                        ParameterizedType ct = (ParameterizedType) fieldT.getGenericType();
                        clazz = (Class) ct.getActualTypeArguments()[0];
                    } else {
                        clazz = fieldT.getType();
                    }
                    if (count <= (split.length - 1)) {
                        clazzPrev = fieldT.getType();
                        fieldT.setAccessible(true);
                        dtPrev = fieldT.get(dtPrev);
                    }
                    size--;
                }
                if (usedGet) {
                    String s1 = maneFM.substring(0, 1).toUpperCase();
                    methodName = "get" + s1 + maneFM.substring(1);
                    Method metd = clazzPrev.getMethod(methodName);
                    if (metd != null && dtPrev != null) {
                        metd.setAccessible(true);
                        return metd.invoke(dtPrev);
                    } else {
                        return null;
                    }
                } else {
                    fieldT.setAccessible(true);
                    return fieldT.get(dt);
                }
            } else {
                maneFM = nameField;
                if (usedGet) {
                    String s1 = maneFM.substring(0, 1).toUpperCase();
                    methodName = "get" + s1 + maneFM.substring(1);
                    Method metd = clazz.getMethod(methodName);
                    if (metd != null) {
                        metd.setAccessible(true);
                        return metd.invoke(obj);
                    } else {
                        return null;
                    }
                } else {
                    Field df = clazz.getDeclaredField(nameField);
                    df.setAccessible(true);
                    return df.get(obj);
                }
            }
        } catch (NoSuchFieldException | SecurityException | IllegalArgumentException | IllegalAccessException e) {
            Logger.getLogger(ReflexionEntity.class.getName()).log(Level.SEVERE, null, e);
            System.out.println("Buscando por nombre de metodo:: " + methodName + " object en " + dt);
        } catch (NoSuchMethodException | InvocationTargetException ex) {
            Logger.getLogger(ReflexionEntity.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("Buscando por nombre de metodo:: " + methodName + " object " + dt);
        }
        return null;
    }


    /**
     * @param aClass
     * @param fieldWithAnnotation
     * @return
     */
    public static List<Field> getFields(Class aClass, Class... fieldWithAnnotation) {
        try {
            List<Field> asList = Arrays.asList(aClass.getDeclaredFields());
            if (fieldWithAnnotation == null) {
                List<Field> asList1 = Arrays.asList(aClass.getDeclaredFields());
                List<Field> filter = asList1.stream().filter(c -> (!c.getName().contains("$$_") || c.getName() != null)
                        || ((!c.getName().contains("pcField") || !c.getName().contains("pcState"))
                        || (!c.getName().contains("pcPCSup") || !c.getName().contains("serialVersionUID")))
                        || (!c.getName().contains("methods") || !c.getName().contains("handler"))
                        || (!c.getName().contains("filter_signature") || !c.getName().contains("pcInherited"))
                        || !c.getName().contains("pcDetached")).collect(Collectors.toList());
                return filter;
            } else {
                List<Field> result = new ArrayList<>(asList.size());
                asList.forEach((Field f) -> {
                    for (Class annotation : fieldWithAnnotation) {
                        if (f.isAnnotationPresent(annotation)) {
                            result.add(f);
                        }
                    }
                });
                return result;
            }
        } catch (SecurityException e) {
            return null;
        }
    }
}