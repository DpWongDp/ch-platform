package com.sn.platform.module.assets.api.driver.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;

/**
 * @author laona
 * @since 2024-10-22
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class JetlinksMessage implements Serializable {
    @Serial
    private static final long serialVersionUID = -4123203183998454871L;
    private String deviceId;
    private String messageType;
    private Long timestamp;
    private Map<String, Object> headers;
    private String traceparent;
    private Map<String, Object> properties;
}
