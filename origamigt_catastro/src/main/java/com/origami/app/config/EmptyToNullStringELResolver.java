/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.app.config;

import jakarta.el.ELContext;
import jakarta.el.ELResolver;

/**
 *
 * @author ANGEL NAVARRO
 */
public class EmptyToNullStringELResolver extends ELResolver {

    /**
     *
     * @param context
     * @param base
     * @return
     */
    @Override
    public Class<?> getCommonPropertyType(ELContext context, Object base) {
        return String.class;
    }

//    /**
//     *
//     * @param context
//     * @param value
//     * @param targetType
//     * @return
//     */
//    public Object convertToType(ELContext context, Object value, Class<?> targetType) {
//        if (value == null && targetType == String.class) {
//            context.setPropertyResolved(true);
//        }
//
//        return value;
//    }

//    /**
//     *
//     * @param context
//     * @param base
//     * @return
//     */
//    @Override
//    public Iterator<FeatureDescriptor> getFeatureDescriptors(ELContext context, Object base) {
//        return null;
//    }

    /**
     *
     * @param context
     * @param base
     * @param property
     * @return
     */
    @Override
    public Class<?> getType(ELContext context, Object base, Object property) {
        return null;
    }

    /**
     *
     * @param context
     * @param base
     * @param property
     * @return
     */
    @Override
    public Object getValue(ELContext context, Object base, Object property) {
        return null;
    }

    /**
     *
     * @param context
     * @param base
     * @param property
     * @return
     */
    @Override
    public boolean isReadOnly(ELContext context, Object base, Object property) {
        return true;
    }

    /**
     *
     * @param context
     * @param base
     * @param property
     * @param value
     */
    @Override
    public void setValue(ELContext context, Object base, Object property, Object value) {
        // NOOP.
    }

}
