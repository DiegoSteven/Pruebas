package org.ibarra.catastro.config.module;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CustomLocalDateDeserializer extends JsonDeserializer<LocalDate> {

    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public LocalDate deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String date = p.getText();
        if (date == null) {
            return null;
        }
        if (date.length() > 10) {
            formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            if (date.length() > 19) {
                formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
            }
        }
        try {
            return LocalDate.parse(date, formatter);
        } catch (Exception e) {
            formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            System.out.println("Sin horas");
            return LocalDate.parse(date, formatter);
        }
    }
}
