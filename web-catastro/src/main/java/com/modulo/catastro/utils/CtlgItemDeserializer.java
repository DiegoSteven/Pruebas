package com.modulo.catastro.utils;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.modulo.catastro.entities.CtlgItem;

import java.io.IOException;

public class CtlgItemDeserializer extends JsonDeserializer<CtlgItem> {

    @Override
    public CtlgItem deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        if (p.getCurrentToken() == JsonToken.VALUE_NUMBER_INT) {
            Long id = p.getLongValue();
            CtlgItem item = new CtlgItem();
            item.setId(id);
            return item;
        }
        if (p.getCurrentToken() == JsonToken.VALUE_STRING) {
            String value = p.getValueAsString();
            CtlgItem item = new CtlgItem();
            item.setId(Utils.numberRandom(false).longValue());
            item.setCodename(value);
            item.setValor(value);
            return item;
        }
        if (p.getCurrentToken() == JsonToken.VALUE_TRUE || p.getCurrentToken() == JsonToken.VALUE_FALSE) {
            String value = p.getValueAsString();
            CtlgItem item = new CtlgItem();
            item.setId(Utils.numberRandom(false).longValue());
            item.setCodename(value);
            item.setValor(value);
            return null;
        }
        return ctxt.readValue(p, CtlgItem.class);
    }

}
