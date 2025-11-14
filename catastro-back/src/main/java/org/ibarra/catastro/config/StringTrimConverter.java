package org.ibarra.catastro.config;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.ibarra.catastro.util.Utils;

@Converter(autoApply = true)
public class StringTrimConverter implements AttributeConverter<String, String> {

    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null) return null;
        String trimmed = attribute.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }


    @Override
    public String convertToEntityAttribute(String dbData) {
        if (Utils.isNotEmptyString(dbData)) {
            return dbData.trim();
        } else {
            return dbData;
        }

    }

}