package com.sn.platform.module.assets.mqtt.consumer.alarm;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.sn.platform.framework.common.message.BaseMessage;
import com.sn.platform.framework.mqtt.message.ConsumerMessage;
import com.sn.platform.module.assets.controller.admin.device.vo.DeviceUserRespVO;
import com.sn.platform.module.assets.enums.mqtt.SubscribeTopicEnum;
import com.sn.platform.module.assets.mq.producer.MessageResultProducer;
import com.sn.platform.module.assets.mqtt.vo.AlarmMessageVO;
import com.sn.platform.module.assets.service.device.DeviceService;
import com.sn.platform.module.security.api.alarm.dto.RuleAlarmMessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 安全模块告警数据处理类
 * @author LLD
 * @date 2024/10/28
 */
@Slf4j
@Component
public class AlarmSecurityDataHandle implements ConsumerMessage {

    /**
     * 告警记录生产者
     */
    private final MessageResultProducer<RuleAlarmMessageDTO> messageResultProducer;
    private final DeviceService deviceService;

    public AlarmSecurityDataHandle(MessageResultProducer<RuleAlarmMessageDTO> messageResultProducer, DeviceService deviceService) {
        this.messageResultProducer = messageResultProducer;
        this.deviceService = deviceService;
    }

    @Override
    public String subscribeTopic() {
        return SubscribeTopicEnum.ALARM_SECURITY_DATA_TOPIC.getSubscribeTopic();
    }

    @Override
    public void onMessage(String topic, BaseMessage message) {
        if(ObjectUtil.isNull(message.getUserInfo())){
            log.error("收到告警记录数据，无用户信息丢弃:[{}]", JSONUtil.toJsonStr(message));
            return;
        }
        RuleAlarmMessageDTO convert = convert(message);
        if(ObjectUtil.isNotNull(convert)) {
            messageResultProducer.send(convert);
            log.info("子系统告警数据发送MQ成功:[{}]", JSONUtil.toJsonStr(convert));
        }else {
            log.error("收到告警记录消息,数据转换失败丢弃: [{}]", JSONUtil.toJsonStr(message));
        }
    }

    /**
     * 数据转换
     * @param message 告警原始数据
     * @return 目标数据
     */
    private RuleAlarmMessageDTO convert(BaseMessage message) {
        AlarmMessageVO alarmMessage = JSONUtil.toBean(JSONUtil.toJsonStr(message.getPayload()), AlarmMessageVO.class);
        if(ObjectUtil.isNull(alarmMessage)) {
            log.warn("收到告警记录为空，丢弃！");
            return null;
        }
        RuleAlarmMessageDTO dto = RuleAlarmMessageDTO.of();
        dto.setTenantId(Long.valueOf(message.getUserInfo().getTenantId()));
        dto.setDeviceId(Optional.ofNullable(message.getExtension().get("deviceId")).map(String::valueOf).orElse(null));
        dto.setDeviceCode(Optional.ofNullable(message.getExtension().get("deviceCode")).map(String::valueOf).orElse(null));
        dto.setDeviceName(Optional.ofNullable(message.getExtension().get("deviceName")).map(String::valueOf).orElse(null));
        dto.setDeviceProductId(Optional.ofNullable(message.getExtension().get("productId")).map(String::valueOf).orElse(null));
        dto.setDeviceProductName(Optional.ofNullable(message.getExtension().get("productName")).map(String::valueOf).orElse(null));
        dto.setDeviceSpaceId(Optional.ofNullable(message.getExtension().get("spaceId")).map(String::valueOf).orElse(null));
        dto.setDeviceSpace(Optional.ofNullable(message.getExtension().get("spaceName")).map(String::valueOf).orElse(null));
        dto.setAlarmType(alarmMessage.getAlarmType());
        dto.setAlarmTime(LocalDateTimeUtil.of(alarmMessage.getAlarmTime()));
        dto.setAlarmName(alarmMessage.getAlarmName());
        dto.setAlarmDesc(alarmMessage.getAlarmDesc());
        dto.setAutoCancel(alarmMessage.getAutoCancel());
        dto.setAlarmLevel(alarmMessage.getAlarmLevel());
        return dto;
    }

    @Override
    public BaseMessage getUserInfo(String thingId) {
        DeviceUserRespVO deviceUser = deviceService.getDeviceUser(thingId);
        if(ObjectUtil.isNull(deviceUser)) {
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
        return baseMessage;
    }


}
