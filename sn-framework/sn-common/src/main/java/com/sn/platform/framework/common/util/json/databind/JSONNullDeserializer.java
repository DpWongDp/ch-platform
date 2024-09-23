package com.sn.platform.framework.common.util.json.databind;

import cn.hutool.json.JSONNull;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

import java.io.IOException;

/**
 * <h1> hutool 的 JSONNull 对象反序列化</h1>
 * @author laona
 * @since 2024-08-28
 */
public class JSONNullDeserializer extends JsonDeserializer<JSONNull> {
    
    public static final JSONNullDeserializer INSTANCE = new JSONNullDeserializer();
    
    @Override
    public JSONNull deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        if (p.getCurrentToken().isStructStart() || p.getCurrentToken().isStructEnd()) {
            return JSONNull.NULL;
        } else if (p.getCurrentToken().isScalarValue() && p.getValueAsString() == null) {
            return JSONNull.NULL;
        }
        return null;
    }
}