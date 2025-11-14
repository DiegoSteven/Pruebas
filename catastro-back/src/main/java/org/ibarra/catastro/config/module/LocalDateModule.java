package org.ibarra.catastro.config.module;

import com.fasterxml.jackson.databind.module.SimpleModule;

import java.time.LocalDate;

public class LocalDateModule extends SimpleModule {
    public LocalDateModule() {
        addDeserializer(LocalDate.class, new CustomLocalDateDeserializer());
        addSerializer(LocalDate.class, new CustomLocalDateSerializer());
    }
}
