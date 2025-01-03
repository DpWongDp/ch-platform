package com.sn.platform.module.maintenance.api.order.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DeviceTypeOrderCountRespDTO {
    
    @Schema(description = "设备类型名称")
    private String deviceTypeName;
    
    @Schema(description = "工单数量")
    private Integer count;
    
    public static DeviceTypeOrderCountRespDTO of(String deviceTypeName, Integer count) {
        return DeviceTypeOrderCountRespDTO.builder()
                .deviceTypeName(deviceTypeName)
                .count(count)
                .build();
    }
}