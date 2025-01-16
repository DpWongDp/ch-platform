package com.sn.platform.module.linkage.service.scene.triggers;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * @author laona
 * @since 2025/1/15
 */
@Component
@AllArgsConstructor
public class DeviceTriggerProvider implements SceneTriggerProvider<DeviceTrigger> {

    public static final String PROVIDER = "device";

    @Override
    public String getProvider() {
        return PROVIDER;
    }

    @Override
    public String getName() {
        return "设备触发";
    }

    @Override
    public DeviceTrigger newConfig() {
        return new DeviceTrigger();
    }
}
