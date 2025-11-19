/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.util;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.component.visit.VisitCallback;
import jakarta.faces.component.visit.VisitContext;
import jakarta.faces.component.visit.VisitResult;

/**
 * Implementacion para la validar el ingreso de datos en un componente
 * cualquiera
 *
 * @author dfcalderio
 */
public class ValidField implements VisitCallback {

    private int invalidFields;
    private int validFields;

    /**
     *
     */
    public ValidField() {
        this.invalidFields = 0;
        this.validFields = 0;
    }

    /**
     *
     * @param context
     * @param component
     * @return
     */
    @Override
    public VisitResult visit(VisitContext context, UIComponent component) {
        if (component instanceof UIInput) {
            UIInput input = (UIInput) component;
            if (input.isValid()) {
                validFields++;
            } else {
                invalidFields++;
            }
        }
        return VisitResult.ACCEPT;

    }

    /**
     *
     * @return
     */
    public int getInvalidFields() {
        return invalidFields;
    }

    /**
     *
     * @return
     */
    public int getValidFields() {
        return validFields;
    }

}
