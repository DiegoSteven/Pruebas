package com.modulo.catastro.converter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.inject.Named;

import java.io.Serializable;

/**
 * Exposes {@link DtoConverter} as a CDI bean so it can be referenced in Facelets with
 * #{utilConverter}. Many legacy views expect a converter bean instead of a converter ID.
 */
@Named("utilConverter")
@ApplicationScoped
public class UtilConverter implements Converter<Object>, Serializable {

    private static final long serialVersionUID = 1L;

    private final DtoConverter delegate = new DtoConverter();

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        return delegate.getAsObject(context, component, value);
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        return delegate.getAsString(context, component, value);
    }
}
