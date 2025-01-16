package com.sn.platform.module.rule.scene.actions;

import com.sn.platform.module.rule.dal.domain.scene.action.NotifyAction;
import com.sn.platform.module.rule.scene.ActionProvider;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
public class NotifyActionProvider implements ActionProvider<NotifyAction> {

    public static final String PROVIDER = "notify";

    @Override
    public String getProvider() {
        return PROVIDER;
    }

    @Override
    public NotifyAction newConfig() {
        return new NotifyAction();
    }

    @Override
    public void applyRuleNode(NotifyAction config, Map<String, Object> model) {
        // TODO: 将 config 转换后装配到 model 中
    }
}
