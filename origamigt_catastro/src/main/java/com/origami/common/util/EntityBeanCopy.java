/*
 *  Origami Solutions
 */
package com.origami.common.util;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.BeanUtilsBean;
import org.jboss.marshalling.cloner.ClonerConfiguration;
import org.jboss.marshalling.cloner.ObjectCloner;
import org.jboss.marshalling.cloner.ObjectClonerFactory;
import org.jboss.marshalling.cloner.ObjectCloners;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author fernando
 */
public class EntityBeanCopy {

    /**
     *
     * @param source
     * @return
     */
    public static Object clone(Object source) {

        final ObjectClonerFactory clonerFactory = ObjectCloners.getSerializingObjectClonerFactory();
        final ClonerConfiguration configuration = new ClonerConfiguration();
//        configuration.setObjectResolver(new EntityResolver());
        final ObjectCloner cloner = clonerFactory.createCloner(configuration);

        Object result = null;

        try {
            result = cloner.clone(source);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     *
     * @param source
     * @return
     * @throws Exception
     */
    public static List cloneClass(Collection source) throws Exception {
        if (source == null) {
            return null;
        }
        List object = new ArrayList<>();
        Object s1 = null;
        for (Object s : source) {
            try {
                Constructor<?>[] constructors = s.getClass().getConstructors();
                if (constructors != null) {
                    for (Constructor<?> ct : constructors) {
                        Parameter[] parameters = ct.getParameters();
                        if (parameters == null) {
                            parameters = new Parameter[0];
                        }
                        System.out.println("--> " + s.getClass() + " Parametros " + parameters.length);
                        if (parameters.length == 0) {
                            s1 = ct.newInstance();
                            break;
                        }
                    }
                }

//                s1 = s.getClass().getConstructors()[0].newInstance();
                cloneClass(s, s1);
                object.add(s1);
            } catch (Exception ex) {
                Logger.getLogger(EntityBeanCopy.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return object;
    }

    /**
     *
     * @param orig
     * @param dest
     * @throws Exception
     */
    public static void cloneClass(Object orig, Object dest) throws Exception {
        try {
            BeanUtilsBean beanUtilsBean = BeanUtilsBean.getInstance();
            beanUtilsBean.getConvertUtils().register(null, dest.getClass());
            BeanUtils.copyProperties(dest, orig);
        } catch (IllegalAccessException | InvocationTargetException ie) {
            Logger.getLogger(EntityBeanCopy.class.getName()).log(Level.SEVERE, null, ie);
        }
    }

    /**
     *
     * @param <T>
     * @param entity
     * @return
     */
    public static <T> T initializeAndUnproxy(T entity) {

        return entity;
    }

}
