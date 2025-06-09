package com.sn.platform.module.assets.api.device.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Schema(description = "子系统设备统计DTO类")
public class DeviceSubSystemRespDTO {

    /**
     * 子系统ID。
     */
    private String categoryId;

    /**
     * 子系统名称。
     */
    private String categoryName;

    /**
     * 在线设备数量。
     */
    private Long onlineCount;

    /**
     * 离线设备数量。
     */
    private Long offlineCount;

    /**
     * 告警设备数量。
     */
    private Long alarmCount;

    /**
     * 设备id集合，用逗号分割。
     */
    private String deviceIds;
}
