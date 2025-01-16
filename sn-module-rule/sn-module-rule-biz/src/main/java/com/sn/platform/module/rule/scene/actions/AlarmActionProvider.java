package com.sn.platform.module.rule.scene.actions;

import com.sn.platform.module.rule.dal.domain.scene.action.AlarmAction;
import com.sn.platform.module.rule.scene.ActionProvider;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Component
public class AlarmActionProvider implements ActionProvider<AlarmAction> {
    public static final String PROVIDER = "alarm";

    @Override
    public String getProvider() {
        return PROVIDER;
    }

    @Override
    public AlarmAction newConfig() {
        return new AlarmAction();
    }

    @Override
    public void applyRuleNode(AlarmAction config, Map<String, Object> model) {
        // TODO: 装配对应的执行器
    }
}
