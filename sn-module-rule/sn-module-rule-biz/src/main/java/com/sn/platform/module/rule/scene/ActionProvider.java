package com.sn.platform.module.rule.scene;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
public interface ActionProvider<C> {

    String getProvider();

    C newConfig();

    void applyRuleNode(C config, Map<String, Object> model);
}
