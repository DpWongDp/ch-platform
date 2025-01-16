package com.sn.platform.module.rule.scene.triggers;

import com.sn.platform.module.rule.dal.domain.scene.trigger.DeviceTrigger;
import com.sn.platform.module.rule.scene.TriggerProvider;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Component
public class DeviceTriggerProvider implements TriggerProvider<DeviceTrigger> {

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

    @Override
    public void applyRuleNode(DeviceTrigger config, Map<String, Object> model, Map<String, Object> sceneNode) {
        // config.applyModel(model, sceneNode);
    }
}
