package com.sn.platform.module.assets.mq.consumer;

import com.sn.platform.framework.common.message.BatchDeviceStatusMessage;
import com.sn.platform.framework.common.message.DeviceStatusChangeMessage;
import com.sn.platform.framework.common.message.DeviceStatusMessage;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.service.device.DeviceService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Component
@Slf4j
@RocketMQMessageListener(
        topic = "device-status-update",
        consumerGroup = "device-status-consumer-group",
        maxReconsumeTimes = 3,
        consumeTimeout = 30000L
)
public class DeviceStatusConsumer implements RocketMQListener<BatchDeviceStatusMessage> {

    @Autowired
    private DeviceService deviceService;

    // 使用ConcurrentHashMap保证线程安全
    private final Map<String, DeviceStatusInfo> deviceStatusBuffer = new ConcurrentHashMap<>();

    // 批处理配置
    private static final int BATCH_SIZE = 100;
    private static final long MIN_CALL_INTERVAL = 2000; // 最小调用间隔2秒
    private volatile long lastCallTime = 0;

    @Data
    public static class DeviceStatusInfo {
        private String clientId;
        private String status;
        private Long eventTimestamp;
        private Long receiveTime; // 消息接收时间

        public DeviceStatusInfo(String clientId, String status, Long eventTimestamp) {
            this.clientId = clientId;
            this.status = status;
            this.eventTimestamp = eventTimestamp;
            this.receiveTime = System.currentTimeMillis();
        }
    }

    /**
     * 消费批量消息
     */
    @Override
    public void onMessage(BatchDeviceStatusMessage batchMessage) {
        try {
            log.info("接收批量设备状态变更消息，批量大小: {}", batchMessage.getBatchSize());

            // 处理批量消息中的每一条
            for (DeviceStatusMessage message : batchMessage.getMessages()) {
                // 转换为原来的消息格式
                DeviceStatusChangeMessage changeMessage = convertToChangeMessage(message);

                // 使用原来的逻辑处理单条消息（加入缓冲区）
                processMessage(changeMessage);
            }

            // 检查是否需要立即处理
            if (deviceStatusBuffer.size() >= BATCH_SIZE &&
                    System.currentTimeMillis() - lastCallTime > MIN_CALL_INTERVAL) {
                processBatchUpdate();
            }

            log.debug("批量消息处理完成，当前缓冲区大小: {}", deviceStatusBuffer.size());

        } catch (Exception e) {
            log.error("处理批量设备状态变更消息失败", e);
            throw e;
        }
    }

    /**
     * 转换消息格式
     */
    private DeviceStatusChangeMessage convertToChangeMessage(DeviceStatusMessage message) {
        DeviceStatusChangeMessage changeMessage = new DeviceStatusChangeMessage();
        changeMessage.setClientId(message.getDeviceId());
        changeMessage.setStatus(message.getStatus());
        changeMessage.setEventTimestamp(message.getTimestamp());
        return changeMessage;
    }

    /**
     * 处理单条消息（原来的逻辑）
     */
    private void processMessage(DeviceStatusChangeMessage message) {
        // 相同设备的状态会覆盖，保留最新状态
        DeviceStatusInfo statusInfo = new DeviceStatusInfo(
                message.getClientId(),
                message.getStatus(),
                message.getEventTimestamp()
        );

        deviceStatusBuffer.put(message.getClientId(), statusInfo);

        log.debug("处理设备状态变更消息，设备: {}, 状态: {}, 当前缓冲区大小: {}",
                message.getClientId(), message.getStatus(), deviceStatusBuffer.size());
    }

    /**
     * 定时批量处理 - 兜底机制
     */
    @Scheduled(fixedRate = 5000) // 每5秒执行一次
    public void scheduledBatchUpdate() {
        if (!deviceStatusBuffer.isEmpty() &&
                System.currentTimeMillis() - lastCallTime > MIN_CALL_INTERVAL) {
            processBatchUpdate();
        }
    }

    /**
     * 批量更新处理
     */
    private synchronized void processBatchUpdate() {
        if (deviceStatusBuffer.isEmpty()) {
            return;
        }

        // 复制并清空缓冲区
        Map<String, DeviceStatusInfo> currentBatch = new LinkedHashMap<>(deviceStatusBuffer);
        deviceStatusBuffer.clear();
        lastCallTime = System.currentTimeMillis();

        try {
            // 按事件时间戳排序，保证更新顺序
            List<DeviceStatusInfo> sortedChanges = currentBatch.values().stream()
                    .sorted(Comparator.comparing(DeviceStatusInfo::getEventTimestamp))
                    .toList();

            List<String> deviceCodeList = sortedChanges.stream()
                    .map(DeviceStatusInfo::getClientId)
                    .collect(Collectors.toList());

            List<String> stateList = sortedChanges.stream()
                    .map(DeviceStatusInfo::getStatus)
                    .collect(Collectors.toList());

            log.info("开始批量更新设备状态，设备数量: {}", currentBatch.size());

            // 调用assets服务批量更新接口
            try {
                TenantContextHolder.setIgnore(true);
                deviceService.updateDeviceStateByDeviceCode(deviceCodeList, stateList);
                log.info("批量更新设备状态成功，设备数量: {}", currentBatch.size());
            } catch (Exception e) {
                log.error("批量更新设备状态失败: {}", e.getMessage());
                // 失败时重新加入缓冲区
                deviceStatusBuffer.putAll(currentBatch);
            }
        } catch (Exception e) {
            log.error("批量更新设备状态异常", e);
            // 异常时重新加入缓冲区
            deviceStatusBuffer.putAll(currentBatch);
        }
    }

    /**
     * 获取当前缓冲区状态（监控用）
     */
    public int getBufferSize() {
        return deviceStatusBuffer.size();
    }
}
