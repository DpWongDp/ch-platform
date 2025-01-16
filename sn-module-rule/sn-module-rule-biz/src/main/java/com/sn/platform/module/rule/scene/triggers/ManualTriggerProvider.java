package com.sn.platform.module.rule.scene.triggers;

import com.sn.platform.module.rule.dal.domain.scene.trigger.ManualTrigger;
import com.sn.platform.module.rule.scene.TriggerProvider;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Component
public class ManualTriggerProvider implements TriggerProvider<ManualTrigger> {
    private static final String PROVIDER = "manual";

    @Override
    public String getProvider() {
        return PROVIDER;
    }

    @Override
    public String getName() {
        return "手动触发";
    }

    @Override
    public ManualTrigger newConfig() {
        return new ManualTrigger();
    }

    @Override
    public void applyRuleNode(ManualTrigger config, Map<String, Object> model, Map<String, Object> sceneNode) {
        // TODO
    }
}
