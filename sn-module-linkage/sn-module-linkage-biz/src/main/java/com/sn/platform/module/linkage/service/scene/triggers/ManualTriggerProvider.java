package com.sn.platform.module.linkage.service.scene.triggers;

/**
 * @author laona
 * @since 2025/1/15
 */
public class ManualTriggerProvider implements SceneTriggerProvider<ManualTrigger> {

    public static final String PROVIDER = "manual";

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
}
