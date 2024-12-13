package com.sn.platform.module.assets.util.message;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.mqtt.config.MqttProducerConfiguration;
import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceControlRespMessageDTO;
import jakarta.annotation.Resource;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;

import static com.sn.platform.module.assets.mqtt.config.FunctionInvokeConfiguration.FUNC_INVOKE_MAP;

/**
 * <h1>MQTT 消息发送网关</h1>
 *
 * @author laona
 * @since 2024/12/5
 */
@Slf4j
@Component
@DependsOn({"functionInvokeConfiguration"})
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

    /**
     * 反控异步处理
     *
     * @param thingId 设备三方标识
     * @param message 消息体
     * @return 成功 true, 失败 false
     */
    public Boolean sendControlAsync(@NonNull String thingId, @NonNull DeviceControlReqMessageDTO message) {
        String topic = topicFunc.apply(thingId);
        try {
            gateway.send(topic, JSON.toJSONString(message));
            log.debug("[sendControlAsync] 设备(thirdId:{})反控命令下发成功!", thingId);
            // 执行成功
            return true;
        } catch (Exception e) {
            log.error("[sendControlAsync] 设备(thirdId:{})反控命令下发失败: [{}]", thingId, e.getLocalizedMessage(), e);
            return false;
        }
    }

    /**
     * 反控同步处理
     *
     * @param thingId 设备三方标识
     * @param message 消息体
     * @return 成功返回响应消息体，失败返回 null
     */
    public DeviceControlRespMessageDTO sendControlSync(@NonNull String thingId,
                                                       @NonNull DeviceControlReqMessageDTO message) {
        String topic = topicFunc.apply(thingId);
        String messageId = message.getMessageId();
        if (!StringUtils.hasText(messageId)) {
            messageId = IdUtil.fastUUID();
            message.setMessageId(messageId);
        }
        CompletableFuture<String> future = new CompletableFuture<>();
        FUNC_INVOKE_MAP.put(messageId, future);
        try {
            gateway.send(topic, JSON.toJSONString(message));
            String result = future.get(5, TimeUnit.SECONDS);
            DeviceControlRespMessageDTO respMessageDTO = JSON.parseObject(result, DeviceControlRespMessageDTO.class);
            if (ObjectUtils.isEmpty(respMessageDTO)) {
                log.error("[sendControlAndGetResponse] 设备(thirdId:[{}])函数调用失败，原因返回结果为反序列化失败, result: [{}]", thingId, result);
                // TODO 返回结果为空
                return null;
            }
            if (respMessageDTO.isFail()) {
                log.error("[sendControlAndGetResponse] 设备(thirdId:[{}])函数调用失败, 请求参数: [{}], 原因: [{}]",
                        thingId, JSON.toJSONString(message), respMessageDTO.getFailReason());
                // TODO 执行失败
                return null;
            }
            // 执行成功
            return respMessageDTO;
        } catch (TimeoutException e) {
            // 超时异常
            log.error("[MqttMessageGatewayUtil] send message failed, topic: [{}], message: [{}], reason: [{}]",
                    topic, message, e.getLocalizedMessage());
            // TODO 获取结果超时
            return null;
        } catch (Exception e) {
            // TODO 程序异常
            return null;
        } finally {
            // 保证当前 messageId 会被成 map 中移除
            FUNC_INVOKE_MAP.remove(thingId);
        }
    }

    private final Function<String, String> topicFunc = id -> {
        if (StrUtil.isBlank(id)) {
            throw ServiceExceptionUtil.exception("设备三方ID不能为空");
        }
        return "/iot/device/instance/" + id + "/function/invoke";
    };

}
