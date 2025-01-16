package com.sn.platform.module.rule.scene;

import cn.hutool.core.bean.BeanUtil;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
public interface TriggerProvider<E extends TriggerProvider.TriggerConfig> {

    String getProvider();

    String getName();

    E newConfig();

    void applyRuleNode(E config, Map<String, Object> model, Map<String, Object> sceneNode);

    interface TriggerConfig {

        void validate();

        default void with(Map<String, Object> config) {
            BeanUtil.copyProperties(config, this);
        }
    }
}
