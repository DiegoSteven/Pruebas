/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.managedbeans;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

/**
 *
 * @author Angel Navarro
 */
@FacesValidator(value = "dateValidator")
public class validarFecha implements Validator {

    /**
     *
     * @param context
     * @param component
     * @param value
     * @throws ValidatorException
     */
    @Override
    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        if (value == null) {
            return;
        }
        try {
            SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy");
            String dateVal = f.format(value);
            f.parse(dateVal);
        } catch (ParseException e) {
            context.addMessage(null, new FacesMessage("Fecha ingresada incorrecta."));
        }

    }

}
