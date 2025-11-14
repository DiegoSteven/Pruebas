package com.modulo.catastro.converter;

import jakarta.el.MethodExpression;
import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UISelectItem;
import jakarta.faces.component.UISelectItems;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.persistence.Id;
import org.primefaces.component.autocomplete.AutoComplete;
import org.primefaces.component.picklist.PickList;
import org.primefaces.model.DualListModel;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Stream;

@FacesConverter(value = "dtoConverter")
public class DtoConverter implements Converter {

    private static final Logger LOG = Logger.getLogger(DtoConverter.class.getName());

    @Override
    public Object getAsObject(final FacesContext ctx, final UIComponent comp, final String value) {
        if (value == null || value.isEmpty()) return null;
        return fromSelect(comp, value, ctx);
    }

    private Object fromSelect(final UIComponent current, final String objectString, FacesContext ctx) {
        if (current == null) return null;

        if (current.getClass() == UISelectItem.class) {
            final UISelectItem item = (UISelectItem) current;
            final Object val = item.getValue();
            if (objectString.equals(serialize(val))) return val;
        }

        if (current.getClass() == UISelectItems.class) {
            final UISelectItems items = (UISelectItems) current;
            Object raw = items.getValue();
            if (raw instanceof List<?> list) {
                for (final Object element : list) {
                    if (objectString.equals(serialize(element))) return element;
                }
            }
        }

        if (current instanceof PickList pickList) {
            @SuppressWarnings("unchecked")
            DualListModel<Object> model = (DualListModel<Object>) pickList.getValue();
            return Stream.concat(model.getSource().stream(), model.getTarget().stream())
                    .filter(o -> objectString.equals(serialize(o)))
                    .findFirst()
                    .orElse(null);
        }

        if (current.getClass() == AutoComplete.class) {
            try {
                final AutoComplete ac = (AutoComplete) current;
                MethodExpression method = ac.getCompleteMethod();
                if (method != null) {
                    @SuppressWarnings("unchecked")
                    List<Object> list = (List<Object>) method.invoke(ctx.getELContext(), (Object[]) null);
                    if (list != null) {
                        for (Object element : list) {
                            if (objectString.equals(serialize(element))) return element;
                        }
                    }
                }
                final Object element = ac.getValue();
                if (element != null && objectString.equals(serialize(element))) return element;
            } catch (Exception e) {
                LOG.log(Level.SEVERE, "Error en AutoComplete de DtoConverter", e);
            }
        }

        if (!current.getChildren().isEmpty()) {
            for (final UIComponent child : current.getChildren()) {
                final Object result = fromSelect(child, objectString, ctx);
                if (result != null) return result;
            }
        }

        LOG.fine(() -> "DtoConverter: no se encontró el elemento " + objectString + " en " + current.getClass());
        return null;
    }

    @Override
    public String getAsString(final FacesContext ctx, final UIComponent comp, final Object value) {
        return serialize(value);
    }

    /**
     * Convierte el objeto a un ID estable para JSF.
     */
    private String serialize(final Object object) {
        return getIdEntity(object);
    }

    /**
     * === AQUÍ ESTÁ LO QUE TE FALTABA ===
     * Devuelve el ID de la entidad como String:
     * - Busca método anotado con @Id
     */
    public static String getIdEntity(Object entity) {
        if (entity == null) return null;
        try {
            Class<?> clazz = entity.getClass();

            // Si es proxy de Hibernate, usa la superclase para inspección (sin depender de Hibernate)
            if (clazz.getName().contains("HibernateProxy") && clazz.getSuperclass() != null) {
                clazz = clazz.getSuperclass();
            }

            // 1) Método con @Id
            for (Method m : clazz.getMethods()) {
                if (m.isAnnotationPresent(Id.class)) {
                    Object id = m.invoke(entity);
                    return id != null ? String.valueOf(id) : null;
                }
            }

            // 2) Campo con @Id
            for (Field f : clazz.getDeclaredFields()) {
                if (f.isAnnotationPresent(Id.class)) {
                    f.setAccessible(true);
                    Object id = f.get(entity);
                    return id != null ? String.valueOf(id) : null;
                }
            }

            // 3) Getter convencional getId()
            try {
                Method getId = clazz.getMethod("getId");
                Object id = getId.invoke(entity);
                if (id != null) return String.valueOf(id);
            } catch (NoSuchMethodException ignore) { /* pasa al siguiente */ }

            // 4) Campo "id"
            try {
                Field fid = clazz.getDeclaredField("id");
                fid.setAccessible(true);
                Object id = fid.get(entity);
                if (id != null) return String.valueOf(id);
            } catch (NoSuchFieldException ignore) { /* último intento fallido */ }

            // Fallback: evita nulls (no ideal; mejor asegurar que tus entidades tengan @Id o getId)
            return entity.toString();
        } catch (Exception e) {
            Logger.getLogger(DtoConverter.class.getName()).log(Level.SEVERE, "No se pudo obtener el ID de la entidad", e);
            return null;
        }
    }
}
