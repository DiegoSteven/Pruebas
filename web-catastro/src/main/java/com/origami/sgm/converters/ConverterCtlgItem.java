/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.sgm.converters;

import com.modulo.catastro.entities.CtlgItem;
import com.origami.entitymanager.Entitymanager;
import jakarta.el.ELException;
import jakarta.enterprise.inject.spi.CDI;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author dfcalderio
 */
@FacesConverter(value = "ctlgItemConverter", forClass = CtlgItem.class)
public class ConverterCtlgItem implements Converter {

    private Entitymanager manager;

    /**
     * Inicializa la clase y obtiene el Entitymanager para realiza consultas a
     * la base de datos
     */
    public ConverterCtlgItem() {
        try {

            manager = CDI.current().select(Entitymanager.class).get();
        } catch (Exception ex) {
            Logger.getLogger(ConverterCtlgItem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * @param context
     * @param c
     * @param value
     * @return
     */
    @Override
    public Object getAsObject(FacesContext context, UIComponent c, String value) {
        if (value == null || value.isEmpty() == true || value.equals("")) {
            return null;
        }
        try {
            if (value.equals("NaN") || value.equals("null")) {
                return null;
            }
            Long id = Long.parseLong(value);
            CtlgItem item = manager.find(CtlgItem.class, id);
            return item;
        } catch (NullPointerException | ELException | NumberFormatException e) {
            Logger.getLogger(ConverterCtlgItem.class.getName()).log(Level.SEVERE, value, e);
        }
        return null;
    }

    /**
     * @param context
     * @param c
     * @param value
     * @return
     */
    @Override
    public String getAsString(FacesContext context, UIComponent c, Object value) {
        if (value != null) {
            return String.valueOf(((CtlgItem) value).getOrden());
        } else {
            return null;
        }
    }

    /**
     * @return
     */
    public Entitymanager getManager() {
        return manager;
    }

    /**
     * @param manager
     */
    public void setManager(Entitymanager manager) {
        this.manager = manager;
    }

}
