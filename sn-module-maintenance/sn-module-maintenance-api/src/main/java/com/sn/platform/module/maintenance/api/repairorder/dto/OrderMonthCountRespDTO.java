package com.sn.platform.module.maintenance.api.repairorder.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Builder;

/**
 * 每月工单数量
 */
@Data
@Builder
public class OrderMonthCountRespDTO {
    
    @Schema(description = "月份")
    private Integer month;
    
    @Schema(description = "工单数量")
    private Integer count;
    
    public static OrderMonthCountRespDTO of(Integer month, Integer count) {
        return OrderMonthCountRespDTO.builder()
                .month(month)
                .count(count)
                .build();
    }
}