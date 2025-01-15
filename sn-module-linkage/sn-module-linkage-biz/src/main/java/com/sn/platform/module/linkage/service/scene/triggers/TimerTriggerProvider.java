package com.sn.platform.module.linkage.service.scene.triggers;

import org.springframework.stereotype.Component;

/**
 * @author laona
 * @since 2025/1/15
 */
@Component
public class TimerTriggerProvider implements SceneTriggerProvider<TimerTrigger> {
    public static final String PROVIDER = "timer";

    @Override
    public String getProvider() {
        return PROVIDER;
    }

    @Override
    public String getName() {
        return "手动触发";
    }

    @Override
    public TimerTrigger newConfig() {
        return new TimerTrigger();
    }
}
