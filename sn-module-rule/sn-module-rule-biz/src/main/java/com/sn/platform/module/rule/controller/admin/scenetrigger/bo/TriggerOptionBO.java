package com.sn.platform.module.rule.controller.admin.scenetrigger.bo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author laona
 * @since 2025/1/17
 */
@Data
public class TriggerOptionBO implements Serializable {
    @Serial
    private static final long serialVersionUID = 814921917347527474L;

    private List<PropertyBO> properties;

    private List<DeviceBO> devices;

    @Data
    static class PropertyBO implements Serializable {
        private String code;
        private String name;
        private String type;
    }

    @Data
    public static class DeviceBO implements Serializable {
        private String deviceId;
        private String thingId;
        private String deviceName;
    }
}
