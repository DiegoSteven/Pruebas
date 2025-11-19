/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.util;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.net.URL;
import java.net.URLDecoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import org.hibernate.collection.internal.PersistentBag;

/**
 *
 * @author Angel Navarro
 */
public class ReflexionEntity implements Serializable {

    /**
     *
     */
    private static final long serialVersionUID = 1L;


    /**
     * Busca la clave primaria de la Clase lo busca por la anotación {@link Id}
     *
     * @param entry Clase a obtener a el id new DiarioGeneral(1L);
     * @return com.example.Usuario:1:java.lang.Long
     */
    public static String getIdEntity(Object entry) {
        Object entity = null;
        if (entry instanceof PersistentBag) {
            PersistentBag bag = (PersistentBag) entry;
            if (bag.size() > 0) {
                entity = bag.get(0);
            }
        } else {
            entity = entry;
        }

        if (entity != null) {
            String packages = entity.getClass().getPackage().getName().concat(".");
            String name = entity.getClass().getSimpleName();
            Field fiel[] = entity.getClass().getDeclaredFields();
            for (Field f : fiel) {
                if (isAnnotationType(f, Id.class)) {
                    try {
                        f.setAccessible(true);
                        Object value = f.get(entity);
                        if (value != null) {
                            return packages.concat(name).concat(":").concat(value.toString()).concat(":")
                                    .concat(value.getClass().getName());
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
     *
     * @param type
     * @param value
     * @return
     */
    @SuppressWarnings("rawtypes")
    public static Object instanceConsString(String type, String value) {
        Object obj = null;
        try {
            Class clazz = Class.forName(type);

            for (java.lang.reflect.Constructor con : clazz.getConstructors()) {
                for (Class parameterType : con.getParameterTypes()) {
                    if (parameterType.equals(String.class)) {
                        if (con.getParameterTypes().length == 1) {
                            obj = con.newInstance(value);
                            break;
                        }
                    }
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException
                | SecurityException | InvocationTargetException e) {
            return null;
        }
        return obj;
    }

    /**
     * Busca la clave primaria de la Clase lo busca por la anotación {@link Id}
     *
     * Obtiene el valor del id de la {@code entity}
     *
     * @param entity Clase a obtener a el id
     * @return Valor del campo
     */
    public static Object getIdFromEntity(Object entity) {
        if (entity != null) {
            Field fiel[] = entity.getClass().getDeclaredFields();
            for (Field f : fiel) {
                if (isAnnotationType(f, Id.class)) {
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
     * Compara le annotation de tipo string.
     *
     * @param field Campo a comparar la annotation.
     * @param annotation Annotation ejemplo: "@javax.persistence.Id()"
     * @return true si esta presente la annotation caso contrario false.
     */
    public static Boolean isAnnotationType(Field field, String annotation) {
        Annotation anotacion[] = field.getAnnotations();
        for (Annotation anot : anotacion) {
            if (anot.toString().equals(annotation)) {
                return true;
            }
        }
        return false;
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
     *
     * @param entity
     * @param annotation
     * @return
     */
    public static String isAnnotationTypeObjects(Object entity, String annotation) {
        if (entity != null) {
            Field fiel[] = entity.getClass().getDeclaredFields();
            for (Field f : fiel) {
                if (isAnnotationType(f, annotation)) {
                    return f.getName();
                }
            }
        }
        return null;
    }

    /**
     *
     * @param field
     * @param anotacion
     * @return
     */
    public static Boolean isAnnotationType(Field field, Annotation anotacion) {
        Annotation anotacions[] = field.getAnnotations();
        for (Annotation anot : anotacions) {
//            if (anot instanceof Id) {
            if (anot == anotacion) {
                return true;
            }
        }
        return false;
    }

    /**
     *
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
     * @param e Entity.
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
     *
     * @param entity
     * @return
     */
    @SuppressWarnings("rawtypes")
    public static String getNameIdEntity(Class entity) {
        if (entity != null) {
            Field fiel[] = entity.getDeclaredFields();
            for (Field f : fiel) {
                if (isAnnotationType(f, Id.class)) {
                    try {
                        return f.getName();
                    } catch (IllegalArgumentException ex) {
                        Logger.getLogger(ReflexionEntity.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }
        return null;
    }

    /**
     *
     * @param type
     * @param value
     * @return
     */
    @SuppressWarnings("rawtypes")
    public static Object instanceConsString(Class type, String value) {
        Object obj = null;
        try {
            Class clazz = type;
            if (type.equals(int.class)) {
                clazz = Integer.class;
            } else if (type.equals(short.class)) {
                clazz = Short.class;
            } else if (type.equals(long.class)) {
                clazz = Long.class;
            } else if (type.equals(double.class)) {
                clazz = Double.class;
            } else if (type.equals(float.class)) {
                clazz = Float.class;
            } else if (type.equals(boolean.class)) {
                clazz = Boolean.class;
            }
            for (java.lang.reflect.Constructor con : clazz.getConstructors()) {
                for (Class parameterType : con.getParameterTypes()) {
                    if (parameterType.equals(String.class)) {
                        if (con.getParameterTypes().length == 1) {
                            obj = con.newInstance(value);
                            break;
                        }
                    }
                }
            }
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | SecurityException | InvocationTargetException e) {
            return null;
        }
        return obj;
    }

    /**
     *
     * @param clazz1
     * @param nameField
     * @return
     */
    @SuppressWarnings({"rawtypes"})
    public static Object getTypeObject(Class clazz1, String nameField) {
        if (clazz1 == null || nameField == null) {
            return Object.class;
        }

        Class clazz = clazz1;
        
        try {
            if (nameField.contains(".")) {
                return processNestedFields(clazz, nameField);
            } 
            return clazz.getDeclaredField(nameField).getGenericType();
            
        } catch (NoSuchFieldException | SecurityException e) {
            try {
                // Intentar obtener por método getter
                return getTypeByGetter(clazz, nameField);
            } catch (Exception ex) {
                Logger.getLogger(ReflexionEntity.class.getName())
                      .log(Level.SEVERE, "Error getting type for field: " + nameField, ex);
                return String.class;
            }
        }
    }

    @SuppressWarnings({"rawtypes"})
    private static Object processNestedFields(Class initialClass, String fieldPath) throws NoSuchFieldException {
        Class currentClass = initialClass;
        String[] fieldNames = fieldPath.split("\\.");
        Field currentField = null;

        for (String fieldName : fieldNames) {
            if (currentClass == null) {
                return null;
            }

            currentField = currentClass.getDeclaredField(fieldName);
            
            if (isCollectionType(currentField)) {
                ParameterizedType paramType = (ParameterizedType) currentField.getGenericType();
                currentClass = (Class) paramType.getActualTypeArguments()[0];
            } else {
                currentClass = currentField.getType();
            }
        }
        
        return currentClass;
    }

    private static boolean isCollectionType(Field field) {
        return field.getType().equals(Collection.class) || 
               field.getType().equals(List.class);
    }

    @SuppressWarnings({"rawtypes"})
    private static Object getTypeByGetter(Class clazz, String fieldName) throws NoSuchMethodException {
        String methodName = "get" + fieldName.substring(0, 1).toUpperCase() + 
                           fieldName.substring(1);
        Method method = clazz.getMethod(methodName);
        return method != null ? method.getReturnType() : String.class;
    }

    /**
     *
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
                    if(count <= (split.length - 1)){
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
     *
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