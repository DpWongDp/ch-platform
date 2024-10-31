package com.sn.platform.module.assets.mqtt.consumer.realtime;// package com.sn.platform.module.assets.mqtt.consumer.message;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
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
    
    public RealTimePropertiesDataHandle(@Lazy ApplicationEventPublisher publisher, DeviceService deviceService) {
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
     * 处理实时数据<br>
     * 消息体：
     * <code>
     * {"messageId":"00-92e2bf6ac6568ea6a7e0bfa3b48c0c2c-6d5006d6c2a031b2-01",
     * "payload":{"wp":1},"thingId":"1f-electric-001","timestamp":1730381048519}
     * </code>
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleRealTimeData(String topic, BaseMessage message) {
        if (ObjectUtil.isNull(message)) {
            log.warn("[RealTimePropertiesDataHandle] 设备实时数据上报数据解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(message));
            return;
        }
        JetlinksMessage jetlinksMessage = new JetlinksMessage();
        jetlinksMessage.setDeviceId(message.getThingId());
        jetlinksMessage.setProperties(BeanUtil.toBean(message.getPayload(), Map.class));
        jetlinksMessage.setTimestamp(message.getTimestamp());
        jetlinksMessage.setTraceparent(message.getMessageId());
        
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
