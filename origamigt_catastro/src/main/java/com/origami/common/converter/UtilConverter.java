/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.origami.common.converter;

import jakarta.el.MethodExpression;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UISelectItem;
import jakarta.faces.component.UISelectItems;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.inject.Named;
import org.primefaces.component.autocomplete.AutoComplete;

import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dfcalderio
 */
@Named(value = "utilConverter")
@RequestScoped
public class UtilConverter implements Converter, Serializable {

    @Override
    public Object getAsObject(final FacesContext arg0, final UIComponent arg1, final String objectString) {
        if (objectString == null) {
            return null;
        }
        return fromSelect(arg1, objectString, arg0);
    }

    /**
     * From select.
     *
     * @param currentcomponent the currentcomponent
     * @param objectString     the object string
     * @return the object
     */
    private Object fromSelect(final UIComponent currentcomponent, final String objectString, FacesContext arg0) {
        if (currentcomponent != null && currentcomponent.getClass() != null) {
            if (currentcomponent.getClass() == UISelectItem.class) {
                final UISelectItem item = (UISelectItem) currentcomponent;
                final Object value = item.getValue();
                if (objectString.equals(serialize(value))) {
                    return value;
                }
            }
            if (currentcomponent.getClass() == UISelectItems.class) {
                final UISelectItems items = (UISelectItems) currentcomponent;
                final List<Object> elements = (List<Object>) items.getValue();
                for (final Object element : elements) {
                    if (objectString.equals(serialize(element))) {
                        return element;
                    }
                }
            }
            if (!currentcomponent.getChildren().isEmpty()) {
                for (final UIComponent component : currentcomponent.getChildren()) {
                    final Object result = fromSelect(component, objectString, arg0);
                    if (result != null) {
                        return result;
                    }
                }
            }
            if (currentcomponent.getClass() == AutoComplete.class) {
                try {
                    final AutoComplete items = (AutoComplete) currentcomponent;
                    if (currentcomponent.getClass() == AutoComplete.class) {
                        try {
                            final AutoComplete au = (AutoComplete) currentcomponent;
                            MethodExpression method = au.getCompleteMethod();
                            List<Object> itemsl = (List) method.invoke(arg0.getELContext(), null);
                            if (items != null) {
                                for (Object i : itemsl) {
                                    System.out.println("Item " + i);
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Error " + e.getMessage());
                        }
                    }
                    final Object element = items.getValue();
                    return element;
                } catch (Exception e) {
                    Logger.getLogger(DtoConverter.class.getName()).log(Level.SEVERE, "", e);
                }
            }
//            if (currentcomponent instanceof PickList pickList) {
//                @SuppressWarnings("unchecked")
//                DualListModel<Object> model = (DualListModel<Object>) pickList.getValue();
//
//                return java.util.stream.Stream
//                        .concat(model.getSource().stream(), model.getTarget().stream())
//                        .filter(o -> objectString.equals(serialize(o)))
//                        .findFirst()
//                        .orElse(null);
//            }


            System.out.println("DtoConverter No se encontro el elemento " + objectString + " class " + currentcomponent.getClass());
        }
        return null;
    }

    @Override
    public String getAsString(final FacesContext arg0, final UIComponent arg1, final Object object) {
        return serialize(object);
    }

    /**
     * Serialize.
     *
     * @param object the object
     * @return the string
     */
    private String serialize(final Object object) {
        if (object == null) {
            return null;
        }
        return object.getClass() + "@" + object.hashCode();
    }

}
