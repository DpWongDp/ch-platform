package com.sn.platform.module.assets.mqtt.consumer.status;// package com.sn.platform.module.assets.mqtt.consumer.message;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.framework.redis.utils.RedisUtil;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceUserRespVO;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;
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
 * 设备上线数据处理类
 */
@Slf4j
@Component
public class OnlineHandle implements ConsumerMessage {

    private final DeviceService deviceService;
    private final RedisUtil redisUtil;

    public OnlineHandle(DeviceService deviceService,
                        RedisUtil redisUtil) {
        this.deviceService = deviceService;
        this.redisUtil = redisUtil;
    }
    
    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.REAL_TIME_PROPERTIES_STATUS_ONLINE_TOPIC.getSubscribeTopic();
    }
    
    @Override
    public void onMessage(String topic, BaseMessage message) {
        // 处理实时属性消息
        this.handleOnlineData(topic, message);
    }
    
    /**
     * 处理实时数据<br>
     * 消息体：
     * <code>
     * {"messageId":"00-92e2bf6ac6568ea6a7e0bfa3b48c0c2c-6d5006d6c2a031b2-01",
     * "payload":{"status":"online"},"thingId":"1f-electric-001","timestamp":1730381048519}
     * </code>
     *
     * @param topic   标识
     * @param message 消息
     */
    private void handleOnlineData(String topic, BaseMessage message) {
        TenantContextHolder.setIgnore(true);
        if (ObjectUtil.isNull(message)) {
            log.warn("[OnlineHandle] 设备实时数据上报数据解析失败，消息丢弃：[{}]", JSONUtil.toJsonStr(message));
            return;
        }
        log.info("[OnlineHandle] 开始处理设备在线数据,消息：{}", JSONUtil.parseObj(message));

        JSONObject jsonObject = JSONUtil.parseObj(message.getPayload());
        String status = jsonObject.getStr("status");
        DeviceDO deviceDO = deviceService.getDeviceByThirdId(message.getThingId());
        if (ObjectUtil.isNull(deviceDO)){
            log.warn("[OnlineHandle] 平台不存在对应的第三方标识设备，不予处理，第三方标识：{}", message.getThingId());
            return;
        }
        deviceDO.setState(status);
        deviceService.updateDeviceOlineOffline(deviceDO);
        log.info("[OnlineHandle] 设备编号为: {} ， 第三方标识为:{} 的设备状态更新成功，新状态为：{}",
                deviceDO.getDeviceCode(),
                deviceDO.getThirdId(),
                deviceDO.getState());
    }

    @Override
    public BaseMessage getUserInfo(String deviceCode) {
        String key = "REALTIME_PROPERTIES_CACHE:" + deviceCode;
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
        return baseMessage;
    }
}
