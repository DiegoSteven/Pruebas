package org.ibarra.catastro.config;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import org.ibarra.catastro.entity.CatPredioEdificacion;

import java.io.IOException;

public class CatPredioEdificacionDeserializer extends JsonSerializer<CatPredioEdificacion> {


    @Override
    public void serialize(CatPredioEdificacion edificacion, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeStartObject();
        jsonGenerator.writeStringField("id", edificacion.getId().toString());
        jsonGenerator.writeStringField("noEdificacion", edificacion.getNoEdificacion().toString());
        jsonGenerator.writeEndObject();
    }
}
