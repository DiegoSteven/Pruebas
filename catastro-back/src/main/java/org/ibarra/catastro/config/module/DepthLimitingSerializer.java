package org.ibarra.catastro.config.module;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;

public class DepthLimitingSerializer extends StdSerializer<Object> {
    private int MAX_DEPTH = 6;
    private final ThreadLocal<Integer> currentDepth = ThreadLocal.withInitial(() -> 0);

    // Constructor necesario
    public DepthLimitingSerializer(Integer maxDepth){
        super(Object.class);
        MAX_DEPTH = maxDepth;
    }

    @Override
    public void serialize(Object value, JsonGenerator gen, SerializerProvider provider)
            throws IOException {

        int depth = currentDepth.get();
        if (depth >= MAX_DEPTH) {
            gen.writeNull();
            return;
        }

        currentDepth.set(depth + 1);
        try {
            provider.defaultSerializeValue(value, gen);
        } finally {
            currentDepth.set(depth);
        }
    }

    @Override
    public Class<Object> handledType() {
        return super.handledType();
    }
}
