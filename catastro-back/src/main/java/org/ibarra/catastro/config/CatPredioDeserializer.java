package org.ibarra.catastro.config;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import org.ibarra.catastro.entity.CatPredio;

import java.io.IOException;

public class CatPredioDeserializer extends JsonSerializer<CatPredio> {


    @Override
    public void serialize(CatPredio catPredio, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.writeStartObject();
        jsonGenerator.writeStringField("id", catPredio.getId().toString());
        jsonGenerator.writeStringField("claveCat", catPredio.getClaveCat());
        jsonGenerator.writeStringField("numPredio", catPredio.getNumPredio().toString());
        jsonGenerator.writeEndObject();
    }
}
