package com.sn.platform.module.rule.scene.actions;

import com.sn.platform.module.rule.dal.domain.scene.action.DeviceAction;
import com.sn.platform.module.rule.scene.ActionProvider;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author laona
 * @since 2025/1/16
 */
@Component
@AllArgsConstructor
public class DeviceActionProvider implements ActionProvider<DeviceAction> {

    public static final String PROVIDER = "device";

    // TODO: 考虑是否装载设备对应持有者，目前为 deviceApi

    @Override
    public String getProvider() {
        return PROVIDER;
    }

    @Override
    public DeviceAction newConfig() {
        return new DeviceAction();
    }

    @Override
    public void applyRuleNode(DeviceAction config, Map<String, Object> model) {
        // TODO: 未完待续
    }
}
