package com.sn.platform.module.assets.api.device.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeviceStatusBimDTO implements Serializable {

    // 设备集合
    private List<DeviceRespDTO> devices;

    // 在线设备数量
    private long onlineCount;

    // 离线设备数量
    private long offlineCount;

    // 故障设备数量
    private long faultCount;
}

