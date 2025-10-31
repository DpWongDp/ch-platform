package com.sn.platform.module.assets.mqtt.consumer.realtime;// package com.sn.platform.module.assets.mqtt.consumer.message;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceUserRespVO;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.event.message.DeviceMessageEvent;
import com.sn.platform.module.assets.event.message.DeviceStateMessageEvent;
import com.sn.platform.module.assets.mq.producer.MqttMessageProducer;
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
    private final MqttMessageProducer mqttMessageProducer;
    private final RedisUtil redisUtil;
    
    public RealTimePropertiesDataHandle(@Lazy ApplicationEventPublisher publisher,
                                        DeviceService deviceService,
                                        MqttMessageProducer mqttMessageProducer,
                                        RedisUtil redisUtil) {
        this.publisher = publisher;
        this.deviceService = deviceService;
        this.mqttMessageProducer = mqttMessageProducer;
        this.redisUtil = redisUtil;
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
        // 通知设备上线
        /*DeviceStateMessageEvent deviceStateMessageEvent = new DeviceStateMessageEvent();
        deviceStateMessageEvent.setMessage(message);
        publisher.publishEvent(deviceStateMessageEvent);*/

        // 通知设备上报数据处理
        DeviceDataChangeVO payload = new DeviceDataChangeVO();
        payload.setThingId(message.getThingId());
        payload.setProperties(JSONUtil.toBean(String.valueOf(message.getPayload()), Map.class));
        DeviceMessageEvent deviceMessageEvent = DeviceMessageEvent.of(message, payload);
        publisher.publishEvent(deviceMessageEvent);
        // 2025年4月15日：将推送事件改为推送 MQ
//        mqttMessageProducer.sendMessage(deviceMessageEvent);
    }

    @Override
    public BaseMessage getUserInfo(String deviceCode) {
      /*  String key = "REALTIME_PROPERTIES_CACHE:" + deviceCode;
        String baseMessageJson = redisUtil.getStr(key);
        if (StrUtil.isNotBlank(baseMessageJson)) {
            return JSONUtil.toBean(baseMessageJson, BaseMessage.class);
        }
        DeviceUserRespVO deviceUser = deviceService.getDeviceUser(deviceCode);
        if (ObjectUtil.isNull(deviceUser)) {
            return null;
        }
        BaseMessage.UserInfo userInfo = BaseMessage.UserInfo.of();
        userInfo.setUserId(deviceUser.getUserId());
        userInfo.setNickname(deviceUser.getNickname());
        userInfo.setTenantId(deviceUser.getTenantId());

        BaseMessage baseMessage = BaseMessage.of();
        baseMessage.setUserInfo(userInfo);
        Map<String, Object> extension = new HashMap<>();
        extension.put("deviceId", deviceUser.getDeviceId());
        extension.put("deviceCode", deviceUser.getDeviceCode());
        extension.put("deviceName", deviceUser.getDeviceName());
        extension.put("productId", deviceUser.getProductId());
        extension.put("productName", deviceUser.getProductName());
        extension.put("spaceId", deviceUser.getSpaceId());
        extension.put("spaceName", deviceUser.getSpaceName());
        baseMessage.setExtension(extension);
        redisUtil.set(key, JSONUtil.toJsonStr(baseMessage), 300 + RandomUtil.randomInt(100));
        return baseMessage;*/
        return null;
    }
}
