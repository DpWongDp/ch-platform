package com.sn.platform.framework.common.util.json.databind;

import cn.hutool.json.JSONNull;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

/**
 * <h1> hutool 的 JSONNull 对象序列化</h1>
 * @author laona
 * @since 2024-08-28
 */
public class JSONNullSerializer extends JsonSerializer<JSONNull> {
    
    public static final JSONNullSerializer INSTANCE = new JSONNullSerializer();
    
    @Override
    public void serialize(JSONNull value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        gen.writeNull();
    }
}
