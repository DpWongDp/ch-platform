package com.sn.platform.module.rule.service.scene;

import cn.hutool.json.JSONUtil;
import com.sn.platform.module.rule.dal.domain.scene.trigger.DeviceTrigger;
import com.sn.platform.module.rule.dal.domain.scene.trigger.SelectorValue;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

/**
 * @author laona
 * @since 2025/1/17
 */
@Slf4j
public class DeviceTriggerTest {

    @Test
    void test_device_trigger() {
        SelectorValue selectorValue1 = new SelectorValue();
        // selectorValue1.setDeviceId("test-device-id-1");
        selectorValue1.setKey("test-model-key-1");
        selectorValue1.setName("test-温度");
        selectorValue1.setType("and");
        selectorValue1.setTermType("nbtw");
        selectorValue1.setValue("20,30");

        SelectorValue selectorValue2 = new SelectorValue();
        selectorValue2.setKey("test-model-key-2");
        selectorValue2.setName("test-状态");
        selectorValue2.setType("and");
        selectorValue2.setTermType("eq");
        selectorValue2.setValue("2");

        DeviceSimpleInfo deviceSimpleInfo1 = new DeviceSimpleInfo();
        deviceSimpleInfo1.setDeviceId("test-device-id-1");
        deviceSimpleInfo1.setDeviceName("test-名称-1");
        deviceSimpleInfo1.setThingId("test-third-id-1");

        DeviceSimpleInfo deviceSimpleInfo2 = new DeviceSimpleInfo();
        deviceSimpleInfo2.setDeviceId("test-device-id-2");
        deviceSimpleInfo2.setDeviceName("test-名称-2");
        deviceSimpleInfo2.setThingId("test-third-id-2");

        PropertySimpleInfo propertySimpleInfo1 = new PropertySimpleInfo();
        propertySimpleInfo1.setCode("test-model-code-1");
        propertySimpleInfo1.setName("test-model-code-1");
        propertySimpleInfo1.setType("test-model-value-type-1");
        PropertySimpleInfo propertySimpleInfo2 = new PropertySimpleInfo();
        propertySimpleInfo2.setCode("test-model-code-2");
        propertySimpleInfo2.setName("test-model-code-2");
        propertySimpleInfo2.setType("test-model-value-type-2");

        DeviceTrigger deviceTrigger = new DeviceTrigger();
        deviceTrigger.setProductId("test-product-id");
        deviceTrigger.setSelector("任意设备:fixed, 当前产品:all");
        deviceTrigger.setSelectorValues(List.of(selectorValue1, selectorValue2));
        deviceTrigger.setOptions(
                Map.of(
                        "devices", List.of(deviceSimpleInfo1, deviceSimpleInfo2),
                        "properties", List.of(propertySimpleInfo1, propertySimpleInfo2)
                )
        );

        log.info(JSONUtil.toJsonStr(deviceTrigger));
    }

    @Data
    static class PropertySimpleInfo {
        private String code;
        private String name;
        private String type;
    }

    @Data
    static class DeviceSimpleInfo {
        private String deviceId;
        private String thingId;
        private String deviceName;
    }
}
