package com.sn.platform.framework.common.message;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceStatusMessage {
    private String deviceId;
    private String status;
    private long timestamp;
}
