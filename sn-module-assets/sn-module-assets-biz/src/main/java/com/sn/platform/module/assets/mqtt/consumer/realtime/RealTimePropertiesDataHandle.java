package com.sn.platform.module.assets.mqtt.consumer.realtime;// package com.sn.platform.module.assets.mqtt.consumer.message;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mq.rocketmq.enums.MessageTypeEnum;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.api.driver.event.JetlinksMessage;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceUserRespVO;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.event.message.DeviceMessageEvent;
import com.sn.platform.module.assets.mqtt.vo.DeviceDataChangeVO;
import com.sn.platform.module.assets.service.device.DeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


/**
 * 实时属性数据处理类
 */
@Slf4j
@Component
public class RealTimePropertiesDataHandle implements ConsumerMessage {

    private final ApplicationEventPublisher publisher;
    private final DeviceService deviceService;

    public RealTimePropertiesDataHandle(@Lazy ApplicationEventPublisher publisher, DeviceService deviceService){
        this.publisher = publisher;
        this.deviceService = deviceService;
    }

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.REAL_TIME_PROPERTIES_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, BaseMessage message) {
        // 处理实时属性消息
        this.handleRealTimeData(topic, message);
    }

    /**
     * 处理实时数据
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleRealTimeData(String topic, BaseMessage message) {
        // PresentDataEvent presentDataEvent = JSON.parseObject(message.toString(), PresentDataEvent.class);
        JetlinksMessage jetlinksMessage = JSON.parseObject((String) message.getPayload(), JetlinksMessage.class);
        if (ObjectUtil.isNull(jetlinksMessage)) {
            log.warn("设备实时数据上报数据解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(jetlinksMessage));
            return;
        }
        // DeviceDataChangeVO payload = JSON.parseObject(jetlinksMessage, DeviceDataChangeVO.class);
        // if (ObjectUtil.isNull(payload)) {
        //     log.warn("设备实时数据上报原始内容解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(payload));
        //     return;
        // }
        // 通知设备上线
        // publisher.publishEvent(DeviceStateMessageEvent.of(String.valueOf(presentDataEvent.getEventId()),
        //                 MessageTypeEnum.REPORT_MESSAGE, payload));

        // 通知设备上报数据处理
        DeviceDataChangeVO payload = new DeviceDataChangeVO();
        payload.setDeviceCode(jetlinksMessage.getDeviceId());
        payload.setProperties(jetlinksMessage.getProperties().entrySet().stream().map(es -> Map.of(es.getKey(), es.getValue())).toList());
        DeviceMessageEvent deviceMessageEvent = DeviceMessageEvent.of(jetlinksMessage.getTraceparent(),
                MessageTypeEnum.REPORT_MESSAGE,
                payload,
                null);
        publisher.publishEvent(deviceMessageEvent);
    }

    @Override
    public BaseMessage getUserInfo(String thingId) {
        DeviceUserRespVO deviceUser = deviceService.getDeviceUser(thingId);
        BaseMessage.UserInfo userInfo = BaseMessage.UserInfo.of();
        userInfo.setUserId(deviceUser.getUserId());
        userInfo.setNickname(deviceUser.getNickname());
        userInfo.setTenantId(deviceUser.getTenantId());

        BaseMessage baseMessage = BaseMessage.of();
        baseMessage.setUserInfo(userInfo);
        Map<String, Object> extension = new HashMap<>();
        extension.put("deviceId", deviceUser.getDeviceId());
        extension.put("productId", deviceUser.getProductId());
        baseMessage.setExtension(extension);
        return baseMessage;
    }
}
