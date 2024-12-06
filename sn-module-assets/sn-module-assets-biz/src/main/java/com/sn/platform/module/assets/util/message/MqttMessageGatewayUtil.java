package com.sn.platform.module.assets.util.message;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.mqtt.config.MqttProducerConfiguration;
import com.sn.platform.module.assets.mqtt.vo.DeviceControlMessage;
import jakarta.annotation.Resource;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.function.Function;

/**
 * <h1>MQTT 消息发送网关</h1>
 *
 * @author laona
 * @since 2024/12/5
 */
@Slf4j
@Component
public class MqttMessageGatewayUtil {

    @Resource
    private MqttProducerConfiguration.MqttMessageGateway gateway;

    public Boolean send(@NonNull String topic, @NonNull Map<String, Object> message) {
        try {
            gateway.send(topic, JSON.toJSONString(message));
            return true;
        } catch (Exception e) {
            log.error("[MqttMessageGatewayUtil] send normal message failed, topic: [{}], message: [{}], reason: [{}]",
                    topic, message, e.getLocalizedMessage());
            return false;
        }
    }

    public Boolean sendControl(@NonNull Long productId, @NonNull Map<String, Object> message) {
        return sendControl(String.valueOf(productId), JSON.toJSONString(message));
    }

    public Boolean sendControl(@NonNull String productId, @NonNull Map<String, Object> message) {
        return sendControl(productId, JSON.toJSONString(message));
    }

    public Boolean sendControl(@NonNull Long productId, @NonNull DeviceControlMessage message) {
        return sendControl(String.valueOf(productId), JSON.toJSONString(message));
    }

    public Boolean sendControl(@NonNull String productId, @NonNull DeviceControlMessage message) {
        return sendControl(productId, JSON.toJSONString(message));
    }

    public Boolean sendControl(@NonNull String productId, @NonNull String message) {
        String topic = topicFunc.apply(productId);
        try {
            gateway.send(productId, message);
            return true;
        } catch (Exception e) {
            log.error("[MqttMessageGatewayUtil] send message failed, topic: [{}], message: [{}], reason: [{}]",
                    topic, message, e.getLocalizedMessage());
            return false;
        }
    }

    private final Function<String, String> topicFunc = str -> {
        if (StrUtil.isBlank(str)) {
            throw ServiceExceptionUtil.exception("产品id不能为空");
        }
        return "/iot/" + str + "/function/invoke";
    };

}
