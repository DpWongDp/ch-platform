package com.sn.platform.module.rule.service.scene;

import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.core.KeyValue;
import com.sn.platform.module.rule.dal.dataobject.sceneaction.SceneActionDO;
import com.sn.platform.module.rule.dal.domain.scene.action.DeviceAction;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author laona
 * @since 2025/1/17
 */
@Slf4j
public class DeviceActionTest {

    @Test
    void test_device_action() {
        Map<String, Object> messageMap = new HashMap<>();
        messageMap.put("functionId", "test-function-id");
        messageMap.put("thingId", "test-third-id");
        messageMap.put("payload", List.of(
                new KeyValue<String, Object>("temp", 20),
                new KeyValue<String, Object>("status", 1)
        ));

        DeviceAction deviceAction = new DeviceAction();
        deviceAction.setProductId("test-product-id");
        deviceAction.setMessage(List.of(messageMap, messageMap));

        SceneActionDO action = new SceneActionDO();
        // action.setExecutor("设备联动:device, 告警:alarm, 通知: notify");
        action.setParallel(0);
        // action.setDevice(JSONUtil.toJsonStr(deviceAction));
        log.info(JSONUtil.toJsonStr(action));
    }
}
