package com.sn.platform.module.cockpit.service.device;

import com.sn.platform.framework.common.pojo.CommonResult;
import com.sn.platform.module.assets.api.device.DeviceApi;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Slf4j
public class DeviceStatusBatchProcessor {

    @Autowired
    private DeviceApi deviceApi;

    // 使用LinkedHashMap保持插入顺序
    private final Map<String, DeviceStatusChange> statusChangeQueue = new LinkedHashMap<>();

    // 减小批次大小，避免SQL过于复杂
    private static final int BATCH_SIZE = 100;

    @Data
    public static class DeviceStatusChange {
        private String clientId;
        private String status;
        private Long timestamp;
        private Long queueTime;

        public DeviceStatusChange(String clientId, String status, Long timestamp) {
            this.clientId = clientId;
            this.status = status;
            this.timestamp = timestamp;
            this.queueTime = System.currentTimeMillis();
        }
    }

    public void addStatusChange(String clientId, String status, Long timestamp) {
        // 相同设备的状态变更会覆盖，但保持最新的时间戳顺序
        statusChangeQueue.put(clientId, new DeviceStatusChange(clientId, status, timestamp));

        if (statusChangeQueue.size() >= BATCH_SIZE) {
            processBatch();
        }
    }

    @Scheduled(fixedRate = 3000)
    public void scheduledProcessBatch() {
        if (!statusChangeQueue.isEmpty()) {
            processBatch();
        }
    }

    private synchronized void processBatch() {
        if (statusChangeQueue.isEmpty()) {
            return;
        }

        Map<String, DeviceStatusChange> currentBatch = new LinkedHashMap<>(statusChangeQueue);
        statusChangeQueue.clear();

        try {
            // 按时间戳排序，确保更新顺序正确
            List<DeviceStatusChange> sortedChanges = currentBatch.values().stream()
                    .sorted(Comparator.comparing(DeviceStatusChange::getTimestamp))
                    .toList();

            List<String> deviceCodeList = sortedChanges.stream()
                    .map(DeviceStatusChange::getClientId)
                    .collect(Collectors.toList());

            List<String> stateList = sortedChanges.stream()
                    .map(change -> String.valueOf(change.getStatus()))
                    .collect(Collectors.toList());

            // 调用批量更新接口
            CommonResult<String> result = deviceApi.updateDeviceStatusBatch(deviceCodeList, stateList);

            if (result.isSuccess()) {
                log.info("批量处理完成，成功更新设备状态数量: {}", currentBatch.size());
            } else {
                log.error("批量更新设备状态失败: {}", result.getMsg());
                throw new RuntimeException("批量更新失败: " + result.getMsg());
            }

        } catch (Exception e) {
            log.error("批量处理设备状态更新异常", e);
            statusChangeQueue.putAll(currentBatch);
        }
    }
}
