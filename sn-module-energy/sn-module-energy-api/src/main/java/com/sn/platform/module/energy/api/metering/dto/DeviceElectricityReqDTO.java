package com.sn.platform.module.energy.api.metering.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 能源 Response DTO
 *
 * @author ""
 */
@Data
public class DeviceElectricityReqDTO {

    /**
     * 编码
     */
    private Integer productOrDeviceId;
    /**
     * 名称
     */
    private Integer type;
    /**
     * 开始时间
     */
    private LocalDateTime startTime;
    /**
     * 结束时间
     */
    private LocalDateTime endTime;
}
