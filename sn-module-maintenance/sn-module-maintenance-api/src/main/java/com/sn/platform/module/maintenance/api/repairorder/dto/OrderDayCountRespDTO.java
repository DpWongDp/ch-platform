package com.sn.platform.module.maintenance.api.repairorder.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

/**
 * 每日工单数量
 */
@Data
@Builder
public class OrderDayCountRespDTO {
    
    @Schema(description = "天")
    private Integer day;
    
    @Schema(description = "工单数量")
    private Integer count;
    
    public static OrderDayCountRespDTO of(Integer month, Integer count) {
        return OrderDayCountRespDTO.builder()
                .day(month)
                .count(count)
                .build();
    }
}