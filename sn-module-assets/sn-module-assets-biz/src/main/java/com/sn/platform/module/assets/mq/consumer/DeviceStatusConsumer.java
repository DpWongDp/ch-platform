package com.sn.platform.module.assets.mq.consumer;

import com.sn.platform.framework.common.message.DeviceStatusChangeMessage;
import com.sn.platform.framework.tenant.core.context.TenantContextHolder;
import com.sn.platform.module.assets.service.device.DeviceService;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
public class DeviceStatusConsumer implements RocketMQListener<DeviceStatusChangeMessage> {

    @Autowired
    private DeviceService deviceService;

    // 使用ConcurrentHashMap保证线程安全（消费者可能多线程）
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
     * 消费单条消息，加入批处理缓冲区
     */
    @Override
    public void onMessage(DeviceStatusChangeMessage message) {
        try {
            // 相同设备的状态会覆盖，保留最新状态
            DeviceStatusInfo statusInfo = new DeviceStatusInfo(
                    message.getClientId(),
                    message.getStatus(),
                    message.getEventTimestamp()
            );

            deviceStatusBuffer.put(message.getClientId(), statusInfo);

            log.debug("接收设备状态变更消息，设备: {}, 状态: {}, 当前缓冲区大小: {}",
                    message.getClientId(), message.getStatus(), deviceStatusBuffer.size());

            // 达到批次大小且满足调用间隔，立即处理
            if (deviceStatusBuffer.size() >= BATCH_SIZE &&
                    System.currentTimeMillis() - lastCallTime > MIN_CALL_INTERVAL) {
                processBatchUpdate();
            }

        } catch (Exception e) {
            log.error("处理设备状态变更消息失败，设备: {}", message.getClientId(), e);
            throw e; // 抛出异常触发重试
        }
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
            } catch (Exception e){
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
