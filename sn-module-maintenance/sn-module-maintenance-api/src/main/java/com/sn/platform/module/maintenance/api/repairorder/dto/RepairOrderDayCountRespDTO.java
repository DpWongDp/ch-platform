package com.sn.platform.module.maintenance.api.repairorder.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RepairOrderDayCountRespDTO {
    
    @Schema(description = "日期")
    private String date;
    
    @Schema(description = "工单数量") 
    private Integer count;
    
    public static RepairOrderDayCountRespDTO of(String date, Integer count) {
        return RepairOrderDayCountRespDTO.builder()
                .date(date)
                .count(count)
                .build();
    }
} 