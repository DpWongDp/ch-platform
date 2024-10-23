package com.sn.platform.module.assets.service.mqtt;

import cn.hutool.core.lang.Assert;
import com.alibaba.fastjson.JSON;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

/**
 * @author laona
 * @since 2024-10-22
 */
@Slf4j
public class DeviceDataChangeSerialTest {
    
    String payload = """
            {
                "deviceId": "24101701",
                "messageType": "REPORT_PROPERTY",
                "timestamp": 1729576940103,
                "headers": {
                    "deviceName": "测试海康门禁设备001",
                    "productName": "海康门禁网关子设备产品",
                    "productId": "1846789477883011072",
                    "_uid": "MJKy0bJIwKBxweCKnquxIJmSi7KY3Qz9",
                    "parentGatewayId": "1846789224014372864",
                    "creatorId": "1199596756811550720"
                },
                "traceparent": "00-92b2d1b247345f37206c076dfb92c919-ea51959ae8a9525b-01",
                "properties": {
                    "door_status": 1
                }
            }
            """;
    
    @Test
    void test_serial_fastjson() {
        DeviceDataChangeVO deviceDataChangeVO = JSON.parseObject(payload, DeviceDataChangeVO.class);
        Assert.notNull(deviceDataChangeVO, "deviceDataChangeVO 转换失败");
        log.info(JSON.toJSONString(deviceDataChangeVO));
        Assert.equals(deviceDataChangeVO.getDeviceCode(), "24101701", "deviceId 转换成 deviceCode 失败");
    }
}
