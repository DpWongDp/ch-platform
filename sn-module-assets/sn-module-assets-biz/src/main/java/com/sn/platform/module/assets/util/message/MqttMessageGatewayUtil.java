package com.sn.platform.module.assets.util.message;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sn.platform.framework.common.exception.util.ServiceExceptionUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.config.MqttProducerConfiguration;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.api.device.dto.DeviceControlReqMessageDTO;
import com.sn.platform.module.assets.api.device.dto.DeviceControlRespMessageDTO;
import com.sn.platform.module.assets.api.device.dto.InputDTO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
import com.sn.platform.module.assets.dal.mysql.device.DeviceMapper;
import com.sn.platform.module.assets.event.message.DeviceMessageEvent;
import com.sn.platform.module.assets.event.message.DeviceStateMessageEvent;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import jakarta.annotation.Resource;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import java.util.stream.Collectors;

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
    @Resource
    private ApplicationEventPublisher publisher;
    @Resource
    private DeviceMapper deviceMapper;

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
            // 通知物模型进行更新，并进行落库
            sendFunctionInvokeRealTimeData(converter(respMessageDTO));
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

    /**
     * 将 DeviceControlRespMessageDTO 转换成 BaseMessage
     *
     * @param respMessageDTO {@link DeviceControlRespMessageDTO}  设备反控响应消息
     * @return {@link BaseMessage} 设备消息
     */
    public BaseMessage converter(DeviceControlRespMessageDTO respMessageDTO) {
        BaseMessage baseMessage = BaseMessage.of();
        baseMessage.setThingId(respMessageDTO.getThingId());
        baseMessage.setTimestamp(respMessageDTO.getTimestamp());
        baseMessage.setMessageId(respMessageDTO.getMessageId());
        if (CollectionUtils.isEmpty(respMessageDTO.getInputs())) {
            return null;
        }
        List<InputDTO> inputDTOS = JSONUtil.toList(JSONUtil.parseArray(respMessageDTO.getInputs()), InputDTO.class);
        if (CollectionUtils.isEmpty(inputDTOS)) {
            return null;
        }
        try {
            Map<Object, Object> properties = inputDTOS.stream().collect(Collectors.toMap(InputDTO::getName, InputDTO::getValue));
            baseMessage.setPayload(properties);
        } catch (Exception ex) {
            log.warn("[converter] convert DeviceControlRespMessageDTO to BaseMessage failed, thingId:[{}]", respMessageDTO.getThingId(), ex);
            return null;
        }
        return baseMessage;
    }

    /**
     * 处理实时数据<br>
     * 消息体：
     * <code>
     * {"messageId":"00-92e2bf6ac6568ea6a7e0bfa3b48c0c2c-6d5006d6c2a031b2-01",
     * "payload":{"wp":1},"thingId":"1f-electric-001","timestamp":1730381048519}
     * </code>
     *
     * @param message 消息
     */
    public void sendFunctionInvokeRealTimeData(BaseMessage message) {
        if (ObjectUtil.isNull(message)) {
            log.debug("[sendFunctionInvokeRealTimeData] 设备实时数据上报数据解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(message));
            return;
        }
        // 忽略租户
        TenantContextHolder.setIgnore(true);
        DeviceDO deviceDO = deviceMapper.selectOne(
                Wrappers.<DeviceDO>lambdaQuery()
                        .eq(DeviceDO::getThirdId, message.getThingId())
                        .eq(DeviceDO::getDeleted, 0)
        );
        if (ObjectUtil.isNull(deviceDO)) {
            log.warn("[getDeviceUser]当前第三方标识(thirdId)未录入:[{}]", message.getThingId());
            return;
        }
        // 重新设置租户
        TenantContextHolder.setTenantId(deviceDO.getTenantId());
        TenantContextHolder.setIgnore(false);

        Mono.justOrEmpty(message)
                // 通知设备上线
                .doOnNext(msg -> publisher.publishEvent(DeviceStateMessageEvent.of(msg)))
                .doOnNext(msg -> {
                    // 通知设备上报数据处理
                    DeviceDataChangeVO payload = new DeviceDataChangeVO();
                    payload.setThingId(message.getThingId());
                    payload.setProperties(JSONUtil.toBean(JSONUtil.toJsonStr(message.getPayload()), Map.class));
                    DeviceMessageEvent deviceMessageEvent = DeviceMessageEvent.of(message, payload);
                    publisher.publishEvent(deviceMessageEvent);
                })
                .subscribe();
    }

    private final Function<String, String> topicFunc = id -> {
        if (StrUtil.isBlank(id)) {
            throw ServiceExceptionUtil.exception("设备三方ID不能为空");
        }
        return "/iot/device/instance/" + id + "/function/invoke";
    };

}
