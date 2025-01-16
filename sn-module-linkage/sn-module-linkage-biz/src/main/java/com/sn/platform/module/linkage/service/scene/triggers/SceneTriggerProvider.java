package com.sn.platform.module.linkage.service.scene.triggers;

import org.springframework.beans.BeanUtils;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/15
 */
public interface SceneTriggerProvider<E extends SceneTriggerProvider.TriggerConfig> {

    String getProvider();

    String getName();

    E newConfig();

    interface TriggerConfig {
        void validate();

        default void with(Map<String, Object> config) {
            BeanUtils.copyProperties(config, this);
        }
    }
}
