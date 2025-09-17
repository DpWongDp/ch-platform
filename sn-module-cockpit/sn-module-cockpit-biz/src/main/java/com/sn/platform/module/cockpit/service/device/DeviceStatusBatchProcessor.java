package com.sn.platform.module.cockpit.service.device;

import com.sn.platform.framework.common.message.DeviceStatusChangeMessage;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class DeviceStatusBatchProcessor {

    @Autowired
    private RocketMQTemplate rocketMQTemplate;

    // RocketMQ Topic
    private static final String DEVICE_STATUS_TOPIC = "device-status-update";

    /**
     * 添加设备状态变更 - 立即发送单条消息
     */
    public void addStatusChange(String clientId, String status, Long timestamp) {
        try {
            // 创建单个设备状态变更消息
            DeviceStatusChangeMessage message = new DeviceStatusChangeMessage();
            message.setClientId(clientId);
            message.setStatus(status);
            message.setEventTimestamp(timestamp);
            message.setCreateTime(System.currentTimeMillis());

            // 立即发送到RocketMQ
            rocketMQTemplate.convertAndSend(DEVICE_STATUS_TOPIC, message);

            log.debug("发送设备状态变更消息到RocketMQ，设备: {}, 状态: {}", clientId, status);

        } catch (Exception e) {
            log.error("发送设备状态变更消息失败，设备: {}, 状态: {}", clientId, status, e);
        }
    }
}
