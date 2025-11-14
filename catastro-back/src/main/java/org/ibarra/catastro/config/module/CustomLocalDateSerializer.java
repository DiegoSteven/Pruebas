package org.ibarra.catastro.config.module;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CustomLocalDateSerializer extends JsonSerializer<LocalDate> {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public void serialize(LocalDate value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        if (value != null) {
            String date = value.toString();
            if (date.length() <= 10) {
                value.atTime(0, 0, 0);
            }

            String formattedDate = value.format(formatter);
            gen.writeString(formattedDate);
        } else {
            gen.writeNull();
        }
    }
}
