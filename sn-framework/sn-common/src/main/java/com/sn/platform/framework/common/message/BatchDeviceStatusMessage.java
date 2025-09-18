package com.sn.platform.framework.common.message;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BatchDeviceStatusMessage {
    private List<DeviceStatusMessage> messages;
    private int batchSize;
    private long batchTimestamp;

    public BatchDeviceStatusMessage(List<DeviceStatusMessage> messages) {
        this.messages = messages;
        this.batchSize = messages.size();
        this.batchTimestamp = System.currentTimeMillis();
    }
}
